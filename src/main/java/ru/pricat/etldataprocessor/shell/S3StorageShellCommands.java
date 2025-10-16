package ru.pricat.etldataprocessor.shell;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import ru.pricat.etldataprocessor.config.S3Properties;
import ru.pricat.etldataprocessor.service.s3.S3StorageService;

@Slf4j
@ShellComponent
@RequiredArgsConstructor
public class S3StorageShellCommands {

    private final S3StorageService storageService;

    private final S3Properties s3Properties;

    @ShellMethod(value = "Create bucket with name defined in application.yml", key = "cb")
    public void createBucket() {
        if (storageService.isBucketExists()) {
            log.info("Bucket {} already exists", s3Properties.getBucketName());
            return;
        }
        storageService.createBucket();
        log.info("Bucket {} created", s3Properties.getBucketName());
    }

    @ShellMethod(value = "List all buckets in local S3 MINIO storage", key = "lb")
    public String findAllBuckets() {
        return String.valueOf(storageService.listBuckets());
    }

    @ShellMethod(value = "List all files with company prefix", key = "lcf")
    public String findAllCompanyFiles(String prefix) {
        return String.valueOf(storageService.listFiles(prefix));
    }

    @ShellMethod(value = "Move file with company prefix to processed", key = "mcf2p")
    public void moveCompanyFile2Processed(String sourceKey) {
        storageService.moveToProcessed(sourceKey);
    }
}
