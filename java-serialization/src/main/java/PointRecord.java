import java.io.Serializable;

record PointRecord(int x, int y) implements Serializable
{
	public PointRecord(int x, int y)
	{
		this.x = x;
		this.y = y;
		System.out.println("PointRecord: Canonical constructor called");
	}

	public PointRecord withX(int newX)
	{
		return new PointRecord(newX, this.y);
	}

	public PointRecord withY(int newY)
	{
		return new PointRecord(this.x, newY);
	}

	@Override
	public String toString()
	{
		return "PointRecord{" + "x=" + x + ", y=" + y + '}';
	}
}
