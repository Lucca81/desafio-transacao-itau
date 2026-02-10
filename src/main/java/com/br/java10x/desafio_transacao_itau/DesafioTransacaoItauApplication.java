package com.br.java10x.desafio_transacao_itau;

import com.br.java10x.desafio_transacao_itau.properties.EstatisticaProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(EstatisticaProperties.class)
public class DesafioTransacaoItauApplication {

	public static void main(String[] args) {
		SpringApplication.run(DesafioTransacaoItauApplication.class, args);
	}

}
