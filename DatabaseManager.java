import java.io.*;
import java.util.ArrayList;

public class DatabaseManager {
    private static final String FILE_NAME = "company_db.txt";

    public void garantisciEsistenzaFile() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            PrintWriter pw = new PrintWriter(new FileWriter(file));
            pw.println("DEV_1,Alessandro,Rossi,2500.0,JAVA,ProgettoAlfa,E_COMMERCE");
            pw.println("DEV_2,Elena,Bianchi,2800.0,TYPESCRIPT,GestionaleBeta,GESTIONALE");
            pw.close();
        }
    }

    public ArrayList<FrontEndDeveloper> caricaDatiDalFile() throws Exception {
        garantisciEsistenzaFile();
        ArrayList<FrontEndDeveloper> lista = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;
            String[] tokens = line.split(",");
            if (tokens.length == 7) {
                String id = tokens[0].trim();
                String firstName = tokens[1].trim();
                String lastName = tokens[2].trim();
                double salary = Double.parseDouble(tokens[3].trim());
                ProgrammingLanguage lang = ProgrammingLanguage.valueOf(tokens[4].trim().toUpperCase());
                String projName = tokens[5].trim();
                ProjectType projType = ProjectType.valueOf(tokens[6].trim().toUpperCase());

                FrontEndDeveloper dev = new FrontEndDeveloper(id, firstName, lastName, salary, lang);
                dev.assignProject(projName, projType);
                lista.add(dev);
            }
        }
        br.close();
        return lista;
    }

    public void iscriviDatabaseCompleto(ArrayList<FrontEndDeveloper> lista) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME, false));
        for (FrontEndDeveloper dev : lista) {
            pw.println(dev.getId() + "," 
                     + dev.getFirstName() + "," 
                     + dev.getLastName() + "," 
                     + dev.baseSalary + "," 
                     + dev.getMainLanguage().name() + "," 
                     + dev.assignedProjectName + "," 
                     + dev.assignedProjectType.name());
        }
        pw.close();
    }
}