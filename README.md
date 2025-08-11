# interfaces-demo

Beginner Java OOP example demonstrating:
- An `interface` (`Triplet`)
- Two implementations (`OffsetTriplet`, `ConstantTriplet`)
- Storing instances in `Object` collections and **casting** to the interface
- Overriding `toString()` for readable output

## Build
```bat
build.bat
```

## Run
```bat
java -cp bin src.App demo
java -cp bin src.App demo 5
java -cp bin src.App add offset 42
java -cp bin src.App add constant 7
java -cp bin src.App list
```

## Jar (optional)
```bat
jar cfe interfaces-demo.jar src.App -C bin .
java -jar interfaces-demo.jar demo
```

## Academic Honesty

This is a sanitized, original portfolio sample inspired by coursework.
Do not submit it as a solution for any class.

## LICENSE
MIT