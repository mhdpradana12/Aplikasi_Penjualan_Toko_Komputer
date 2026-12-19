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

public class EBarang {
    public String kodeBarang, namaBarang, vendorBarang;
    public int stokBarang, hargaBarang;
    
    public void setKodeBarang(String kodeBarang){
        this.kodeBarang=kodeBarang;
    }
    
    public String getKodeBarang(){
        return this.kodeBarang;
    }
    
    public void setNamaBarang(String namaBarang){
        this.namaBarang=namaBarang;
    }
    
    public String getNamaBarang(){
        return this.namaBarang;
    }
    
    public void setVendorBarang(String vendorBarang){
        this.vendorBarang=vendorBarang;
    }
    
    public String getVendorBarang(){
        return this.vendorBarang;
    }
    
    public void setStokBarang(int stokBarang){
        this.stokBarang =stokBarang;
    }
    
    public int getStokBarang(){
        return this.stokBarang;
    }
    
    public void setHargaBarang(int hargaBarang){
        this.hargaBarang=hargaBarang;
    }
    
    public int getHargaBarang(){
        return this.hargaBarang;
    }
}
