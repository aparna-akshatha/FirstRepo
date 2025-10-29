package section3;

public class ThreadSleep {

	public static void main(String[] args) throws InterruptedException {
		char a= 'A';
		char z= 'Z';
		for (int i=a;i<=z;i++) {
			System.out.println(i);
			Thread.sleep(2000);
		}
	}
} 
