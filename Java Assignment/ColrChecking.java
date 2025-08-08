import java.awt.*;

public class ColrChecking {
 public static void main(String[] args) {
 float hsb[]=Color.RGBtoHSB(193,255,183, null);
 System.out.println("Hue is:"+hsb[0]);
 System.out.println("Saturation is:"+hsb[1]);
 System.out.println("Brightness is:"+hsb[2]);
 }
}