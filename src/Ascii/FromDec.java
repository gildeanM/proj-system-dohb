package Ascii;

/**
 * 
 * INCOMPLETO
 * 
 * */


import javax.swing.JOptionPane;

public class FromDec {
    private String[] valorDec;
    public String valorAscii = "";
    
    public FromDec(String valorDec){
        char[] valor = valorDec.toCharArray();
       String[] values = new String[valor.length];
       String aux = "";
       int i = 0,c=0;
       String num ="";
       
        do{
            
            aux += String.valueOf(valor[i]);
            if((i+1)>valor.length){
                break;
            }
            if( Integer.parseInt((num + String.valueOf(valor[i+1])))/100 != 1){
                values[c] = aux;
                aux ="";
                c++;
            }else{
                values[c] = aux;
                aux ="";
                
                c++;
            }
            num = aux;
            i++;
            
        }while(i<valor.length);
        this.valorDec = values;
//        convert();
    }
//    public static void main(String[] args) {
//        FromDec fd = new FromDec("32126");
//        JOptionPane.showMessageDialog(null, fd.valorDec[0]);
//        
//    }
}
