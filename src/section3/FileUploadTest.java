package section3;

public class FileUploadTest {

	public static void main(String[] args) {
		FileUploader fu = new FileUploader();
		
		try {
			fu.uploadFile(2);    //works
			fu.uploadFile(12);   //exception
		}catch(FileSizeExceededException e) {
			System.out.println("Upload Failed: " +e.getMessage());
		}
		System.out.println("Program Complete");
	}

}
