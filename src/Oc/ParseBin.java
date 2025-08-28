package Oc;

import Hex.ConvertArrayString;

public class ParseBin {

	private String valorBin = "";
	
	
	protected String convert(String valorOc) {
		
		
		long[] valor = new ConvertArrayString().numbers(valorOc,true);

		
		for(int i =0; i< valor.length;i++) {
			
			valorBin += new Dec.CBin().convert(valor[i], "oc");
			
		}
		
		
		return valorBin;
	}
	
}
