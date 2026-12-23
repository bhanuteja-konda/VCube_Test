package corejavapractise.basics;

public class BlocksPrac {
	
	int ans=10;
	static int b=20;
	static {
		System.out.println("Static block called !!");
	}
	{
		System.out.println("Instatnce Block Called");
	}
	public static void main(String[] args) {
		BlocksPrac bh = new BlocksPrac();
		System.out.println(b);

		System.out.println(bh.ans);
	}

}
