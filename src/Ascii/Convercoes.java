/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ascii;

import javax.swing.JOptionPane;

public class Convercoes {
    
    
    private String stringAscii = " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~";
   public char[] ascii = stringAscii.toCharArray();
   
   private String stringBin = "00100000\n" +
"00100001\n" +
"00100010\n" +
"00100011\n" +
"00100100\n" +
"00100101\n" +
"00100110\n" +
"00100111\n" +
"00101000\n" +
"00101001\n" +
"00101010\n" +
"00101011\n" +
"00101100\n" +
"00101101\n" +
"00101110\n" +
"00101111\n" +
"00110000\n" +
"00110001\n" +
"00110010\n" +
"00110011\n" +
"00110100\n" +
"00110101\n" +
"00110110\n" +
"00110111\n" +
"00111000\n" +
"00111001\n" +
"00111010\n" +
"00111011\n" +
"00111100\n" +
"00111101\n" +
"00111110\n" +
"00111111\n" +
"01000000\n" +
"01000001\n" +
"01000010\n" +
"01000011\n" +
"01000100\n" +
"01000101\n" +
"01000110\n" +
"01000111\n" +
"01001000\n" +
"01001001\n" +
"01001010\n" +
"01001011\n" +
"01001100\n" +
"01001101\n" +
"01001110\n" +
"01001111\n" +
"01010000\n" +
"01010001\n" +
"01010010\n" +
"01010011\n" +
"01010100\n" +
"01010101\n" +
"01010110\n" +
"01010111\n" +
"01011000\n" +
"01011001\n" +
"01011010\n" +
"01011011\n" +
"01011100\n" +
"01011101\n" +
"01011110\n" +
"01011111\n" +
"01100000\n" +
"01100001\n" +
"01100010\n" +
"01100011\n" +
"01100100\n" +
"01100101\n" +
"01100110\n" +
"01100111\n" +
"01101000\n" +
"01101001\n" +
"01101010\n" +
"01101011\n" +
"01101100\n" +
"01101101\n" +
"01101110\n" +
"01101111\n" +
"01110000\n" +
"01110001\n" +
"01110010\n" +
"01110011\n" +
"01110100\n" +
"01110101\n" +
"01110110\n" +
"01110111\n" +
"01111000\n" +
"01111001\n" +
"01111010\n" +
"01111011\n" +
"01111100\n" +
"01111101\n" +
"01111110 ";
   
   
   private String[] stringBinAscii(){
       char[] binAsciiChars = stringBin.toCharArray();
       String[] values = new String[ascii.length];
       String aux = "";
       int i = 0, c = 0;
       
        do{
            if(String.valueOf(binAsciiChars[i]).equals("1")||String.valueOf(binAsciiChars[i]).equals("0")){
            aux += String.valueOf(binAsciiChars[i]);

            }else{
                
            values[c] = aux;
            aux = "";
            c++;
            }
            
            i++;
             
        }while(i<binAsciiChars.length);
       return values;
   }
   public String[] binAscii = stringBinAscii();
   
   private String[] stringDecAscii(){
       String[] values = new String[binAscii.length];
       String aux;
       int i = 0,c=0;
       do{
           aux = new Bin.ConvertBin().toDec(Long.parseLong(binAscii[i]));
           values[i] = aux;
           i++;
           
       }while(i<binAscii.length); 
       return values;
       
   }
   public String[] decAscii = stringDecAscii();
   
   private String[] stringOctAscii(){
       String[] values = new String[binAscii.length];
       String aux;
       int i = 0;
       do{
           aux = new Bin.ConvertBin().toOc(Long.parseLong(binAscii[i]));
           values[i] = aux;
           i++;
           
       }while(i<binAscii.length); 
       return values;
       
   }
   public String[] octAscii = stringOctAscii();
   
   private String[] stringHexAscii(){
       String[] values = new String[binAscii.length];
       String aux;
       int i = 0;
       do{
           aux = new Bin.ConvertBin().toHex(Long.parseLong(binAscii[i]));
           values[i] = aux;
           i++;
           
       }while(i<binAscii.length); 
       return values;
       
   }
   public String[] hexAscii = stringHexAscii();


    
    
    
}
