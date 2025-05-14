/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printer;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.property.TextAlignment;
import entity.Certificat;
import entity.Resident;
import java.awt.Desktop;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.rendering.PDFRenderer;

/**
 *
 * @author Bezara
 */
public class CertificatGenerator {

    public static void generatePDF(String filePath, String type, String motif, Integer prix, Certificat certificatRef, Resident resident) throws IOException {
        PdfWriter writer = new PdfWriter(filePath);
        PdfDocument pdf = new PdfDocument(writer);
        Document doc = new Document(pdf);

        doc.add(new Paragraph("DISTRICT TOAMASINA\nFOKONTANY AMABALAMANASY")
                .setBold().setTextAlignment(TextAlignment.CENTER).setFontSize(18));

        doc.add(new Paragraph("A partient de : " + resident.getNom() + " " + resident.getPrenom())
                .setTextAlignment(TextAlignment.LEFT));

        doc.add(new Paragraph("Certificat de : " + type + "\nRef : " + certificatRef.getIdCertificat())
                .setBold().setTextAlignment(TextAlignment.LEFT));

        doc.add(new Paragraph("\nMotif : " + motif)
                .setTextAlignment(TextAlignment.LEFT));

        doc.add(new Paragraph("\nPrix : " + prix + ",00Ar")
                .setTextAlignment(TextAlignment.LEFT));

        doc.add(new Paragraph("\nToamasina le  : " + DateTimes.getDateTime())
                .setTextAlignment(TextAlignment.CENTER));

        doc.add(new Paragraph("\nSignature :")
                .setTextAlignment(TextAlignment.RIGHT));
        doc.close();

    }

    public static void openPDF(String filePath) throws IOException {
        File pdfFile = new File(filePath);
        boolean isExists = pdfFile.exists();

        if (Desktop.isDesktopSupported()) {
            if (isExists == true) {
                Desktop.getDesktop().open(pdfFile);
            } else {
                JOptionPane.showMessageDialog(new JLabel(""), "<html>Veillez completer correctement tout les champs <br> -> "
                        + "Cliquer sur <b>Enregistrer</b> et puis cliquer imprimer.<html>");
            }
        } else {
            JOptionPane.showMessageDialog(new JLabel(""), "Erreur lors de lecture du fichier");
        }
    }

    public static ImageIcon getPreveiwImage(String path) throws IOException {
        PDDocument document = PDDocument.load(new File(path));
        PDFRenderer render = new PDFRenderer(document);
        BufferedImage image = render.renderImageWithDPI(0, 100);
        document.close();
        return new ImageIcon(image);
    }
}
