package ecotextilesim;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.util.List;

public class PDFExporter {


    public static void exportReport(List<Machineusage> usageList, String filename) {
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, new FileOutputStream(filename));
            document.open();

            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.DARK_GRAY);
            Paragraph title = new Paragraph("EcoTextile Sustainability Report", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            for (Machineusage mu : usageList) {
                Paragraph section = new Paragraph(
                        "Machine: " + mu.getMachineName() + " (" + mu.getMachineType() + ")",
                        FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14));
                section.setSpacingBefore(10);
                document.add(section);

                document.add(new Paragraph("Energy Used: " + mu.getEnergyUsed() + " kWh"));
                document.add(new Paragraph("Water Used: " + mu.getWaterUsed() + " L"));
                document.add(new Paragraph("Synthetic Dye Used: " + mu.getDyeUsed() + " g"));

                int score = 100;
                StringBuilder suggestions = new StringBuilder();

                if (mu.getEnergyUsed() > 500) {
                    score -= 20;
                    suggestions.append("- Consider energy-efficient motors or solar panels.\n");
                }
                if (mu.getWaterUsed() > 1000) {
                    score -= 20;
                    suggestions.append("- Reuse rinse water and implement water recycling systems.\n");
                }
                if (mu.getDyeUsed() > 300) {
                    score -= 40;
                    suggestions.append("- Use bacterial or natural dyes instead of synthetic ones.\n");
                    suggestions.append("- Reduce synthetic dye usage and recycle rinse water.\n");
                }

                document.add(new Paragraph("Sustainability Score: " + score + "/100"));

                if (suggestions.length() > 0) {
                    document.add(new Paragraph("Suggestions to Improve:"));
                    document.add(new Paragraph(suggestions.toString()));
                }

                Paragraph tipHeader = new Paragraph(
                        "General Sustainability Tips:",
                        FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.GREEN));
                tipHeader.setSpacingBefore(10);
                document.add(tipHeader);

                document.add(new Paragraph("• Energy: Use renewable sources (solar, wind), maintain machines regularly."));
                document.add(new Paragraph("• Water: Use closed-loop systems, install water meters, reuse rinse water."));
                document.add(new Paragraph("• Dyes: Switch to bio-dyes, lower dye liquor ratios, adopt dope dyeing techniques."));

                document.add(new Paragraph(" "));
            }

            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
