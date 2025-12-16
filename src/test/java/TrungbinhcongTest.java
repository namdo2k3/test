import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TrungbinhcongTest {
Trungbinhcong tb;
@BeforeEach
    public void SetUp(){
    tb = new Trungbinhcong();
}
@Test
    void PTGTBMIN_HL(){
    double ketqua = tb.Trungbinh(3,0.0,5.0,5.5);
    double mongmuon = 3.5;
    assertEquals(mongmuon,ketqua);
}
    @Test
    void PTGTBMAX_HL(){
        double ketqua = tb.Trungbinh(3,10.0,2.0,3.0);
        double mongmuon = 5.0;
        assertEquals(mongmuon,ketqua);
    }
    @Test
    void PTGTBCANMIN_KHL(){
    assertThrows(IllegalArgumentException.class,()->tb.Trungbinh(3,-1.0,5.5,3.0));
    }

    @Test
    void PTGTBCANMAX_KHL(){
        assertThrows(IllegalArgumentException.class,()->tb.Trungbinh(3,11.0,5.5,3.0));
    }
    @Test
    void KHL_KHICHIACHO0(){
        assertThrows(IllegalArgumentException.class,()->tb.Trungbinh(0,7.5,5.5,3.0));
    }
}