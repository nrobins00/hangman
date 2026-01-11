package localhost.nrobins.myprojects.hangman.game;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RequestMapping("/games")
@RestController
public class GameController {

    private record GameRequestBody(String word) { }
    private record GuessRequestBody(String guess) { }
    
    private record GameCreateResponseBody(String uuid) { }

    @Autowired
    private GameService gameservice;

    @GetMapping("/{id}")
    public GameState getGame(@PathVariable String id) {
        return gameservice.getGame(id);
    }
    
    @PostMapping("/")
    public GameCreateResponseBody createGame(@RequestBody GameRequestBody body) {
        return new GameCreateResponseBody(gameservice.createGame(body.word()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GameState> makeGuess(@PathVariable String id, @RequestBody GuessRequestBody reqBody) {        
        GameState updatedState = gameservice.makeGuess(id, reqBody.guess());
        if (updatedState == null) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(updatedState);
        }
    }
}
