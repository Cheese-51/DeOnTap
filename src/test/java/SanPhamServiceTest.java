import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService sp;
    @BeforeEach
    void setUp() {
        sp = new SanPhamService();
    }
    @Test
    public void HL_Bien1(){
        SanPham spp = new SanPham("SP001","MayTinh",2001, 1000,1,"Cong Nghe");
        assertTrue(sp.them(spp));
    }
    @Test
    public void HL_Bien200(){
        SanPham spp = new SanPham("SP001","MayTinh",2001, 1000,2000,"Cong Nghe");
        assertTrue(sp.them(spp));
    }
    @Test
    public void HL_Bien2(){
        SanPham spp = new SanPham("SP001","MayTinh",2001, 1000,2,"Cong Nghe");
        assertTrue(sp.them(spp));
    }
    @Test
    public void HL_Bien199(){
        SanPham spp = new SanPham("SP001","MayTinh",2001, 1000,199,"Cong Nghe");
        assertTrue(sp.them(spp));
    }
    @Test
    public void KHL_Bien201(){
        SanPham spp = new SanPham("SP001","MayTinh",2001, 1000,201,"Cong Nghe");
        assertThrows(IllegalArgumentException.class,()->sp.them(spp));
    }
    @Test
    public void KHL_MaTrong(){
        SanPham spp = new SanPham("SP001","MayTinh",2001, 1000,200,"Cong Nghe");
        assertTrue(sp.them(spp));
        SanPham spp2 = new SanPham("SP001","MayTinh",2001, 1000,200,"Cong Nghe");
        assertThrows(IllegalArgumentException.class,()->sp.them(spp2));
    }
}