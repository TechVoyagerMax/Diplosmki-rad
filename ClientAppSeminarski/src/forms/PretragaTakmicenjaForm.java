/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package forms;
import domain.*;
import java.util.*;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;
import controller.Controller;
import table_models.*;

/**
 *
 * @author pc
 */
public class PretragaTakmicenjaForm extends javax.swing.JDialog {
    
    
    Takmicenje selektovano_takmicenje=new Takmicenje();
    StavkaTakmicenja selektovana_stavka=new StavkaTakmicenja();

    /**
     * Creates new form PrikazTakmicenjaForm
     */
    public PretragaTakmicenjaForm(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        setTitle("Pretraga takmičenja");
        btnRezultati.setVisible(true);
        this.remove(panel1);
        this.remove(panel2);
        this.remove(panel3);
        lblRazred.setVisible(false);
        comboRazred.setVisible(false);
        popuniComboPredmet();
        comboPredmet.addActionListener(event->{
            try{
                ArrayList<Takmicenje> list=Controller.getInstance().vratiListuTakmicenja((Predmet)comboPredmet.getSelectedItem());
                if(list.isEmpty()){
                    JOptionPane.showMessageDialog(this, "Sistem ne može da nađe takmičenje po zadatim kriterijumima!","Greška",JOptionPane.ERROR_MESSAGE);
                    this.setVisible(false);
                }
                for(Takmicenje t:list){
                    comboNivo.addItem(t.getNivo());
                }
            }catch(Exception e){
                JOptionPane.showMessageDialog(this, "Greška je nastala prilikom biranja predmeta");
            }
            
        });
        
        comboNivo.addActionListener(e->{
            try{
                Predmet p=(Predmet)comboPredmet.getSelectedItem();
                NivoTakmicenja nt=(NivoTakmicenja)comboNivo.getSelectedItem();
                ArrayList<Takmicenje> lista=Controller.getInstance().vratiListuTakmicenja(p, nt);
                this.add(panel1);
                this.repaint();
                tableTakmicenje.setVisible(true);
                tableTakmicenje.setModel(new TakmicenjeTableModel(lista));
                JOptionPane.showMessageDialog(this, "Sistem je našao takmičenje po zadatim kriterijumima!");
                btnDetalji1.addActionListener(i->{
                     TableModel tm=tableTakmicenje.getModel();
                    TakmicenjeTableModel ttm=(TakmicenjeTableModel)tm;
                    int index=tableTakmicenje.getSelectedRow();
                    Takmicenje iz=ttm.get(index);
                    this.add(panel2);
                    this.repaint();
                    try{
                        tableTakmicenje.clearSelection();
                        tableStavkeTakmicenja.setVisible(true);
                        tableStavkeTakmicenja.setModel(new StavkaTableModel(iz.getStavke()));
                        JOptionPane.showMessageDialog(this, "Sistem je našao takmičenje!");
                    }catch(Exception exception){
                        System.out.println(exception.getMessage());
                    }
                });
                btnDetalji2.addActionListener(listaner->{
                    TableModel tm=tableStavkeTakmicenja.getModel();
                    StavkaTableModel stm=(StavkaTableModel)tm;
                    int iii=tableStavkeTakmicenja.getSelectedRow();
                    StavkaTakmicenja stavkaa=stm.get(iii);
                    try{
                        List<StavkaStavkeTakmicenja> l=stavkaa.getLista_stavki();
                        if(l.isEmpty()){
                            JOptionPane.showMessageDialog(this, "Sistem ne može da nađe takmičenje!","Greška",JOptionPane.ERROR_MESSAGE);
                        }else{
                            this.add(panel3);
                            this.repaint();
                            tableStavkeTakmicenja.clearSelection();
                        tableStavkaStavkeTakmicenja.setVisible(true);
                            tableStavkaStavkeTakmicenja.setModel(new StavkeStavkiTakmicenjaTableModel(stavkaa.getLista_stavki()));
                            JOptionPane.showMessageDialog(this, "Sistem je našao takmičenje!");
                        }
                    }catch(Exception greska){
                        System.out.println(greska.getMessage());
                    }
                });
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this, "Greška je nastala pri biranju predmeta i nivoa");
            }
        });
        
        
         btnRezultati.addActionListener(t->{
             try{
                 TableModel tm=tableStavkaStavkeTakmicenja.getModel();
                 StavkeStavkiTakmicenjaTableModel sstttm=(StavkeStavkiTakmicenjaTableModel)tm;
                 int index=tableStavkaStavkeTakmicenja.getSelectedRow();
                 StavkaStavkeTakmicenja sst=(StavkaStavkeTakmicenja) sstttm.get(index);
                 if(sst.getBr_poena()!=0){
                     JOptionPane.showMessageDialog(this, "Za izabranog učenika je već izvršen unos broja poena!","Obaveštenje",JOptionPane.WARNING_MESSAGE);
                 }else{
                    new UnosRezultataForm(null, true, sst, sst.getStavka(),sst.getTakmicenje(), sst.getUcenik(),this).setVisible(true);
                 }
             }catch(ArrayIndexOutOfBoundsException exception){
                 JOptionPane.showMessageDialog(this, "Morate odabrati iz tabele","Greška",JOptionPane.ERROR_MESSAGE);
             }
         });
    }
    
    
    public void zatvori(){
        this.setVisible(false);
    }
    
    
    public PretragaTakmicenjaForm(java.awt.Frame parent, boolean modal,String izbor) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        setTitle("Pretraga takmicenja");
        this.remove(panel1);
        this.remove(panel2);
        this.remove(panel3);
        this.remove(jScrollPane1);
        this.remove(jScrollPane2);
        this.remove(jScrollPane3);
        btnDetalji1.setVisible(false);
        btnDetalji2.setVisible(false);
        btnRezultati.setVisible(false);
        lblTekstTabele1.setVisible(false);
        lblTekstTabele2.setVisible(false);
        lblTekstTabele3.setVisible(false);
        popuniComboNivo();
        popuniComboPredmet();
        popuniComboRazred();
        switch(izbor){
            case "nivo":
                lblPredmet.setVisible(false);
                comboPredmet.setVisible(false);
                lblRazred.setVisible(false);
                comboRazred.setVisible(false);
                comboNivo.addActionListener(event->{
                    this.add(panel1);
                    this.remove(panel2);
                    this.remove(panel3);
                    this.repaint();
                    try{
                        btnDetalji1.setVisible(true);
                        tableTakmicenje.setVisible(true);
                        lblTekstTabele1.setVisible(true);
                        tableTakmicenje.setModel(new TakmicenjeTableModel((NivoTakmicenja)comboNivo.getSelectedItem()));
                         btnDetalji1.addActionListener(ee->{
                            try{
                                try{
                                    TableModel tm=tableTakmicenje.getModel();
                                    TakmicenjeTableModel ttm=(TakmicenjeTableModel)tm;
                                    int index=tableTakmicenje.getSelectedRow();
                                    Takmicenje izabran=ttm.get(index);
                                    selektovano_takmicenje=izabran;
                                    tableTakmicenje.clearSelection();
                                    btnDetalji2.setVisible(true);
                                    this.add(panel2);
                                    this.remove(panel3);
                                    this.repaint();
                                    tableStavkeTakmicenja.setVisible(true);
                                    lblTekstTabele2.setVisible(true);
                                    tableStavkeTakmicenja.setModel(new StavkaTableModel(izabran.getStavke()));
                                }catch(Exception e){
                                    tableStavkeTakmicenja.setVisible(false);
                                    JOptionPane.showMessageDialog(this, "Nema rezultata pretrage","Greška",JOptionPane.ERROR_MESSAGE);
                                }
                            }catch(ArrayIndexOutOfBoundsException e){
                                JOptionPane.showMessageDialog(this, "Morate odabrati iz tabele","Greška",JOptionPane.ERROR_MESSAGE);
                            }
                            });
                                    
                                        btnDetalji2.addActionListener(dog->{
                                         try{
                                        TableModel tmm=tableStavkeTakmicenja.getModel();
                                        StavkaTableModel stm=(StavkaTableModel)tmm;
                                        int iindex=tableStavkeTakmicenja.getSelectedRow();
                                        StavkaTakmicenja stavka_izabrana=stm.get(iindex);
                                        selektovana_stavka=stavka_izabrana;
                                        tableStavkeTakmicenja.clearSelection();
                                        this.add(panel3);
                                        this.repaint();
                                        tableStavkaStavkeTakmicenja.setVisible(true);
                                        lblTekstTabele3.setVisible(true);
                                            try{
                                                tableStavkaStavkeTakmicenja.setModel(new StavkeStavkiTakmicenjaTableModel(stavka_izabrana.getLista_stavki()));
                                            }catch(Exception ev){
                                                tableStavkaStavkeTakmicenja.setVisible(false);
                                                JOptionPane.showMessageDialog(this, "Nema rezltata pretrage","Greška",JOptionPane.ERROR_MESSAGE);
                                            }
                                        }catch(ArrayIndexOutOfBoundsException e){
                                        JOptionPane.showMessageDialog(this, "Morate izabrati iz tabele","Greška",JOptionPane.ERROR_MESSAGE);
                                        }
                                        });
                    }catch(Exception ex){
                        tableTakmicenje.setVisible(false);
                        JOptionPane.showMessageDialog(this, "Sistem ne može da nadje takmičenja po zadatim kriterijumima!","Greška",JOptionPane.ERROR_MESSAGE);
                    }
                });
                break;
            case "predmet":
                lblNivo.setVisible(false);
                comboNivo.setVisible(false);
                lblRazred.setVisible(false);
                comboRazred.setVisible(false);
                comboPredmet.addActionListener(event->{
                    this.add(panel1);
                    this.remove(panel2);
                    this.remove(panel3);
                    this.repaint();
                    try{
                        
                        btnDetalji1.setVisible(true);
                        tableTakmicenje.setVisible(true);
                        lblTekstTabele1.setVisible(true);
                        tableTakmicenje.setModel(new TakmicenjeTableModel((Predmet)comboPredmet.getSelectedItem()));
                        JOptionPane.showMessageDialog(this, "Sistem je našao takmičenja po zadatom kriterijumu!");
                         btnDetalji1.addActionListener(ee->{
                            try{
                                try{
                                    TableModel tm=tableTakmicenje.getModel();
                                    TakmicenjeTableModel ttm=(TakmicenjeTableModel)tm;
                                    int index=tableTakmicenje.getSelectedRow();
                                    Takmicenje izabran=ttm.get(index);
                                    selektovano_takmicenje=izabran;
                                    tableTakmicenje.clearSelection();
                                    btnDetalji2.setVisible(true);
                                    this.add(panel2);
                                    this.remove(panel3);
                                    this.repaint();
                                    tableStavkeTakmicenja.setVisible(true);
                                    lblTekstTabele2.setVisible(true);
                                    tableStavkeTakmicenja.setModel(new StavkaTableModel(izabran.getStavke()));
                                    JOptionPane.showMessageDialog(this, "Sistem je našao takmičenje!");
                                }catch(Exception e){
                                    tableStavkeTakmicenja.setVisible(false);
                                    JOptionPane.showMessageDialog(this, "Sistem ne može da nadje takmičenje!","Greška",JOptionPane.ERROR_MESSAGE);
                                }
                            }catch(ArrayIndexOutOfBoundsException e){
                                JOptionPane.showMessageDialog(this, "Morate odabrati iz tabele","Greška",JOptionPane.ERROR_MESSAGE);
                            }
                            });
                                    
                                        btnDetalji2.addActionListener(dog->{
                                         try{
                                        TableModel tmm=tableStavkeTakmicenja.getModel();
                                        StavkaTableModel stm=(StavkaTableModel)tmm;
                                        int iindex=tableStavkeTakmicenja.getSelectedRow();
                                        StavkaTakmicenja stavka_izabrana=stm.get(iindex);
                                        selektovana_stavka=stavka_izabrana;
                                        tableStavkeTakmicenja.clearSelection();
                                        this.add(panel3);
                                        this.repaint();
                                        tableStavkaStavkeTakmicenja.setVisible(true);
                                        lblTekstTabele3.setVisible(true);
                                            try{
                                                tableStavkaStavkeTakmicenja.setModel(new StavkeStavkiTakmicenjaTableModel(stavka_izabrana.getLista_stavki()));
                                                JOptionPane.showMessageDialog(this, "Sistem je našao takmičenje!");
                                            }catch(Exception ev){
                                                tableStavkaStavkeTakmicenja.setVisible(false);
                                                JOptionPane.showMessageDialog(this, "Sistem ne može da nadje takmičenje!","Greška",JOptionPane.ERROR_MESSAGE);                                            }
                                        }catch(ArrayIndexOutOfBoundsException e){
                                        JOptionPane.showMessageDialog(this, "Morate izabrati iz tabele","Greška",JOptionPane.ERROR_MESSAGE);
                                        }
                                        });
                    }catch(Exception ex){
                        tableTakmicenje.setVisible(false);
                        JOptionPane.showMessageDialog(this, "Sistem ne može da nadje takmičenja po zadatim kriterijumima!","Greška",JOptionPane.ERROR_MESSAGE);
                    }
                });
                break;
            case "razred":
                lblNivo.setVisible(false);
                comboNivo.setVisible(false);
                lblPredmet.setVisible(false);
                comboPredmet.setVisible(false);
                comboRazred.addActionListener(event->{
                                    btnDetalji2.setVisible(true);
                                    this.add(panel2);
                                    this.remove(panel3);
                                    this.repaint();
                                    tableStavkeTakmicenja.setVisible(true);
                                    lblTekstTabele2.setVisible(true);
                                try{
                                    ArrayList<Takmicenje> takm=Controller.getInstance().vratiListuTakmicenja((Razred)comboRazred.getSelectedItem());
                                    ArrayList<StavkaTakmicenja> stavkeTakmicenja=new ArrayList<StavkaTakmicenja>();
                                    for(Takmicenje t:takm){
                                        for(StavkaTakmicenja st:t.getStavke()){
                                            stavkeTakmicenja.add(st);
                                        }
                                    }
                                    tableStavkeTakmicenja.setModel(new StavkaTableModel(stavkeTakmicenja));
                                }catch(Exception e){
                                    tableStavkeTakmicenja.setVisible(false);
                                    JOptionPane.showMessageDialog(this, "Sistem ne može da nadje takmičenja po zadatim kriterijumima!","Greška",JOptionPane.ERROR_MESSAGE);
                                }
                                    
                                        btnDetalji2.addActionListener(dog->{
                                         try{
                                        TableModel tmm=tableStavkeTakmicenja.getModel();
                                        StavkaTableModel stm=(StavkaTableModel)tmm;
                                        int iindex=tableStavkeTakmicenja.getSelectedRow();
                                        StavkaTakmicenja stavka_izabrana=stm.get(iindex);
                                        tableStavkeTakmicenja.clearSelection();
                                        this.add(panel3);
                                        this.repaint();
                                        tableStavkaStavkeTakmicenja.setVisible(true);
                                        lblTekstTabele3.setVisible(true);
                                            try{
                                                tableStavkaStavkeTakmicenja.setModel(new StavkeStavkiTakmicenjaTableModel(stavka_izabrana.getLista_stavki()));
                                            }catch(Exception ev){
                                                tableStavkaStavkeTakmicenja.setVisible(false);
                                                JOptionPane.showMessageDialog(this, "Nema rezltata pretrage","Greška",JOptionPane.ERROR_MESSAGE);
                                            }
                                        }catch(ArrayIndexOutOfBoundsException e){
                                        JOptionPane.showMessageDialog(this, "Morate izabrati iz tabele","Greška",JOptionPane.ERROR_MESSAGE);
                                    }
                                        });
                    
                });
                break;
        }
           
    }

    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblPredmet = new javax.swing.JLabel();
        comboPredmet = new javax.swing.JComboBox<>();
        lblNivo = new javax.swing.JLabel();
        lblRazred = new javax.swing.JLabel();
        comboRazred = new javax.swing.JComboBox<>();
        btnRezultati = new javax.swing.JButton();
        panel1 = new javax.swing.JPanel();
        lblTekstTabele1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableTakmicenje = new javax.swing.JTable();
        btnDetalji1 = new javax.swing.JButton();
        panel2 = new javax.swing.JPanel();
        lblTekstTabele2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableStavkeTakmicenja = new javax.swing.JTable();
        btnDetalji2 = new javax.swing.JButton();
        panel3 = new javax.swing.JPanel();
        lblTekstTabele3 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tableStavkaStavkeTakmicenja = new javax.swing.JTable();
        btnObrisiSST = new javax.swing.JButton();
        btnDodaj = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        comboNivo = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblPredmet.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPredmet.setText("odaberite predmet iz kog se takmicenje odnosi:");

        lblNivo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNivo.setText("odaberite nivo takmicenja:");

        lblRazred.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblRazred.setText("odaberite razred iz kog se organizuje takmicenje:");

        btnRezultati.setText("Unos rezultata");

        lblTekstTabele1.setText("tabela 1 prikazuje sva talmicenja koja postoje po izabranom kriterijumu");

        tableTakmicenje.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableTakmicenje.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tableTakmicenje);

        btnDetalji1.setText("Uvid u detalje");

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addComponent(lblTekstTabele1, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1021, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDetalji1)
                        .addGap(15, 15, 15))))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnDetalji1))
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addComponent(lblTekstTabele1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(23, 23, 23))
        );

        lblTekstTabele2.setText("table 2 prikazuje sve razrede za koje postoji gore izabrano takmicenje");

        tableStavkeTakmicenja.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableStavkeTakmicenja.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tableStavkeTakmicenja);

        btnDetalji2.setText("Uvid u detalje");
        btnDetalji2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDetalji2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel2Layout = new javax.swing.GroupLayout(panel2);
        panel2.setLayout(panel2Layout);
        panel2Layout.setHorizontalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel2Layout.createSequentialGroup()
                        .addComponent(lblTekstTabele2, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1023, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDetalji2)
                        .addGap(16, 16, 16))))
        );
        panel2Layout.setVerticalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnDetalji2)
                    .addGroup(panel2Layout.createSequentialGroup()
                        .addComponent(lblTekstTabele2)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lblTekstTabele3.setText("table 3 prikazuje sve ucenike koji su prijavljeni za takmicenje koje je izabrano");

        tableStavkaStavkeTakmicenja.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableStavkaStavkeTakmicenja.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(tableStavkaStavkeTakmicenja);

        btnObrisiSST.setText("Ukloni");
        btnObrisiSST.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnObrisiSSTActionPerformed(evt);
            }
        });

        btnDodaj.setText("Dodaj");
        btnDodaj.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDodajActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel3Layout = new javax.swing.GroupLayout(panel3);
        panel3.setLayout(panel3Layout);
        panel3Layout.setHorizontalGroup(
            panel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel3Layout.createSequentialGroup()
                        .addComponent(lblTekstTabele3, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1026, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                        .addGroup(panel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnObrisiSST, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE)
                            .addComponent(btnDodaj, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18))))
        );
        panel3Layout.setVerticalGroup(
            panel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnDodaj)
                        .addGap(27, 27, 27)
                        .addComponent(btnObrisiSST))
                    .addGroup(panel3Layout.createSequentialGroup()
                        .addComponent(lblTekstTabele3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(31, 31, 31))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnRezultati)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblNivo, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRazred, javax.swing.GroupLayout.DEFAULT_SIZE, 322, Short.MAX_VALUE)
                            .addComponent(lblPredmet, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(150, 150, 150)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(comboNivo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 621, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboPredmet, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 605, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboRazred, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPredmet)
                            .addComponent(comboPredmet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNivo)
                            .addComponent(comboNivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblRazred)
                            .addComponent(comboRazred, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(panel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRezultati)
                .addGap(17, 17, 17))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDetalji2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetalji2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDetalji2ActionPerformed

    private void btnObrisiSSTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnObrisiSSTActionPerformed
        try{
            TableModel tmm=tableStavkaStavkeTakmicenja.getModel();
            StavkeStavkiTakmicenjaTableModel ssttmm=(StavkeStavkiTakmicenjaTableModel)tmm;
            int iindex=tableStavkaStavkeTakmicenja.getSelectedRow();
            StavkaStavkeTakmicenja stavka_stavka_t_izabrana=ssttmm.get(iindex);
            tableStavkaStavkeTakmicenja.clearSelection();

            List<StavkaStavkeTakmicenja> lsst=selektovana_stavka.getLista_stavki();
            lsst.add(stavka_stavka_t_izabrana);
            selektovana_stavka.setLista_stavki(lsst);
            ArrayList<StavkaTakmicenja> lst=new ArrayList<>();
            lst.add(selektovana_stavka);
            selektovano_takmicenje.setStavke(lst);


            try{
                int odgovor=JOptionPane.showConfirmDialog(this, "Da li ste sigurni da želite da uklonite učenika sa takmičenja?","Provera",JOptionPane.YES_NO_OPTION);
                if(odgovor==0){
                    if(Controller.getInstance().obrisiTakmicenjaSST(selektovano_takmicenje, stavka_stavka_t_izabrana)){
                        JOptionPane.showMessageDialog(this, "Uspešno uklonjen učenik sa takmičenja.");
                        lsst.remove(stavka_stavka_t_izabrana);
                        lsst.remove(stavka_stavka_t_izabrana);
                        if(selektovana_stavka.getLista_stavki().isEmpty()){
                            tableStavkaStavkeTakmicenja.setVisible(false);
                        }else{
                            tableStavkaStavkeTakmicenja.setModel(new StavkeStavkiTakmicenjaTableModel(selektovana_stavka.getLista_stavki()));
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(this, "Učenik neće biti uklonjen sa takmičenja!","Obaveštenje",JOptionPane.INFORMATION_MESSAGE);
                }
            }catch(Exception exc){
                JOptionPane.showMessageDialog(this, "Greška prilikom brisanja izabrane stavke takmičenja!","Greška",JOptionPane.ERROR_MESSAGE);
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Morate izabrati iz tabele!","Greska",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnObrisiSSTActionPerformed

    private void btnDodajActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDodajActionPerformed
        DodavanjeSSTForm d=new DodavanjeSSTForm(null, true, selektovano_takmicenje, selektovana_stavka);
        d.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnDodajActionPerformed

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
            java.util.logging.Logger.getLogger(PretragaTakmicenjaForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PretragaTakmicenjaForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PretragaTakmicenjaForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PretragaTakmicenjaForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                PretragaTakmicenjaForm dialog = new PretragaTakmicenjaForm(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }
    
    private void popuniComboPredmet(){
        try{
            ArrayList<Predmet> list=Controller.getInstance().vratiListuSviPredmet();
            for(Predmet p:list){
                comboPredmet.addItem(p);
            }
            comboPredmet.setSelectedItem(null);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        
    }
    
    private void popuniComboNivo(){
        try{
            ArrayList<NivoTakmicenja> lista=Controller.getInstance().vratiListuSviNivoiTakmicenja();
            for(NivoTakmicenja n:lista){
                comboNivo.addItem(n);
            }
            comboNivo.setSelectedItem(null);

        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
        
    }
    
    private void popuniComboRazred(){
        try{
            ArrayList<Razred> list=Controller.getInstance().vratiListuSviRazred();
            for(Razred r:list){
                comboRazred.addItem(r);
            }
            comboRazred.setSelectedItem(null);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDetalji1;
    private javax.swing.JButton btnDetalji2;
    private javax.swing.JButton btnDodaj;
    private javax.swing.JButton btnObrisiSST;
    private javax.swing.JButton btnRezultati;
    private javax.swing.JComboBox<NivoTakmicenja> comboNivo;
    private javax.swing.JComboBox<Predmet> comboPredmet;
    private javax.swing.JComboBox<Razred> comboRazred;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblNivo;
    private javax.swing.JLabel lblPredmet;
    private javax.swing.JLabel lblRazred;
    private javax.swing.JLabel lblTekstTabele1;
    private javax.swing.JLabel lblTekstTabele2;
    private javax.swing.JLabel lblTekstTabele3;
    private javax.swing.JPanel panel1;
    private javax.swing.JPanel panel2;
    private javax.swing.JPanel panel3;
    private javax.swing.JTable tableStavkaStavkeTakmicenja;
    private javax.swing.JTable tableStavkeTakmicenja;
    private javax.swing.JTable tableTakmicenje;
    // End of variables declaration//GEN-END:variables
}
