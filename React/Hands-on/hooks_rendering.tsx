import React, {
  useState,
  useEffect,
  createContext,
  useContext,
  useMemo,
  useCallback,
} from "react";

/* =========================================================
    CONTEXT (useContext)
========================================================= */
type ThemeType = "light" | "dark";

const ThemeContext = createContext<{
  theme: ThemeType;
  toggleTheme: () => void;
}>({
  theme: "light",
  toggleTheme: () => {},
});

/* =========================================================
    CUSTOM HOOK (useLocalStorage)
========================================================= */
function useLocalStorage(key: string, initialValue: string[]) {
  const [value, setValue] = useState<string[]>(() => {
    const stored = localStorage.getItem(key);
    return stored ? JSON.parse(stored) : initialValue;
  });

  useEffect(() => {
    localStorage.setItem(key, JSON.stringify(value));
  }, [key, value]);

  return [value, setValue] as const;
}

/* =========================================================
    CHILD COMPONENT (useContext)
========================================================= */
const ThemeButton: React.FC = () => {
  const { theme, toggleTheme } = useContext(ThemeContext);

  return (
    <button onClick={toggleTheme}>
      Current Theme: {theme} (Click to toggle)
    </button>
  );
};

/* =========================================================
    MAIN APP
========================================================= */
function App() {
  /* useState (Form + Notes) */
  const [input, setInput] = useState("");
  const [showNotes, setShowNotes] = useState(true);

  /*  Custom Hook (localStorage) */
  const [notes, setNotes] = useLocalStorage("notes", []);

  /*  useState (Theme) */
  const [theme, setTheme] = useState<ThemeType>("light");

  /*  useEffect */
  useEffect(() => {
    console.log("Notes updated:", notes);
  }, [notes]);

  /*  useCallback */
  const addNote = useCallback(() => {
    if (input.trim() === "") return;
    setNotes([...notes, input]);
    setInput("");
  }, [input, notes, setNotes]);

  /*  useMemo */
  const totalNotes = useMemo(() => {
    console.log("Calculating total...");
    return notes.length;
  }, [notes]);

  /*  Context function */
  const toggleTheme = () => {
    setTheme((prev) => (prev === "light" ? "dark" : "light"));
  };

  return (
    <ThemeContext.Provider value={{ theme, toggleTheme }}>
      <div
        style={{
          padding: "20px",
          background: theme === "light" ? "#fff" : "#333",
          color: theme === "light" ? "#000" : "#fff",
        }}
      >
        <h1> Notes Manager</h1>

        {/*  useContext */}
        <ThemeButton />

        <hr />

        {/*  FORM HANDLING */}
        <input
          type="text"
          value={input}
          onChange={(e) => setInput(e.target.value)}
          placeholder="Enter note"
        />
        <button onClick={addNote}>Add Note</button>

        <p>Total Notes: {totalNotes}</p>

        {/*  CONDITIONAL RENDERING */}
        <button onClick={() => setShowNotes(!showNotes)}>
          {showNotes ? "Hide Notes" : "Show Notes"}
        </button>

        {showNotes && (
          <ul>
            {notes.map((note, index) => (
              <li key={index}>{note}</li>
            ))}
          </ul>
        )}
      </div>
    </ThemeContext.Provider>
  );
}

export default App;