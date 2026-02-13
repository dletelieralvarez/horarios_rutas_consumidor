package horarios_rutas.horariosrutas_consumidor.dto;

public class ActualizacionRutaDTO {
    private String idBus;
    private String idLinea;
    private String timestamp;
    private String estado;
    private String ruta;
    private String interseccion;

    public ActualizacionRutaDTO() {
    }

    public String getIdBus() {
        return idBus;
    }

    public void setBusId(String idBus) {
        this.idBus = idBus;
    }

    public String getLineaId() {
        return idLinea;
    }

    public void setLineaId(String lineaId) {
        this.idLinea = lineaId;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getInterseccion() {
        return interseccion;
    }

    public void setInterseccion(String interseccion) {
        this.interseccion = interseccion;
    }
}
