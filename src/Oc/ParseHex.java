package Oc;

import Hex.PBin;

public class ParseHex {
	
	private String valorHex = "";
	
	
	protected String convert(String valorOc) {
		/**
		 * PROBLEMA DECORRETE DO ELEVADO TAMANHO DA CADEIA DE BITS E UM BAIXO TAMANHO DE ARMAZENAMENTO EM UMA VARIAVEL!
		 * PROBLEMA NÃO SOLUCIONADO!
		 * */
		
		valorHex = new Bin.ConvertBin().toHex(Long.parseLong(new ParseBin().convert(valorOc)));

		
		return valorHex;
	}
}
