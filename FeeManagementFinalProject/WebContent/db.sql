CREATE TABLE fee_student (
    rollno INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    sex VARCHAR(10),
    course VARCHAR(50),
    fee INT,
    paid INT,
    due INT,
    address VARCHAR(255),
    contact VARCHAR(15)
);
/

CREATE TABLE fee_accountant (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100),
    address VARCHAR(255),
    contact VARCHAR(15)
);
/