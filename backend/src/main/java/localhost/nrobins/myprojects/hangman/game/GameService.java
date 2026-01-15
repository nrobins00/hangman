package localhost.nrobins.myprojects.hangman.game;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class GameService {
    public GameService() {
        Game game = new Game("example-test", "BIRD IS THE WORD");
        gameFakeDB.put("example-test", game);
    }

    private Map<String, Game> gameFakeDB = new HashMap<>();

    private Game getGameFromDB(String uuid) {
        return gameFakeDB.get(uuid);
    }

    public String createGame(String word) {
        UUID uuid = UUID.randomUUID();
        word = word.toUpperCase();
        Game game = new Game(uuid.toString(), word);
        gameFakeDB.put(game.id(), game);
        return game.id();
    }

    public GameState getGame(String uuid) {
        Game game = gameFakeDB.get(uuid);
        if (game == null) {
            return null;
        }
        return new GameState(game.id(), game.partialWord(), game.badGuesses());
    }

    public GameState makeGuess(String uuid, String guess) {
        guess = guess.toUpperCase();
        Game game = getGameFromDB(uuid);
        if (game.partialWord().indexOf(guess) > -1) {
            // guess already made before...
            return null;
        }
        int matchIndex = game.solution().indexOf(guess);
        if (matchIndex == -1) {
            String badGuesses = game.badGuesses();
            badGuesses += guess;
            game.setBadGuesses(badGuesses);
        } else {
            String newPartialWord = swapMatches(game.solution(), game.partialWord(), guess);
            game.setpartialWord(newPartialWord);
        }
        
        return new GameState(game.id(), game.partialWord(), game.badGuesses());
    }

    private String swapMatches(String solution, String partialWord, String guess) {
        StringBuilder sb = new StringBuilder();
        int leftIdx = 0;
        int matchIndex = solution.indexOf(guess);
        while (matchIndex > -1) {
            sb.append(partialWord, leftIdx, matchIndex);
            sb.append(guess);
            leftIdx = matchIndex+1;
            matchIndex = solution.indexOf(guess, leftIdx);
        }
        sb.append(partialWord, leftIdx, partialWord.length());
        return sb.toString();
    }
}
