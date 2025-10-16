package ru.pricat.etldataprocessor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import ru.pricat.etldataprocessor.config.EnvLoader;

@SpringBootApplication
@ConfigurationPropertiesScan
public class EtlDataProcessorApplication {

    public static void main(String[] args) {
        EnvLoader.loadEnvFile();
        SpringApplication.run(EtlDataProcessorApplication.class, args);
    }
}
