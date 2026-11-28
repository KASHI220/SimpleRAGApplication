package com.RAGApplication.service;

import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.ai.document.Document;

import java.io.IOException;
import java.util.List;

@Service
public class PdfService {

    public List<Document> readDocument(MultipartFile file){
        ByteArrayResource resource;
        try {
             resource = new ByteArrayResource(file.getBytes());
        } catch (IOException e) {
            throw new RuntimeException("Failed to read pdf",e);
        }
        PdfDocumentReaderConfig config =
                PdfDocumentReaderConfig.builder()
                        .withPagesPerDocument(10)
                        .build();
        PagePdfDocumentReader reader = new PagePdfDocumentReader(resource,config);


        return  reader.get();
    }
    public List<Document> createChunk(List<Document> documents){
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(500)
                .withMinChunkSizeChars(100)
                .build();
        List<Document> chunks = splitter.apply(documents);
        return chunks;
    }
}
