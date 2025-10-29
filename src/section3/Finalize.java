package section3;

public class Finalize {
	
	@Override
	public void finalize() {
		System.out.println("all unused connections to this object are closed");
	}

	public static void main(String[] args) {
		Finalize f1 = new Finalize();
		f1=null;
		System.gc();
	}
}
