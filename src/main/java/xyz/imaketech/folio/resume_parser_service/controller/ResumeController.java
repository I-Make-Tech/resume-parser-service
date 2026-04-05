package xyz.imaketech.folio.resume_parser_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;
import java.util.Map;
import xyz.imaketech.folio.resume_parser_service.service.PdfExtractionService;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    @Autowired
    private PdfExtractionService pdfExtractionService;

    @GetMapping("/test")
    public String test() {
        return "Resume parser service running";
    }

    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public Map<String, String> upload(@RequestParam("file") MultipartFile file) throws IOException {

        String text;
        try {
            text = pdfExtractionService.extractText(file);
        } catch (Exception e) {
            throw new IOException("Failed to extract text from PDF", e);
        }

        return Map.of(
                "filename", file.getOriginalFilename(),
                "extractedText", text);
    }

}
