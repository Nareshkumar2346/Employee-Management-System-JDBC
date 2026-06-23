package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {
	//Store Employee
	public boolean saveEmployee(Employee employee) {
		//
		Connection connection=DBUtil.getConnection();
		String query="insert into employee values(?,?,?)";		
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, employee.getEmpId());
			preparedStatement.setString(2, employee.getEmpName());
			preparedStatement.setString(3, employee.getDesignation());
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}
				
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	
	}
	//update Employee
	public boolean updateEmployee(Employee employee) {
		Connection con=DBUtil.getConnection();
		String query="update employee set empname=?,designation=? where empId=?";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, employee.getEmpId());
			ps.setString(2, employee.getEmpName());
			ps.setString(3, employee.getDesignation());
			int row=ps.executeUpdate();
			if(row>=1) {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return false;
	}
	//delete Employee
	public boolean deleteEmployee(int empId) {
		//
		Connection con=DBUtil.getConnection();
		String query="delete from employee where empId=?";
		try {
			PreparedStatement ps= con.prepareStatement(query);
			ps.setInt(1, empId);
			int row =ps.executeUpdate();
			if(row>0) {
				return true;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return false;
		
	}
	//fetch one employee
	public Employee getEmployee(int empId) {
		Connection con=DBUtil.getConnection();
		String query="select * from employee where empId=?";
		try {
			PreparedStatement ps =con.prepareStatement(query);
			ps.setInt(empId, empId);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				Employee emp=new Employee();
				emp.setEmpId(rs.getInt(1));
				emp.setEmpName(rs.getString(2));
				emp.setDesignation(rs.getString(3));
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
		
	}
	//fetch all employees
	 public ArrayList<Employee> getAllEmployees(){
		Connection con =DBUtil.getConnection();
		String query="select * from employee";
		ArrayList<Employee> al =new ArrayList<Employee>();
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()){
				Employee emp=new Employee();
				emp.setEmpId(rs.getInt(1));
				emp.setEmpName(rs.getString(2));
				emp.setDesignation(rs.getString(3));
				al.add(emp);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
