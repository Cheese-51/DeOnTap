import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraHocLucTest {
    private  KiemTraHocLuc hl ;
    @BeforeEach
    void setUp() {
        hl = new KiemTraHocLuc();
    }
    @Test
    public void HL_bien0(){
        assertEquals("Yeu",hl.kiemTraHocLuc(0.0));
    }
    @Test
    public void HL_bien4(){
        assertEquals("Trung Binh",hl.kiemTraHocLuc(4));
    }
    @Test
    public void HL_bien6(){
        assertEquals("Gioi",hl.kiemTraHocLuc(6));
    }
    @Test
    public void HL_bien8(){
        assertEquals("Xuat Sac",hl.kiemTraHocLuc(8));
    }
    @Test
    public void KHL_bien11(){
        assertThrows(IllegalArgumentException.class,()->hl.kiemTraHocLuc(11));
    }
}