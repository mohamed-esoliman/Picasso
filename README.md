# Picasso

<p align="center">
  <img src="images/PinkSmoke.png" alt="Pink Smoke" width="200"/>
  <img src="images/Psych.png" alt="Psychedelic" width="200"/>
  <img src="images/Oil.png" alt="Oil" width="200"/>
</p>

**Picasso** is a creative expression-based image generator. Write mathematical expressions and watch them transform into beautiful, unique artwork. Each pixel's color is computed from your expression, creating infinite possibilities for generative art.

## Features

### Core Expression System

- **Mathematical Operations**: Addition, subtraction, multiplication, division, modulo, and exponentiation
- **Trigonometric Functions**: `sin`, `cos`, `tan`, `atan`
- **Mathematical Functions**: `floor`, `ceil`, `abs`, `log`, `exp`, `clamp`, `wrap`
- **Color Space Conversion**: `rgbToYCrCb`, `yCrCbToRGB`
- **Perlin Noise**: `perlinBW` (grayscale) and `perlinColor` (colored noise)
- **Variables**: Built-in `x` and `y` coordinates, plus custom variable assignment

### Image Functions

- **imageWrap**: Load images and wrap coordinates for seamless tiling effects
- **imageClip**: Load images and clamp coordinates to prevent overflow

### Interactive Features

- **Random Expression Generator**: Generate random expressions with varying complexity
- **Text to Expression**: Convert any text into a unique, deterministic image
- **Learning Mode**: Step-by-step visualization of infix to postfix conversion
- **Expression History**: Navigate through previously entered expressions with arrow keys
- **Click to Inspect**: Click anywhere on the canvas to see coordinates and RGB values
- **File Operations**: Save generated images, open existing images, and read expressions from files

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 11 or higher

### Quick Start (Recommended)

The easiest way to get started is using the provided scripts:

```bash
# 1. Setup (downloads dependencies and compiles)
./scripts/setup.sh

# 2. Run the application
./scripts/run.sh

# 3. Run tests (optional)
./scripts/test.sh
```

**Windows users:** Use the `.bat` versions instead:

```cmd
scripts\setup.bat
scripts\run.bat
scripts\test.bat
```

### Using an IDE

1. Import the project into your favorite Java IDE (Eclipse, IntelliJ IDEA, VS Code)
2. Run the main class: `picasso.Main`

### Manual Build

If you prefer to build manually:

```bash
# Create output directory
mkdir -p bin

# Compile
javac -d bin src/picasso/**/*.java

# Run
java -cp bin picasso.Main
```

## Expression Syntax

### Basic Expressions

```
x                    # Horizontal gradient (black to white)
y                    # Vertical gradient
x + y                # Diagonal gradient
x * y                # Multiplication creates patterns
```

### Using Functions

```
sin(x)               # Sine wave pattern
floor(x + y)         # Stepped/blocky pattern
cos(x) * sin(y)      # Grid-like interference pattern
perlinBW(x, y)       # Perlin noise (grayscale)
perlinColor(x, y)    # Perlin noise (color)
```

### Color Literals

Colors are defined as RGB values in the range [-1, 1]:

```
[1, 0, 0]            # Red
[0, 1, 0]            # Green
[0, 0, 1]            # Blue
[0, 0, 0]            # Black
[1, 1, 1]            # White
```

### Using Images

```
imageWrap("vortex.jpg", x, y)              # Basic image display
imageWrap("vortex.jpg", x + sin(y), y)     # Wave distortion
imageClip("beholder.jpg", x * 2, y * 2)    # Zoomed and clipped
```

### Variables

```
a = sin(x)           # Assign expression to variable
a + y                # Use the variable in expressions
```

### Complex Examples

```
# Psychedelic spiral
sin(x * 10 + y * 10) * cos(x - y)

# Organic texture
perlinColor(x * 3, y * 3) + [0.5, 0, 0.5]

# Warped image
imageWrap("vortex.jpg", x + perlinBW(x, y) * 0.3, y + perlinBW(y, x) * 0.3)

# Color space manipulation
yCrCbToRGB(rgbToYCrCb(perlinColor(x, y)))
```

## Project Structure

```
Picasso/
├── src/
│   ├── picasso/
│   │   ├── Main.java                 # Application entry point
│   │   ├── generator/                # Expression generators
│   │   ├── model/                    # Data models (Pixmap, Noise)
│   │   ├── parser/                   # Expression parser & evaluator
│   │   │   ├── language/             # AST nodes & expressions
│   │   │   └── tokens/               # Tokenizer components
│   │   ├── util/                     # Utility classes
│   │   └── view/                     # GUI components
│   └── tests/                        # JUnit 5 tests (500+ tests)
├── scripts/
│   ├── setup.sh / setup.bat          # Download deps & compile
│   ├── run.sh / run.bat              # Run the application
│   └── test.sh / test.bat            # Run all tests
├── conf/
│   ├── functions.conf                # Built-in function definitions
│   └── operations.prop               # Operator definitions
├── expressions/                      # Sample expression files
├── images/                           # Sample images & outputs
└── txt/                              # Function/operator lists
```

## Sample Gallery

The `images/` directory contains example outputs. Here are some expressions that generated them:

| Image         | Expression                          |
| ------------- | ----------------------------------- |
| Oil.png       | Complex Perlin noise combination    |
| Psych.png     | Trigonometric interference patterns |
| PinkSmoke.png | Color space manipulation with noise |
| Mirror.png    | Symmetric image wrapping            |

## Technical Details

### Expression Evaluation

- Expressions are parsed using the **shunting-yard algorithm** to convert infix to postfix notation
- Each expression node implements the `evaluate(x, y)` method, returning an RGB color
- Colors use a normalized range of [-1, 1] for each component
- The image is rendered by evaluating the expression for each pixel coordinate

### Supported Operations

| Operation      | Symbol | Precedence |
| -------------- | ------ | ---------- |
| Assignment     | `=`    | 0          |
| Addition       | `+`    | 1          |
| Subtraction    | `-`    | 1          |
| Multiplication | `*`    | 2          |
| Division       | `/`    | 2          |
| Modulo         | `%`    | 2          |
| Exponentiation | `^`    | 3          |
| Negation       | `!`    | 4          |

## Author

**Mohamed Soliman**

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

<p align="center">
  <i>Create art with mathematics</i>
</p>
