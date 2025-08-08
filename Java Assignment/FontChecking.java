import java.awt.*;

public class FontChecking {
    public static void main(String[] args) {
        Font f = new Font("TimesRoman", Font.BOLD + Font.ITALIC, 12);
        String name = f.getName();
        int size = f.getSize();
        int style=f.getStyle();
        boolean bold = f.isBold();
        boolean italic = f.isItalic();
        boolean plain = f.isPlain();
        System.out.println("Name: " + name);
        System.out.println("Style: " + style);
        System.out.println("Size: " + size);
        System.out.println("is Bold?:" + bold);
        System.out.println("Is Italic?: " + italic);
        System.out.println("Is Plain?: " + plain);
    }
}