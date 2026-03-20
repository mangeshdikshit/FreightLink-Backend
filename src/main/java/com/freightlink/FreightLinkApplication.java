package com.freightlink;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FreightLinkApplication {

	public static void main(String[] args) {

        SpringApplication.run(FreightLinkApplication.class, args);

//        System.out.println(io.jsonwebtoken.io.Encoders.BASE64.encode(io.jsonwebtoken.security.Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS256).getEncoded()));
	}


}
