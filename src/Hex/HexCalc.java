package Hex;

import Dec.DecCalc;
import Dec.ConvertDec;


public class HexCalc implements Operation{

	@Override
	public int adi(String valor01, String valor02) {
		
		 
		int resultado = Integer.parseInt(new ConvertHex().toDec(valor01))+Integer.parseInt(new ConvertHex().toDec(valor02)); 
		return Integer.parseInt(new ConvertDec().toHex(resultado));
	}

	@Override
	public int sub(String valor01, String valor02) {
		int resultado = Integer.parseInt(new ConvertHex().toDec(valor01))-Integer.parseInt(new ConvertHex().toDec(valor02)); 
		return Integer.parseInt(new ConvertDec().toHex(resultado));
	}

	@Override
	public int mult(String valor01, String valor02) {
		int resultado = Integer.parseInt(new ConvertHex().toDec(valor01))*Integer.parseInt(new ConvertHex().toDec(valor02)); 
		return Integer.parseInt(new ConvertDec().toHex(resultado));
	}

	@Override
	public int div(String valor01, String valor02) {
		int resultado = Integer.parseInt(new ConvertHex().toDec(valor01))/Integer.parseInt(new ConvertHex().toDec(valor02)); 
		return Integer.parseInt(new ConvertDec().toHex(resultado));
	}

}
