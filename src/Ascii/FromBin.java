package Ascii;

import javax.swing.JOptionPane;

public class FromBin {
   
    private String[] valorBin;
    public String valorAscii = "";
    
    public FromBin(String valorBin){
        char[] valor = valorBin.toCharArray();
       String[] values = new String[valor.length];
       String aux = "";
       int i = 0,c=0,num =1;
       
        do{
            
            aux += String.valueOf(valor[i]);
            if(num % 8 == 0){
                values[c] = aux;
                aux ="";
                c++;
            }
            i++;
            num++;
        }while(i<valor.length);
        this.valorBin = values;
        convert();
    }
    
    private void convert(){
        int i =0;
        do{
            
            if(valorBin[i] == null){
                break;
            }
            for(int c =0; c <new Convercoes().binAscii.length;c++){
                if(valorBin[i].equals(new Convercoes().binAscii[c])){
                    valorAscii += new Convercoes().ascii[c];
                    
                }
            }
            
            i++;
        }while(i < valorBin.length);
    }
    
    
}
