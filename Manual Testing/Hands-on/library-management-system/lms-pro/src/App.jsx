import { useState, useEffect } from "react";

export default function App() {
  const [books, setBooks] = useState(
    JSON.parse(localStorage.getItem("books")) || []
  );

  const [search, setSearch] = useState("");

  const [book, setBook] = useState({
    name: "",
    author: "",
  });

  const [error, setError] = useState("");

  useEffect(() => {
    localStorage.setItem(
      "books",
      JSON.stringify(books)
    );
  }, [books]);

  const add = () => {

    setError("");

    // Empty validation

    if (!book.name.trim()) {
      setError(
        "❌ Book Name cannot be empty"
      );
      return;
    }

    if (!book.author.trim()) {
      setError(
        "❌ Author cannot be empty"
      );
      return;
    }

    // Boundary validation

    if (book.name.length > 50) {
      setError(
        "❌ Book Name cannot exceed 50 characters"
      );
      return;
    }

    if (book.author.length > 30) {
      setError(
        "❌ Author Name cannot exceed 30 characters"
      );
      return;
    }

    setBooks([
      ...books,
      {
        ...book,
        id: Date.now(),
        issued: false,
      },
    ]);

    setBook({
      name: "",
      author: "",
    });

    setError("");
  };

  const del = (id) => {
    setBooks(
      books.filter((x) => x.id !== id)
    );
  };

  const issue = (id) => {
    setBooks(
      books.map((x) =>
        x.id === id
          ? {
              ...x,
              issued: !x.issued,
            }
          : x
      )
    );
  };

  const filtered = books.filter((x) =>
    x.name
      .toLowerCase()
      .includes(
        search.toLowerCase()
      )
  );

  return (
    <div
      style={{
        minHeight: "100vh",
        background: "#f3f4f6",
        padding: "30px",
        fontFamily: "Arial",
      }}
    >
      <div
        style={{
          maxWidth: "1000px",
          margin: "auto",
        }}
      >
        <h1
          style={{
            textAlign: "center",
            color: "#2563eb",
            marginBottom: "30px",
          }}
        >
          📚 Library Management System
        </h1>

        {/* Dashboard */}

        <div
          style={{
            display: "flex",
            gap: "20px",
            marginBottom: "30px",
          }}
        >
          <div style={cardStyle}>
            <h3>Total Books</h3>
            <h2>{books.length}</h2>
          </div>

          <div style={cardStyle}>
            <h3>Issued Books</h3>

            <h2>
              {
                books.filter(
                  (x) => x.issued
                ).length
              }
            </h2>
          </div>
        </div>

        {/* Form */}

        <div style={boxStyle}>
          <h3>Add Book</h3>

          <div
            style={{
              display: "flex",
              gap: "10px",
              marginTop: "15px",
            }}
          >
            <input
              maxLength={51}
              placeholder="Book Name"
              value={book.name}
              onChange={(e) =>
                setBook({
                  ...book,
                  name:
                    e.target.value,
                })
              }
              style={inputStyle}
            />

            <input
              maxLength={31}
              placeholder="Author Name"
              value={book.author}
              onChange={(e) =>
                setBook({
                  ...book,
                  author:
                    e.target.value,
                })
              }
              style={inputStyle}
            />

            <button
              onClick={add}
              style={addButton}
            >
              Add
            </button>
          </div>

          {error && (
            <p
              style={{
                color: "red",
                marginTop: "15px",
                fontWeight: "bold",
              }}
            >
              {error}
            </p>
          )}
        </div>

        {/* Search */}

        <input
          placeholder="🔍 Search Book"
          onChange={(e) =>
            setSearch(
              e.target.value
            )
          }
          style={{
            ...inputStyle,
            width: "100%",
            marginBottom: "20px",
          }}
        />

        {/* Table */}

        <div style={boxStyle}>
          <table
            style={{
              width: "100%",
              borderCollapse:
                "collapse",
            }}
          >
            <thead>
              <tr
                style={{
                  background:
                    "#2563eb",
                  color: "white",
                }}
              >
                <th style={thStyle}>
                  Book
                </th>
                <th style={thStyle}>
                  Author
                </th>
                <th style={thStyle}>
                  Status
                </th>
                <th style={thStyle}>
                  Actions
                </th>
              </tr>
            </thead>

            <tbody>
              {filtered.map(
                (b) => (
                  <tr key={b.id}>
                    <td style={tdStyle}>
                      {b.name}
                    </td>

                    <td style={tdStyle}>
                      {b.author}
                    </td>

                    <td style={tdStyle}>
                      {b.issued
                        ? "📕 Issued"
                        : "📗 Available"}
                    </td>

                    <td style={tdStyle}>
                      <button
                        onClick={() =>
                          issue(
                            b.id
                          )
                        }
                        style={
                          issueButton
                        }
                      >
                        {b.issued
                          ? "Return"
                          : "Issue"}
                      </button>

                      <button
                        onClick={() =>
                          del(
                            b.id
                          )
                        }
                        style={
                          deleteButton
                        }
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                )
              )}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

const cardStyle = {
  flex: 1,
  background: "white",
  padding: "20px",
  borderRadius: "12px",
  boxShadow:
    "0px 3px 8px rgba(0,0,0,0.1)",
  textAlign: "center",
};

const boxStyle = {
  background: "white",
  padding: "20px",
  borderRadius: "12px",
  marginBottom: "30px",
  boxShadow:
    "0px 3px 8px rgba(0,0,0,0.1)",
};

const inputStyle = {
  padding: "12px",
  border: "1px solid #ccc",
  borderRadius: "8px",
  flex: 1,
};

const thStyle = {
  padding: "15px",
};

const tdStyle = {
  padding: "15px",
  textAlign: "center",
  borderBottom:
    "1px solid #ddd",
};

const addButton = {
  background: "#2563eb",
  color: "white",
  border: "none",
  padding: "12px 20px",
  borderRadius: "8px",
  cursor: "pointer",
};

const issueButton = {
  background: "#16a34a",
  color: "white",
  border: "none",
  padding: "8px 12px",
  marginRight: "10px",
  borderRadius: "6px",
  cursor: "pointer",
};

const deleteButton = {
  background: "#dc2626",
  color: "white",
  border: "none",
  padding: "8px 12px",
  borderRadius: "6px",
  cursor: "pointer",
};