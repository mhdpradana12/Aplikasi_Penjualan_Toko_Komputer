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

public class CTransaksi {
    public List<ETransaksi> readData(){
        Connection conn = Koneksi.getConnection();
        List<ETransaksi> hasil = new ArrayList<ETransaksi>();
        try{
            java.sql.Statement stmt = conn.createStatement();
            String SQL = "SELECT * FROM tbl_detail_transaksi";
            java.sql.ResultSet res = stmt.executeQuery(SQL);

            while (res.next()){
                ETransaksi data = new ETransaksi();
                data.idTransaksi=res.getString("id_transaksi");
                data.kodeBarang=res.getString("kode_barang");
                data.harga=res.getInt("harga");
                data.banyakBarang=res.getInt("banyak_barang");
                data.subTotal=res.getInt("sub_total");
                System.out.println(data);
                hasil.add(data);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } return hasil;
    }
}