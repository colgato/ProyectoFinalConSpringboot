package mx.unam.dgtic.utils.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import mx.unam.dgtic.model.entity.Pago;

//este converter hace strings los enum de nuestro pago para facilitar la lectura del cliente/trabajdor
@Converter
public class EstadoPagoConverter implements AttributeConverter<Pago.EstadoPago, String> {
    @Override
    public String convertToDatabaseColumn(Pago.EstadoPago attribute) {
        return attribute.getValor();
    }

    @Override
    public Pago.EstadoPago convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }

        for (Pago.EstadoPago estado : Pago.EstadoPago.values()) {
            if (estado.getValor().equals(dbData)) {
                return estado;
            }
        }

        throw new IllegalArgumentException("Estado desconocido: " + dbData);
    }
}
