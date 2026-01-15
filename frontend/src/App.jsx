import { useEffect, useState, React } from "react";
import reactLogo from "./assets/react.svg";
import viteLogo from "/vite.svg";
import { Routes, Route, useParams } from "react-router";
import "./App.css";

const api_url = "http://localhost:8080";

function App() {
  return (
    <Routes>
      <Route path="/" element={<GameCreationField />} />
      <Route path="/games/:gameid" element={<ActiveGame />} />
    </Routes>
  );
}

function GameCreationField() {
  const [word, setWord] = useState("");

  const handleWordChange = (e) => {
    setWord(e.target.value);
  };

  const submitWord = async (e) => {
    const url = `${api_url}/games/`;
    try {
      const data = {
        word: word,
      };
      const response = await fetch(url, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(data),
      });

      if (!response.ok) {
        throw new Error(`Response status: ${response.status}`);
      }
      const result = await response.json();
      console.log(result);
      setWord("");
    } catch (error) {
      console.error(error.message);
    }
  };

  return (
    <>
      <p>Enter a word: </p>
      <input
        type="text"
        id="word"
        name="word"
        value={word}
        onChange={handleWordChange}
      ></input>
      <input
        id="submission"
        type="button"
        value="Submit"
        onClick={submitWord}
      ></input>
    </>
  );
}

function ActiveGame() {
  let { gameid } = useParams();
  const [gameState, setGameState] = useState({});
  const [guess, setGuess] = useState("");

  const loadGameStat = async () => {
    console.log("loading game state...");
    const url = `${api_url}/games/${gameid}`;
    console.log(url);
    try {
      const response = await fetch(url, {
        headers: {
          "ngrok-skip-browser-warning": "true", // Any value will work
        },
      });
      if (!response.ok) {
        throw new Error(`Response status: ${response.status}`);
      }
      console.log(response);
      const result = await response.json();
      console.log(result);
      setGameState(result);
    } catch (error) {
      console.error(error.message);
    }
  };

  useEffect(() => {
    loadGameStat();
  }, []);

  const handleGuessChange = (e) => {
    setGuess(e.target.value);
  };

  const submitGuess = async () => {
    const url = `${api_url}/games/${gameid}`;
    const data = {
      guess: guess,
    };
    setGuess("");
    try {
      const response = await fetch(url, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(data),
      });

      if (!response.ok) {
        throw new Error(`Response status: ${response.status}`);
      }
      const result = await response.json();
      console.log(result);
      setGameState(result);
    } catch (error) {
      console.error(error.message);
    }
  };

  return (
    <>
      {gameState.id && (
        <>
          <div className="letter-container">
            {[...gameState.partialWord].map((c, index) => {
              return (
                <div key={index} className="letter">
                  {c}
                </div>
              );
            })}
          </div>
          <p>mistakes: {gameState.badGuesses}</p>
          <div>
            <input
              type="text"
              id="guess"
              name="guess"
              value={guess}
              onChange={handleGuessChange}
              maxLength={1}
            ></input>
            <input
              id="submission"
              type="button"
              onClick={submitGuess}
              value="submit guess"
            ></input>
          </div>
        </>
      )}
    </>
  );
}

function Letter(char) {
  return <div className="letter">{char}</div>;
}

export default App;
