/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.model;

/**
 *
 * @author USER
 */

public class Pegawai {
    private Long idPegawai;
    private String nama;
    private String jabatan;
    private String noHp;

    public Pegawai() {}

    public Pegawai(Long idPegawai, String nama, String jabatan, String noHp) {
        this.idPegawai = idPegawai;
        this.nama = nama;
        this.jabatan = jabatan;
        this.noHp = noHp;
    }

    public Long getIdPegawai() { return idPegawai; }
    public void setIdPegawai(Long idPegawai) { this.idPegawai = idPegawai; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getJabatan() { return jabatan; }
    public void setJabatan(String jabatan) { this.jabatan = jabatan; }
    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }
}