package com.example.DMS.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.DMS.dtos.DocumentResponse;
import com.example.DMS.model.Document;
import com.example.DMS.repository.DocumentRepository;

@Service
public class DocumentService {

    private final DocumentRepository repository;
    // private final S3Client s3Client;
    // private final S3Presigner presigner;
    // private final SnsClient snsClient;

    // @Value("${aws.s3.bucket}")
    // private String bucketName;

    // @Value("${aws.sns.topicArn}")
    // private String topicArn;

    public DocumentService(DocumentRepository repository
                        //    S3Client s3Client,
                        //    S3Presigner presigner,
                        //    SnsClient snsClient
                        ) {
        this.repository = repository;
        // this.s3Client = s3Client;
        // this.presigner = presigner;
        // this.snsClient = snsClient;
    }

    // Upload Document
    public void upload(MultipartFile file) throws IOException {

        String s3Key = "docs/" + UUID.randomUUID() + "-" + file.getOriginalFilename();

        // Upload to S3
        // s3Client.putObject(
        //     PutObjectRequest.builder()
        //         .bucket(bucketName)
        //         .key(s3Key)
        //         .build(),
        //     RequestBody.fromBytes(file.getBytes())
        // );

        // Save metadata to RDS
        Document doc = new Document();
        doc.setFileName(file.getOriginalFilename());
        doc.setS3Key(s3Key);
        doc.setSize(file.getSize());
        doc.setStatus("UPLOADED");
        doc.setCreatedAt(LocalDateTime.now());

        repository.save(doc);

        // Trigger Lambda via SNS
        // snsClient.publish(PublishRequest.builder()
        //     .topicArn(topicArn)
        //     .message(doc.getId().toString())
        //     .build());
    }

    // Fetch document with pre-signed URL
    public DocumentResponse getDocument(Long id) {

        Document doc = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Document not found"));

        // GetObjectRequest getObjectRequest = GetObjectRequest.builder()
        //     .bucket(bucketName)
        //     .key(doc.getS3Key())
        //     .build();

        // PresignedGetObjectRequest presignedRequest =
        //     presigner.presignGetObject(
        //         GetObjectPresignRequest.builder()
        //             .signatureDuration(Duration.ofMinutes(10))
        //             .getObjectRequest(getObjectRequest)
        //             .build()
        //     );

        DocumentResponse response = new DocumentResponse();
        response.setId(doc.getId());
        response.setFileName(doc.getFileName());
        response.setStatus(doc.getStatus());
        // response.setDownloadUrl(presignedRequest.url().toString());

        return response;
    }
}
