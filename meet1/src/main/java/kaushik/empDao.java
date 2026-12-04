
package kaushik;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.practice3.Emp1;


public class empDao {

	// SQL Connection
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "System@123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found", e);
        }

        return DriverManager.getConnection(url, username, password);
    }

    
    
//    Insert Data record to save
    public static int save(emp e) {
        String sql = "INSERT INTO emp1(name,email,gender,country) "
                   + "VALUES(?,?,?,?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getGender());
            ps.setString(4, e.getCountry());

            return ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
            return 0;
        }
    }
    
    
//    View Data
    public static List<emp> getAllEmployee(){
		List<emp> list=new ArrayList<emp>();
		
		try {
			Connection con=getConnection();
			
			PreparedStatement ps=con.prepareStatement("SELECT * FROM emp1");
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				emp e = new emp();
				e.setId(rs.getInt(1));
				e.setName(rs.getString(2));
				e.setEmail(rs.getString(3));
				e.setGender(rs.getString(4));
				e.setCountry(rs.getString(5));
				list.add(e);
				
			}
			
		}
		catch (Exception ex) {
			System.out.print(ex);
			
		}
		return list;
	}
    
    
    // delete
	public static int delete(int id) {
		int status=0;
		
		try {
			Connection con=getConnection();
			
			PreparedStatement ps=con.prepareStatement("DELETE from emp1 where id=?");
			ps.setInt(1,id);
			
			status =ps.executeUpdate();
			
			con.close();
		}
		catch (Exception ex) {
			System.out.println(ex);
		}
		return status;
	}
	
	
	public static emp getEmployeeById(int id) {
		emp e =new emp();
		
		try {
			Connection con=getConnection();
			
			PreparedStatement ps=con.prepareStatement("SELECT * FROM emp1 where id=?");
			ps.setInt(1,id);
			
			ResultSet rs=ps.executeQuery();
			if(rs.next()){
				e.setId(rs.getInt(1));
				e.setName(rs.getString(2));
				e.setEmail(rs.getString(3));
				e.setGender(rs.getString(4));
				e.setCountry(rs.getString(5));
			}
			con.close();
		}
		catch (Exception ex) {
			System.out.print(ex);
		}
		return e;
		
	}
	
	
	public static int update(emp e) {
		int status=0;
		
		try {
			Connection con=getConnection();
			
			PreparedStatement ps=con.prepareStatement("UPDATE emp1 set name=?,email=?,gender=?,country=? where id=?");
			ps.setString(1,e.getName());
			ps.setString(2,e.getEmail());
			ps.setString(3,e.getGender());
			ps.setString(4,e.getCountry());
			ps.setInt(5,e.getId());
			
			status =ps.executeUpdate();
			
			con.close();
		}
		catch (Exception ex) {
			System.out.println(ex);
		}
		return status;
	}
	
}
