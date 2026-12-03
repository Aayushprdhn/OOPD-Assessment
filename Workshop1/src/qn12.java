
public class qn12 {
    private double width;
    private double height;

    
    public qn12(double width, double height) {
        this.width = width;
        this.height = height;
    }

   
    @Override
    public String toString() {
        return "Rectangle [width=" + width + ", height=" + height + "]";
    }

    // Optional: Main method to test the class
    public static void main(String[] args) {
        qn12 rect = new qn12(5.0, 10.0);
        System.out.println(rect);
    }
}
