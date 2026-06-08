package interfaces;

import modelos.HechizoFuego;
import modelos.HechizoTierra;
import modelos.HechizoPlanta;
import modelos.HechizoAgua;

public interface Visitor {
	void visit(HechizoFuego hechizo);

	void visit(HechizoTierra hechizo);

	void visit(HechizoPlanta hechizo);

	void visit(HechizoAgua hechizo);
}