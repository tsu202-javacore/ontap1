import java.sql.*;

public class StudentDao {
    public void get_all_student() {
        Connection con = ConnectionDB.openConnection();
        String sql = "{CALL get_all_student()}";
        ResultSet rs = null;
        try {
            CallableStatement call = con.prepareCall(sql);
            rs = call.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("student_id") + " | " + rs.getString("full_name"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(con);
        }
    }

    public void create_student(String new_name,String new_date,String new_email,String new_add,String new_major,double new_gpa) {
        Connection con = ConnectionDB.openConnection();
        String sql = "{call create_student(?, ?, ?, ?, ?, ?)}";
        try {
            CallableStatement call = con.prepareCall(sql);
            call.setString(1, new_name);
            call.setDate(2, Date.valueOf(new_date));
            call.setString(3, new_email);
            call.setString(4, new_add);
            call.setString(5, new_major);
            call.setDouble(6, new_gpa);
            call.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(con);
        }
    }

    public void get_student(int id_search) {
        Connection con = ConnectionDB.openConnection();
        String sql = "{call get_student_for_id(?)}";
        ResultSet rs = null;
        try {
            CallableStatement call = con.prepareCall(sql);
            call.setInt(1, id_search);
            rs = call.executeQuery();
            // --- XỬ LÝ TÌM KHÔNG CÓ ---
            boolean found = false;
            while (rs.next()) {
                found = true; // Đã tìm thấy ít nhất 1 dòng
                System.out.println("Kết quả: " + rs.getInt("student_id") + " | " + rs.getString("full_name"));
            }

            if (!found) {
                System.out.println("Không tìm thấy sinh viên nào với ID: " + id_search);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(con);
        }
    }


    public void update_student(int id, String name, String dob, String email, String addr, String mj, double gpa) {
        Connection con = ConnectionDB.openConnection();
        String sql = "{call update_student(?, ?, ?, ?, ?, ?, ?)}";
        CallableStatement call = null;
        try {
            call = con.prepareCall(sql);
            call.setInt(1, id);
            call.setString(2, name);
            call.setDate(3, Date.valueOf(dob.replace("/", "-")));
            call.setString(4, email);
            call.setString(5, addr);
            call.setString(6, mj);
            call.setDouble(7, gpa);
            int rows = call.executeUpdate();
            System.out.println(rows > 0 ? "Cập nhật thành công!" : "Không tìm thấy ID để cập nhật.");
        } catch (SQLException e) { throw new RuntimeException(e); }
        finally { try { if (call != null) call.close(); } catch (SQLException e) {} ConnectionDB.closeConnection(con); }
    }

    public void delete_student(int id) {
        Connection con = ConnectionDB.openConnection();
        String sql = "{call delete_student(?)}";
        CallableStatement call = null;
        try {
            call = con.prepareCall(sql);
            call.setInt(1, id);
            int rows = call.executeUpdate();
            System.out.println(rows > 0 ? "Xóa thành công!" : "Không tìm thấy ID để xóa.");
        } catch (SQLException e) { throw new RuntimeException(e); }
        finally { try { if (call != null) call.close(); } catch (SQLException e) {} ConnectionDB.closeConnection(con); }
    }

    public void search_by_name(String name) {
        Connection con = ConnectionDB.openConnection();
        String sql = "{call search_student_by_name(?)}";
        CallableStatement call = null; ResultSet rs = null;
        try {
            call = con.prepareCall(sql);
            call.setString(1, name);
            rs = call.executeQuery();
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(rs.getInt("student_id") + " | " + rs.getString("full_name"));
            }
            if (!found) System.out.println("Không tìm thấy sinh viên nào!");
        } catch (SQLException e) { throw new RuntimeException(e); }
        finally { try { if (rs != null) rs.close(); if (call != null) call.close(); } catch (SQLException e) {} ConnectionDB.closeConnection(con); }
    }

}
