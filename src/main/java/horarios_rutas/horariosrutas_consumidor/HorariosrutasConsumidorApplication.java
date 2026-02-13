package horarios_rutas.horariosrutas_consumidor;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class HorariosrutasConsumidorApplication {

	public static void main(String[] args) {
		SpringApplication.run(HorariosrutasConsumidorApplication.class, args);
	}

}
