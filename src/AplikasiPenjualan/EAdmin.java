/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package AplikasiPenjualan;

/**
Nama  : Muhammad Pradana
NIM   : 062030701635
Kelas : 4CB
 */

public class EAdmin {
    public String idUser, userName, passWord, namaLengkap, jenisKelamin, noTelp, alaMat;

    public void setIdUser(String IdUser){
        this.idUser=idUser;
    }
    
    public String getIdUser(){
        return this.idUser;
    }
    
    public void setUsername(String userName){
        this.userName=userName;
    }
    
    public String getUsername(){
        return this.userName;
    }
    
    public void setPassword(String passWord){
        this.passWord=passWord;
    }
    
    public String getPassword(){
        return this.passWord;
    }
    
    public void setNamaLengkap(String namaLengkap){
        this.namaLengkap=namaLengkap;
    }
    
    public String getNamaLengkap(){
        return this.namaLengkap;
    }
    
    public void setJenisKelamin(String jenisKelamin){
        this.jenisKelamin=jenisKelamin;
    }
    
    public String getJenisKelamin(){
        return this.jenisKelamin;
    }
    
    public void setNoTelp(String noTelp){
        this.noTelp=noTelp;
    }
    
    public String getNoTelp(){
        return this.noTelp;
    }
    
    public void setAlamat(String alaMat){
        this.alaMat=alaMat;
    }
    
    public String getAlamat(){
        return this.alaMat;
    }
}
