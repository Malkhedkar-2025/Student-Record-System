import React from 'react';

const StudentList = ({ students, loading }) => {
  if (loading) {
    return <div className="loader"></div>;
  }

  if (students.length === 0) {
    return <div className="empty-state">No student records found. Add one above!</div>;
  }

  return (
    <div className="students-grid">
      {students.map((student) => (
        <div key={student.id} className="glass-card student-card">
          <div className="student-avatar">
            {student.name.charAt(0).toUpperCase()}
          </div>
          <h3 className="student-name">{student.name}</h3>
          <p className="student-age">{student.age} years old</p>
        </div>
      ))}
    </div>
  );
};

export default StudentList;
