package section3;

import java.io.File;
import java.io.IOException;

public class CreateFile {

	public static void main(String[] args) {
		File f = new File("C:\\Users\\lavis\\Desktop\\Qspiders\\java.pdf");
		try {
			f.createNewFile();
			System.out.println("file created successfully");
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
