/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package AplikasiPenjualan;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
Nama  : Muhammad Pradana
NIM   : 062030701635
Kelas : 4CB
 */

public class Koneksi {
    public static Connection getConnection(){
        Connection conn = null;
        String url ="jdbc:mysql://localhost:3306/db_aplikasi";
        String user = "root";
        String password = "";
        try{
            conn = DriverManager.getConnection(url,user,password);
            System.out.println("Koneksi Berhasil");
        } catch (Exception e){
            System.out.println(e);
        }  
        return conn;
    }
}
