package uz.olov;

public enum Module {
    FPS("FPS"), COORDS("Koordinata"), CPS("CPS"), ARMOR("Armor"),
    FULLBRIGHT("Fullbright"), SPRINT("Toggle Sprint");

    public final String title;
    public boolean on = true;

    Module(String title) { this.title = title; }
}
