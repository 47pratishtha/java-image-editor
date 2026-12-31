# Java Command Line Image Editor

A menu-driven image editor that runs in the terminal. It processes images pixel by pixel using `BufferedImage`, without any external libraries.

## Features

- Grayscale, brightness and colour inversion
- Rotate 90° clockwise and anti-clockwise
- Horizontal and vertical flip
- Box blur (3×3) and boundary detection
- Crop
- Custom filters: red, warm, cool, black and white
- Input validation and error handling
- Automatic saving to `output.jpg`

## Requirements

JDK 11 or newer

## How to Run

```bash
javac ImageEditor.java
java ImageEditor
```

Choose one of the test images, or select option 8 and enter your own image path.

## Menu

| Option | Operation |
|---|---|
| 1 | Convert to Grayscale |
| 2 | Rotate 90° Clockwise |
| 3 | Rotate 90° Anti-clockwise |
| 4 | Adjust Brightness (-255 to 255) |
| 5 | Flip Image |
| 6 | Blur Image |
| 7 | Crop Image |
| 8 | Boundary Detection |
| 9 | Invert Colors |
| 10 | Custom Filter |
| 11 | Show Image Size |
| 12 | Save Image |
| 13 | Exit |

Edits are applied one on top of another. Restart the program to begin again from the original.

## Project Structure

- `ImageEditor.java`: source code
- `samples/`: sample output images
- `Report.pdf`: project report

## Concepts Used

Nested loops, 2D pixel traversal, functions, conditionals and exception handling.
