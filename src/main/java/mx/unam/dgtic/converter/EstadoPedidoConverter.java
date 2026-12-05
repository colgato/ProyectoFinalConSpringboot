package mx.unam.dgtic.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import mx.unam.dgtic.model.pedido.entity.Pedido;

//este converter hace strings los enum de nuestro pedido para facilitar la lectura del cliente/trabajdor
@Converter
public class EstadoPedidoConverter implements AttributeConverter<Pedido.EstadoPedido, String> {
    @Override
    public String convertToDatabaseColumn(Pedido.EstadoPedido attribute) {
        return attribute.getValor();
    }

    @Override
    public Pedido.EstadoPedido convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }

        for (Pedido.EstadoPedido estado : Pedido.EstadoPedido.values()) {
            if (estado.getValor().equals(dbData)) {
                return estado;
            }
        }

        throw new IllegalArgumentException("Estado desconocido: " + dbData);
    }
}
