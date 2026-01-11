package localhost.nrobins.myprojects.hangman.game;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class GameServiceTest {
    
    @Test
    public void testMakeGuess() {
        GameService gameservice = new GameService();
        String id = gameservice.createGame("abc cef");
        GameState state = gameservice.makeGuess(id, "c");
        String expected = "__C C__";

        System.out.println("this is the printed statement!!! " + state.badGuesses());
        assertEquals(expected, state.partialWord());
    }
}
