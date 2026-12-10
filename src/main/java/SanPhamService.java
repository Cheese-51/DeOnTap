import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> dssp = new ArrayList<>();
    public boolean them(SanPham sp ){
        if (sp == null){
            throw new IllegalArgumentException("Doi tuong khong duoc de trong");
        }
        if (sp.getMa() == null || sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("Ma khong duoc de trong");
        }
        if (sp.getSoLuong() <1 || sp.getSoLuong()>200){
            throw new IllegalArgumentException("So luong phai nam trong khoang tu 1 den 200");
        }
        for (SanPham ma : dssp){
            if (ma.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("Ma da ton tai."+sp.getMa());
            }
        }
        dssp.add(sp);
        return true;
    }
}
