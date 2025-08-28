package Oc;

import Hex.ConvertArrayString;

public class ParseDec {

	private String valorDec = "";
	
	
	protected String convert(String valorOc) {
		
		long [] valoresOc = new ConvertArrayString().numbers(valorOc,false);
		int length = valoresOc.length;
		long valorOcInt = 0;
		
		
		for(int i = 0; i < length; i++) {
			if(valoresOc[i] == 0) {
				valoresOc[i] *= Math.pow(8, i);
				valorOcInt += (long)valoresOc[i];
			}else if(valoresOc[i] == 1) {
				valoresOc[i] *= Math.pow(8, i);
				valorOcInt += (long)valoresOc[i];
			}else if(valoresOc[i] == 2) {
				valoresOc[i] *= Math.pow(8, i);
				valorOcInt += (long)valoresOc[i];
			}else if(valoresOc[i] == 3) {
				valoresOc[i] *= Math.pow(8, i);
				valorOcInt += (long)valoresOc[i];
			}else if(valoresOc[i] == 4) {
				valoresOc[i] *= Math.pow(8, i);
				valorOcInt += (long)valoresOc[i];
			}else if(valoresOc[i] == 5) {
				valoresOc[i] *= Math.pow(8, i);
				valorOcInt += (long)valoresOc[i];
			}else if(valoresOc[i] == 6) {
				valoresOc[i] *= Math.pow(8, i);
				valorOcInt += (long)valoresOc[i];
			}else if(valoresOc[i] == 7) {
				valoresOc[i] *= Math.pow(8, i);
				valorOcInt += (long)valoresOc[i];
			}
		}
		
		
		valorDec = String.valueOf(valorOcInt);
		

		
		
		
		return valorDec;
	}
}
