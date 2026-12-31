JAVA COMMAND LINE IMAGE EDITOR
==============================
Author : Pratishtha
Roll No: 26bcs10247
Group  : B

1. OVERVIEW
A menu-driven image editor that runs in the terminal. Images are loaded into a
BufferedImage and processed pixel by pixel.

2. REQUIREMENTS
- JDK 11 or newer
- No external libraries

3. HOW TO RUN
Open a terminal in the project folder:

    javac ImageEditor.java
    java ImageEditor

4. CHOOSING AN IMAGE
    1. Rectangular   rectangle.jpg
    2. Square        square.jpg
    3. 1x1           1x1.jpg
    4. Black         black.png
    5. White         white.png
    6. Large         large.jpg
    7. Wrong path    tests the error message
    8. Own path      type a file name or full path

5. MENU OPTIONS
     1. Convert to Grayscale
     2. Rotate 90 Degrees Clockwise
     3. Rotate 90 Degrees Anti-clockwise
     4. Adjust Brightness        value from -255 to 255
     5. Flip Image               horizontal or vertical
     6. Blur the Image           3x3 box blur
     7. Crop the Image           startX, startY, width, height
     8. Boundary Detection
     9. Invert Colors
    10. Custom Filter            Red, Warm, Cool, Black & White
    11. Show Image Size
    12. Save Image
    13. Exit

6. OUTPUT
- Every successful edit is saved automatically to output.jpg.
- Edits are applied on top of each other.
- To start again from the original, exit and run the program again.
- output.jpg is overwritten each time. Do not use it as your only original.

7. ERROR HANDLING
- Invalid path or non-image file: message shown, asks again
- Non-numeric input: asks for a number
- Invalid choice or out-of-range brightness: message shown
- Invalid crop values: rejected, image unchanged
- Failed save: message shown

8. PROJECT FILES
    ImageEditor.java   source code
    Report.pdf         project report
    README.txt         this file
    samples/           sample output images
    image files        test inputs listed in section 4
