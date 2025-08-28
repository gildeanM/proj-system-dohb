package Ascii;

import javax.swing.JOptionPane;

public class FromHex {

    private String[] valorHex;
    public String valorAscii = "";
    
    public FromHex(String valorHex){
        char[] valor = valorHex.toCharArray();
       String[] values = new String[valor.length];
       String aux = "";
       int i = 0,c=0,num =1;
       
        do{
            
            aux += String.valueOf(valor[i]);
            if(num % 2 == 0){
                values[c] = aux;
                aux ="";
                c++;
            }
            i++;
            num++;
        }while(i<valor.length);
        this.valorHex = values;
        convert();
    }
    
    private void convert(){
        int i =0;
        do{
            
            if(valorHex[i] == null){
                break;
            }
            for(int c =0; c <new Convercoes().hexAscii.length;c++){
                if(valorHex[i].equals(new Convercoes().hexAscii[c])){
                    valorAscii += new Convercoes().ascii[c];
                    
                }
            }
            
            i++;
        }while(i < valorHex.length);
    }
    
    
}
