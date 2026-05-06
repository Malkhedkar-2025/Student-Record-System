import React, { useState, useEffect } from 'react';
import StudentForm from './components/StudentForm';
import StudentList from './components/StudentList';

function App() {
  const [students, setStudents] = useState([]);
  const [loading, setLoading] = useState(true);

  const fetchStudents = async () => {
    try {
      const response = await fetch('http://localhost:8081/api/students');
      if (response.ok) {
        const data = await response.json();
        setStudents(data);
      }
    } catch (error) {
      console.error('Error fetching students:', error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchStudents();
  }, []);

  const handleStudentAdded = (newStudent) => {
    setStudents((prev) => [...prev, newStudent]);
  };

  return (
    <div className="container">
      <header>
        <h1>Student Portal</h1>
        <p style={{ color: 'var(--text-secondary)' }}>Manage student records with ease</p>
      </header>
      
      <main>
        <StudentForm onStudentAdded={handleStudentAdded} />
        <StudentList students={students} loading={loading} />
      </main>
    </div>
  );
}

export default App;
