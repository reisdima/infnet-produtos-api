package br.edu.infnet.caiovincenzoprodutoapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CaiovincenzoprodutoapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CaiovincenzoprodutoapiApplication.class, args);
	}

}
