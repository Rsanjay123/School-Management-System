CREATE TABLE students (
  id BIGSERIAL PRIMARY KEY,
  first_name VARCHAR(255) NOT NULL,
  last_name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  date_of_birth DATE,
  phone_number VARCHAR(255),
  address VARCHAR(1000)
);

CREATE TABLE teacher (
  id BIGSERIAL PRIMARY KEY,
  first_name VARCHAR(255) NOT NULL,
  last_name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  date_of_birth DATE,
  phone_number VARCHAR(255),
  address VARCHAR(1000),
  years_of_experience INTEGER,
  additional_responsibilities VARCHAR(255)
);

CREATE TABLE teacher_subjects (
  teacher_id BIGINT NOT NULL,
  subject VARCHAR(255),
  CONSTRAINT fk_teacher_subjects_teacher
    FOREIGN KEY (teacher_id) REFERENCES teacher(id) ON DELETE CASCADE
);

CREATE INDEX idx_students_last_name ON students(last_name);
CREATE INDEX idx_students_first_name ON students(first_name);
CREATE INDEX idx_teacher_last_name ON teacher(last_name);
CREATE INDEX idx_teacher_first_name ON teacher(first_name);
CREATE INDEX idx_teacher_subjects_teacher_id ON teacher_subjects(teacher_id);
