package com.multithreading;

class SharedResource {
	int i = 1;
	boolean status = false;

	synchronized void put(int i) throws InterruptedException {
		while (status) {
			wait();
		}
		this.i = i;
		System.out.println("PUT : " + i);
		status = true;
		notify();
	}

	synchronized void get() throws InterruptedException {
		while (!status) {
			wait();
		}
		i--;
		System.out.println("GET : " + i);
		status = false;
		notify();
	}
}

class Producer2 implements Runnable {
	SharedResource sr;

	public Producer2(SharedResource sr) {
		this.sr = sr;
		Thread t = new Thread(this, "Producer2");
		t.start();
	}

	@Override
	public void run() {
		int i = 0;
		while (true) {
			try {
				sr.put(i++);
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}

class Consumer2 implements Runnable {
	SharedResource sr;

	Consumer2(SharedResource sr) {
		this.sr = sr;
		Thread t = new Thread(this, "Consumer2");
		t.start();
	}

	@Override
	public void run() {
		while (true) {
			try {
				sr.get();
				Thread.sleep(1000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

}

public class ProdConsMult02 {

	public static void main(String[] args) {
		SharedResource sr = new SharedResource();
		Producer2 p = new Producer2(sr);
		Consumer2 c = new Consumer2(sr);
	}

}
