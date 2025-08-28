package Hex;

import javax.swing.JOptionPane;

public class ConvertArrayString {
	public long[] numbers(String value, boolean order){
		
		
		char[] valoresHexString =  new StringBuilder(value).reverse().toString().toCharArray();
		if(order) {
			valoresHexString = value.toCharArray();
		}
		int length =  (valoresHexString.length) ;
		long[] valores = new long[length];
		
		for(int i = 0; i < length; i++) {
			
			
			String valor = String.valueOf(valoresHexString[i]); 
			
			if(valor.equalsIgnoreCase("A")) {
				valores[i] = 10;
			}else if(valor.equalsIgnoreCase("B")) {
				valores[i] = 11;
			}else if(valor.equalsIgnoreCase("C")) {
				valores[i] = 12;
			}else if(valor.equalsIgnoreCase("D")) {
				valores[i] = 13;
			}else if(valor.equalsIgnoreCase("E")) {
				valores[i] = 14;
			}else if(valor.equalsIgnoreCase("F")) {
				valores[i] = 15;
			}else {
				valores[i] = Character.getNumericValue(valoresHexString[i]);
			}
				
		}
		
		return valores;
		
	}
}
