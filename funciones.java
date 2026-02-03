package es.studium.taller;

import java.awt.TextField;
public class funciones
{
	funciones() {} 
	public float calcularIva(TextField txt1, TextField txt2)
	{
		float resultado =
				Float.parseFloat(txt1.getText())*Float.parseFloat(txt2.getText())/(float)100.0;
		return resultado;
	}
	public float calcularIVAReducido() {
		return 0.0f;
	}
}
