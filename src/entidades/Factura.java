package entidades;

import lombok.*;

@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Factura {
    // Patron Builder
    //Atributos - setter y getter
    @Getter private String codigo; // Solo lectura
    @Getter private String cliente; // Solo lectura
    @Getter @Setter private String fecha; // Lectura y escritura
    @Getter @Setter private double montoConsumo; // Lectura y escritura

    //Mostrar informacion
//    @Override
//    public String toString() {
//        return "Factura{" +
//                "codigo='" + codigo + '\'' +
//                ", cliente='" + cliente + '\'' +
//                ", fecha='" + fecha + '\'' +
//                ", montoConsumo=" + montoConsumo +
//                '}';
//    }

}
