import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private SinhVienService sv;
    @BeforeEach
    void setUp() {
        sv = new SinhVienService();
        sv.them(new SinhVien("SV001","Pham Ha Chi",18,8.5f,1,"CNTT"));
    }
    @Test
    public void HL_td(){
        SinhVien svmoi = new SinhVien("SV001","Pham Ha Chi",19,8.5f,1,"CNTT");
    }
    @Test
    public void HL_bien1(){
        SinhVien svmoi = new SinhVien("SV001","Pham Ha Chi",18,1,1,"CNTT");
    }
    @Test
    public void HL_bien0(){
        SinhVien svmoi = new SinhVien("SV001","Pham Ha Chi",18,0,1,"CNTT");
    }
    @Test
    public void HL_bien10(){
        SinhVien svmoi = new SinhVien("SV001","Pham Ha Chi",18,10,1,"CNTT");
    }
    @Test
    public void HL_bien9(){
        SinhVien svmoi = new SinhVien("SV001","Pham Ha Chi",18,9,1,"CNTT");
    }
    @Test
    public void KHL_MaTrong(){
        SinhVien svmoi = new SinhVien(" ","Pham Ha Chi",18,1,1,"CNTT");
        assertThrows(IllegalArgumentException.class,()->sv.sua(svmoi));
    }
    @Test
    public void KHL_TenTrong(){
        SinhVien svmoi = new SinhVien("SV001"," ",18,1,1,"CNTT");
        assertThrows(IllegalArgumentException.class,()->sv.sua(svmoi));
    }
    @Test
    public void KHL_ChuyenNganhChong(){
        SinhVien svmoi = new SinhVien("SV001"," Pham Ha Chi",18,1,1," ");
        assertThrows(IllegalArgumentException.class,()->sv.sua(svmoi));
    }
}