# Wellness Destinations Slideshow

A Java-based slideshow application showcasing top wellness destinations around the world. This application features a clean, professional interface with smooth image transitions and elegant styling.

## Features

- **5 Premium Wellness Destinations**: SHA Wellness Clinic, Ananda in the Himalayas, Chiva Som Health Resort, Miraval Arizona Resort, and YO1 Longevity Resort
- **Professional UI Design**: Black banner with white text for optimal readability
- **Smooth Navigation**: Previous/Next buttons for easy browsing
- **Optimized Image Display**: All images are properly scaled and sized for consistent viewing
- **Cross-Platform**: Runs on any system with Java Runtime Environment

## Technical Improvements

This project includes several key technical enhancements:

- **Fixed Image Loading Issues**: Resolved HTML tag problems that prevented proper image display
- **Improved UI Design**: Replaced problematic blue frame with elegant black banner and white text
- **Image Scaling**: Implemented proper image resizing to ensure consistent display across all slides
- **Resource Management**: Optimized image loading and memory usage for better performance

## Requirements

- Java Runtime Environment (JRE) 8 or higher
- No additional dependencies required

## How to Run

### Option 1: JAR File (Recommended)
1. Download the `SlideShow.jar` file
2. Double-click the JAR file to run
3. Or run from command line: `java -jar SlideShow.jar`

### Option 2: From Source Code
1. Compile the Java files: `javac -cp . src/slideshow/SlideShow.java -d bin`
2. Run the application: `java -cp bin slideshow.SlideShow`

## Project Structure

```
SlideShow/
├── src/slideshow/
│   └── SlideShow.java          # Main application class
├── bin/                        # Compiled classes and resources
├── resources/                  # Image assets
└── SlideShow.jar              # Executable JAR file
```

## Destinations Featured

1. **SHA Wellness Clinic** - Spain
2. **Ananda in the Himalayas** - India
3. **Chiva Som Health Resort** - Thailand
4. **Miraval Arizona Resort** - Arizona, USA
5. **YO1 Longevity Resort** - New York, USA

## Development Notes

This slideshow application was developed with a focus on user experience and visual appeal. The interface design prioritizes readability and professional presentation, making it suitable for showcasing premium wellness destinations.

## License

This project is open source and available under the MIT License.
