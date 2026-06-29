/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komponenta;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.List;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.FlowLayout;

/**
 *
 * @author pc
 */
public class JMBGValidator extends JPanel {
    
    private static final long serialVersionUID = 1L;
    
    private PropertyChangeSupport support = new PropertyChangeSupport(this);

    private JLabel lblNaziv;
    private JLabel lblObavezan;
    private JTextField txtUnos;
    private JLabel lblGreska;
	
    
    
    
    public JMBGValidator(){
        initComponents();
        initListeners();
    }
    
    
   private void initComponents(){
        
       setLayout(new BorderLayout(7,7));
       
       lblNaziv=new JLabel("JMBG :     ");
       lblObavezan=new JLabel("*");
       lblObavezan.setForeground(Color.RED);
       txtUnos=new JTextField(13);
       lblGreska=new JLabel(" ");
       
       lblGreska.setForeground(Color.red);
       lblGreska.setFont(lblGreska.getFont().deriveFont(Font.PLAIN, 14));
       
       JPanel westPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
       westPanel.setOpaque(false);
       westPanel.add(lblNaziv);
       westPanel.add(lblObavezan);
       
       add(westPanel, BorderLayout.WEST);
       add(txtUnos, BorderLayout.CENTER);
       add(lblGreska, BorderLayout.EAST);
       
       
    }
    
   private void initListeners(){
       txtUnos.getDocument().addDocumentListener(new DocumentListener(){
           @Override
           public void insertUpdate(DocumentEvent e) {
               validacija();
           }

           @Override
           public void removeUpdate(DocumentEvent e) {
               validacija();
           }

           @Override
           public void changedUpdate(DocumentEvent e) {
               validacija();
           }
           
           
       });
   }
   
   
   
   
   public void validacija(){
       String unos=txtUnos.getText().trim();
       try{
           JMBG jmbg=new JMBG();
           jmbg.setJmbg(unos);
           txtUnos.setBackground(Color.WHITE);
           lblGreska.setText("Ispravan unos");
           lblGreska.setForeground(Color.GREEN);
           support.firePropertyChange("jmbgValid", false, true);
            support.firePropertyChange("drzavaRodjenja", "", jmbg.getDrzavaRodjenja());
            support.firePropertyChange("pol", "", jmbg.getPol());
            support.firePropertyChange("mestoRodjenja", "", jmbg.getMestoRodjenja());
       }catch(Exception e){
           txtUnos.setBackground(new Color(255,230,230));
           lblGreska.setForeground(Color.RED);
           lblGreska.setText("Neispravan unos");
       }
   }
   
    public String getText() {
        return txtUnos.getText();
    }
   
    
    public void setText(String zaUnos){
        txtUnos.setText(zaUnos);
        lblGreska.setVisible(false);
    }
    
    public void Editable(boolean b){
        if(b==true){
            txtUnos.setEditable(true);
        }else{
            txtUnos.setEditable(false);
            lblGreska.setVisible(false);
        }
    }
    
    

    public void addPropertyChangeListener(PropertyChangeListener l) {
        support.addPropertyChangeListener(l);
    }

    public void removePropertyChangeListener(PropertyChangeListener l) {
        support.removePropertyChangeListener(l);
    }
    
}
