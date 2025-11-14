package test;
import main.Triangle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TriangleTest {

    @Test
    void TC001() {
        assertEquals("Là tam giác đều", Triangle.checkTriangle(3,3,3));
    }

    @Test
    void TC002() {
        assertEquals("Là tam giác cân", Triangle.checkTriangle(3,3,2));
    }

    @Test
    void TC003() {
        assertEquals("Là tam giác thường", Triangle.checkTriangle(3,4,5));
    }

    @Test
    void TC004() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(1,2,3));
    }

    @Test
    void TC005() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(0,4,5));
    }

    @Test
    void TC006() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(-1,2,2));
    }

    @Test
    void TC007() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(2,2,4));
    }

    @Test
    void TC008() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(10,10,21));
    }

    @Test
    void TC009() {
        assertEquals("Là tam giác cân", Triangle.checkTriangle(10,10,18));
    }

    @Test
    void TC010() {
        assertEquals("Là tam giác thường", Triangle.checkTriangle(100,150,200));
    }

    @Test
    void TC011() {
        assertEquals("Là tam giác cân", Triangle.checkTriangle(200,200,300));
    }

    @Test
    void TC012() {
        assertEquals("Là tam giác thường", Triangle.checkTriangle(5,9,13));
    }

    @Test
    void TC013() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(5,9,14));
    }

    @Test
    void TC014() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(3,4,7));
    }

    @Test
    void TC015() {
        assertEquals("Là tam giác thường", Triangle.checkTriangle(6,8,9));
    }

    @Test
    void TC016() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(9999,2,2));
    }

    @Test
    void TC017() {
        assertEquals("Là tam giác cân", Triangle.checkTriangle(4,4,7));
    }

    @Test
    void TC018() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(4,4,9));
    }

    @Test
    void TC019() {
        assertEquals("Là tam giác cân", Triangle.checkTriangle(2,2,3));
    }

    @Test
    void TC020() {
        assertEquals("Là tam giác đều", Triangle.checkTriangle(1000,1000,1000));
    }

    @Test
    void TC021() {
        assertEquals("Là tam giác thường", Triangle.checkTriangle(8,9,10));
    }

    @Test
    void TC022() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(1000,1,1));
    }

    @Test
    void TC023() {
        assertEquals("Không phải tam giác", Triangle.checkTriangle(1,1,10));
    }

    @Test
    void TC024() {
        assertEquals("Là tam giác đều", Triangle.checkTriangle(1,1,1));
    }

    @Test
    void TC025() {
        assertEquals("Là tam giác thường", Triangle.checkTriangle(3,5,7));
    }
}
