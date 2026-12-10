import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService bh;
    @BeforeEach
    void setUp() {
        bh = new BaiHatService();
    }
    @Test
    public void HL_Bien2_50(){
        BaiHat bhh = new BaiHat("BH001","Cheese","Chi",2.50f,"pop");
        assertTrue(bh.them(bhh));
    }
    @Test
    public void HL_Bien7_00(){
        BaiHat bhh = new BaiHat("BH002","Cheese","Chi",7.00f,"pop");
        assertTrue(bh.them(bhh));
    }
    @Test
    public void HL_Bien2_60(){
        BaiHat bhh = new BaiHat("BH003","Cheese","Chi",2.60f,"pop");
        assertTrue(bh.them(bhh));
    }
    @Test
    public void HL_Bien6_90(){
        BaiHat bhh = new BaiHat("BH004","Cheese","Chi",6.90f,"pop");
        assertTrue(bh.them(bhh));
    }
    @Test
    public void KHL_Bien2_40(){
        BaiHat bhh = new BaiHat("BH005","Cheese","Chi",2.40f,"pop");
        assertThrows(IllegalArgumentException.class,()->bh.them(bhh));
    }
    @Test
    public void KHL_maTrong(){
        BaiHat bhh = new BaiHat(" ","Cheese","Chi",2.50f,"pop");
        assertThrows(IllegalArgumentException.class,()->bh.them(bhh));
    }
    @Test
    public void KHL_tenTrong(){
        BaiHat bhh = new BaiHat("BH006"," ","Chi",2.50f,"pop");
        assertThrows(IllegalArgumentException.class,()->bh.them(bhh));
    }
    @Test
    public void KHL_tenCaSiTrong(){
        BaiHat bhh = new BaiHat("BH007","Cheese"," ",2.50f,"pop");
        assertThrows(IllegalArgumentException.class,()->bh.them(bhh));
    }
    @Test
    public void KHL_theLoaiTrong(){
        BaiHat bhh = new BaiHat("BH007","Cheese","Chi",2.50f," ");
        assertThrows(IllegalArgumentException.class,()->bh.them(bhh));
    }
}