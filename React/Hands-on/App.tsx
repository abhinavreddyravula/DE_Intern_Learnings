import React, { useState } from "react";

/* =========================================================
   TYPES
========================================================= */
type Student = {
  id: number;
  name: string;
  marks: number;
};

type StudentCardProps = {
  student: Student;
  onIncrease: (id: number) => void;
};

/* =========================================================
   CHILD COMPONENT (Student Card)
========================================================= */
const StudentCard: React.FC<StudentCardProps> = ({
  student,
  onIncrease,
}) => {
  return (
    <div style={cardStyle}>
      <h3>{student.name}</h3>
      <p>Marks: {student.marks}</p>

      {/* Child → Parent communication */}
      <button onClick={() => onIncrease(student.id)}>
        Increase Marks
      </button>
    </div>
  );
};

/* =========================================================
   FUNCTIONAL COMPONENT 
========================================================= */
const StatsPanel: React.FC<{ total: number }> = ({ total }) => {
  return (
    <div style={statsStyle}>
      <h2>📊 Functional Component</h2>
      <p>Total Students: {total}</p>
    </div>
  );
};

/* =========================================================
   CLASS COMPONENT (Legacy Widget)
========================================================= */
class LegacyCounter extends React.Component<
  {},
  { count: number }
> {
  state = { count: 0 };

  render() {
    return (
      <div style={legacyStyle}>
        <h2>🧱 Class Component</h2>
        <p>Legacy Counter: {this.state.count}</p>

        <button
          onClick={() =>
            this.setState({ count: this.state.count + 1 })
          }
        >
          Increment
        </button>
      </div>
    );
  }
}

/* =========================================================
   MAIN APP
========================================================= */
function App() {
  const [students, setStudents] = useState<Student[]>([
    { id: 1, name: "Abhi", marks: 60 },
    { id: 2, name: "Rahul", marks: 75 },
    { id: 3, name: "Sneha", marks: 80 },
  ]);

  /* 🔹 Increase marks (Child → Parent) */
  const increaseMarks = (id: number) => {
    setStudents((prev) =>
      prev.map((s) =>
        s.id === id ? { ...s, marks: s.marks + 5 } : s
      )
    );
  };

  /* 🔹 Add student */
  const addStudent = () => {
    const newStudent: Student = {
      id: students.length + 1,
      name: "Student " + (students.length + 1),
      marks: 50,
    };

    setStudents([...students, newStudent]);
  };

  return (
    <div style={{ padding: "20px" }}>
      <h1>🎓 Student Performance Dashboard</h1>

      {/* Functional Component */}
      <StatsPanel total={students.length} />

      {/* Class Component */}
      <LegacyCounter />

      <hr />

      {/* Add Student (State + Events) */}
      <button onClick={addStudent}>➕ Add Student</button>

      {/* List Rendering (Diffing Concept) */}
      <div style={{ display: "flex", flexWrap: "wrap" }}>
        {students.map((student) => (
          <StudentCard
            key={student.id}
            student={student}
            onIncrease={increaseMarks}
          />
        ))}
      </div>
    </div>
  );
}

/* =========================================================
   SIMPLE STYLES
========================================================= */
const cardStyle: React.CSSProperties = {
  border: "1px solid #ccc",
  padding: "10px",
  margin: "10px",
  width: "200px",
};

const statsStyle: React.CSSProperties = {
  background: "#eef",
  padding: "10px",
  marginBottom: "10px",
};

const legacyStyle: React.CSSProperties = {
  border: "2px dashed red",
  padding: "10px",
  marginBottom: "10px",
};

export default App;