import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraTuoiTest {
    private KiemTraTuoi kt;
    @BeforeEach
    void setUp() {
        kt  = new KiemTraTuoi();
    }
    @Test
    public void HL_bien18(){
        assertTrue(kt.kiemTraDoTuoi(18));
    }
    @Test
    public void HL_bien19(){
        assertTrue(kt.kiemTraDoTuoi(19));
    }
    @Test
    public void HL_bien59(){
        assertTrue(kt.kiemTraDoTuoi(59));
    }
    @Test
    public void HL_bien60(){
        assertTrue(kt.kiemTraDoTuoi(60));
    }
    @Test
    public void KHL_bien17(){
        assertThrows(IllegalArgumentException.class,()->{kt.kiemTraDoTuoi(17);});
    }
    @Test
    public void KHL_bien61(){
        assertThrows(IllegalArgumentException.class,()->kt.kiemTraDoTuoi(61));
    }
}