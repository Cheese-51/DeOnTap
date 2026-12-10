import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsbh = new ArrayList<>();

    public boolean them(BaiHat bh){
        if (bh == null){
            throw new IllegalArgumentException("Doi tuong khong duoc de trong");
        }
        if (bh.getMa() == null || bh.getMa().trim().isEmpty() ||
                bh.getTen() ==null || bh.getTen().trim().isEmpty() ||
                bh.getTenCaSi() == null ||bh.getTenCaSi().trim().isEmpty() ||
                bh.getTheLoai() == null||bh.getTheLoai().trim().isEmpty()) {
            throw new IllegalArgumentException("Cac truong khong duoc de trong");
        }
        if (bh.getThoiLuong() < 2.50f || bh.getThoiLuong() >7.00f){
            throw new IllegalArgumentException("Thoi luong bai hat nam trong khoang 2.50 den 7.00 phut");
        }
        dsbh.add(bh);
        return true;
    }
}
