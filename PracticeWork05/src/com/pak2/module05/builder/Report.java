package com.pak2.module05.builder;

import java.util.ArrayList;
import java.util.List;

public class Report {

    private String header;
    private String footer;
    private ReportStyle style;
    private List<String> sections = new ArrayList<>();

    public void setHeader(String header) { this.header = header; }
    public void setFooter(String footer) { this.footer = footer; }
    public void setStyle(ReportStyle style) { this.style = style; }

    public void addSection(String section) {
        sections.add(section);
    }

    public void export() {
        System.out.println("Header: " + header);
        System.out.println("Style: " + style.getFontColor());
        sections.forEach(System.out::println);
        System.out.println("Footer: " + footer);
    }
}