package com.example.bococuik;

import android.widget.Button;

public class item {
    private int anh;
    private String ten, tacgia, mota;
    

    public item(int anh, String ten, String tacgia, String mota) {
        this.anh = anh;
        this.ten = ten;
        this.tacgia = tacgia;
        this.mota = mota;
    }
//hàm getter và setter


    public int getAnh() { return anh; }
    public void setAnh(int anh) { this.anh = anh; }

    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }

    public String getTacgia() { return tacgia; }
    public void setTacgia(String tacgia) { this.tacgia = tacgia; }

    public String getMota() { return mota; }
    public void setMota(String mota) { this.mota = mota; }

}
