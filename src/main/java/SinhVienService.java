import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> dsSinhVien = new ArrayList<>();

    public void them(SinhVien sv){
        dsSinhVien.add(sv);
    }

    public boolean sua(SinhVien svmoi){
        if (svmoi ==null){
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        if (svmoi.getMaSV() == null || svmoi.getMaSV().trim().isEmpty()||
                svmoi.getTenSV()==null || svmoi.getTenSV().trim().isEmpty() ||
                svmoi.getChuyenNganh() == null || svmoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        if (svmoi.getDiemTB() <0.0f||svmoi.getDiemTB()>10.0f){
            throw new IllegalArgumentException("diem khong hop le");
        }
        for (SinhVien sv : dsSinhVien){
            if (sv.getMaSV().equals(svmoi.getMaSV())){
                sv.setTenSV(svmoi.getTenSV());
                sv.setTuoi(svmoi.getTuoi());
                sv.setDiemTB(svmoi.getDiemTB());
                sv.setKyHoc(svmoi.getKyHoc());
                sv.setChuyenNganh(svmoi.getChuyenNganh());
                return true;
            }
        }
        throw new IllegalArgumentException("Khong Tim thay ma sinh vien : "+svmoi.getMaSV());
    }

}
