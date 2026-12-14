import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraTuoiTest {
    private KiemTraTuoi kiemTraTuoi;
    @BeforeEach
    public void SetUp(){
        kiemTraTuoi = new KiemTraTuoi();
    }
    //Bien hop le: 18,19,...
    @Test
    public void HL_tuoi0(){
        String thucTe = kiemTraTuoi.KiemTraTrangThai(0);
        String mongMuon = "Di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoi17(){
        String thucTe = kiemTraTuoi.KiemTraTrangThai(17);
        String mongMuon = "Di hoc";
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_tuoiam(){
        assertThrows(IllegalArgumentException.class, () -> {kiemTraTuoi.KiemTraTrangThai(-1);});
    }
    @Test
    public void HL_DiLam(){
        String thucTe = kiemTraTuoi.KiemTraTrangThai(30);
        String mongMuon = "Di lam";
        assertEquals(mongMuon, thucTe);
    }
    //tuong duong
    @Test
    public void HL_DiHoc(){
        String thucTe = kiemTraTuoi.KiemTraTrangThai(10);
        String mongMuon = "Di hoc";
        assertEquals(mongMuon, thucTe);
    }
}