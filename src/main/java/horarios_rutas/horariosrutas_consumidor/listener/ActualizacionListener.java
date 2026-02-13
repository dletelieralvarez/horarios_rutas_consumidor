package horarios_rutas.horariosrutas_consumidor.listener;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import com.fasterxml.jackson.databind.ObjectMapper;
import horarios_rutas.horariosrutas_consumidor.dto.ActualizacionRutaDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ActualizacionListener {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${app.output.dir}")
    private String outputDir;

    @RabbitListener(queues = "${app.rabbit.queue}")
    public void recibir(ActualizacionRutaDTO dto) throws Exception {

        //verifica que carpeta existe
        Path dir = Path.of(outputDir);
        Files.createDirectories(dir);

        //nombre unico por timestamp
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
        String safeBus = dto.getIdBus() == null ? "ACT_" : dto.getIdBus().replaceAll("[^a-zA-Z0-9_-]", "_");
        String filename = "actualizacion_" + safeBus + "_" + ts + ".json";

        //escribe JSON formateado
        Path file = dir.resolve(filename);
        String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(dto);
        Files.writeString(file, json);

        System.out.println("Archivo generado: " + file.toAbsolutePath());
    }
}
