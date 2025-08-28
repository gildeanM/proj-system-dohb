package Bin;

import javax.swing.JOptionPane;

public class ConvOc {
	
	private String valorOc = "";
	
	protected String convert(long valorBin) {
		
		int length = (String.valueOf(valorBin).length())/3;
		if((String.valueOf(valorBin).length()) % 3 != 0) {
			length++;
		}

		long [] valoresBin = new long [length];

		ConvertBin bin = new ConvertBin();
		
		for(int i =  length - 1; i >= 0; i-- ) {
			if(length > 1) {
				valoresBin[i] = valorBin % 1000;
				valorBin /= 1000;
			}else {
				valoresBin[i] = valorBin;
			}
			
		}
		
		for(int i = 0; i < length; i++) {
			
			int valorBinOc = Integer.parseInt(bin.toDec(valoresBin[i]));
			valorOc += new Dec.ConvertDec().toOc(valorBinOc);
			
		
		}
			
		
		
		
		return valorOc;
	}
}
