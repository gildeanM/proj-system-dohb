package Dec;

import javax.swing.JOptionPane;

public class CBin {
	private String valorBin ="";
	private String valorDec01 = "";
	
	
	protected String convert(int valorDec) {
		do {
			switch(valorDec % 2) {
			case(0):{
				valorBin += "0";
				if(valorDec == 0) {
					valorDec01 = "0";}
				valorDec /= 2;
				
				break;
			}
			case(1):{
				valorBin += "1";
				if(valorDec == 1) {
					valorDec01 = "1";}
				valorDec -= 1;
				valorDec /= 2;
				
				break;
			}
			
			}
			
		}while(!(valorDec01.equals("0")) && !(valorDec01.equals("1")));
		
		
		valorBin = new StringBuilder(valorBin).reverse().toString();
		
		
		return valorBin;
		
	}
	
	public String convert(long valorDec, String system) {
		do {
			if(valorDec % 2 == 0) {
				valorBin += "0";
				if(valorDec == 0) {
					valorDec01 = "0";}
				valorDec /= 2;
			}else if(valorDec % 2 == 1){
				valorBin += "1";
				if(valorDec == 1) {
					valorDec01 = "1";}
				valorDec -= 1;
				valorDec /= 2;
			}
			
		}while(!(valorDec01.equals("0")) && !(valorDec01.equals("1")));
		
		valorBin = new StringBuilder(valorBin).reverse().toString();
		if(system.equalsIgnoreCase("hex")) {
			valorBin = number01(valorBin);
		}
		return valorBin;
		
	}
	
	
	private String number01(String valorBin) {
		
		if(valorBin.equals("1")) {
			valorBin = "000" + valorBin;
		}else if(valorBin.equals("11")||valorBin.equals("10")) {
			valorBin = "00"+ valorBin;
		}else if(valorBin.equals("111")||valorBin.equals("101")||valorBin.equals("110")||valorBin.equals("100")) {
			valorBin = "0"+valorBin;
		}
		
		return valorBin;
	}
		
}
