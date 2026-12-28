package business;

import java.time.LocalDateTime;

public class ClinicAppointment {
    private int appointmentId;
    private String patientName;
    private String doctorName;
    private LocalDateTime appointmentTime;
    private LocalDateTime bookingDate;
    private int durationMinutes;
    private String status;
    public ClinicAppointment(){

    }
    public ClinicAppointment(int appointmentId,String patientName,String doctorName,
                             LocalDateTime appointmentTime, LocalDateTime bookingDate,int durationMinutes,
                             String status){
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.appointmentTime = appointmentTime;
        this.bookingDate = bookingDate;
        this.durationMinutes = durationMinutes;
        this.status = status;

    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString(){
        return appointmentId + " | " + patientName + " | " + doctorName + " | " + appointmentTime + " | " + bookingDate  + " | " +durationMinutes + " | " + status ;
    }
}
