package edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.atn.PredictionMode;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.syson.sysml.parser.DanglingLink;
import org.eclipse.syson.sysml.parser.internal.SysMLLexer;
import org.eclipse.syson.sysml.parser.internal.SysMLParser;
import org.omg.sysml.lang.sysml.Namespace;

/** A parsed SysML v2 text that still knows where every element stands. */
public final class SysmlFile {

    /** A name in the text that refers to another element. */
    public record Reference(EObject context, EReference feature, List<String> names) {
    }

    public final String name;
    public final String text;
    /** Root of the model; {@code null} if the text could not be parsed at all. */
    public final Namespace root;
    public final List<String> syntaxErrors = new ArrayList<>();
    public final List<Reference> references = new ArrayList<>();

    private final Map<EObject, Range> ranges = new IdentityHashMap<>();
    private final Map<EObject, Range> names = new IdentityHashMap<>();
    private final CommonTokenStream tokens;

    private SysmlFile(String name, String text, PredictionMode mode) {
        this.name = name;
        this.text = text;
        final SysMLLexer lexer = new SysMLLexer(CharStreams.fromString(text, name));
        tokens = new CommonTokenStream(lexer);
        final TrackingParser parser = new TrackingParser(tokens);
        parser.getInterpreter().setPredictionMode(mode);
        final List<Diagnostic> problems = new ArrayList<>();
        parser.setInternalDiagnostics(new ArrayList<>());
        lexer.removeErrorListeners();
        lexer.addErrorListener(parser.getErrorListener(problems));
        parser.removeErrorListeners();
        parser.addErrorListener(parser.getErrorListener(problems));
        parser.rootNamespace();
        root = parser.hasResult() && parser.peekValue() instanceof Namespace namespace ? namespace : null;
        for (final Diagnostic problem : problems) {
            final List<?> position = problem.getData();
            syntaxErrors.add(name + ":" + position.get(0) + ":" + ((Integer) position.get(1) + 1) + ": " + shortened(problem.getMessage()));
        }
        for (final DanglingLink link : parser.getDanglingLinks()) {
            references.add(new Reference(link.context(), link.reference(), link.targets()));
        }
    }

    /** The parser lists every token it would accept, which can be half the language. */
    private static String shortened(String message) {
        final int expected = message.indexOf(" expecting {");
        return expected > 0 && message.length() > expected + 100 ? message.substring(0, expected) : message;
    }

    public static SysmlFile parse(String name, String text) {
        try {
            final SysmlFile file = new SysmlFile(name, text, PredictionMode.SLL);
            if (file.syntaxErrors.isEmpty()) {
                return file;
            }
        } catch (RuntimeException e) {
            // The fast mode cannot handle every text; the full mode below decides.
        }
        return new SysmlFile(name, text, PredictionMode.LL);
    }

    /** Text of an element without its visibility; {@code null} for elements that are only implied. */
    public Range rangeOf(EObject element) {
        return ranges.get(element);
    }

    /** Position of the declared name. */
    public Range nameOf(EObject element) {
        return names.get(element);
    }

    public int lineOf(EObject element) {
        final Range range = ranges.get(element);
        return range == null ? 0 : (int) text.substring(0, range.start()).chars().filter(c -> c == '\n').count() + 1;
    }

    /** Where one segment of a qualified name stands inside a piece of text. */
    public List<Range> occurrences(Range range, List<String> path, int segment) {
        final List<Token> inside = tokens.getTokens().stream()
                .filter(t -> t.getType() != Token.EOF && t.getChannel() == Token.DEFAULT_CHANNEL).filter(t -> {
                    final Range position = range(t, t);
                    return position.start() >= range.start() && position.end() <= range.end();
                }).toList();
        final List<Range> result = new ArrayList<>();
        for (int first = 0; first + 2 * path.size() - 1 <= inside.size(); first++) {
            final int end = first + 2 * path.size() - 1;
            boolean matches = (first == 0 || !isSeparator(inside.get(first - 1)))
                    && (end == inside.size() || !isSeparator(inside.get(end)));
            for (int i = first; matches && i < end; i++) {
                matches = (i - first) % 2 == 1 ? isSeparator(inside.get(i))
                        : Names.unquote(inside.get(i).getText()).equals(path.get((i - first) / 2));
            }
            if (matches) {
                result.add(range(inside.get(first + 2 * segment), inside.get(first + 2 * segment)));
            }
        }
        return result;
    }

    private static boolean isSeparator(Token token) {
        return "::".equals(token.getText());
    }

    private Range range(Token first, Token last) {
        // ANTLR counts code points, Java strings count UTF-16 units.
        final int start = text.offsetByCodePoints(0, first.getStartIndex());
        return new Range(start, text.offsetByCodePoints(start, last.getStopIndex() + 1 - first.getStartIndex()));
    }

    private final class TrackingParser extends SysMLParser {

        private final Map<ParserRuleContext, Range> declaredNames = new HashMap<>();

        TrackingParser(CommonTokenStream input) {
            super(input);
            setBuildParseTree(false);
        }

        @Override
        public void end(ParserRuleContext context) {
            super.end(context);
            final Token last = getTokenStream().LT(-1);
            if (last != null && context.getStart() != null && last.getTokenIndex() >= context.getStart().getTokenIndex()
                    && peekValue() instanceof EObject element) {
                ranges.put(element, range(context.getStart(), last));
                final Range declared = declaredNames.get(context);
                if (declared != null) {
                    names.put(element, declared);
                }
            }
        }

        @Override
        public void exitRule() {
            final ParserRuleContext context = getContext();
            super.exitRule();
            if (context instanceof IdentificationContext && context.getStop() != null
                    && !">".equals(context.getStop().getText())) {
                final Range declared = range(context.getStop(), context.getStop());
                // The name belongs to the closest element that is still being parsed; its own name
                // comes before those of nested elements.
                for (ParserRuleContext c = context.getParent(); c != null; c = c.getParent()) {
                    if (declaredNames.putIfAbsent(c, declared) != null) {
                        break;
                    }
                }
            }
        }
    }

    /** All names that are used in references, for a quick look at what a model needs. */
    public Set<String> referencedNames() {
        final Set<String> result = new LinkedHashSet<>();
        references.forEach(r -> r.names().forEach(n -> Names.split(n).forEach(result::add)));
        return result;
    }
}
