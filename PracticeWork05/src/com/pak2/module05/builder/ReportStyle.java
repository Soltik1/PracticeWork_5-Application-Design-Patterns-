package com.pak2.module05.builder;

public class ReportStyle {

    private String backgroundColor;
    private String fontColor;
    private int fontSize;

    public ReportStyle(String backgroundColor, String fontColor, int fontSize) {
        this.backgroundColor = backgroundColor;
        this.fontColor = fontColor;
        this.fontSize = fontSize;
    }

    public String getBackgroundColor() { return backgroundColor; }
    public String getFontColor() { return fontColor; }
    public int getFontSize() { return fontSize; }
}