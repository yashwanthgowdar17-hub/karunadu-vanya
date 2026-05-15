package com.karunada.vanya.models;

public class ForestSound {
    private String name, type, emoji, duration;
    private int resourceId;

    public ForestSound(String name, String type, String emoji, String duration, int resourceId) {
        this.name = name; this.type = type; this.emoji = emoji;
        this.duration = duration; this.resourceId = resourceId;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public String getEmoji() { return emoji; }
    public String getDuration() { return duration; }
    public int getResourceId() { return resourceId; }
}
