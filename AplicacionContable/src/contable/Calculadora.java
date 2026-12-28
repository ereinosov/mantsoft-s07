package contable;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Calculadora {

    public Factura calcular(BigDecimal precio, int cantidad) {
        if (precio.signum() <= 0 || cantidad <= 0) {
            throw new IllegalArgumentException("Ingrese valores positivos.");
        }
        BigDecimal subtotal = precio.multiply(BigDecimal.valueOf(cantidad)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal porcentaje = subtotal.compareTo(new BigDecimal("500")) >= 0 ? new BigDecimal("0.10")
                : subtotal.compareTo(new BigDecimal("100")) >= 0 ? new BigDecimal("0.05")
                : BigDecimal.ZERO;
        BigDecimal descuento = subtotal.multiply(porcentaje).setScale(2, RoundingMode.HALF_UP);
        BigDecimal baseImponible = subtotal.subtract(descuento);
        BigDecimal iva = baseImponible.multiply(new BigDecimal("0.15")).setScale(2, RoundingMode.HALF_UP);
        return new Factura(subtotal, descuento, baseImponible, iva);
    }
}
