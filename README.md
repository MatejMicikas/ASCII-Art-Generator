# ASCII Art Generator (Scala)

A command-line application that converts images into ASCII art.  
The program loads an image (from a file or a random generator), converts it to grayscale, maps pixel intensities to
ASCII characters, applies optional filters, and exports the result to the console or a file.

---

## Image Conversion Process

The application converts an input image into ASCII art through the following steps:

1. **Image Source**
    - Load image from file (`--image PATH`)
    - Generate a random image (`--image-random`)

2. **Conversion**
    - `RgbImage → GreyImage`
    - `GreyImage → AsciiImage` using an ASCII table

3. **Filters**
    - **Grey filters** are applied to `GreyImage` (before ASCII conversion)
    - **ASCII filters** are applied to `AsciiImage` (after ASCII conversion)

4. **Output**
    - Console output
    - File output

---

## Requirements

- Scala `3.4.2`
- sbt

---

## How to Run

### Convert image and print to console

```bash
sbt "run --image images/joker_face.jpg --output-console""
```

### Convert image and save to file

```bash
sbt "run --image images/joker_face.jpg --output-file outputs/output.txt"
```

### Generate random image (deterministic using seed)

```bash
sbt "run --image-random --seed 42 --output-console"
```

---

## Example Commands

Convert an image to ASCII art, apply filters, and print to the console:

```bash
sbt "run --image images/joker_face.jpg --rotate 90 --scale 0.25 --invert --output-console"
```

Convert an image and save the result to a file:

```bash
sbt "run --image images/joker_face.jpg --output-file outputs/output.txt"
```

Generate a random image using a fixed seed and a predefined ASCII table:

```bash
sbt "run --image-random --seed 42 --table light --output-console"
```

## Usage Overview

### Load image

- `--image PATH`
- `--image-random`

Exactly one image source must be specified.

---

### Random seed (optional)

- `--seed N`

Used only with `--image-random`.

---

### ASCII table (optional, max one)

- `--table bourke | light`
- `--custom-table STRING`

If no table is specified, a default table is used.

---

### Grey filters (optional)

Applied before ASCII conversion:

- `--invert`
- `--brightness N`
- `--font-aspect-ratio X:Y`

---

### ASCII filters (optional)

Applied after ASCII conversion:

- `--rotate DEG`

  Supported values: multiples of 90 (0, 90, 180, 270)


- `--scale FACTOR`

  Supported values: 0.1, 0.25, 1, 4


- `--flip x | y`

### Output (required)

- `--output-console`
- `--output-file PATH`

At least one output option must be specified.

## Testing

Run all tests with:

```bash
sbt test
```

---

## Example Output (Optional)

<div style="display:flex; gap:20px; align-items:flex-start; justify-content: center">
  <div>
    <b>Example input image</b><br>
    <img src="images/joker.jpg" alt="Example input image" width="360" height="360">
  </div>
  <div>
    <b>Example ASCII output</b><br>
    <img src="images/joker_ascii.png" alt="Example ASCII output" width="360" height="360">
  </div>
</div>