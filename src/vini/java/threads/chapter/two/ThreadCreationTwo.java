package vini.java.threads.chapter.two;

public class ThreadCreationTwo {

	public static void main(String[] args) {

		MyThread thread = new MyThread();
		thread.start(); //creates a new thread
		//thread.run(); // run in the current thread
	}
	
	private static class MyThread extends Thread {

		public void run() {
			System.out.println("Hello from MyThread class " + this.getName());
		}
	}

}

