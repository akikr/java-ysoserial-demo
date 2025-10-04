import java.io.Serializable;

public record CircleRecord(PointRecord center, int radius) implements Serializable
{
	public CircleRecord(PointRecord center, int radius)
	{
		this.center = center;
		this.radius = radius;
		System.out.println("CircleRecord: Canonical constructor called");
	}

	@Override
	public String toString()
	{
		return "CircleRecord{" + "center=" + center + ", radius=" + radius + '}';
	}
}
