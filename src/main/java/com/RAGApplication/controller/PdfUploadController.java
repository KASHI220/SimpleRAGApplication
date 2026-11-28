package com.RAGApplication.controller;

import com.RAGApplication.service.PdfService;
import com.RAGApplication.service.RetrievalService;
import com.RAGApplication.service.VectorStoreService;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PdfUploadController {
    private final PdfService pdfService;
    private final VectorStoreService vectorStoreService;
    private final RetrievalService retrievalService;

    public PdfUploadController(
            PdfService pdfService,
            VectorStoreService vectorStoreService,RetrievalService retrievalService) {
        this.pdfService = pdfService;
        this.vectorStoreService = vectorStoreService;
        this.retrievalService=retrievalService;
    }

    @PostMapping("/upload")
    public List<Document> pdfUpload(@RequestParam("file") MultipartFile file) {
        List<Document> chunks= pdfService.createChunk(pdfService.readDocument(file));
        vectorStoreService.saveChunk(chunks);
        return chunks;
    }
    @GetMapping("/search")
    public List<Document> pdfAnswer(@RequestParam String question){
        return retrievalService.retrievalAnswer(question);
    }

}
