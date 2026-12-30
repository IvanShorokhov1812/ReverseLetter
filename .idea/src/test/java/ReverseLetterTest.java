import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ReverseLetterTest {
    private final ReverseLetter reverse = new ReverseLetter();

    @Test
    public void shouldReverseLettersInNormalString() {
        String result = reverse.reverse("J@va the be$t!123");
        Assertions.assertEquals("t@eb eht av$J!123", result);
    }

    @Test
    public void shouldReturnEmptyStringWhenInputIsEmpty() {
        String result = reverse.reverse("");
        Assertions.assertEquals("", result);
    }

    @Test
    public void shouldReturnSameStringWhenInputContainsSingleLetter() {
        String result = reverse.reverse("а");
        Assertions.assertEquals("а", result);
    }

    @Test
    public void shouldReturnSameStringWhenInputContainsNoLetters() {
        String result = reverse.reverse("12 #3! @");
        Assertions.assertEquals("12 #3! @", result);
    }

    @Test
    public void shouldReverseStringWhenInputContainsOnlyLetters() {
        String result = reverse.reverse("abcdef");
        Assertions.assertEquals("fedcba", result);
    }

    @Test
    public void shouldKeepNonLetterCharactersAtTheirOriginalPositions(){
        String result = reverse.reverse("1Hello__Java!");
        Assertions.assertEquals("1avaJo__lleH!", result);
    }

    @Test
    public void shouldPreserveLetterCaseWhenReversingLetters(){
        String result =reverse.reverse("My name is Ivan");
        Assertions.assertEquals("na vIsi em anyM", result);
    }
}
