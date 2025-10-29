package section3;

public class FileUploader {
		
	public void uploadFile(int fileSize) throws FileSizeExceededException {
		if(fileSize<=10)
		{
			System.out.println("File uploaded successfully!");
		}
		else
			throw new FileSizeExceededException("File size exceeds limit!");
		}
}
