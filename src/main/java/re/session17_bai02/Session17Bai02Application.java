package re.session17_bai02;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import re.session17_bai02.Controller.JwtTokenProvider;

@SpringBootApplication
public class Session17Bai02Application {

    public static void main(String[] args) {
        SpringApplication.run(Session17Bai02Application.class, args);
    }
}
