package section3;

public class ProjectExample {

	public static void projectManager() throws Exception{
			srDev();
		}
	public static void srDev() throws Exception{
		fresher();
	}
	public static void fresher() throws Exception{
		}
	public static void main(String[] args)
	{
		try {
			projectManager();
			}catch(Exception e) {
				e.printStackTrace();
			}
		System.out.println("nothing");
	}
	}
