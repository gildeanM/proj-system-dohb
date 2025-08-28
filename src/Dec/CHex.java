package Dec;

public class CHex {

	private String valorHex ="";
	private String valorDec0F = "";
	
	protected String convert(int valorDec) {
		do {
			switch(valorDec % 16) {
			case(0):{
				valorHex += "0";
				if(valorDec == 0) {
					valorDec0F = "0";}
				valorDec /= 16;
				
				break;
			}
			case(1):{
				valorHex += "1";
				if(valorDec == 1) {
					valorDec0F = "1";}
				valorDec -= 1;
				valorDec /= 16;
				
				break;
			}
			case(2):{
				valorHex += "2";
				if(valorDec == 2) {
					valorDec0F = "2";}
				valorDec -= 2;
				valorDec /= 16;
				
				break;
			}
			case(3):{
				valorHex += "3";
				if(valorDec == 3) {
					valorDec0F = "3";}
				valorDec -= 3;
				valorDec /= 16;
				
				break;
			}
			case(4):{
				valorHex += "4";
				if(valorDec == 4) {
					valorDec0F = "4";}
				valorDec -= 4;
				valorDec /= 16;
				
				break;
			}
			case(5):{
				valorHex += "5";
				if(valorDec == 5) {
					valorDec0F = "5";}
				valorDec -= 5;
				valorDec /= 16;
				
				break;
			}
			case(6):{
				valorHex += "6";
				if(valorDec == 6) {
					valorDec0F = "6";}
				valorDec -= 6;
				valorDec /= 16;
				
				break;
			}
			case(7):{
				valorHex += "7";
				if(valorDec == 7) {
					valorDec0F = "7";}
				valorDec -= 7;
				valorDec /= 16;
				
				break;
			}
			case(8):{
				valorHex += "8";
				if(valorDec == 8) {
					valorDec0F = "8";}
				valorDec -= 8;
				valorDec /= 16;
				
				break;
			}
			case(9):{
				valorHex += "9";
				if(valorDec == 9) {
					valorDec0F = "9";}
				valorDec -= 9;
				valorDec /= 16;
				
				break;
			}
			case(10):{
				valorHex += "A";
				if(valorDec == 10) {
					valorDec0F = "A";}
				valorDec -= 10;
				valorDec /= 16;
				
				break;
			}
			case(11):{
				valorHex += "B";
				if(valorDec == 11) {
					valorDec0F = "B";}
				valorDec -= 11;
				valorDec /= 16;
				
				break;
			}
			case(12):{
				valorHex += "C";
				if(valorDec == 12) {
					valorDec0F = "C";}
				valorDec -= 12;
				valorDec /= 16;
				
				break;
			}
			case(13):{
				valorHex += "D";
				if(valorDec == 13) {
					valorDec0F = "D";}
				valorDec -= 13;
				valorDec /= 16;
				
				break;
			}
			case(14):{
				valorHex += "E";
				if(valorDec == 14) {
					valorDec0F = "E";}
				valorDec -= 14;
				valorDec /= 16;
				break;
			}
			case(15):{
				valorHex += "F";
				if(valorDec == 15) {
					valorDec0F = "F";}
				valorDec -= 15;
				valorDec /= 16;
				break;
			}
			
			}
			
		}while(!(valorDec0F.equals("0")) && !(valorDec0F.equals("1")) && !(valorDec0F.equals("2")) && !(valorDec0F.equals("3")) && !(valorDec0F.equals("4")) && !(valorDec0F.equals("5")) && !(valorDec0F.equals("6")) && !(valorDec0F.equals("7")) && !(valorDec0F.equals("8")) && !(valorDec0F.equals("9")) && !(valorDec0F.equals("A")) && !(valorDec0F.equals("B")) && !(valorDec0F.equals("C")) && !(valorDec0F.equals("D")) && !(valorDec0F.equals("E")) && !(valorDec0F.equals("F")));
			valorHex = new StringBuilder(valorHex).reverse().toString();
	
		return valorHex;
		
	}
}
