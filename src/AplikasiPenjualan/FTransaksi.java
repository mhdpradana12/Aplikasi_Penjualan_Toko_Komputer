/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package AplikasiPenjualan;

import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import javax.swing.table.DefaultTableModel;
import java.util.*;
import javax.swing.JOptionPane;

/**
Nama  : Muhammad Pradana
NIM   : 062030701635
Kelas : 4CB
 */

public class FTransaksi extends javax.swing.JFrame {
    // Set Variable
    DefaultTableModel dtTransaksi;
    CTransaksi cTransaksi;

    /**
     * Creates new form FTransaksi
     */
    public FTransaksi() {
        initComponents();
        // Koneksi Ke Database
        Connection conn = Koneksi.getConnection();
        // Membuat Controller Barang Baru
        // Dibutuhkan Jika Ada 2 Table Atau Lebih Yang Berbeda Di Program 
        cTransaksi = new CTransaksi();
        // Memanggil Method
        IdTransaksi();
        setTableTransaksi();
        loadData();
    }
    
    // Method Membuat Title Table Transaksi
    public void setTableTransaksi(){
        dtTransaksi = new DefaultTableModel();
        dtTransaksi.addColumn("KODE BARANG");
        dtTransaksi.addColumn("NAMA BARANG");
        dtTransaksi.addColumn("HARGA BARANG");
        dtTransaksi.addColumn("BANYAK BARANG");
        dtTransaksi.addColumn("SUB TOTAL");
        tblTransaksi.setModel(dtTransaksi);
    }
    
