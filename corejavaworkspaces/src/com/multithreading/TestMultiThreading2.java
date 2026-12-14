package com.multithreading;

class Resource1 {
	int count = 0;
}

class Thread1 implements Runnable {
	Resource1 r;

	Thread1(Resource1 r) {
		this.r = r;
	}

	@Override
	public void run() {
		for (int i = 0; i <= 1000; i++) {
			r.count++;
		}
		try {
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

class Thread2 implements Runnable {
	Resource1 r;

	Thread2(Resource1 r) {

	}

	@Override
	public void run() {
		for (int i = 0; i <= 1000; i++) {
			r.count++;
		}
		try {
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

public class TestMultiThreading2 {

	public static void main(String[] args) {
		Resource1 r = new Resource1();
		Thread1 t1 = new Thread1(r);
		Thread2 t2 = new Thread2(r);
		Thread t = new Thread(t1);
		Thread t3 = new Thread(t2);
		t.start();
		t3.start();
	}

}
