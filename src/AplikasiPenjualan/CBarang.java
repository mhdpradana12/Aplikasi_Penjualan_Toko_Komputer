/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package AplikasiPenjualan;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
Nama  : Muhammad Pradana
NIM   : 062030701635
Kelas : 4CB
 */

public class CBarang {
    public List<EBarang> readData(){
        Connection conn = Koneksi.getConnection();
        List<EBarang> hasil = new ArrayList<EBarang>();
        try{
            java.sql.Statement stmt = conn.createStatement();
            String SQL = "SELECT * FROM tbl_barang";
            java.sql.ResultSet res = stmt.executeQuery(SQL);
            while (res.next()){
                EBarang data = new EBarang();
                data.kodeBarang=res.getString("kode_barang");
                data.namaBarang=res.getString("nama_barang");
                data.vendorBarang=res.getString("vendor_barang");
                data.stokBarang=res.getInt("stok_barang");
                data.hargaBarang=res.getInt("harga_barang");
                System.out.println(data);
                hasil.add(data);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } return hasil;
    }
}
