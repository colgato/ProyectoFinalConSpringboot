package mx.unam.dgtic.utils.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import mx.unam.dgtic.model.entity.Pago;

//este converter hace strings los enum de nuestro metodo de pago para facilitar la lectura del cliente/trabajdor
@Converter
public class MetodoPagoConverter implements AttributeConverter<Pago.MetodoPago, String> {
    @Override
    public String convertToDatabaseColumn(Pago.MetodoPago attribute) {
        return attribute.getValor();
    }

    @Override
    public Pago.MetodoPago convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }

        for (Pago.MetodoPago estado : Pago.MetodoPago.values()) {
            if (estado.getValor().equals(dbData)) {
                return estado;
            }
        }

        throw new IllegalArgumentException("Estado desconocido: " + dbData);
    }
}
