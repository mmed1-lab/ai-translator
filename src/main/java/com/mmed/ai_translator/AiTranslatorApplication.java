package com.mmed.ai_translator;

import com.mmed.ai_translator.config.RSAKeyConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(RSAKeyConfig.class)
public class AiTranslatorApplication {

	static void main(String[] args) {
		SpringApplication.run(AiTranslatorApplication.class, args);
	}

}
