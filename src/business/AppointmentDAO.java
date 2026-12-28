package business;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {
    private  ClinicAppointment mapRow(ResultSet rs) throws SQLException{
        return new ClinicAppointment(
          rs.getInt("appointment_id"),
                rs.getString("patient_name"),
                rs.getString("doctor_name"),
                rs.getTimestamp("appointment_time").toLocalDateTime(),
                rs.getTimestamp("booking_date").toLocalDateTime(),
                rs.getInt("duration_minutes"),
                rs.getString("status")
        );
    }
    //show
    public List<ClinicAppointment> getAll(){
        List<ClinicAppointment> list = new ArrayList<>();
        String sql = "{CALL p_get_all_appointments()}";
        try (Connection conn = DBConnection.getConnection();
             CallableStatement cs = conn.prepareCall(sql);
             ResultSet rs = cs.executeQuery()){
            while (rs.next()){
                list.add(mapRow(rs));
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return list;
    }
    //them
    public void insert(ClinicAppointment a){
        String sql = "{CALL p_insert_appointments(?,?,?,?,?,?)}";
        try (Connection conn = DBConnection.getConnection();
        CallableStatement cs = conn.prepareCall(sql)) {
            cs.setString(1,a.getPatientName());
            cs.setString(2,a.getDoctorName());
            cs.setTimestamp(3, Timestamp.valueOf(a.getAppointmentTime()));
            cs.setTimestamp(4,Timestamp.valueOf(a.getBookingDate()));
            cs.setInt(5,a.getDurationMinutes());
            cs.setString(6,a.getStatus());
            cs.execute();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
    public void update(ClinicAppointment a){
        String sql="{CALL p_update_appointment(?,?,?,?,?,?,?)}";
        try (Connection conn = DBConnection.getConnection();
        CallableStatement cs = conn.prepareCall(sql)){
            cs.setInt(1,a.getAppointmentId());
            cs.setString(2,a.getPatientName());
            cs.setString(3,a.getDoctorName());
            cs.setTimestamp(4,Timestamp.valueOf(a.getAppointmentTime()));
            cs.setTimestamp(5,Timestamp.valueOf(a.getBookingDate()));
            cs.setInt(6,a.getDurationMinutes());
            cs.setString(7,a.getStatus());
            cs.execute();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
    public void delete(int appointmentId){
        String sql = "{CALL p_delete_appointment(?)}";
        try (Connection conn = DBConnection.getConnection();
        CallableStatement cs = conn.prepareCall(sql)){
            cs.setInt(1,appointmentId);
            cs.execute();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
    public List<ClinicAppointment> findByPatientName(String patientName){
        List<ClinicAppointment> list = new ArrayList<>();
        String sql = "{CALL p_search_appointment_by_patient_name(?)}";
        try (Connection conn = DBConnection.getConnection();
        CallableStatement cs = conn.prepareCall(sql)){
            cs.setString(1,patientName);
            try (ResultSet rs= cs.executeQuery()){
                while (rs.next()){
                    list.add(mapRow(rs));
                }

            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return list;
    }
    public List<ClinicAppointment> findByDoctorName(String doctorName){
        List<ClinicAppointment> list = new ArrayList<>();
        String sql = "{CALL p_search_appointment_by_doctor_name(?)}";
        try (Connection conn = DBConnection.getConnection();
             CallableStatement cs = conn.prepareCall(sql)){
            cs.setString(1,doctorName);
            try (ResultSet rs= cs.executeQuery()){
                while (rs.next()){
                    list.add(mapRow(rs));
                }

            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return list;
    }










}
