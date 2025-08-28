package Dec;

public class DecCalc implements Operation{

	@Override
	public int adi(int valor01, int valor02) {
		return valor01 + valor02;
	}

	@Override
	public Double adi(Double valor01, Double valor02) {
		return valor01 + valor02;
	}

	@Override
	public int sub(int valor01, int valor02) {
		return valor01 - valor02;
	}

	@Override
	public Double sub(Double valor01, Double valor02) {
		return valor01 - valor02;
	}

	@Override
	public int mult(int valor01, int valor02) {
		return valor01 * valor02;
	}

	@Override
	public Double mult(Double valor01, Double valor02) {
		return valor01 * valor02;
	}

	@Override
	public int div(int valor01, int valor02) {
		return valor01 / valor02;
	}

	@Override
	public Double div(Double valor01, Double valor02) {
		return valor01 / valor02;
	}

	

}
