



package telas;
import Dec.*;
import javax.swing.JOptionPane;
public class tela_1 extends javax.swing.JFrame {

    
    protected String impressao = "";
    
  
    
    public tela_1() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        m_mais = new javax.swing.JLabel();
        divisao = new javax.swing.JLabel();
        num_1 = new javax.swing.JLabel();
        multiplicacao = new javax.swing.JLabel();
        num_2 = new javax.swing.JLabel();
        num_3 = new javax.swing.JLabel();
        num_4 = new javax.swing.JLabel();
        num_0 = new javax.swing.JLabel();
        subtracao = new javax.swing.JLabel();
        igual = new javax.swing.JLabel();
        num_6 = new javax.swing.JLabel();
        adicao = new javax.swing.JLabel();
        num_9 = new javax.swing.JLabel();
        num_8 = new javax.swing.JLabel();
        num_7 = new javax.swing.JLabel();
        ce = new javax.swing.JLabel();
        m_menos = new javax.swing.JLabel();
        mrc = new javax.swing.JLabel();
        num_5 = new javax.swing.JLabel();
        ponto = new javax.swing.JLabel();
        calc_hexadecimal = new javax.swing.JLabel();
        calc_octal = new javax.swing.JLabel();
        calc_binario = new javax.swing.JLabel();
        outros = new javax.swing.JLabel();
        numeros = new javax.swing.JTextField();
        valorHex = new javax.swing.JLabel();
        valorOct = new javax.swing.JLabel();
        valorBin = new javax.swing.JLabel();
        tela_1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        m_mais.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                m_maisMouseClicked(evt);
            }
        });
        getContentPane().add(m_mais, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 250, 110, 70));

        divisao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                divisaoMouseClicked(evt);
            }
        });
        getContentPane().add(divisao, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 580, 110, 60));

        num_1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_1MouseClicked(evt);
            }
        });
        getContentPane().add(num_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 500, 110, 60));

        multiplicacao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                multiplicacaoMouseClicked(evt);
            }
        });
        getContentPane().add(multiplicacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 500, 110, 60));

        num_2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_2MouseClicked(evt);
            }
        });
        getContentPane().add(num_2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 500, 110, 60));

        num_3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_3MouseClicked(evt);
            }
        });
        getContentPane().add(num_3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 500, 110, 60));

        num_4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_4MouseClicked(evt);
            }
        });
        getContentPane().add(num_4, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 420, 110, 60));

        num_0.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_0MouseClicked(evt);
            }
        });
        getContentPane().add(num_0, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 580, 110, 60));

        subtracao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                subtracaoMouseClicked(evt);
            }
        });
        getContentPane().add(subtracao, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 410, 120, 70));

        igual.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                igualMouseClicked(evt);
            }
        });
        getContentPane().add(igual, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 580, 110, 60));

        num_6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_6MouseClicked(evt);
            }
        });
        getContentPane().add(num_6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 420, 110, 60));

        adicao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                adicaoMouseClicked(evt);
            }
        });
        getContentPane().add(adicao, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 330, 110, 70));

        num_9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_9MouseClicked(evt);
            }
        });
        getContentPane().add(num_9, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 330, 110, 70));

        num_8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_8MouseClicked(evt);
            }
        });
        getContentPane().add(num_8, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 330, 110, 70));

        num_7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_7MouseClicked(evt);
            }
        });
        getContentPane().add(num_7, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 330, 110, 70));

        ce.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ceMouseClicked(evt);
            }
        });
        getContentPane().add(ce, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 250, 110, 70));

        m_menos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                m_menosMouseClicked(evt);
            }
        });
        getContentPane().add(m_menos, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 250, 110, 70));

        mrc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mrcMouseClicked(evt);
            }
        });
        getContentPane().add(mrc, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 250, 110, 70));

        num_5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_5MouseClicked(evt);
            }
        });
        getContentPane().add(num_5, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 420, 110, 60));

        ponto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pontoMouseClicked(evt);
            }
        });
        getContentPane().add(ponto, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 580, 110, 60));

        calc_hexadecimal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                calc_hexadecimalMouseClicked(evt);
            }
        });
        getContentPane().add(calc_hexadecimal, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 80, 60, 30));

        calc_octal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                calc_octalMouseClicked(evt);
            }
        });
        getContentPane().add(calc_octal, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 80, 50, 30));

        calc_binario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                calc_binarioMouseClicked(evt);
            }
        });
        getContentPane().add(calc_binario, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 80, 50, 30));

        outros.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                outrosMouseClicked(evt);
            }
        });
        getContentPane().add(outros, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 0, 150, 60));

        numeros.setBackground(new java.awt.Color(0, 151, 178));
        numeros.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        numeros.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        numeros.setBorder(null);
        numeros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                numerosActionPerformed(evt);
            }
        });
        getContentPane().add(numeros, new org.netbeans.lib.awtextra.AbsoluteConstraints(254, 142, 710, 50));
        getContentPane().add(valorHex, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 80, 110, 20));
        getContentPane().add(valorOct, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 80, 140, 20));
        getContentPane().add(valorBin, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 80, 310, 20));

        tela_1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/calc_dec.png"))); // NOI18N
        getContentPane().add(tela_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        setSize(new java.awt.Dimension(1295, 728));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void m_maisMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_m_maisMouseClicked
        
    }//GEN-LAST:event_m_maisMouseClicked

    private void divisaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_divisaoMouseClicked
     
        impressao += "/";
        numeros.setText(impressao);
        
    }//GEN-LAST:event_divisaoMouseClicked

    private void num_1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_1MouseClicked
        impressao += 1;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_1MouseClicked

    private void multiplicacaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_multiplicacaoMouseClicked
     
        impressao += "*";
        numeros.setText(impressao);
    }//GEN-LAST:event_multiplicacaoMouseClicked

    private void num_2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_2MouseClicked
        impressao += 2;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_2MouseClicked

    private void num_3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_3MouseClicked
        impressao += 3;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_3MouseClicked

    private void num_4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_4MouseClicked
        impressao += 4;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_4MouseClicked

    private void num_0MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_0MouseClicked
        impressao += 0;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_0MouseClicked

    private void subtracaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_subtracaoMouseClicked
    
        impressao += "-";
        numeros.setText(impressao);
    }//GEN-LAST:event_subtracaoMouseClicked
    
    
    private String[] transformValoresString(){
        int tamanho = impressao.length();
        String[] valoresString = new String[tamanho];
        int op = 0;
        int ultimaOp = 0;
        
        for(int i = 0; i < impressao.toCharArray().length;i++){
            if(String.valueOf(impressao.charAt(i)).equals("+")||String.valueOf(impressao.charAt(i)).equals("-")||String.valueOf(impressao.charAt(i)).equals("*")||String.valueOf(impressao.charAt(i)).equals("/")||String.valueOf(impressao.charAt(i)).equals("=")){
               if(op == 0){
                   valoresString[op] = impressao.substring(ultimaOp, i);
                   valoresString[++op] = String.valueOf(impressao.charAt(i));
                   ultimaOp = i;
                   op++;
               }else{
                   valoresString[op] = impressao.substring(++ultimaOp, i);
                   valoresString[++op] = String.valueOf(impressao.charAt(i));
                   ultimaOp = i;
                   op++;
               }
                
            }
        }
        
        return valoresString;
    }
    
    private void igualMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_igualMouseClicked

        impressao += "=";
        String[] valoresString = transformValoresString();
        int tamanho = valoresString.length;
        int i = 0;
        String resposta = "0";
        
       
        
        do{
        
            if(valoresString[i].equals("*")){
                
                    int c = Integer.parseInt(valoresString[i-1]);
                    int d = Integer.parseInt(valoresString[i+1]);
                   
                    valoresString[i+1] = String.valueOf(new Dec.DecCalc().mult(c, d));
                    valoresString[i] = "+";
                    valoresString[i-1] = "0";
                    
            }
            
            i++;
        }while(!valoresString[i].equals("="));
        i = 0;
        
        do{
        
            if(valoresString[i].equals("/")){
                
                    int c = Integer.parseInt(valoresString[i-1]);
                    int d = Integer.parseInt(valoresString[i+1]);
              
                    valoresString[i+1] = String.valueOf(new Dec.DecCalc().div(c, d));
                    valoresString[i] = "+";
                    valoresString[i-1] = "0";
                     
                    
            }
            
            
            i++;
        }while(!valoresString[i].equals("="));
        i=0;
        do{
        
            if(valoresString[i].equals("+")){
                
                    int c = Integer.parseInt(valoresString[i-1]);
                    int d = Integer.parseInt(valoresString[i+1]);
                    
                    valoresString[i+1] = String.valueOf(new Dec.DecCalc().adi(c, d));
                    valoresString[i] = "+";
                    valoresString[i-1] = "0";
                    
                    
            }
            
            i++;
        }while(!valoresString[i].equals("="));
        i = 0;
        do{
        
            if(valoresString[i].equals("-")){
                
                    int c = Integer.parseInt(valoresString[i-1]);
                    int d = Integer.parseInt(valoresString[i+1]);
                    
                    valoresString[i+1] = String.valueOf(new Dec.DecCalc().sub(c, d));
                    valoresString[i] = "+";
                    valoresString[i-1] = "0";
                        
                    
            }
            
            
            i++;
        }while(!valoresString[i].equals("="));
        i=0;
        do{
        
            if(valoresString[i].equals("0")||valoresString[i].equals("+")){
                    
            }else{
                resposta = valoresString[i];
            }
            
            
            i++;
        }while(!valoresString[i].equals("="));
     
         impressao = resposta;
         numeros.setText(impressao);
         valorHex.setText(new Dec.ConvertDec().toHex(Integer.parseInt(impressao)));
         valorOct.setText(new Dec.ConvertDec().toOc(Integer.parseInt(impressao)));
         valorBin.setText(new Dec.ConvertDec().toBin(Integer.parseInt(impressao)));
         /**
          * AINDA APRESENTA FALHAS
          */
    }//GEN-LAST:event_igualMouseClicked

    private void num_6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_6MouseClicked
        impressao += 6;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_6MouseClicked

    private void adicaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adicaoMouseClicked
       
        impressao += "+";
        numeros.setText(impressao);
    }//GEN-LAST:event_adicaoMouseClicked

    private void num_9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_9MouseClicked
        impressao += 9;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_9MouseClicked

    private void num_8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_8MouseClicked
        impressao += 8;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_8MouseClicked

    private void num_7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_7MouseClicked
        impressao += 7;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_7MouseClicked

    private void ceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ceMouseClicked

        if(numeros.getText().length() > 0){
            numeros.setText( numeros.getText().substring(0, numeros.getText().length()-1));
            impressao = impressao.substring(0, impressao.length()-1);
        }
    }//GEN-LAST:event_ceMouseClicked

    private void m_menosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_m_menosMouseClicked
        
    }//GEN-LAST:event_m_menosMouseClicked

    private void mrcMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mrcMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_mrcMouseClicked

    private void num_5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_5MouseClicked
        impressao += 5;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_5MouseClicked

    private void pontoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pontoMouseClicked
        impressao += ".";
        numeros.setText(impressao);
    }//GEN-LAST:event_pontoMouseClicked

    private void calc_hexadecimalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calc_hexadecimalMouseClicked
        new tela_5().setVisible(true);
        dispose();
    }//GEN-LAST:event_calc_hexadecimalMouseClicked

    private void outrosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_outrosMouseClicked
        new tela_2().setVisible(true);
        dispose();
    }//GEN-LAST:event_outrosMouseClicked

    private void calc_binarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calc_binarioMouseClicked
        new tela_3().setVisible(true);
        dispose();
    }//GEN-LAST:event_calc_binarioMouseClicked

    private void calc_octalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calc_octalMouseClicked
       new tela_7().setVisible(true);
       dispose();
    }//GEN-LAST:event_calc_octalMouseClicked

    private void numerosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_numerosActionPerformed
        impressao += numeros.getText();
    }//GEN-LAST:event_numerosActionPerformed
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(tela_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(tela_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(tela_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(tela_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new tela_1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel adicao;
    private javax.swing.JLabel calc_binario;
    private javax.swing.JLabel calc_hexadecimal;
    private javax.swing.JLabel calc_octal;
    private javax.swing.JLabel ce;
    private javax.swing.JLabel divisao;
    private javax.swing.JLabel igual;
    private javax.swing.JLabel m_mais;
    private javax.swing.JLabel m_menos;
    private javax.swing.JLabel mrc;
    private javax.swing.JLabel multiplicacao;
    private javax.swing.JLabel num_0;
    private javax.swing.JLabel num_1;
    private javax.swing.JLabel num_2;
    private javax.swing.JLabel num_3;
    private javax.swing.JLabel num_4;
    private javax.swing.JLabel num_5;
    private javax.swing.JLabel num_6;
    private javax.swing.JLabel num_7;
    private javax.swing.JLabel num_8;
    private javax.swing.JLabel num_9;
    private javax.swing.JTextField numeros;
    private javax.swing.JLabel outros;
    private javax.swing.JLabel ponto;
    private javax.swing.JLabel subtracao;
    private javax.swing.JLabel tela_1;
    private javax.swing.JLabel valorBin;
    private javax.swing.JLabel valorHex;
    private javax.swing.JLabel valorOct;
    // End of variables declaration//GEN-END:variables
}
