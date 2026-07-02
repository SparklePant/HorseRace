// package application;

public class TimeTest1 {
	public static void main(String[] args) {
		long startTime = System.currentTimeMillis();
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		long stopTime = System.currentTimeMillis();
		long elapseTime = stopTime - startTime;
		System.out.println("Total time = " + elapseTime + " ms (" + (elapseTime / 1000.0) + " s)");
	}
}

