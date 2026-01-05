public class DataTypeRange {
    public static void main(String[] args) {

        System.out.println("byte  : " + Byte.BYTES + " bytes | Range: "
                + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);

        System.out.println("short : " + Short.BYTES + " bytes | Range: "
                + Short.MIN_VALUE + " to " + Short.MAX_VALUE);

        System.out.println("int   : " + Integer.BYTES + " bytes | Range: "
                + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);

        System.out.println("long  : " + Long.BYTES + " bytes | Range: "
                + Long.MIN_VALUE + " to " + Long.MAX_VALUE);

        System.out.println("float : " + Float.BYTES + " bytes | Range: "
                + Float.MIN_VALUE + " to " + Float.MAX_VALUE);

        System.out.println("double: " + Double.BYTES + " bytes | Range: "
                + Double.MIN_VALUE + " to " + Double.MAX_VALUE);

        System.out.println("char  : " + Character.BYTES + " bytes | Range: "
                + (int) Character.MIN_VALUE + " to " + (int) Character.MAX_VALUE);
    }
}
