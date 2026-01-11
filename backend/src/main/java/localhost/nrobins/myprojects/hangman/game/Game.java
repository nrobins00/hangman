package localhost.nrobins.myprojects.hangman.game;

public class Game {
    private String id;
    private String solution;
    private String partialWord;
    private String badGuesses;

    public Game(String id, String solution) {
        this.id = id;
        this.solution = solution;
        char[] blankWord = new char[solution.length()];
        for (int i=0; i<blankWord.length; i++) {
            if (solution.charAt(i) == ' ') {
                blankWord[i] = ' ';
            } else {
                blankWord[i] = '_';
            }
        }
        this.partialWord = new String(blankWord);
        this.badGuesses = "";
    }

    public String id() {
        return id;
    }

    public String solution() {
        return solution;
    }

    public String partialWord() {
        return partialWord;
    }

    public void setpartialWord(String newPartialWord) {
        this.partialWord = newPartialWord;
    }

    public String badGuesses() {
        return badGuesses;
    }

    public void setBadGuesses(String newGuesses) {
        this.badGuesses = newGuesses;
    }

    public String toString() {
        return "Game{id='" + id
        + "', solution='" + solution
        + "', partialWord='" + partialWord
        + "', badGuesses='" + badGuesses 
        + "'}";
    }
}