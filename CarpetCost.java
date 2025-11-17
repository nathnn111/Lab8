/**
 * Write a description of class CarpetCost here.
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version (v1.0)
 * @since 11/15/2025
 */
public class CarpetCost {
    private RoomSize size;
    private double costPerSqFt;
    /**
     * Constructor
     * @param area - RoomSize describing the room
     * @param cost - cost per square foot of the carpet
     */
    public CarpetCost(RoomSize area, double cost) {
        this.size = new RoomSize(area); 
        this.costPerSqFt = cost;
    }

    /**
     * getCost method
     * @return total cost of the carpet
     */
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    /**
     * toString method
     * @return describes the room, cost per sq ft, and total cost
     */
    @Override
    public String toString() {
        String str = size + 
                     "\nThe cost per sq ft is: " + String.format("$%,.2f", costPerSqFt) +
                     "\nThe total cost is: " + String.format("$%,.2f", getCost());
        return str;
    }
}
