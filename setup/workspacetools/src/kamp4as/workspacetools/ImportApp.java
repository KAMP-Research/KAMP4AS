package kamp4as.workspacetools;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.core.resources.IProject;
import org.eclipse.core.resources.IProjectDescription;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.IWorkspace;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.NullProgressMonitor;
import org.eclipse.core.runtime.Path;
import org.eclipse.equinox.app.IApplication;
import org.eclipse.equinox.app.IApplicationContext;

/**
 * Headless-Ersatz fuer "File &gt; Import &gt; Existing Projects into Workspace".
 * Aufruf: eclipsec -nosplash -application kamp4as.workspacetools.import -data &lt;ws&gt;
 *         (&lt;projektordner&gt;... | -projectList &lt;datei mit einem Ordner je Zeile&gt;)
 * Idempotent: vorhandene Projekte werden nur refresht (DEPTH_INFINITE).
 */
public class ImportApp implements IApplication {

    @Override
    public Object start(IApplicationContext context) throws Exception {
        final String[] args = (String[]) context.getArguments().get(IApplicationContext.APPLICATION_ARGS);
        final List<String> dirs = new ArrayList<String>();
        for (int i = 0; args != null && i < args.length; i++) {
            if ("-projectList".equals(args[i]) && i + 1 < args.length) {
                for (String line : Files.readAllLines(new File(args[++i]).toPath())) {
                    final String trimmed = line.trim();
                    if (!trimmed.isEmpty()) {
                        dirs.add(trimmed);
                    }
                }
            } else if (!args[i].startsWith("-")) {
                dirs.add(args[i]);
            }
        }

        final IWorkspace workspace = ResourcesPlugin.getWorkspace();
        final NullProgressMonitor monitor = new NullProgressMonitor();
        int imported = 0, refreshed = 0, skipped = 0;

        for (final String dir : dirs) {
            final File projectDir = new File(dir);
            final File dotProject = new File(projectDir, ".project");
            if (!dotProject.isFile()) {
                System.out.println("SKIP (kein .project): " + dir);
                skipped++;
                continue;
            }
            final IProjectDescription description =
                    workspace.loadProjectDescription(new Path(dotProject.getAbsolutePath()));
            final IProject project = workspace.getRoot().getProject(description.getName());
            if (project.exists()) {
                project.refreshLocal(IResource.DEPTH_INFINITE, monitor);
                System.out.println("REFRESH:    " + description.getName());
                refreshed++;
                continue;
            }
            final Path location = new Path(projectDir.getAbsolutePath());
            // Liegt der Ordner direkt im Workspace-Root, MUSS die Location null sein
            // (Default-Location); sonst wird verlinkt importiert.
            if (workspace.getRoot().getLocation().isPrefixOf(location)) {
                description.setLocation(null);
            } else {
                description.setLocation(location);
            }
            project.create(description, monitor);
            project.open(monitor);
            System.out.println("IMPORTIERT: " + description.getName());
            imported++;
        }

        workspace.save(true, monitor);
        System.out.println("Fertig: " + imported + " importiert, " + refreshed
                + " refresht, " + skipped + " uebersprungen.");
        return IApplication.EXIT_OK;
    }

    @Override
    public void stop() {
    }
}