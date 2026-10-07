package com.talentforge.resume.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Component
public class PdfTextExtractor {

    public String extractText(MultipartFile file) {

        try {
            byte[] pdfBytes = file.getBytes();

            try (PDDocument document = Loader.loadPDF(pdfBytes)) {

                PDFTextStripper pdfTextStripper =
                        new PDFTextStripper();

                return pdfTextStripper.getText(document);
            }

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to extract text from PDF",
                    e
            );
        }
    }
}