package Dec;

public class ConvertDec implements NumberSystem{

	@Override
	public String toBin(int valorDec) {
		CBin bin = new CBin();
		return bin.convert(valorDec);
	}

	@Override
	public String toHex(int valorDec) {
		CHex hex = new CHex();
		return hex.convert(valorDec);
	}

	@Override
	public String toOc(int valorDec) {
		COc oc = new COc();
		return oc.convert(valorDec);
	}

	
	
	
	
}
