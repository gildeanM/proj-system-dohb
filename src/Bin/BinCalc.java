package Bin;


import Dec.DecCalc;
import Dec.ConvertDec;

public class BinCalc implements Operation{

	@Override
	public int adi(long valor01, long valor02) {
		
		int resultado = (Integer.parseInt(new ConvertBin().toDec(valor01)))+(Integer.parseInt(new ConvertBin().toDec(valor02)));
		return Integer.parseInt(new ConvertDec().toBin(resultado));
	}

	@Override
	public int sub(long valor01, long valor02) {
		int resultado = (Integer.parseInt(new ConvertBin().toDec(valor01)))-(Integer.parseInt(new ConvertBin().toDec(valor02)));
		return Integer.parseInt(new ConvertDec().toBin(resultado));
	}

	@Override
	public int mult(long valor01, long valor02) {
		int resultado = (Integer.parseInt(new ConvertBin().toDec(valor01)))*(Integer.parseInt(new ConvertBin().toDec(valor02)));
		return Integer.parseInt(new ConvertDec().toBin(resultado));
	}

	@Override
	public int div(long valor01, long valor02) {
	int resultado = (Integer.parseInt(new ConvertBin().toDec(valor01)))/(Integer.parseInt(new ConvertBin().toDec(valor02)));
		return Integer.parseInt(new ConvertDec().toBin(resultado));
	}

	
}
