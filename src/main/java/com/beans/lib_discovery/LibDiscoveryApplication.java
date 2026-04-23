package com.beans.lib_discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class LibDiscoveryApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibDiscoveryApplication.class, args);
	}

}
