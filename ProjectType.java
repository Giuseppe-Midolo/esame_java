public enum ProjectType {
    E_COMMERCE("⭐"),
    GESTIONALE("💼"),
    APP_MOBILE("📱"),
    SITO_VETRINA("🌐");

    private String icon;

    ProjectType(String icon) {
        this.icon = icon;
    }
    public String getIcon() { return icon; }
}