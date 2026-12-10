import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoLeTest {
    private TinhTongSoLe sl ;
    @BeforeEach
    void setUp() {
        sl  = new TinhTongSoLe();
    }
    @Test
    public void HL_Bien1(){
        int thucTe = sl.TongSoLe(1,500);
        int mongMuon = 62500;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_Bien500(){
        int thucTe = sl.TongSoLe(10,500);
        int mongMuon = 62475;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_Bien2(){
        int thucTe = sl.TongSoLe(2,500);
        int mongMuon = 62499;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_Bien499(){
        int thucTe = sl.TongSoLe(2,499);
        int mongMuon = 62499;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void KHL_Bien9(){
        assertThrows(IllegalArgumentException.class,()->sl.TongSoLe(0,0));
    }
}