package com.example.techquive.util;

import com.example.techquive.model.Result;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import java.io.ByteArrayOutputStream;

public class PdfGenerator {

    public static byte[] generateResultPdf(Result result) throws Exception {

        String html = """
            <!DOCTYPE html>
            <html lang='en'>
            <head>
                <meta charset='UTF-8'/>
                <title>Online Test Result</title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        padding: 20px;
                        background-color: #f9f9f9;
                    }
                    .card {
                        border: 1px solid #ddd;
                        border-radius: 8px;
                        padding: 20px;
                        background-color: #fff;
                        box-shadow: 0 2px 5px rgba(0,0,0,0.1);
                    }
                    h1 { color: #0b5ed7; }
                    p { font-size: 16px; margin: 8px 0; }
                    h2 {
                        color: green;
                        border-top: 1px solid #ddd;
                        padding-top: 10px;
                    }
                </style>
            </head>
            <body>
                <div class='card'>
                    <h1> TechQuive Online Test Result</h1>
                    <p><strong>User:</strong> %s</p>
                    <p><strong>Technology:</strong> %s</p>
                    <p><strong>Correct:</strong> %d</p>
                    <p><strong>Incorrect:</strong> %d</p>
                    <p><strong>Unanswered:</strong> %d</p>
                    <h2>Total Score: %d</h2>
                </div>
            </body>
            </html>
            """.formatted(
                result.getUser().getUsername(),
                result.getTechnology().getName(),
                result.getCorrect(),
                result.getIncorrect(),
                result.getUnanswered(),
                result.getTotalScore()
            );

        try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withHtmlContent(html, null);
            builder.toStream(os);
            builder.run();
            return os.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Error generating PDF: " + e.getMessage(), e);
        }
    }
}
