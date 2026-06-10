import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class ProjectMonitor implements Runnable {
    private String projectName;
    private ProjectType projectType; // Utilizza l'enum modificato
    private JTextArea outputArea;

    public ProjectMonitor(String projectName, ProjectType projectType, JTextArea outputArea) {
        this.projectName = projectName;
        this.projectType = projectType;
        this.outputArea = outputArea;
    }

    @Override
    public void run() {
        try {
            updateText("[THREAD] Avviato monitoraggio asincrono per [" + projectType + "]: " + projectName);
            Thread.sleep(3000);
            updateText("[THREAD] Successo: Il progetto " + projectType + " '" + projectName + "' è completato!");
        } catch (InterruptedException e) {
            updateText("[THREAD] Errore nel monitoraggio del progetto.");
        }
    }

    private void updateText(String msg) {
        SwingUtilities.invokeLater(() -> outputArea.append(msg + "\n"));
    }
}