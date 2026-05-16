# SquareX (Java)

A tiny Java console app that prints a square pattern using a chosen character.

## Features
- Validates input (`1`–`15`) and handles non-numeric entries
- Choose the drawing character (default: `x`)
- Choose **filled** or **hollow** square

## Run

```powershell
cd squarex-java
javac -d out src\*.java
java -cp out SquareXApp
```

## Example

Filled, size `4`, char `x`:

```text
xxxx
xxxx
xxxx
xxxx
```

Hollow, size `5`, char `#`:

```text
#####
#   #
#   #
#   #
#####
```

