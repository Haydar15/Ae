package dev.nova.client.module;

public enum Category {
    COMBAT("Combat"),
    MOVEMENT("Movement"),
    RENDER("Render"),
    MISC("Misc");

    private final String title;

    Category(String title) { this.title = title; }

    public String title() { return title; }
}
