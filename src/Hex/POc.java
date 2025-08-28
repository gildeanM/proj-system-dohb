package Hex;

public class POc {

	private String valorOc = "";
	
	protected String convert(String valorHex) {
		
		/**
		 * PROBLEMA ENCONTRADO E NÃO SOLUCIONADO!
		 * ERRO APARENTE DE TAMANHO!
		 * SUPORTA APENAS TAMANHOS DE ABCD!
		 * QUANTIDADES DE BITS SUPERIORES NÃO RODAM!
		 * 
		 * */
		valorOc = new Bin.ConvertBin().toOc(Long.parseLong(new PBin().convert(valorHex)));
		
		return valorOc;
	}
}
