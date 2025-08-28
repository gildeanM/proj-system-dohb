package Bin;

import javax.swing.JOptionPane;


public class ConvHex {
	
	private String valorHex = "";
	
	protected String convert(long valorBin) {
		int length = (String.valueOf(valorBin).length())/4;
		if((String.valueOf(valorBin).length()) % 4 != 0) {
			length++;
		}

		long [] valoresBin = new long [length];
		
		ConvDec dec = new ConvDec();
				
		for(int i =  length - 1; i >= 0; i-- ) {
			if(length > 1) {
				valoresBin[i] = valorBin % 10000;
				valorBin /= 10000;
			}else {
				valoresBin[i] = valorBin;
			}
			
		}
		
		for(int i = 0; i < length; i++) {
			
			int valorBinDec = Integer.parseInt(dec.convert(valoresBin[i]));
			valorHex += new Dec.ConvertDec().toHex(valorBinDec);
		
		}
			
		
		return valorHex;
	}
	
	
	
}
