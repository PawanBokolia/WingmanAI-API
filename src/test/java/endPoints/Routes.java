package endPoints;

public class Routes {

	
	static String baseURL = "https://api.wingman.softdemonew.info/";
	
	static String auth_URL = baseURL+"api/v1/auth/login";
	
	
	static String post_URL = baseURL +"api/v1/users";
	static String get_URL = baseURL +"api/v1/users/{user_id}";
	static String update_URL = baseURL +"api/v1/users/{user_id}";
	static String delete_URL = baseURL +"api/v1/users/{user_id}";
	static String UserList_URL = baseURL+"api/v1/users/active/list";
	
}
