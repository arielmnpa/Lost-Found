package com.mycompany.lostfoundproject.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "barang_temuan")
public class ModelLostFound {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nama_barang", nullable = false, length = 100)
    private String namaBarang;

    @Column(name = "deskripsi", length = 500)
    private String deskripsi;

    @Column(name = "lokasi_temuan", length = 100)
    private String lokasiTemuan;

    @Column(name = "tanggal_temuan")
    private LocalDate tanggalTemuan;

    @Column(name = "penemu", length = 50)
    private String penemu;

    @Column(name = "kontak_penemu", length = 20)
    private String kontakPenemu;

    @Column(name = "status", length = 20)
    private String status; // "HILANG", "DITEMUKAN", "DIKLAIM"

    @Column(name = "pemilik", length = 50)
    private String pemilik;

    @Column(name = "kontak_pemilik", length = 20)
    private String kontakPemilik;

    @Column(name = "tanggal_klaim")
    private LocalDate tanggalKlaim;

    // Constructors
    public ModelLostFound() {
    }

    public ModelLostFound(int id, String namaBarang, String deskripsi, String lokasiTemuan, 
                         LocalDate tanggalTemuan, String penemu, String kontakPenemu, 
                         String status, String pemilik, String kontakPemilik, LocalDate tanggalKlaim) {
        this.id = id;
        this.namaBarang = namaBarang;
        this.deskripsi = deskripsi;
        this.lokasiTemuan = lokasiTemuan;
        this.tanggalTemuan = tanggalTemuan;
        this.penemu = penemu;
        this.kontakPenemu = kontakPenemu;
        this.status = status;
        this.pemilik = pemilik;
        this.kontakPemilik = kontakPemilik;
        this.tanggalKlaim = tanggalKlaim;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getLokasiTemuan() {
        return lokasiTemuan;
    }

    public void setLokasiTemuan(String lokasiTemuan) {
        this.lokasiTemuan = lokasiTemuan;
    }

    public LocalDate getTanggalTemuan() {
        return tanggalTemuan;
    }

    public void setTanggalTemuan(LocalDate tanggalTemuan) {
        this.tanggalTemuan = tanggalTemuan;
    }

    public String getPenemu() {
        return penemu;
    }

    public void setPenemu(String penemu) {
        this.penemu = penemu;
    }

    public String getKontakPenemu() {
        return kontakPenemu;
    }

    public void setKontakPenemu(String kontakPenemu) {
        this.kontakPenemu = kontakPenemu;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPemilik() {
        return pemilik;
    }

    public void setPemilik(String pemilik) {
        this.pemilik = pemilik;
    }

    public String getKontakPemilik() {
        return kontakPemilik;
    }

    public void setKontakPemilik(String kontakPemilik) {
        this.kontakPemilik = kontakPemilik;
    }

    public LocalDate getTanggalKlaim() {
        return tanggalKlaim;
    }

    public void setTanggalKlaim(LocalDate tanggalKlaim) {
        this.tanggalKlaim = tanggalKlaim;
    }
}