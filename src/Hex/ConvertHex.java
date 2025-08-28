package Hex;

public class ConvertHex implements NumberSystem{

	@Override
	public String toDec(String valorHex) {
		return new PDec().convert(valorHex);
	}

	@Override
	public String toBin(String valorHex) {
		return new PBin().convert(valorHex);
	}

	@Override
	public String toOc(String valorHex) {
		return new POc().convert(valorHex);
	}

}
