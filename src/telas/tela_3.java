/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package telas;

/**
 *
 * @author 2º Ano Info
 */
public class tela_3 extends javax.swing.JFrame {

    /**
     * Creates new form tela_3
     */
    public tela_3() {
        initComponents();
    }

    protected String impressao = "";
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        calc_hexadecimal = new javax.swing.JLabel();
        calc_octal = new javax.swing.JLabel();
        calc_decimal = new javax.swing.JLabel();
        numeros = new javax.swing.JTextField();
        m_mais = new javax.swing.JLabel();
        ce = new javax.swing.JLabel();
        m_menos = new javax.swing.JLabel();
        mrc = new javax.swing.JLabel();
        adicao = new javax.swing.JLabel();
        subtracao = new javax.swing.JLabel();
        multiplicacao = new javax.swing.JLabel();
        divisao = new javax.swing.JLabel();
        num_1 = new javax.swing.JLabel();
        num_0 = new javax.swing.JLabel();
        igual = new javax.swing.JLabel();
        outros = new javax.swing.JLabel();
        valorOct = new javax.swing.JLabel();
        valorHex = new javax.swing.JLabel();
        valorDec = new javax.swing.JLabel();
        tela_3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        calc_decimal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                calc_decimalMouseClicked(evt);
            }
        });
        getContentPane().add(calc_decimal, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 80, 50, 30));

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

        m_mais.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                m_maisMouseClicked(evt);
            }
        });
        getContentPane().add(m_mais, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 250, 110, 70));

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

        adicao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                adicaoMouseClicked(evt);
            }
        });
        getContentPane().add(adicao, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 330, 110, 70));

        subtracao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                subtracaoMouseClicked(evt);
            }
        });
        getContentPane().add(subtracao, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 340, 120, 70));

        multiplicacao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                multiplicacaoMouseClicked(evt);
            }
        });
        getContentPane().add(multiplicacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 430, 110, 60));

        divisao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                divisaoMouseClicked(evt);
            }
        });
        getContentPane().add(divisao, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 430, 110, 60));

        num_1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_1MouseClicked(evt);
            }
        });
        getContentPane().add(num_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 340, 110, 60));

        num_0.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                num_0MouseClicked(evt);
            }
        });
        getContentPane().add(num_0, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 340, 110, 60));

        igual.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                igualMouseClicked(evt);
            }
        });
        getContentPane().add(igual, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 430, 250, 60));

        outros.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                outrosMouseClicked(evt);
            }
        });
        getContentPane().add(outros, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 0, 150, 60));
        getContentPane().add(valorOct, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 80, 110, 20));
        getContentPane().add(valorHex, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 80, 110, 20));
        getContentPane().add(valorDec, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, 120, 20));

        tela_3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/calc_bin.png"))); // NOI18N
        getContentPane().add(tela_3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        setSize(new java.awt.Dimension(1295, 728));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void calc_hexadecimalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calc_hexadecimalMouseClicked
        new tela_5().setVisible(true);
        dispose();
    }//GEN-LAST:event_calc_hexadecimalMouseClicked

    private void calc_octalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calc_octalMouseClicked
        new tela_7().setVisible(true);
        dispose();
    }//GEN-LAST:event_calc_octalMouseClicked

    private void calc_decimalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calc_decimalMouseClicked
        new tela_1().setVisible(true);
        dispose();
    }//GEN-LAST:event_calc_decimalMouseClicked

    private void numerosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_numerosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_numerosActionPerformed

    private void m_maisMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_m_maisMouseClicked

    }//GEN-LAST:event_m_maisMouseClicked

    private void ceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ceMouseClicked
        
        if(numeros.getText().length() > 0){
            numeros.setText( numeros.getText().substring(0, numeros.getText().length()-1));
            impressao = impressao.substring(0, impressao.length()-1);
        }
    }//GEN-LAST:event_ceMouseClicked

    private void m_menosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_m_menosMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_m_menosMouseClicked

    private void mrcMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mrcMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_mrcMouseClicked

    private void adicaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adicaoMouseClicked
        impressao += "+";
        numeros.setText(impressao);
    }//GEN-LAST:event_adicaoMouseClicked

    private void subtracaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_subtracaoMouseClicked
        impressao += "-";
        numeros.setText(impressao);
    }//GEN-LAST:event_subtracaoMouseClicked

    private void multiplicacaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_multiplicacaoMouseClicked
        impressao += "*";
        numeros.setText(impressao);
    }//GEN-LAST:event_multiplicacaoMouseClicked

    private void divisaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_divisaoMouseClicked
        impressao += "/";
         numeros.setText(impressao);
    }//GEN-LAST:event_divisaoMouseClicked

    private void num_1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_1MouseClicked
        impressao += 1;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_1MouseClicked

    private void num_0MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_0MouseClicked
        impressao += 0;
        numeros.setText(impressao);
    }//GEN-LAST:event_num_0MouseClicked

    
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
                   
                    valoresString[i+1] = String.valueOf(new Bin.BinCalc().mult(c, d));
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
              
                    valoresString[i+1] = String.valueOf(new Bin.BinCalc().div(c, d));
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
                    
                    valoresString[i+1] = String.valueOf(new Bin.BinCalc().adi(c, d));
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
                    
                    valoresString[i+1] = String.valueOf(new Bin.BinCalc().sub(c, d));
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
         valorHex.setText(new Bin.ConvertBin().toHex(Integer.parseInt(impressao)));
         valorOct.setText(new Bin.ConvertBin().toOc(Integer.parseInt(impressao)));
         valorDec.setText(new Bin.ConvertBin().toDec(Integer.parseInt(impressao)));
         /**
          * AINDA APRESENTA FALHAS
          */
    }//GEN-LAST:event_igualMouseClicked

    private void outrosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_outrosMouseClicked
        new tela_4().setVisible(true);
        dispose();
    }//GEN-LAST:event_outrosMouseClicked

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
            java.util.logging.Logger.getLogger(tela_3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(tela_3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(tela_3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(tela_3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new tela_3().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel adicao;
    private javax.swing.JLabel calc_decimal;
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
    private javax.swing.JTextField numeros;
    private javax.swing.JLabel outros;
    private javax.swing.JLabel subtracao;
    private javax.swing.JLabel tela_3;
    private javax.swing.JLabel valorDec;
    private javax.swing.JLabel valorHex;
    private javax.swing.JLabel valorOct;
    // End of variables declaration//GEN-END:variables
}
