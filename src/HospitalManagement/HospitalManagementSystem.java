package HospitalManagement;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a general person in the hospital system.
 */
class Person {
    String personID;
    String name;
    int age;
    String gender;
    String address;
    String contactDetails;

    /**
     * View personal details of the person.
     */
    void viewPersonalDetails() {
        System.out.println("ID: " + personID + ", Name: " + name + ", Age: " + age + ", Gender: " + gender +
                ", Address: " + address + ", Contact: " + contactDetails);
    }
}

/**
 * Represents a patient in the hospital.
 */
class Patient extends Person {
    String patientID;
    List<Appointment> appointments = new ArrayList<>();

    /**
     * Book an appointment with a doctor.
     */
    void bookAppointment(Appointment appointment) {
        appointments.add(appointment);
        System.out.println(name + " booked an appointment on " + appointment.appointmentDate + " at " + appointment.appointmentTime);
    }
}

/**
 * Represents a doctor in the hospital.
 */
class Doctor extends Person {
    String doctorID;
    String department;

    /**
     * See patient details.
     */
    void seePatientDetails(Patient patient) {
        patient.viewPersonalDetails();
    }

    /**
     * Prescribe treatment to a patient.
     */
    void prescribeTreatment(Patient patient, Treatment treatment) {
        System.out.println("Doctor " + name + " prescribes " + treatment.type + " to " + patient.name);
    }
}

/**
 * Represents an appointment between a patient and a doctor.
 */
class Appointment {
    String appointmentID;
    String appointmentDate;
    String appointmentTime;
    Patient patient;
    Doctor doctor;

    /**
     * Reschedule the appointment.
     */
    void rescheduleAppointment(String newDate, String newTime) {
        appointmentDate = newDate;
        appointmentTime = newTime;
    }

    /**
     * Cancel the appointment.
     */
    void cancelAppointment() {
        patient.appointments.remove(this);
    }

    /**
     * View appointment details.
     */
    void viewAppointmentDetails() {
        System.out.println("Appointment ID: " + appointmentID + ", Date: " + appointmentDate + ", Time: " + appointmentTime +
                ", Patient: " + patient.name + ", Doctor: " + doctor.name);
    }
}

/**
 * Represents a treatment prescribed to a patient.
 */
class Treatment {
    String treatmentID;
    String type;
    String description;

    /**
     * Update the treatment description.
     */
    void updateDescription(String newDescription) {
        description = newDescription;
    }

    /**
     * View treatment details.
     */
    void viewTreatmentDetails() {
        System.out.println("Treatment ID: " + treatmentID + ", Type: " + type + ", Description: " + description);
    }
}

/**
 * Main class to test the hospital management system.
 */
public class HospitalManagementSystem {
    public static void main(String[] args) {
        Patient p1 = new Patient();
        p1.name = "Ramesh";
        p1.patientID = "P001";

        Doctor d1 = new Doctor();
        d1.name = "Dr. Sharma";
        d1.doctorID = "D001";

        Treatment t1 = new Treatment();
        t1.type = "Medicine";
        t1.description = "Painkiller";

        Appointment a1 = new Appointment();
        a1.appointmentID = "A001";
        a1.appointmentDate = "2026-01-05";
        a1.appointmentTime = "10:00 AM";
        a1.patient = p1;
        a1.doctor = d1;

        p1.bookAppointment(a1);
        d1.seePatientDetails(p1);
        d1.prescribeTreatment(p1, t1);
        a1.viewAppointmentDetails();
        t1.viewTreatmentDetails();
    }
}
