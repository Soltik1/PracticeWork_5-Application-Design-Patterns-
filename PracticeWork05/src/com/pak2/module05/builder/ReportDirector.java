package com.pak2.module05.builder;

public class ReportDirector {

    public void construct(ReportBuilder builder, ReportStyle style) {

        builder.setStyle(style);
        builder.setHeader("Game Report");
        builder.addSection("Statistics", "Player score: 100");
        builder.addSection("Summary", "Excellent performance");
        builder.setFooter("End of report");
    }
}