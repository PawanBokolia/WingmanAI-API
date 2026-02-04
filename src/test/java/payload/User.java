package payload;

public class User {

	
	private String email;
	private String full_name;
	private String password;
	private String role;
	private String status;
	
	
	public String getEmail() 
	{
		return email;
	}
	public void setEmail(String email) 
	{
		this.email = email;
	}
	
	public String getFull_name()
	{
		return full_name;
	}
	
	public void setFull_name(String full_name) 
	{
		this.full_name = full_name;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) 
	{
		this.password = password;
	}
	
	public String getRole() 
	{
		return role;
	}
	
	public void setRole(String role)
	{
		this.role = role;
	}
	
	public String getStatus() 
	{
		return status;
	}
	public void setStatus(String status)
	{
		this.status = status;
	}
	
	

}
