package Lab14;

public class TestRectangle {

	public static void main(String[] args) {
		Rectangle r1 = new Rectangle(4, 40);
		Rectangle r2 = new Rectangle(3.5, 35.0);
		r1.setColor("red");
		r2.setColor("red");
		System.out.println("--First rectangle--");
		System.out.println("height: " + r1.getHeight());
		System.out.println("width: " + r1.getWidth());
		System.out.println("color: " + r1.getColor());
		System.out.println("area: " + r1.getArea());
		System.out.println("Permeter: " + r1.getPerimeter());
		System.out.println();
		System.out.println("--Second rectangle--");
		System.out.println("height: " + r2.getHeight());
		System.out.println("width: " + r2.getWidth());
		System.out.println("color: " + r2.getColor());
		System.out.println("area: " + r2.getArea());
		System.out.println("Permeter: " + r2.getPerimeter());

	}

}
