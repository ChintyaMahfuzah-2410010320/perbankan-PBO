package konfigdb;

import java.sql.*;
import javax.swing.JOptionPane;

public class crud {

    private Connection koneksiDB;
    private String username = "root";
    private String password = "";
    private String jdbcurl = "jdbc:mysql://localhost:3306/jasa_perbankan_2410010320";
    public String vartgl, varjenis, vartotalcr, vartotalbb = null;
    public boolean cekkredit = false;
    public String varidkreditbb, vartglbb, vartotalkreditbb, varfilebb = null;
    public boolean cekbb = false;
    public String varidkreditcr, vartglcr, vartotalkreditcr, varfilecr = null;
    public boolean cekcr = false;

    public crud() {
        try {
            this.cekkredit = false;
            Driver mysqlDriver = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(mysqlDriver);
            this.koneksiDB = DriverManager.getConnection(jdbcurl, username, password);
            System.out.println("database terkoneksi");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // ===== tabel kredit =====
    public void simpanKredit(String id, String tgl, String jenis, String totalcr, String totalbb) {
        try {
            this.cekkredit = false;
            String sql = "insert into kredit (id_kredit, tgl_kredit, jenis_kredit, total_kreditcr, total_kreditbb) value (?, ?, ?, ?, ?)";
            String sqlcari = "select*from kredit where id_kredit=?";
            PreparedStatement cari = koneksiDB.prepareStatement(sqlcari);
            cari.setString(1, id);
            ResultSet data = cari.executeQuery();
            if (data.next()) {
                JOptionPane.showMessageDialog(null, "duplikat id_kredit");
                this.cekkredit = true;
                this.vartgl = data.getString("tgl_kredit");
                this.varjenis = data.getString("jenis_kredit");
                this.vartotalcr = data.getString("total_kreditcr");
                this.vartotalbb = data.getString("total_kreditbb");
            } else {
                PreparedStatement ps = koneksiDB.prepareStatement(sql);
                ps.setString(1, id);
                ps.setString(2, tgl);
                ps.setString(3, jenis);
                ps.setString(4, totalcr);
                ps.setString(5, totalbb);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahKredit(String id, String tgl, String jenis, String totalcr, String totalbb) {
        try {
            String sql = "update kredit set tgl_kredit=?, jenis_kredit=?, total_kreditcr=?, total_kreditbb=? where id_kredit=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, tgl);
            ps.setString(2, jenis);
            ps.setString(3, totalcr);
            ps.setString(4, totalbb);
            ps.setString(5, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusKredit(String id) {
        try {
            String sql = "delete from kredit where id_kredit=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===== tabel kredit_bb =====
    public void simpanKreditBB(String idbb, String idkredit, String tgl, String total, String file) {
        try {
            this.cekbb = false;
            String sql = "insert into kredit_bb (id_kreditbb, id_kredit, tgl_kreditbb, total_kreditbb, file_kreditbb) value (?, ?, ?, ?, ?)";
            String sqlcari = "select*from kredit_bb where id_kreditbb=?";
            PreparedStatement cari = koneksiDB.prepareStatement(sqlcari);
            cari.setString(1, idbb);
            ResultSet data = cari.executeQuery();
            if (data.next()) {
                JOptionPane.showMessageDialog(null, "duplikat id_kreditbb");
                this.cekbb = true;
                this.varidkreditbb = data.getString("id_kredit");
                this.vartglbb = data.getString("tgl_kreditbb");
                this.vartotalkreditbb = data.getString("total_kreditbb");
                this.varfilebb = data.getString("file_kreditbb");
            } else {
                PreparedStatement ps = koneksiDB.prepareStatement(sql);
                ps.setString(1, idbb);
                ps.setString(2, idkredit);
                ps.setString(3, tgl);
                ps.setString(4, total);
                ps.setString(5, file);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahKreditBB(String idbb, String idkredit, String tgl, String total, String file) {
        try {
            String sql = "update kredit_bb set id_kredit=?, tgl_kreditbb=?, total_kreditbb=?, file_kreditbb=? where id_kreditbb=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, idkredit);
            ps.setString(2, tgl);
            ps.setString(3, total);
            ps.setString(4, file);
            ps.setString(5, idbb);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusKreditBB(String idbb) {
        try {
            String sql = "delete from kredit_bb where id_kreditbb=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, idbb);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===== tabel kredit_cr =====
    public void simpanKreditCR(String idcr, String idkredit, String tgl, String total, String file) {
        try {
            this.cekcr = false;
            String sql = "insert into kredit_cr (id_kreditcr, id_kredit, tgl_kreditcr, total_kreditcr, file_kreditcr) value (?, ?, ?, ?, ?)";
            String sqlcari = "select*from kredit_cr where id_kreditcr=?";
            PreparedStatement cari = koneksiDB.prepareStatement(sqlcari);
            cari.setString(1, idcr);
            ResultSet data = cari.executeQuery();
            if (data.next()) {
                JOptionPane.showMessageDialog(null, "duplikat id_kreditcr");
                this.cekcr = true;
                this.varidkreditcr = data.getString("id_kredit");
                this.vartglcr = data.getString("tgl_kreditcr");
                this.vartotalkreditcr = data.getString("total_kreditcr");
                this.varfilecr = data.getString("file_kreditcr");
            } else {
                PreparedStatement ps = koneksiDB.prepareStatement(sql);
                ps.setString(1, idcr);
                ps.setString(2, idkredit);
                ps.setString(3, tgl);
                ps.setString(4, total);
                ps.setString(5, file);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahKreditCR(String idcr, String idkredit, String tgl, String total, String file) {
        try {
            String sql = "update kredit_cr set id_kredit=?, tgl_kreditcr=?, total_kreditcr=?, file_kreditcr=? where id_kreditcr=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, idkredit);
            ps.setString(2, tgl);
            ps.setString(3, total);
            ps.setString(4, file);
            ps.setString(5, idcr);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusKreditCR(String idcr) {
        try {
            String sql = "delete from kredit_cr where id_kreditcr=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, idcr);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}