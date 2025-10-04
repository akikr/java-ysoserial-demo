import java.io.IOException;
import java.io.ObjectInputStream;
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
        System.out.println("CircleClass: Parameterised constructor called");
        if (radius <=0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.center = center;
        this.radius = radius;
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

//	@Serial
//    private final void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException
//	{
//		throw new IOException("Deserialization Not supported yet for CircleClass!!");
//	}
}
