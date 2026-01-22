package org.example;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.*;

public class EmployeeDAO {
        public void insert( Employee emp) throws SQLException {
            String sql = "insert into details(emp_id,emp_name,dept,salary,city) values(?,?,?,?,?)";
            Connection con = DBConnection.getConnection();
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1,emp.emp_id);
            st.setString(2,emp.emp_name);
            st.setString(3,emp.dept);
            st.setInt(4,emp.salary);
            st.setString(5,emp.city);
            st.execute();
            System.out.println("inserted");
            con.close();
        }
        public void display() throws SQLException {
            String sql = "select * from details";
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            System.out.println("Emp_Id Emp_Name Dept Salary City");
            System.out.println("----------------------");
            while (rs.next()) {
                System.out.print(rs.getInt(1)+" ");
                System.out.print(rs.getString(2)+" ");
                System.out.print(rs.getString(3)+" ");
                System.out.print(rs.getInt(4)+" ");
                System.out.println();
            }
            con.close();

        }
        public void update(int id,String name) throws SQLException {
            String sql = "update student set name = ? where id = ?";
            Connection con = DBConnection.getConnection();
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1,name);
            st.setInt(2,id);
            int row = st.executeUpdate();
            if(row>=1){
                System.out.println("Updated");
            }
            else{
                System.out.println("No such record is found");
            }

            con.close();
        }
        public void delete(int id) throws SQLException {
            String sql = "delete from student where id=?";
            Connection con = DBConnection.getConnection();
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1,id);
            int row = st.executeUpdate();
            if(row>=1)
                System.out.println("deleted!!");
            else
                System.out.println("No such record found!!");
            con.close();
        }
    }