    // Method Membuat Kode Barang Otomatis
    private void IdTransaksi() {
        try {
            // Koneksi Ke Database
            Connection conn = Koneksi.getConnection();
            // Query Menampilkan ID Transaksi
            Statement st = conn.createStatement();
            String sql = "SELECT * FROM tbl_transaksi ORDER by id_transaksi desc";
            ResultSet rs = st.executeQuery(sql);
            // Seleksi ID Transaksi Secara Beraturan
            if (rs.next()) {
                String noid = rs.getString("id_transaksi").substring(1);
                String AN = "" + (Integer.parseInt(noid) + 1);
                String Nol = "";
                if (AN.length() == 1) {
                    Nol = "000";
                } else if (AN.length() == 2) {
                    Nol = "00";
                } else if (AN.length() == 3) {
                    Nol = "0";
                } else if (AN.length() == 4) {
                    Nol = "";
                }
                tfIdTransaksi.setText("T" + Nol + AN);
            } else {
                tfIdTransaksi.setText("T0001");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } 
    }
    
    // Method Untuk Menampilkan Data Table Barang Di Text Field
    public void showData(){
        try{
        // Koneksi Ke Database
        Connection conn = Koneksi.getConnection();
        // Query Untuk Menampilkan Data Table Barang
        String sql = "SELECT * FROM tbl_barang WHERE kode_barang='"+tfKodeBarang.getText()+"'";
        Statement st = Koneksi.getConnection().createStatement();
        ResultSet rs = st.executeQuery(sql);
        while(rs.next()){
            // Menampilkan Data Barang Ke Text Field
            tfNamaBarang.setText(rs.getString("nama_barang"));
            tfVendorBarang.setText(rs.getString("vendor_barang"));
            tfStokBarang.setText(rs.getString("stok_barang"));
            tfHargaBarang.setText(rs.getString("harga_barang"));
        }rs.close(); st.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
    // Method Untuk Menampilkan Data Transaksi
    public void showDataTransaksi(){
        try{
        // Koneksi Ke Database
        Connection conn = Koneksi.getConnection();
        // Query Untuk Menampilkan Data Table Transaksi
        String sql = "SELECT * FROM tbl_transaksi WHERE id_transaksi='"+tfIdTransaksi.getText()+"'";
        Statement st = Koneksi.getConnection().createStatement();
        ResultSet rs = st.executeQuery(sql);
        // Format Tanggal
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        
        while(rs.next()){
            tfTotal.setText(String.valueOf(rs.getInt("total")));
            tfCash.setText(String.valueOf(rs.getInt("cash")));
            tfKembali.setText(String.valueOf(rs.getInt("kembali")));
            jTanggal.setDate(rs.getDate("tanggal_transaksi"));
        } rs.close(); st.close(); loadData();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
    // Method Untuk Menambahkan Detail Transaksi
    public void TambahDetail(){
        // Mendapatkan String Dari Text Field
       String idTransaksi = tfIdTransaksi.getText();
       String kodeBarang = tfKodeBarang.getText();
       String harga = tfHargaBarang.getText();
       String banyakBarang = tfBanyak.getText();
       String subTotal = tfSubTotal.getText();
       
       try{
           // Koneksi Ke Database
           Connection conn = Koneksi.getConnection();
           // Menambahkan Data Table Detail Transaksi
           String sql = "INSERT INTO tbl_detail_transaksi values (?,?,?,?,?)";
           PreparedStatement p = conn.prepareStatement(sql);
           p.setString(1, idTransaksi);
           p.setString(2, kodeBarang);
           p.setString(3, harga);
           p.setString(4, banyakBarang);
           p.setString(5, subTotal);
           p.executeUpdate();
           p.close();
           JOptionPane.showMessageDialog(null, "Barang Telah Ditambahkan");
       } catch(SQLException e){
           System.out.println(e.getMessage());
       }
    }
    
    // Method Untuk Menampilkan Data Ke Table
    public final void loadData(){
        // Mendapatkan Data
        dtTransaksi.getDataVector().removeAllElements();
        dtTransaksi.fireTableDataChanged();
        try{
            // Koneksi Ke Database
            Connection conn = Koneksi.getConnection();
            // Query Untuk Menampilkan Data Table Detail Transaksi Dan Table Barang
            Statement s = conn.createStatement();
            String sql = "SELECT * FROM tbl_detail_transaksi, tbl_barang WHERE tbl_detail_transaksi.kode_barang = tbl_barang.kode_barang AND tbl_detail_transaksi.id_transaksi='"+tfIdTransaksi.getText()+"'";
            ResultSet r = s.executeQuery(sql);
            while(r.next()){
                Object[]o=new Object[6];
                // Mendapatkan String Dari Database
                o[0]=r.getString("kode_barang");
                o[1]=r.getString("nama_barang");
                o[2]=r.getString("harga");
                o[3]=r.getString("banyak_barang");
                o[4]=r.getString("sub_total");
                o[5]=r.getString("stok_barang");
                dtTransaksi.addRow(o);
            }
            r.close();
            s.close();
        } catch(SQLException e){
           System.out.println(e.getMessage());
        }
        
        //Menjumlahkan Isi Kolom Ke 4 Ke Table
        int total = 0;
        for (int i=0; i<tblTransaksi.getRowCount();i++){
            int amount = Integer.parseInt((String)tblTransaksi.getValueAt(i,4));
            total += amount;
        } 
        tfTotal.setText(""+total);
    }
    
    // Method Untuk Update Stok Barang JIka Barang Dipilih
    public void UpdateStok(){
        // Mendapatkan Integer Dari Text Field
        int x,y,z;
        x = Integer.parseInt(tfStokBarang.getText());
        y = Integer.parseInt(tfBanyak.getText());
        z = x-y;
        
        // Mendapatkan String Dari Text Field Kode Barang
        String kodeBarang = tfKodeBarang.getText();
        try{
            // Koneksi Ke Database
            Connection conn = Koneksi.getConnection();
            // Query Untuk Update Stok Barang ke Table Barang
            String sql = "UPDATE tbl_barang SET stok_barang=? WHERE kode_barang=?";
            PreparedStatement p = conn.prepareStatement(sql);
            p.setInt(1,z);
            p.setString(2,kodeBarang);
            p.executeUpdate();
            p.close();
        }catch(SQLException e){
           System.out.println(e.getMessage());
        }
    }
    
    // Method Untuk Update Stok Barang JIka Barang Dipilih Dibatalkan
    public void BatalStok(){
        // Mendapatkan Integer Dari Text Field
        int x,y,z;
        x = Integer.parseInt(tfStokBarang.getText());
        y = Integer.parseInt(tfBanyak.getText());
        z = x+y;
        
        // Mendapatkan String Dari Text Field Kode Barang
        String kodeBarang = tfKodeBarang.getText();
        try{
            // Koneksi Ke Database
            Connection conn = Koneksi.getConnection();
            // Query Untuk Update Stok Barang ke Table Barang
            String sql = "UPDATE tbl_barang SET stok_barang=? WHERE kode_barang=?";
            PreparedStatement p = conn.prepareStatement(sql);
            p.setInt(1,z);
            p.setString(2,kodeBarang);
            p.executeUpdate();
            p.close();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        
        try {
            // Koneksi Ke Database
            Connection conn = Koneksi.getConnection();
            String sql = "DELETE FROM tbl_detail_transaksi WHERE id_transaksi='"+tfIdTransaksi.getText()+"' AND kode_barang='"+tfKodeBarang.getText()+"'";
            // Query Untuk Update Stok Barang ke Table Barang
            PreparedStatement p = conn.prepareStatement(sql);
            p.executeUpdate();
            p.close();
        } catch(SQLException e){
            System.out.println(e.getMessage());
        } finally{
            loadData();
            JOptionPane.showMessageDialog(null, "Barang Berhasil Dihapus");
        }
    }
    
    // Method Untuk Mendaftarkan Transaksi
    public void Daftar(){
        // Format Tanggal
        String tanggal = "yyyy-MM-dd";
        SimpleDateFormat fm = new SimpleDateFormat(tanggal);
        
        // Mendapatkan String dari Text Field
        String idTransaksi = tfIdTransaksi.getText();
        String total = tfTotal.getText();
        String cash = tfCash.getText();
        String kembali = tfKembali.getText();
        String tanggaltransaksi = String.valueOf(fm.format(jTanggal.getDate()));
        
        try{
            // Koneksi Ke Database
            Connection conn = Koneksi.getConnection();
            // Query Untuk Menambahkan Data Transaksi
            String sql = "INSERT INTO tbl_transaksi values(?,?,?,?,?)";
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(1, idTransaksi);
            p.setString(2, total);
            p.setString(3, cash);
            p.setString(4, kembali);
            p.setString(5, tanggaltransaksi);
            p.executeUpdate();
            p.close();
            loadData();
            JOptionPane.showMessageDialog(null, "Transaksi Telah Terdaftar");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    // Method Untuk Selesai Transaksi
    public void Selesai(){
        // Format Tanggal
        String tanggal = "yyyy-MM-dd";
        SimpleDateFormat fm = new SimpleDateFormat(tanggal);
        
        String idTransaksi = tfIdTransaksi.getText();
        String total = tfTotal.getText();
        String cash = tfCash.getText();
        String kembali = tfKembali.getText();
        String tanggaltransaksi = String.valueOf(fm.format(jTanggal.getDate()));
        
        // Mendapatkan String dari Text Field
        try{
            // Koneksi Ke Database
            Connection conn = Koneksi.getConnection();
            // Query Untuk Update Data Transaksi
            String sql = "UPDATE tbl_transaksi SET total=?, cash=?, kembali=?, tanggal_transaksi=? WHERE id_transaksi=?";
            PreparedStatement p = conn.prepareStatement(sql);
            p.setString(5, idTransaksi);
            p.setString(1, total);
            p.setString(2, cash);
            p.setString(3, kembali);
            p.setString(4, tanggaltransaksi);
            p.executeUpdate();
            p.close();
            loadData();
            JOptionPane.showMessageDialog(null, "Transaksi Selesai");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    // Membersihkan Baris Text Field Barang
    public void clearBarang(){
        tfKodeBarang.setText("");
        tfNamaBarang.setText("");
        tfHargaBarang.setText("");
        tfVendorBarang.setText("");
        tfBanyak.setText("");
        tfSubTotal.setText("");
        tfStokBarang.setText("");
    }
    
    // Membersihkan Baris Text Field Transaksi
    public void clearTransaksi(){
        tfIdTransaksi.setText("");
        tfCash.setText("0");
        tfKembali.setText("0");
        tfTotal.setText("0");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitle = new javax.swing.JLabel();
        lbKodeBarang = new javax.swing.JLabel();
        lbNamaBarang = new javax.swing.JLabel();
        lbVendorBarang = new javax.swing.JLabel();
        lbStokBarang = new javax.swing.JLabel();
        lbHargaBarang = new javax.swing.JLabel();
        lbJumlah = new javax.swing.JLabel();
        lbSubTotal = new javax.swing.JLabel();
        lbCash = new javax.swing.JLabel();
        lbKembali = new javax.swing.JLabel();
        lbIdTransaksi = new javax.swing.JLabel();
        lbTanggalTransaksi = new javax.swing.JLabel();
        lbTotalHarga = new javax.swing.JLabel();
        tfKodeBarang = new javax.swing.JTextField();
        tfNamaBarang = new javax.swing.JTextField();
        tfVendorBarang = new javax.swing.JTextField();
        tfStokBarang = new javax.swing.JTextField();
        tfHargaBarang = new javax.swing.JTextField();
        tfBanyak = new javax.swing.JTextField();
        tfSubTotal = new javax.swing.JTextField();
        tfCash = new javax.swing.JTextField();
        tfKembali = new javax.swing.JTextField();
        tfTotal = new javax.swing.JTextField();
        tfIdTransaksi = new javax.swing.JTextField();
        jTanggal = new com.toedter.calendar.JDateChooser();
        btnTambah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnDaftar = new javax.swing.JButton();
        btnSelesai = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTransaksi = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lbTitle.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lbTitle.setText("APLIKASI PENJUALAN TOKO KOMPUTER");

        lbKodeBarang.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lbKodeBarang.setText("Kode Barang");

        lbNamaBarang.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lbNamaBarang.setText("Nama Barang");

        lbVendorBarang.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lbVendorBarang.setText("Vendor Barang");

        lbStokBarang.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lbStokBarang.setText("Stok Barang");

        lbHargaBarang.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lbHargaBarang.setText("Harga Barang");

        lbJumlah.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lbJumlah.setText("Jumlah Beli");

        lbSubTotal.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lbSubTotal.setText("Sub Total");

        lbCash.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lbCash.setText("Cash");

        lbKembali.setText("Kembalian");

        lbIdTransaksi.setText("ID Transaksi");

        lbTanggalTransaksi.setText("Tanggal Transaksi");

        lbTotalHarga.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lbTotalHarga.setText("Total Harga (Rp.)");

        tfKodeBarang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tfKodeBarangKeyReleased(evt);
            }
        });

        tfBanyak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tfBanyakKeyReleased(evt);
            }
        });

        tfCash.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tfCashKeyReleased(evt);
            }
        });

        tfIdTransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfIdTransaksiActionPerformed(evt);
            }
        });

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        btnDaftar.setText("Daftar Transaksi");
        btnDaftar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDaftarActionPerformed(evt);
            }
        });

        btnSelesai.setText("Selesai Transaksi");
        btnSelesai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSelesaiActionPerformed(evt);
            }
        });

        tblTransaksi.setModel(new javax.swing.table.DefaultTableModel(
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
        tblTransaksi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTransaksiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblTransaksi);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lbNamaBarang)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lbKodeBarang)
                                .addComponent(lbVendorBarang)
                                .addComponent(lbStokBarang)
                                .addComponent(lbHargaBarang)
                                .addComponent(lbJumlah))
                            .addGap(39, 39, 39)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lbTitle)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(tfHargaBarang, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                                            .addComponent(tfStokBarang, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(tfVendorBarang, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(tfNamaBarang, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(tfKodeBarang, javax.swing.GroupLayout.Alignment.LEADING))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                                .addComponent(btnTambah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                                .addComponent(tfBanyak, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(lbSubTotal)
                                                .addGap(18, 18, 18)
                                                .addComponent(tfSubTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                    .addGap(35, 35, 35)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(lbKembali)
                                        .addComponent(lbIdTransaksi)
                                        .addComponent(lbTanggalTransaksi)
                                        .addComponent(btnDaftar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lbCash)
                                        .addComponent(tfCash)
                                        .addComponent(tfKembali)))))))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(tfIdTransaksi)
                    .addComponent(lbTotalHarga)
                    .addComponent(jTanggal, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addComponent(tfTotal)
                    .addComponent(btnSelesai, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lbTitle)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbKodeBarang)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(tfKodeBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lbIdTransaksi)
                        .addComponent(tfIdTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lbNamaBarang)
                                .addComponent(tfNamaBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lbTanggalTransaksi))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(tfVendorBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnDaftar))
                            .addComponent(lbVendorBarang))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbStokBarang)
                            .addComponent(tfStokBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbTotalHarga))
                    .addComponent(lbCash, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(lbHargaBarang))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfHargaBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfCash, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbJumlah)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(tfBanyak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lbSubTotal)
                        .addComponent(tfSubTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lbKembali)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btnTambah)
                                .addComponent(btnHapus)
                                .addComponent(btnClear))
                            .addComponent(tfKembali, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(btnSelesai)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Event Mendaftarkan Transaksi
    private void btnDaftarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDaftarActionPerformed
        // TODO add your handling code here:
        // Memanggil Method
        Daftar();
    }//GEN-LAST:event_btnDaftarActionPerformed

    // Event Text Field Kode Barang Jika Diketik
    private void tfKodeBarangKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfKodeBarangKeyReleased
        // TODO add your handling code here:
        // Disable Text Field Jika Kode Barang Diketik
        tfNamaBarang.setEnabled(false);
        tfVendorBarang.setEnabled(false);
        tfStokBarang.setEnabled(false);
        // Memanggil Method
        showData();
    }//GEN-LAST:event_tfKodeBarangKeyReleased

    // Event Menampilkan Data Transaksi
    private void tfIdTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfIdTransaksiActionPerformed
        // TODO add your handling code here:
        // Memanggil Method
        showDataTransaksi();
    }//GEN-LAST:event_tfIdTransaksiActionPerformed

    // Event Menambahkan Transaksi Barang
    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        // TODO add your handling code here:
        // Memanggil Method
        TambahDetail();
        UpdateStok();
        loadData();
        clearBarang();
        
        // kosongkan Text Field Cash dan Kembalian
        tfCash.setText("");
        tfKembali.setText("");
    }//GEN-LAST:event_btnTambahActionPerformed

    // Event Membatalkan Transaksi Barang
    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        // Memanggil Method
        BatalStok();
    }//GEN-LAST:event_btnHapusActionPerformed

    // Event Membersihkan Form
    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        // Memanggil Method
        clearBarang();
    }//GEN-LAST:event_btnClearActionPerformed

    // Event Table Jika Di Klik
    private void tblTransaksiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTransaksiMouseClicked
        // TODO add your handling code here:
        // Seleksi Data Melalui Table
        int i = tblTransaksi.getSelectedRow();
        if (i == -1){
            return; 
        }
        
        // Memanggil Method
        showData();
        
        // Input String Kode Barang ke Text Field
        String kodeBarang = (String) dtTransaksi.getValueAt(i,0);
        tfKodeBarang.setText(kodeBarang);
        
        // Input String Nama Barang ke Text Field
        String namaBarang = (String) dtTransaksi.getValueAt(i,1);
        tfNamaBarang.setText(namaBarang);
        
        // Input String Harga Barang ke Text Field
        String harga = (String) dtTransaksi.getValueAt(i,2);
        tfHargaBarang.setText(harga);
        
        // Input String Banyak Barang ke Text Field
        String banyakBarang = (String) dtTransaksi.getValueAt(i,3);
        tfBanyak.setText(banyakBarang);
        
        // Input String Sub Total ke Text Field
        String subTotal = (String) dtTransaksi.getValueAt(i,4);
        tfSubTotal.setText(subTotal);
    }//GEN-LAST:event_tblTransaksiMouseClicked

    // Event Menghitung Jumlah Barang Menjadi Sub Total
    private void tfBanyakKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfBanyakKeyReleased
        // TODO add your handling code here:
        Integer harga = Integer.valueOf(tfHargaBarang.getText());
        tfHargaBarang.setText(String.valueOf(harga));
        Integer banyakBarang = Integer.valueOf(tfBanyak.getText());
        tfBanyak.setText(String.valueOf(banyakBarang));

        Integer subTotal = harga*banyakBarang;
        tfSubTotal.setText(String.valueOf(subTotal));
    }//GEN-LAST:event_tfBanyakKeyReleased

    // Event Menghitung Kembalian Transaksi
    private void tfCashKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfCashKeyReleased
        // TODO add your handling code here:
        Integer total = Integer.valueOf(tfTotal.getText());
        tfTotal.setText(String.valueOf(total));
        Integer cash = Integer.valueOf(tfCash.getText());
        tfCash.setText(String.valueOf(cash));
        
        Integer kembali = cash-total;
        tfKembali.setText(String.valueOf(kembali));
    }//GEN-LAST:event_tfCashKeyReleased

    private void btnSelesaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelesaiActionPerformed
        // TODO add your handling code here:
        Selesai();
        clearTransaksi();
        IdTransaksi();
        loadData();
    }//GEN-LAST:event_btnSelesaiActionPerformed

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
            java.util.logging.Logger.getLogger(FTransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FTransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FTransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FTransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FTransaksi().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDaftar;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSelesai;
    private javax.swing.JButton btnTambah;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser jTanggal;
    private javax.swing.JLabel lbCash;
    private javax.swing.JLabel lbHargaBarang;
    private javax.swing.JLabel lbIdTransaksi;
    private javax.swing.JLabel lbJumlah;
    private javax.swing.JLabel lbKembali;
    private javax.swing.JLabel lbKodeBarang;
    private javax.swing.JLabel lbNamaBarang;
    private javax.swing.JLabel lbStokBarang;
    private javax.swing.JLabel lbSubTotal;
    private javax.swing.JLabel lbTanggalTransaksi;
    private javax.swing.JLabel lbTitle;
    private javax.swing.JLabel lbTotalHarga;
    private javax.swing.JLabel lbVendorBarang;
    private javax.swing.JTable tblTransaksi;
    private javax.swing.JTextField tfBanyak;
    private javax.swing.JTextField tfCash;
    private javax.swing.JTextField tfHargaBarang;
    private javax.swing.JTextField tfIdTransaksi;
    private javax.swing.JTextField tfKembali;
    private javax.swing.JTextField tfKodeBarang;
    private javax.swing.JTextField tfNamaBarang;
    private javax.swing.JTextField tfStokBarang;
    private javax.swing.JTextField tfSubTotal;
    private javax.swing.JTextField tfTotal;
    private javax.swing.JTextField tfVendorBarang;
    // End of variables declaration//GEN-END:variables
}
