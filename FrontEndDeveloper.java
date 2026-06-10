public class FrontEndDeveloper extends Staff implements Deliverable {
    private ProgrammingLanguage mainLanguage;

    public FrontEndDeveloper(String id, String firstName, String lastName, double baseSalary, ProgrammingLanguage mainLanguage) {
        super(id, firstName, lastName, baseSalary);
        if (mainLanguage == null) {
            throw new IllegalArgumentException("Il linguaggio non puo' essere null");
        }
        if (baseSalary <= 0) {
            throw new IllegalArgumentException("Il salario deve essere maggiore di zero");
        }
        this.mainLanguage = mainLanguage;
    }

    @Override
    public double calculateSalary() { 
        return this.baseSalary + 500.0; 
    }

    @Override
    public String develop() {
        return "Sviluppo interfacce con: " + mainLanguage.name();
    }

    public String getDeveloperInfo() {
        char initial = Character.toUpperCase(getFirstName().charAt(0));
        return getId() + " " + mainLanguage.getIcon() + " " + getLastName() + " " + initial + ".";
    }

    @Override
    public String toString() {
        return getDeveloperInfo();
    }

    public ProgrammingLanguage getMainLanguage() { return mainLanguage; }
}