package com.pak2.module05.builder;

public class TextReportBuilder implements ReportBuilder {

    private Report report = new Report();

    public void setHeader(String header) {
        report.setHeader(header);
    }

    public void setFooter(String footer) {
        report.setFooter(footer);
    }

    public void addSection(String name, String content) {
        report.addSection("Section: " + name + "\n" + content);
    }

    public void setStyle(ReportStyle style) {
        report.setStyle(style);
    }

    public Report getReport() {
        return report;
    }
}