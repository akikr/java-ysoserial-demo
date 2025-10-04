import java.io.Serializable;

record PointRecord(int x, int y) implements Serializable
{
//    public PointRecord {
//        System.out.println("PointRecord: Compact constructor called");
//        if (x < 0 || y < 0) {
//            throw new IllegalArgumentException("Coordinates must be non-negative");
//        }
//    }

    public PointRecord(int x, int y)
	{
		this.x = x;
		this.y = y;
		System.out.println("PointRecord: Canonical constructor called");
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Coordinates must be non-negative");
        }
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
