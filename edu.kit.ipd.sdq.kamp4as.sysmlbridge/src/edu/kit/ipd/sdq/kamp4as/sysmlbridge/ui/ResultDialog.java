package edu.kit.ipd.sdq.kamp4as.sysmlbridge.ui;

import java.util.stream.Collectors;

import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.layout.GridDataFactory;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.PlatformUI;

/** Shows what sysml-bridge reports. The text can be long, so it scrolls and can be copied. */
final class ResultDialog extends MessageDialog {

    private final String details;

    private ResultDialog(Shell parent, String title, String message, int kind, String details, String... buttons) {
        super(parent, title, null, message, kind, 0, buttons);
        this.details = details;
        setShellStyle(getShellStyle() | SWT.RESIZE | SWT.SHEET);
    }

    static void show(String output, boolean success, boolean toSysml) {
        final String what = toSysml ? "SysML v2 file" : "KAMP4AS and Palladio models";
        final String verb = toSysml ? " is" : " are";
        new ResultDialog(shell(), "SysML v2 Bridge", success ? "The " + what + verb + " up to date."
                : "The " + what + " could not be updated.", success ? INFORMATION : ERROR, output, "OK").open();
    }

    /** @return whether the source of the update shall decide */
    static boolean askForWinner(String output, boolean toSysml) {
        final String source = toSysml ? "KAMP4AS and Palladio" : "SysML v2";
        return new ResultDialog(shell(), "SysML v2 Bridge",
                "SysML v2 and the models contradict each other. Which side shall decide?", WARNING,
                // The way to decide on the command line is a button here.
                output.lines().filter(l -> !l.contains("--source-wins")).collect(Collectors.joining("\n")),
                "Use the values from " + source, "Cancel").open() == Window.OK;
    }

    private static Shell shell() {
        return PlatformUI.getWorkbench().getModalDialogShellProvider().getShell();
    }

    @Override
    protected Control createCustomArea(Composite parent) {
        final Text text = new Text(parent, SWT.MULTI | SWT.READ_ONLY | SWT.BORDER | SWT.V_SCROLL | SWT.H_SCROLL);
        text.setText(details);
        GridDataFactory.fillDefaults().grab(true, true).hint(convertWidthInCharsToPixels(110),
                convertHeightInCharsToPixels(Math.max(6, Math.min(25, (int) details.lines().count() + 1)))).applyTo(text);
        return text;
    }
}
