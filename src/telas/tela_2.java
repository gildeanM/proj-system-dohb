/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package telas;

/**
 *
 * @author 2º Ano Info
 */
public class tela_2 extends javax.swing.JFrame {

    /**
     * Creates new form tela_2
     */
    public tela_2() {
        initComponents();
    }
    protected String impressao = "";
    
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        calc_octal = new javax.swing.JLabel();
        fechar_outros = new javax.swing.JLabel();
        calc_hexadecimal = new javax.swing.JLabel();
        circuito = new javax.swing.JLabel();
        calc_binario1 = new javax.swing.JLabel();
        fechar_outros1 = new javax.swing.JLabel();
        converter = new javax.swing.JLabel();
        numeros = new javax.swing.JLabel();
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
        numeros1 = new javax.swing.JTextField();
        tela_2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        calc_octal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                calc_octalMouseClicked(evt);
            }
        });
        getContentPane().add(calc_octal, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 80, 50, 30));

        fechar_outros.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                fechar_outrosMouseClicked(evt);
            }
        });
        getContentPane().add(fechar_outros, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 0, 140, 60));

        calc_hexadecimal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                calc_hexadecimalMouseClicked(evt);
            }
        });
        getContentPane().add(calc_hexadecimal, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 80, 60, 30));

        circuito.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                circuitoMouseClicked(evt);
            }
        });
        getContentPane().add(circuito, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 140, 170, 40));

        calc_binario1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                calc_binario1MouseClicked(evt);
            }
        });
        getContentPane().add(calc_binario1, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 80, 60, 30));
        getContentPane().add(fechar_outros1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 0, 140, 60));

        converter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                converterMouseClicked(evt);
            }
        });
        getContentPane().add(converter, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 100, 170, 40));

        numeros.setForeground(new java.awt.Color(12, 192, 223));
        numeros.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        getContentPane().add(numeros, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 150, 70, 40));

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

        numeros1.setBackground(new java.awt.Color(0, 151, 178));
        numeros1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        numeros1.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        numeros1.setBorder(null);
        numeros1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                numeros1ActionPerformed(evt);
            }
        });
        getContentPane().add(numeros1, new org.netbeans.lib.awtextra.AbsoluteConstraints(254, 142, 710, 50));

        tela_2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/calc_dec_2.png"))); // NOI18N
        getContentPane().add(tela_2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        setSize(new java.awt.Dimension(1295, 728));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void m_maisMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_m_maisMouseClicked

    }//GEN-LAST:event_m_maisMouseClicked

    private void divisaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_divisaoMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_divisaoMouseClicked

    private void num_1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_1MouseClicked

    private void multiplicacaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_multiplicacaoMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_multiplicacaoMouseClicked

    private void num_2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_2MouseClicked

    private void num_3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_3MouseClicked

    private void num_4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_4MouseClicked

    private void num_0MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_0MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_0MouseClicked

    private void subtracaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_subtracaoMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_subtracaoMouseClicked

    private void igualMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_igualMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_igualMouseClicked

    private void num_6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_6MouseClicked

    private void adicaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adicaoMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_adicaoMouseClicked

    private void num_9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_9MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_9MouseClicked

    private void num_8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_8MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_8MouseClicked

    private void num_7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_7MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_7MouseClicked

    private void ceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ceMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_ceMouseClicked

    private void m_menosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_m_menosMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_m_menosMouseClicked

    private void mrcMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mrcMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_mrcMouseClicked

    private void num_5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_num_5MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_num_5MouseClicked

    private void pontoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pontoMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_pontoMouseClicked

    private void calc_hexadecimalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calc_hexadecimalMouseClicked
        new tela_5().setVisible(true);
        dispose();        
    }//GEN-LAST:event_calc_hexadecimalMouseClicked

    private void fechar_outrosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fechar_outrosMouseClicked
        new tela_1().setVisible(true);
        dispose();
    }//GEN-LAST:event_fechar_outrosMouseClicked

    private void calc_binario1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calc_binario1MouseClicked
        new tela_3().setVisible(true);
        dispose();        
    }//GEN-LAST:event_calc_binario1MouseClicked

    private void calc_octalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_calc_octalMouseClicked
        new tela_7().setVisible(true);
        dispose();
    }//GEN-LAST:event_calc_octalMouseClicked

    private void converterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_converterMouseClicked
       new tela_9().setVisible(true);
       dispose();
    }//GEN-LAST:event_converterMouseClicked

    private void circuitoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_circuitoMouseClicked
        new tela_13().setVisible(true);
        dispose();
    }//GEN-LAST:event_circuitoMouseClicked

    private void numeros1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_numeros1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_numeros1ActionPerformed
    
  
    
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
            java.util.logging.Logger.getLogger(tela_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(tela_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(tela_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(tela_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new tela_2().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel adicao;
    private javax.swing.JLabel calc_binario1;
    private javax.swing.JLabel calc_hexadecimal;
    private javax.swing.JLabel calc_octal;
    private javax.swing.JLabel ce;
    private javax.swing.JLabel circuito;
    private javax.swing.JLabel converter;
    private javax.swing.JLabel divisao;
    private javax.swing.JLabel fechar_outros;
    private javax.swing.JLabel fechar_outros1;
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
    private javax.swing.JLabel numeros;
    private javax.swing.JTextField numeros1;
    private javax.swing.JLabel ponto;
    private javax.swing.JLabel subtracao;
    private javax.swing.JLabel tela_2;
    // End of variables declaration//GEN-END:variables
}
