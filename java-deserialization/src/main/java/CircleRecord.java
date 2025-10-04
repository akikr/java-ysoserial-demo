import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

record CircleRecord(PointRecord center, int radius) implements Serializable {

//    public CircleRecord {
//        System.out.println("CircleRecord: Compact constructor called");
//        if (radius <= 0) {
//            throw new IllegalArgumentException("Radius must be positive");
//        }
//    }

    public CircleRecord(PointRecord center, int radius) {
        this.center = center;
        this.radius = radius;
        System.out.println("CircleRecord: Canonical constructor called");
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
    }

    @Override
    public String toString() {
        return "CircleRecord{" + "center=" + center + ", radius=" + radius + '}';
    }

//	private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException
//	{
//		throw new IOException("Deserialization Not supported yet!!");
//	}
}
