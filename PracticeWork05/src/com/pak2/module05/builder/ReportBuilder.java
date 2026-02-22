package com.pak2.module05.builder;

public interface ReportBuilder {

    void setHeader(String header);
    void setFooter(String footer);
    void addSection(String name, String content);
    void setStyle(ReportStyle style);
    Report getReport();
}