package com.anu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@EnableDiscoveryClient
@Slf4j
public class SpringBootMsProj13IplTeamMsProviderMsMiniProjectApplication {

	public static void main(String[] args) {
		log.debug("Start main(-) method  in IPLTeam Ms");
		SpringApplication.run(SpringBootMsProj13IplTeamMsProviderMsMiniProjectApplication.class, args);
		log.debug("End main(-) method  in IPLTeam Ms");
	}

}
