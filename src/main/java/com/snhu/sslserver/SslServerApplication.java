package com.snhu.sslserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@SpringBootApplication
@RestController
public class SslServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SslServerApplication.class, args);
	}

	@RequestMapping("/hash")
	public String myHash() throws NoSuchAlgorithmException {
		String data = "Jonathan Streetman - Hello World Check Sum!";

		MessageDigest md = MessageDigest.getInstance("SHA-256");
		byte[] hash = md.digest(data.getBytes());

		StringBuilder hexString = new StringBuilder();
		for (byte b : hash) {
			String hex = Integer.toHexString(0xff & b);
			if (hex.length() == 1) {
				hexString.append('0');
			}
			hexString.append(hex);
		}

		return "<p>Data: " + data + "</p>"
				+ "<p>Algorithm: SHA-256</p>"
				+ "<p>Checksum Value: " + hexString.toString() + "</p>";
	}
}
