package Lab14;

public class TestStock {

	public static void main(String[] args) {
		Stock s1 = new Stock("GOOG", " Google Inc.");
		s1.setPreviousClosingPrice(1000);
		s1.setCurrentPrice(2000);
		System.out.printf("--%s--\n", s1.getName());
		System.out.println("Previous closing price: " + s1.getPreviousClosingPrice());
		System.out.println("Current price: " + s1.getCurrentPrice());
		System.out.printf("Price-change percentage: %d%%\n\n", Math.round(s1.changePercent()));

		// Facebook (Meta)
		Stock s2 = new Stock("META", "Meta Platforms Inc.");
		s2.setPreviousClosingPrice(490.25);
		s2.setCurrentPrice(502.60);

		System.out.printf("--%s--\n", s2.getName());
		System.out.println("Previous closing price: " + s2.getPreviousClosingPrice());
		System.out.println("Current price: " + s2.getCurrentPrice());
		System.out.printf("Price-change percentage: %.2f%%\n\n", s2.changePercent());

		// Amazon
		Stock s3 = new Stock("AMZN", "Amazon.com Inc.");
		s3.setPreviousClosingPrice(182.15);
		s3.setCurrentPrice(185.90);

		System.out.printf("--%s--\n", s3.getName());
		System.out.println("Previous closing price: " + s3.getPreviousClosingPrice());
		System.out.println("Current price: " + s3.getCurrentPrice());
		System.out.printf("Price-change percentage: %.2f%%\n", s3.changePercent());
	}

}
