package fish.payara.qube;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class VpcApplication {

	public static void main(String[] args) {
		SpringApplication.run(VpcApplication.class, args);
	}

}
