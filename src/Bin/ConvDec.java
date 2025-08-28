package Bin;

import javax.swing.JOptionPane;


public class ConvDec {

	private String valorDec = "";
	
	
	protected String convert(long valorBin) {
		int length = String.valueOf(valorBin).length();
		long [] valoresBin = new long [length];
		int valorDecInt = 0;
		for(int i = 0; i < length; i++ ) {
			valoresBin[i] = valorBin % 10;
			valorBin /= 10;
		}
		
		
		for(int i = 0; i < length; i++) {
			
			if(valoresBin[i] == 0) {
				valoresBin[i] *= Math.pow(2, i);
				valorDecInt += valoresBin[i];
			}else if(valoresBin[i] == 1) {
				valoresBin[i] *= Math.pow(2, i);
				valorDecInt += valoresBin[i];
			}
			
		}
		
		valorDec = Integer.toString (valorDecInt);
		
		
		return valorDec;
	}
	
}
