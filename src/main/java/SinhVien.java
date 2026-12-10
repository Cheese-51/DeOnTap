public class SinhVien {
    private String maSV;
    private String tenSV;
    private int tuoi;
    private float diemTB;
    private int kyHoc;
    private String chuyenNganh;

    public SinhVien(String maSV, String tenSV, int tuoi, float diemTB, int kyHoc, String chuyenNganh) {
        this.maSV = maSV;
        this.tenSV = tenSV;
        this.tuoi = tuoi;
        this.diemTB = diemTB;
        this.kyHoc = kyHoc;
        this.chuyenNganh = chuyenNganh;
    }

    public String getMaSV() {
        return maSV;
    }

    public String getTenSV() {
        return tenSV;
    }

    public int getTuoi() {
        return tuoi;
    }

    public float getDiemTB() {
        return diemTB;
    }

    public int getKyHoc() {
        return kyHoc;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public void setTenSV(String tenSV) {
        this.tenSV = tenSV;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public void setDiemTB(float diemTB) {
        this.diemTB = diemTB;
    }

    public void setKyHoc(int kyHoc) {
        this.kyHoc = kyHoc;
    }

    public void setChuyenNganh(String chuyenNganh) {
        this.chuyenNganh = chuyenNganh;
    }
}
