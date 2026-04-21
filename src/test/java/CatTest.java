import com.example.Cat;
import com.example.Feline;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {

    @Mock
    private Feline felineMock;

    private Cat cat;

    @Test
    public void getSoundReturnMeow() {
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void getFoodReturnMockFood() throws Exception {
        List<String> food = List.of("Животные", "Птицы");

        when(felineMock.eatMeat()).thenReturn(food);

        assertEquals(food, cat.getFood());

        verify(felineMock).eatMeat();
    }

    @Before
    public void setUp() {
        cat = new Cat(felineMock);
    }
}
