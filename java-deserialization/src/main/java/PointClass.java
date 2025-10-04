import java.io.Serial;
import java.io.Serializable;

public class PointClass implements Serializable
{
    @Serial
    private static final long serialVersionUID = 1L;

	private int x;
	private int y;

	public PointClass(int x, int y)
	{
		this.x = x;
		this.y = y;
		System.out.println("PointClass: Parameterised constructor called");
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Coordinates must be non-negative");
        }
	}

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
	public String toString()
	{
		return "PointClass{" + "x=" + x + ", y=" + y + '}';
	}
}
