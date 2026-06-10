public abstract class Staff {
    private String id = "";
    private String firstName = "";
    private String lastName = "";
    protected double baseSalary;
    
    protected String assignedProjectName = "";
    protected ProjectType assignedProjectType = null;

    // Costruttore
    public Staff() {}
    
    public Staff(String id, String firstName, String lastName, double baseSalary) {
        this.id = id;
        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.baseSalary = baseSalary; // La convalida specifica numerica viene demandata al figlio
    }

    // Metodo di sanificazione identico a quello di Person.java
    private String sanitizeInput(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Il testo inserito non puo' essere null");
        }

        text = text.trim();

        if (text.isEmpty()) { 
            throw new IllegalArgumentException("Il campo di testo non puo' essere vuoto");
        }

        // Permette solo lettere e spazi (rimuove virgole o caratteri che corrompono il file .txt)
        if (!text.matches("[a-zA-ZàèéìòùÀÈÉÌÒÙ' ]+")) {
            throw new IllegalArgumentException("Il testo contiene caratteri non validi o simboli non ammessi");
        }

        // Formatta: prima lettera maiuscola, resto minuscolo
        text = text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();

        return text;
    }

    // Getters e Setters con sanificazione integrata
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        this.firstName = sanitizeInput(firstName);
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        this.lastName = sanitizeInput(lastName);
    }

    public void assignProject(String projectName, ProjectType projectType) {
        if (projectType == null) {
            throw new IllegalArgumentException("La tipologia del progetto non puo' essere nulla");
        }
        this.assignedProjectName = sanitizeInput(projectName);
        this.assignedProjectType = projectType;
    }

    // Metodo astratto per il polimorfismo
    public abstract double calculateSalary();
    
    public String getAssignedProjectInfo() {
        if (assignedProjectType == null) return "Nessun progetto assegnato";
        return assignedProjectName + " " + assignedProjectType.getIcon() + " (" + assignedProjectType.name() + ")";
    }

    @Override
    public String toString() {
        return "Staff [id=" + id + ", name=" + firstName + " " + lastName + "]";
    }
}