public enum ProgrammingLanguage {
    JAVA("☕"),
    REACT("⚛️"),
    TYPESCRIPT("🔷"),
    PYTHON("🐍");

    private String icon;

    ProgrammingLanguage(String icon) {
        this.icon = icon;
    }
    public String getIcon() { return icon; }
}