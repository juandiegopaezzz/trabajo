package fabrica;

import productos.*;
import productosSaludables.*;

public class MenuSaludableFactory implements MenuFactory {

    @Override
    public Entrada crearEntrada() {
        return new EntradaSaludable();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoSaludable();
    }

    @Override
    public Bebida crearBebida() {
        return new BebidaSaludable();
    }   

    @Override
    public Postre crearPostre() {
        return new PostreSaludable();
    }
}
