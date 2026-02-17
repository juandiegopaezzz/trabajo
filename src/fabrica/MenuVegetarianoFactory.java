package fabrica;

import productos.*;
import productosVegetarianos.*;

public class MenuVegetarianoFactory implements MenuFactory {

    public Entrada crearEntrada() {
        return new EntradaVegetariana();
    }

    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoVegetariano();
    }

    public Bebida crearBebida() {
        return new BebidaVegetariana();
    }

    public Postre crearPostre() {
        return new PostreVegetariano();
    }
}