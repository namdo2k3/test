import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SachServiceTest {
    SachService sr;

    @BeforeEach
    public void SetUp() {
        sr = new SachService();
    }

    @Test
    void PTGTBMIN_HLADD() {
        Sach s = new Sach("S01", "Kyquan1", 1, "Nam", 4);
        assertTrue(sr.Add(s));
    }

    @Test
    void PTGTBCANMIN_KHLADD(){
        Sach s = new Sach("S02", "Kyquan1", 0, "Nam", 4);
        assertThrows(IllegalArgumentException.class,()->sr.Add(s));
    }
    @Test
    void PTGTBMIN_HLSUA() {
        Sach s = new Sach("S03", "Kyquan1", 10, "Nam", 4);
        sr.Add(s);
        assertTrue(sr.Sua("S03", "Kyquan1", 1, "Nam", 4));
    }
    @Test
    void PTGTBCANMIN_KHLSUA() {
        assertThrows(IllegalArgumentException.class,()->sr.Sua("S03", "Kyquan1", 0, "Nam", 4));
    }
    @Test
    void KODCCHUAKYTUDACBT_KHLSUA() {
        assertThrows(IllegalArgumentException.class,()->sr.Sua("S03", "Kyquan1@$^*", 0, "Nam", 4));
    }
}