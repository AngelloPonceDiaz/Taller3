package visitors;

import interfaces.Visitor;
import modelos.HechizoFuego;
import modelos.HechizoTierra;
import modelos.HechizoPlanta;
import modelos.HechizoAgua;

public class PuntuacionVisitor implements Visitor {
    private double puntuacion;

    public double getPuntuacion() { return 0; }

    @Override
    public void visit(HechizoFuego hechizo)  {}

    @Override
    public void visit(HechizoTierra hechizo) {}

    @Override
    public void visit(HechizoPlanta hechizo) {}

    @Override
    public void visit(HechizoAgua hechizo)   {}
}