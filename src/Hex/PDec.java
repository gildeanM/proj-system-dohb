package Hex;

import javax.swing.JOptionPane;

public class PDec {
	
	
	private String valorDec = "";
	
	protected String convert(String valorHex) {
		
		long [] valoresHex = new ConvertArrayString().numbers(valorHex,false);
		int length = valoresHex.length;
		long valorHexInt = 0;
		
		
		for(int i = 0; i < length; i++) {
			if(valoresHex[i] == 0) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 1) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 2) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 3) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 4) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 5) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 6) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 7) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 8) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 9) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 10) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 11) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 12) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 13) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 14) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}else if(valoresHex[i] == 15) {
				valoresHex[i] *= Math.pow(16, i);
				valorHexInt += (long)valoresHex[i];
			}
			
		}
		
		
		valorDec = String.valueOf(valorHexInt);
		
		return valorDec;
	}
	
	
}
