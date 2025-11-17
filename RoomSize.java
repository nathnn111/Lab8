
/**
 * Write a description of class CarpetCost here.
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version (v1.0)
 * @since 11/15/2025
 */
public class RoomSize {
    private String name;
    private double length;
    private double width;

    /**
     * constructors
     * @param - inName name of room
     * @param - inLength name of lenght
     * @param - inWidth name of width
     */

    public RoomSize(String inName, double inLength, double inWidth) {
        name = inName;
        length = inLength;
        width = inWidth;
    }

    /**
     * copy constructor
     * @param object2, RoomSize to copy
     */
    public RoomSize(RoomSize object2){
        this.name = object2.name;
        this.length = object2.length;
        this.width = object2.width;
    }

    /**
     * getArea method
     * @return - The area of room (l * w)
     */
    public double getArea() {
        return length * width;
    }

    /**
     * toString method
     * @return - desrcibes the rooms attributes
     */
    @Override
    public String toString() {
        String str = "Room name: " + name +
            "\nLength: " + length +
            "\nWidth: " + width +
            "\nArea: " + String.format("%,.2f", getArea());
        return str;
    }
}
