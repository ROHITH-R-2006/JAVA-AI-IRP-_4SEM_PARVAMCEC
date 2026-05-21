package com.example.dao;

import com.example.model.MedicalRecord;
import com.example.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Medical Record operations
 */
public class MedicalRecordDAO {
    
    public boolean addMedicalRecord(MedicalRecord record) {
        String sql = "INSERT INTO medical_records (patient_id, doctor_id, appointment_id, " +
                     "diagnosis, prescription, test_results, notes) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, record.getPatientId());
            pstmt.setInt(2, record.getDoctorId());
            if (record.getAppointmentId() != null) {
                pstmt.setInt(3, record.getAppointmentId());
            } else {
                pstmt.setNull(3, Types.INTEGER);
            }
            pstmt.setString(4, record.getDiagnosis());
            pstmt.setString(5, record.getPrescription());
            pstmt.setString(6, record.getTestResults());
            pstmt.setString(7, record.getNotes());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public MedicalRecord getMedicalRecordById(int recordId) {
        String sql = "SELECT mr.*, p.first_name as p_first, p.last_name as p_last, " +
                     "d.first_name as d_first, d.last_name as d_last " +
                     "FROM medical_records mr " +
                     "JOIN patients p ON mr.patient_id = p.patient_id " +
                     "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                     "WHERE mr.record_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, recordId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractMedicalRecordFromResultSet(rs);
            }
            
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<MedicalRecord> getAllMedicalRecords() {
        List<MedicalRecord> records = new ArrayList<>();
        String sql = "SELECT mr.*, p.first_name as p_first, p.last_name as p_last, " +
                     "d.first_name as d_first, d.last_name as d_last " +
                     "FROM medical_records mr " +
                     "JOIN patients p ON mr.patient_id = p.patient_id " +
                     "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                     "ORDER BY mr.record_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                records.add(extractMedicalRecordFromResultSet(rs));
            }
            
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return records;
    }
    
    public List<MedicalRecord> getMedicalRecordsByPatient(int patientId) {
        List<MedicalRecord> records = new ArrayList<>();
        String sql = "SELECT mr.*, p.first_name as p_first, p.last_name as p_last, " +
                     "d.first_name as d_first, d.last_name as d_last " +
                     "FROM medical_records mr " +
                     "JOIN patients p ON mr.patient_id = p.patient_id " +
                     "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                     "WHERE mr.patient_id = ? " +
                     "ORDER BY mr.record_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, patientId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                records.add(extractMedicalRecordFromResultSet(rs));
            }
            
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return records;
    }
    
    public boolean updateMedicalRecord(MedicalRecord record) {
        String sql = "UPDATE medical_records SET diagnosis = ?, prescription = ?, " +
                     "test_results = ?, notes = ? WHERE record_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, record.getDiagnosis());
            pstmt.setString(2, record.getPrescription());
            pstmt.setString(3, record.getTestResults());
            pstmt.setString(4, record.getNotes());
            pstmt.setInt(5, record.getRecordId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteMedicalRecord(int recordId) {
        String sql = "DELETE FROM medical_records WHERE record_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, recordId);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private MedicalRecord extractMedicalRecordFromResultSet(ResultSet rs) throws SQLException {
        MedicalRecord record = new MedicalRecord();
        record.setRecordId(rs.getInt("record_id"));
        record.setPatientId(rs.getInt("patient_id"));
        record.setDoctorId(rs.getInt("doctor_id"));
        record.setAppointmentId(rs.getObject("appointment_id") != null ? rs.getInt("appointment_id") : null);
        record.setDiagnosis(rs.getString("diagnosis"));
        record.setPrescription(rs.getString("prescription"));
        record.setTestResults(rs.getString("test_results"));
        record.setNotes(rs.getString("notes"));
        record.setRecordDate(rs.getTimestamp("record_date"));
        
        record.setPatientName(rs.getString("p_first") + " " + rs.getString("p_last"));
        record.setDoctorName("Dr. " + rs.getString("d_first") + " " + rs.getString("d_last"));
        
        return record;
    }
}
