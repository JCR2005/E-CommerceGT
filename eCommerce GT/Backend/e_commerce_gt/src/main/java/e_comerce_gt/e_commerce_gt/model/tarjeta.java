package e_comerce_gt.e_commerce_gt.model;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Converter;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarjeta")
public class tarjeta {

    @Converter
    private static class YearMonthAttributeConverter implements AttributeConverter<YearMonth, String> {

        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");

        @Override
        public String convertToDatabaseColumn(YearMonth attribute) {
            return (attribute == null) ? null : attribute.format(FORMATTER);
        }

        @Override
        public YearMonth convertToEntityAttribute(String dbData) {
            return (dbData == null || dbData.trim().isEmpty()) ? null : YearMonth.parse(dbData, FORMATTER);
        }
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "id_usuario")
    private int idUsuario;

    @Column(name = "numero_tarjeta")
    private String numeroTarjeta;

    @Column(name = "nombre_titular")
    private String nombreTitular;

    @Convert(converter = YearMonthAttributeConverter.class)
    @Column(name = "fecha_expiracion")
    private YearMonth fechaExpiracion;

    public tarjeta() {
    }

    public tarjeta(int id, int idUsuario, String numeroTarjeta, String nombreTitular, YearMonth fechaExpiracion) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.numeroTarjeta = numeroTarjeta;
        this.nombreTitular = nombreTitular;
        this.fechaExpiracion = fechaExpiracion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public YearMonth getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(YearMonth fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }
}
