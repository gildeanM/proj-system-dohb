package Bin;

public class ConvertBin implements NumberSystem{

	@Override
	public String toDec(long valorBin) {
		ConvDec dec = new ConvDec();
		return dec.convert(valorBin);
	}

	@Override
	public String toHex(long valorBin) {
		ConvHex hex = new ConvHex();
		return hex.convert(valorBin);
	}

	@Override
	public String toOc(long valorBin) {
		ConvOc oc = new ConvOc();
		return oc.convert(valorBin);
	}

}
