package yincana;

public class prodNumPrimos100200 {
	public static void main(String[] args) {
		long count=1;
		for(int i=100; i<=200; i++) {
			if (i%3==0 && i%5==0) {
				count=count*i;
			}
		}
		System.out.println(count);
	}

}
