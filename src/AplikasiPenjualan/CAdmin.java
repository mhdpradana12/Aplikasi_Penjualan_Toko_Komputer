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

public class CAdmin {
    public List<EAdmin> readData(){
        Connection conn = Koneksi.getConnection();
        List<EAdmin> hasil = new ArrayList<EAdmin>();
        try{
            java.sql.Statement stmt = conn.createStatement();
            String SQL = "SELECT * FROM tbl_admin";
            java.sql.ResultSet res = stmt.executeQuery(SQL);

            while (res.next()){
                EAdmin data = new EAdmin();
                data.idUser=res.getString("id_user");
                data.userName=res.getString("username");
                data.passWord=res.getString("password");
                data.namaLengkap=res.getString("nama_lengkap");
                data.jenisKelamin=res.getString("jenis_kelamin");
                data.noTelp=res.getString("no_telp");
                data.alaMat=res.getString("alamat");
                System.out.println(data);
                hasil.add(data);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } return hasil;
    }
}
