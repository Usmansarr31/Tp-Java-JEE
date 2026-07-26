package sn.supdeco.tp4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
@ServletComponentScan
public class Tp4Application extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(Tp4Application.class, args);
	}

}
