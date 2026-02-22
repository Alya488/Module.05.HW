interface IReportBuilder {
    void setHeader(String header);
    void setContent(String content);
    void setFooter(String footer);
    Report getReport();
}

class TextReportBuilder implements IReportBuilder {

    private Report report;

    public TextReportBuilder() {
        report = new Report();
    }

    public void setHeader(String header) {
        report.setHeader(header);
    }

    public void setContent(String content) {
        report.setContent(content);
    }

    public void setFooter(String footer) {
        report.setFooter(footer);
    }

    public Report getReport() {
        return report;
    }
}

class HtmlReportBuilder implements IReportBuilder {

    private Report report;

    public HtmlReportBuilder() {
        report = new Report();
    }

    public void setHeader(String header) {
        report.setHeader(header);
    }

    public void setContent(String content) {
        report.setContent(content);
    }

    public void setFooter(String footer) {
        report.setFooter(footer);
    }

    public Report getReport() {
        return report;
    }
}

class ReportDirector {

    public void constructReport(IReportBuilder builder, String header, String content, String footer) {
        builder.setHeader(header);
        builder.setContent(content);
        builder.setFooter(footer);
    }
}

class Report {
    private String header;
    private String content;
    private String footer;

    public void setHeader(String header) {
        this.header = header;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }

    public String getResult() {
        return header + content + footer;
    }
}

public class Task_Builder {

    public static void main(String[] args) {

        ReportDirector director = new ReportDirector();

        IReportBuilder textBuilder = new TextReportBuilder();
        director.constructReport(textBuilder, "header", "content", "footer");
        Report textReport = textBuilder.getReport();
        System.out.println(textReport.getResult());

        IReportBuilder htmlBuilder = new HtmlReportBuilder();
        director.constructReport(htmlBuilder, "header1", "content1", "footer1");
        Report htmlReport = htmlBuilder.getReport();
        System.out.println(htmlReport.getResult());
    }
}
