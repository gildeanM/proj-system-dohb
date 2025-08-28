package Oc;

public class ConvertOc implements NumberSystem{


	@Override
	public String toDec(String valorOc) {
		return new ParseDec().convert(valorOc);
	}

	@Override
	public String toBin(String valorOc) {
		return new ParseBin().convert(valorOc);
	}

	@Override
	public String toHex(String valorOc) {
		return new ParseHex().convert(valorOc);
	}

	

}
