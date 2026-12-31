import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.Color;
import java.util.Scanner;

public class ImageEditor {
    public static void main (String[] args){
        
        Scanner sc = new Scanner(System.in);
        BufferedImage image = null;

        while (image == null) {     // Ask for an image until one loads successfully
            System.out.println("1. Rectangular  2. Square  3. 1x1  4. Black ");
            System.out.println("5. White  6. Large  7. Wrong path  8. Enter your own path");
            System.out.print("Choose an image: ");
            int pick = readInt(sc);

            String path;
            if (pick == 1) {
                path = "rectangle.jpg";
            } 
            
            else if (pick == 2) {
                path = "square.jpg";
            
            } 

            else if (pick == 3) {
                path = "1x1.jpg";
            
            } 
            
            else if (pick == 4) {
                path = "black.png";
            } 

            else if (pick == 5) {
                path = "white.png";
            
            } 
            
            else if (pick == 6) {
                path = "large.jpg";
            } 
            
            else if (pick == 7) {
                path = "missing.jpg";
            } 

            else if (pick == 8) {
                System.out.print("Enter the image path: ");
                sc.nextLine();   // clears the leftover Enter
                path = sc.nextLine().trim().replace("\"", "");
            }
            
            else {
                System.out.println("Invalid choice");
                continue;
            }
            
            image = loadImage(path);
        }


        while (true) {   // Show the menu repeatedly until the user chooses Exit
            System.out.println("1. Convert to Grayscale");
            System.out.println("2. Rotate 90 Clockwise");
            System.out.println("3. Rotate 90 Anti-clockwise");
            System.out.println("4. Adjust Brightness");
            System.out.println("5. Flip Image");
            System.out.println("6. Blur Image");
            System.out.println("7. Crop Image");
            System.out.println("8. Boundary Detection");
            System.out.println("9. Invert Colors");
            System.out.println("10. Custom Filter");
            System.out.println("11. Show Image Size");
            System.out.println("12. Save Image");
            System.out.println("13. Exit");
            System.out.print("Enter your choice: ");
            int choice = readInt(sc);

            if (choice == 1) {
                grayscale(image);
            } 

            else if(choice==2){
                image = rotateClockwise(image);
            }

            else if (choice == 3) {
                image = rotateAntiClockwise(image);
            }

            else if (choice == 4) {
                System.out.print("Enter value (-255 to 255): ");
                int value = readInt(sc);
                if (value < -255 || value > 255) {
                    System.out.println("Invalid brightness value");
                    continue;   // back to the menu without saving
                }
                brightness(image, value);
            } 

            else if (choice == 5) {
                System.out.print("1. Horizontal  2. Vertical: ");
                int type = readInt(sc);
                if (type == 1) {
                    image = horizontalFlip(image);
                }
                else if (type == 2) {
                    image = verticalFlip(image);
                }
                else{
                    System.out.println("Invalid input, Please choose among 1&2");
                    continue;
                }
            }

            else if (choice == 6) {
                image = blur(image);
            }

            else if (choice == 7) {
                System.out.println("Image size: " + image.getWidth() + " x " + image.getHeight());

                System.out.print("Enter startX (left position): ");
                int startX = readInt(sc);
                System.out.print("Enter startY (top position): ");
                int startY = readInt(sc);
                System.out.print("Enter w (width of crop): ");
                int w = readInt(sc);
                System.out.print("Enter h (height of crop): ");
                int h = readInt(sc);
                BufferedImage cropped = crop(image, startX, startY, w, h);
                if (cropped == image) {
                    continue;
                }
                image = cropped;
            }

            else if (choice == 8) {
                image = boundaryDetection(image);
            }

            else if (choice == 9) {
                invertColors(image);
            }

            else if (choice == 10) {
                System.out.print("1. Red  2. Warm  3. Cool  4. Black & White: ");
                int filter = readInt(sc);
                if (filter == 1) {
                    redFilter(image);
                } else if (filter == 2) {
                    warmFilter(image);
                } else if (filter == 3) {
                    coolFilter(image);
                } else if (filter == 4) {
                    blackAndWhite(image);
                } else {
                    System.out.println("Invalid filter");
                    continue;
                }
            }

            else if (choice == 11) {
                System.out.println("Width: " + image.getWidth());
                System.out.println("Height: " + image.getHeight());
            }

            else if (choice == 12) {
                saveImage(image, "output.jpg");
            } 
            
            else if (choice == 13) {
                break;
            } 
            
            else {
                System.out.println("Invalid choice");
            }

            if (choice >= 1 && choice <= 10) {   // Confirm the edit and save it automatically
                String[] names = {"Grayscale", "Rotate clockwise", "Rotate anti-clockwise",
                        "Brightness", "Flip", "Blur", "Crop", "Boundary detection",
                        "Invert colors", "Custom filter"};
                System.out.println(names[choice - 1] + " applied successfully");
                saveImage(image, "output.jpg");
            }
        }
    }
    static BufferedImage loadImage(String path) {  // Reads an image file and returns it in RGB format, or null if it fails
        try {
            File file = new File(path);
            BufferedImage image = ImageIO.read(file);

            if(image==null){
                System.out.println("Invalid image");
                return null;
            }
            BufferedImage rgb = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_RGB);
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    rgb.setRGB(x, y, image.getRGB(x, y));
                }
            }
            return rgb;

        } catch (IOException e) {
            System.out.println("Could not read the file");
            return null;
        } 
    }

    static void saveImage(BufferedImage image, String path) {   // Writes the image to a JPG file
        try {
            File file = new File(path);
            boolean saved = ImageIO.write(image, "jpg", file );

            if(saved==true){
                System.out.println("Image saved");
            }
            else{
                System.out.println("Could not save the file");
            }
        } catch (IOException e) {
            System.out.println("Could not save the file");
        }
    }

    static void grayscale(BufferedImage image) {    // Sets R, G and B of each pixel to their average
        int height = image.getHeight();
        int width = image.getWidth();
        for(int y=0; y<height; y++){
            for(int x=0; x<width; x++){
                Color c = new Color(image.getRGB(x,y));
                int gray = (c.getRed() + c.getGreen() + c.getBlue()) / 3;
                Color newColor = new Color( gray, gray , gray);
                image.setRGB(x, y, newColor.getRGB());
            }
        }
    }

    static void brightness(BufferedImage image, int value) {   // Adds a value to every channel to brighten or darken
        int height = image.getHeight();
        int width = image.getWidth();
        for(int y=0; y<height; y++){
            for(int x=0; x<width; x++){
                Color c = new Color(image.getRGB(x,y));
                int r = clamp(c.getRed() + value);
                int g = clamp(c.getGreen() + value);
                int b = clamp(c.getBlue() + value);
                Color newColor = new Color( r, g , b);
                image.setRGB(x, y, newColor.getRGB());
            }
        }
    }

    static void invertColors(BufferedImage image) {     // Replaces each channel with 255 minus its value
        int height = image.getHeight();
        int width = image.getWidth();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color c = new Color(image.getRGB(x, y));
                int r = 255 - c.getRed();
                int g = 255 - c.getGreen();
                int b = 255 - c.getBlue();
                Color newColor = new Color(r, g, b);
                image.setRGB(x, y, newColor.getRGB());
            }
        }
    }

    static int clamp(int number) {   // Keeps a colour value within 0 to 255
        if (number < 0) {
            return 0;
        }
        if (number > 255) {
            return 255;
        }
        return number;
    }

    static BufferedImage rotateClockwise(BufferedImage image) {
        int height = image.getHeight();
        int width = image.getWidth();
        BufferedImage result = new BufferedImage( height , width , BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int newX = height - 1-y;
                int newY = x;
                result.setRGB(newX, newY, image.getRGB(x, y));
            }
        }
        return result;
    }

    static BufferedImage rotateAntiClockwise(BufferedImage image) {
        int height = image.getHeight();
        int width = image.getWidth();
        BufferedImage result = new BufferedImage(height, width, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int newX = y;
                int newY = width - 1 - x;
                result.setRGB(newX, newY, image.getRGB(x, y));
            }
        }
        return result;
    }

    static BufferedImage horizontalFlip(BufferedImage image) {
        int height = image.getHeight();
        int width = image.getWidth();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int newX = width - 1 - x;   // column is reversed
                int newY = y;               // row stays
                result.setRGB(newX, newY, image.getRGB(x, y));
            }
        }
        return result;
    }

    static BufferedImage verticalFlip(BufferedImage image) {
        int height = image.getHeight();
        int width = image.getWidth();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int newX = x;                //colum stays
                int newY = height - 1-y;     //row is reverse         
                result.setRGB(newX, newY, image.getRGB(x, y));
            }
        }
        return result;
    }

    static BufferedImage blur(BufferedImage image) {  // Averages each pixel with its neighbours (3x3 box blur)
        int height = image.getHeight();
        int width = image.getWidth();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int sumR = 0, sumG = 0, sumB = 0, count = 0;

                // visit the 3x3 box around (x, y)
                for (int ny = y - 1; ny <= y + 1; ny++) {
                    for (int nx = x - 1; nx <= x + 1; nx++) {
                        if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                            Color c = new Color(image.getRGB(nx, ny));
                            sumR += c.getRed();
                            sumG += c.getGreen();
                            sumB += c.getBlue();
                            count++;
                        }
                    }
                }

                Color avg = new Color(sumR / count, sumG / count, sumB / count);
                result.setRGB(x, y, avg.getRGB());
            }
        }
        return result;
    }

    static BufferedImage crop(BufferedImage image, int startX, int startY, int w, int h) {  // Returns the selected rectangle if the values are valid
        if (startX < 0 || startY < 0 || w <= 0 || h <= 0
                || startX + w > image.getWidth() || startY + h > image.getHeight()) {
            System.out.println("Invalid crop values");
            return image;   // keep the picture unchanged
        }

        BufferedImage result = new BufferedImage(w , h , BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                result.setRGB(x, y, image.getRGB( startX+x , startY+y ));
            }
        }
        return result;
    }

    static int grayAt(BufferedImage image, int x, int y) {   // Returns the brightness of one pixel
        Color c = new Color(image.getRGB(x, y));
        return (c.getRed() + c.getGreen() + c.getBlue()) / 3;   // average of red, green, blue
    }

    static BufferedImage boundaryDetection(BufferedImage image) {   // Marks sharp brightness changes white and the rest black
        int height = image.getHeight();
        int width = image.getWidth();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int current = grayAt(image, x, y);
                int right = 0, bottom = 0;   // differences

                if (x + 1 < width) {
                    right = Math.abs(current - grayAt(image, x + 1, y));
                }
                if (y + 1 < height) {
                    bottom = Math.abs(current - grayAt(image, x, y+1));
                }

                if (right > 20 || bottom > 20) {
                    result.setRGB(x, y, Color.WHITE.getRGB());
                } else {
                    result.setRGB(x, y, Color.BLACK.getRGB());
                }
            }
        }
        return result;
    }

    static void warmFilter(BufferedImage image) {  // Adds red and green, reduces blue
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                Color c = new Color(image.getRGB(x, y));
                int r = clamp(c.getRed() + 40);
                int g = clamp(c.getGreen() + 10);
                int b = clamp(c.getBlue() - 20);
                image.setRGB(x, y, new Color(r, g, b).getRGB());
            }
        }
    }

    static void redFilter(BufferedImage image) {  // Keeps only the red channel
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                Color c = new Color(image.getRGB(x, y));
                image.setRGB(x, y, new Color(c.getRed(), 0, 0).getRGB());
            }
        }
    }

    static void coolFilter(BufferedImage image) {   // Adds blue and green, reduces red
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                Color c = new Color(image.getRGB(x, y));
                int r = clamp(c.getRed() - 20);
                int g = clamp(c.getGreen() + 10);
                int b = clamp(c.getBlue() + 40);
                image.setRGB(x, y, new Color(r, g, b).getRGB());
            }
        }
    }

    static void blackAndWhite(BufferedImage image) {   // Makes each pixel pure black or white using a threshold of 128
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int gray = grayAt(image, x, y);
                Color newColor = (gray >= 128) ? Color.WHITE : Color.BLACK;
                image.setRGB(x, y, newColor.getRGB());
            }
        }
    }

    static int readInt(Scanner sc) {  // Keeps asking until the user types a number
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a number: ");
            sc.next();   // throw away the wrong input
        }
        return sc.nextInt();
    }
}
