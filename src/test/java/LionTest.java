import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    private Feline felineMock;

    @Test
    public void getKittensReturnMockValue() throws Exception {

        when(felineMock.getKittens()).thenReturn(3);

        Lion lion = new Lion("Самец", felineMock);

        assertEquals(3, lion.getKittens());

        verify(felineMock).getKittens();
    }

    @Test
    public void getFoodReturnMockFood() throws Exception {

        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");

        when(felineMock.getFood("Хищник")).thenReturn(expectedFood);

        Lion lion = new Lion("Самец", felineMock);

        assertEquals(expectedFood, lion.getFood());

        verify(felineMock).getFood("Хищник");
    }

    @Test
    public void maleLionHasMane() throws Exception {

        Lion lion = new Lion("Самец", felineMock);

        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void femaleLionHasNoMane() throws Exception {

        Lion lion = new Lion("Самка", felineMock);

        assertFalse(lion.doesHaveMane());
    }

    @Test
    public void constructorThrowExceptionWhenSexIncorrect() {

        Exception exception = assertThrows(Exception.class, () -> new Lion("Неизвестно", felineMock));

        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }
}
