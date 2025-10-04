import java.io.Serial;
import java.io.Serializable;

class CircleClass implements Serializable
{
    @Serial
    private static final long serialVersionUID = 1L;

	private PointClass center;
	private int radius;

	public CircleClass(PointClass center, int radius)
	{
		this.center = center;
		this.radius = radius;
		System.out.println("CircleClass: Parameterised constructor called");
	}

    public void setCenter(PointClass center) {
        this.center = center;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public PointClass getCenter() {
        return center;
    }

    public int getRadius() {
        return radius;
    }

    @Override
	public String toString()
	{
		return "CircleClass{" + "center=" + center + ", radius=" + radius + '}';
	}
}
