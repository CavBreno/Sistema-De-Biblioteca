package negocio;
import negocio.basicas.*;

public class CalcularValorMulta {
	
	public double valorMulta(Cliente cliente, int dias) {
		
		if (cliente instanceof Estudante) {
		    if (dias > 15) {
				return 0.5 * (dias - 15);
			} 
		 
		} else if (cliente instanceof Professor) {
		   if (dias > 30) {
				return 0.5 * (dias - 30);
			}  
		}
		
		return 0;
	}
}
