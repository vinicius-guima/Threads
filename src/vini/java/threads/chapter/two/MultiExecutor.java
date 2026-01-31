package vini.java.threads.chapter.two;

import java.util.Arrays;
import java.util.List;

public class MultiExecutor {

	public static void main(String[] args) {
		List<Runnable> list = Arrays.asList(new MyRunnable("UM"), new MyRunnable("dois"), new MyRunnable("tres"));

		MultiExecutor executor = new MultiExecutor(list);
		executor.executeAll();

	}

	private static class MyRunnable implements Runnable {

		private String name;

		MyRunnable(String name) {
			this.name = name;
		}

		@Override
		public void run() {
			System.out.println("Executing " + name);
		}
	}

	private List<Runnable> tasks;

	public MultiExecutor(List<Runnable> tasks) {
		this.tasks = tasks;
	}

	/**
	 * Starts and executes all the tasks concurrently
	 */
	public void executeAll() {
		for (Runnable r : tasks) {
			Thread t = new Thread(r);
			t.start();
		}
	}
}
