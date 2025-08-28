package Dec;

public class COc {
	private String valorOc ="";
	private String valorDec08 = "";
	
	protected String convert(int valorDec) {
		do {
			
			switch(valorDec % 8) {
			case(0):{
				valorOc += "0";
				if(valorDec == 0) {
					valorDec08 = "0";}
				valorDec /= 8;
				
				break;
			}
			case(1):{
				valorOc += "1";
				if(valorDec == 1) {
					valorDec08 = "1";}
				valorDec -= 1;
				valorDec /= 8;
				
				break;
			}
			case(2):{
				valorOc += "2";
				if(valorDec == 2) {
					valorDec08 = "2";}
				valorDec -= 2;
				valorDec /= 8;
				
				break;
			}
			case(3):{
				valorOc += "3";
				if(valorDec == 3) {
					valorDec08 = "3";}
				valorDec -= 3;
				valorDec /= 8;
				
				break;
			}
			case(4):{
//			else if(valorDec % 8 == 4) {
				valorOc += "4";
				if(valorDec == 4) {
					valorDec08 = "4";}
				valorDec -= 4;
				valorDec /= 8;
				
				break;
			}
			case(5):{
//			else if(valorDec % 8 == 5) {
				valorOc += "5";
				if(valorDec == 5) {
					valorDec08 = "5";}
				valorDec -= 5;
				valorDec /= 8;
				
				break;
			}
			case(6):{
//			else if(valorDec % 8 == 6) {
				valorOc += "6";
				if(valorDec == 6) {
					valorDec08 = "6";}
				valorDec -= 6;
				valorDec /= 8;
				
				break;
			}
			case(7):{
//			else if(valorDec % 8 == 7)
				valorOc += "7";
				if(valorDec == 7) {
					valorDec08 = "7";}
				valorDec -= 7;
				valorDec /= 8;
				
				break;
			}
			}
			
		}while(!(valorDec08.equals("0")) && !(valorDec08.equals("1")) && !(valorDec08.equals("2")) && !(valorDec08.equals("3")) && !(valorDec08.equals("4")) && !(valorDec08.equals("5")) && !(valorDec08.equals("6")) && !(valorDec08.equals("7")));
			valorOc = new StringBuilder(valorOc).reverse().toString();
		return valorOc;
		
	}
}
