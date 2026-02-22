package com.pak2.module05.builder;

public class BuilderTest {

    public static void main(String[] args) {

        ReportStyle style = new ReportStyle("white", "black", 12);

        ReportBuilder builder = new TextReportBuilder();
        ReportDirector director = new ReportDirector();

        director.construct(builder, style);

        Report report = builder.getReport();
        report.export();
    }
}