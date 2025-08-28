package Oc;

import Hex.Operation;

import Dec.DecCalc;
import Dec.ConvertDec;

public class OcCalc implements Operation{

	@Override
	public int adi(String valor01, String valor02) {
		int resultado = Integer.parseInt(new ParseDec().convert(valor01))+ Integer.parseInt(new ParseDec().convert(valor02));
		return Integer.parseInt(new ConvertDec().toOc(resultado));
	}

	@Override
	public int sub(String valor01, String valor02) {
		int resultado = Integer.parseInt(new ParseDec().convert(valor01))- Integer.parseInt(new ParseDec().convert(valor02));
		return Integer.parseInt(new ConvertDec().toOc(resultado));
	}

	@Override
	public int mult(String valor01, String valor02) {
		int resultado = Integer.parseInt(new ParseDec().convert(valor01))* Integer.parseInt(new ParseDec().convert(valor02));
		return Integer.parseInt(new ConvertDec().toOc(resultado));
	}

	@Override
	public int div(String valor01, String valor02) {
		int resultado = Integer.parseInt(new ParseDec().convert(valor01))/ Integer.parseInt(new ParseDec().convert(valor02));
		return Integer.parseInt(new ConvertDec().toOc(resultado));
	}

}
