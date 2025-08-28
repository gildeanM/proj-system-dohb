package Hex;

import javax.swing.JOptionPane;

public class PBin {
	
	private String valorBin = "";
	
	protected String convert(String valorHex) {
		
		long[] valor = new ConvertArrayString().numbers(valorHex,true);

		
		for(int i =0; i< valor.length;i++) {
			
			valorBin += new Dec.CBin().convert(valor[i], "hex");
			
		}
		
		
		
		
		return valorBin;
	}
}
