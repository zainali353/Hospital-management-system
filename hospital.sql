CREATE DATABASE Hospital;
USE Hospital;

-- 0. Users table for signup & login
CREATE TABLE Users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    phone varchar(20)
);

-- 1. Patients table
CREATE TABLE Patients (
    PatientID INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(100),
    Gender VARCHAR(10),
    Age INT,
    Address TEXT,
    Contact VARCHAR(20),
    Disease VARCHAR(100),
    PatientType ENUM('Inpatient', 'Outpatient'),
    AdmissionDate DATE,
    DischargeDate DATE
);

-- 2. Doctors table
CREATE TABLE Doctors (
    DoctorID INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(100),
    Specialization VARCHAR(100),
    Contact VARCHAR(20)
);

-- 3. Rooms table
CREATE TABLE Rooms (
    RoomID INT PRIMARY KEY AUTO_INCREMENT,
    RoomNumber VARCHAR(10),
    RoomType ENUM('General', 'Private', 'ICU'),
    IsAvailable BOOLEAN
);

-- 4. InpatientDetails table
CREATE TABLE InpatientDetails (
    InpatientID INT PRIMARY KEY,
    RoomID INT,
    AdditionalNotes TEXT,
    FOREIGN KEY (InpatientID) REFERENCES Patients(PatientID),
    FOREIGN KEY (RoomID) REFERENCES Rooms(RoomID)
);

-- 5. Appointments table
CREATE TABLE Appointments (
    AppointmentID INT PRIMARY KEY AUTO_INCREMENT,
    PatientID INT,
    DoctorID INT,
    AppointmentDate DATE,
    AppointmentTime TIME,
    Status ENUM('Scheduled', 'Completed', 'Cancelled'),
    FOREIGN KEY (PatientID) REFERENCES Patients(PatientID),
    FOREIGN KEY (DoctorID) REFERENCES Doctors(DoctorID)
);

-- 6. MedicalTests table
CREATE TABLE MedicalTests (
    TestID INT PRIMARY KEY AUTO_INCREMENT,
    TestName VARCHAR(100),
    TestType VARCHAR(50),
    TestDate DATE,
    PatientID INT,
    DoctorID INT,
    FOREIGN KEY (PatientID) REFERENCES Patients(PatientID),
    FOREIGN KEY (DoctorID) REFERENCES Doctors(DoctorID)
);

-- 7. LabReports table
CREATE TABLE LabReports (
    ReportID INT PRIMARY KEY AUTO_INCREMENT,
    TestID INT,
    Results TEXT,
    Interpretation TEXT,
    DoctorRemarks TEXT,
    FOREIGN KEY (TestID) REFERENCES MedicalTests(TestID)
);

-- 8. Billing table
CREATE TABLE Billing (
    BillID INT PRIMARY KEY AUTO_INCREMENT,
    PatientID INT,
    TotalAmount DECIMAL(10,2),
    TaxAmount DECIMAL(10,2),
    GrandTotal DECIMAL(10,2),
    PaymentStatus ENUM('Paid', 'Unpaid', 'Partial'),
    BillingDate DATE,
    FOREIGN KEY (PatientID) REFERENCES Patients(PatientID)
);

-- 9. BillItems table
CREATE TABLE BillItems (
    ItemID INT PRIMARY KEY AUTO_INCREMENT,
    BillID INT,
    ItemType ENUM('Doctor Fee', 'Room Charge', 'Test Charge', 'Medication'),
    Description TEXT,
    Amount DECIMAL(10,2),
    FOREIGN KEY (BillID) REFERENCES Billing(BillID)
);
