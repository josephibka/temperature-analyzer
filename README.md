# Temperature Data Analyzer

A Java application that analyzes temperature data from CSV files, calculating statistical measures and identifying temperature patterns.

## Features

- Read temperature data from CSV file
- Calculate mean, median, and mode
- Find greatest temperature changes across consecutive readings
- Sort temperature data
- Write sorted data to new CSV file
- Interactive month selection (1-12)

## How to Run

1. Ensure you have a `temps.csv` file in the same directory (see CSV Format below)

2. Compile the Java files:
```bash
javac TemperatureReader.java TempReaderRunner.java
```

3. Run the program:
```bash
java TempReaderRunner
```

4. Enter a month number (1-12) when prompted, or 0 to exit

## CSV Format

Your `temps.csv` should have:
- First row: headers
- Subsequent rows: temperature data with months in columns

## Output

- Greatest temperature change over 3 consecutive readings
- Mean temperature
- Median temperature
- Mode temperature
- Sorted temperature data saved to `sortedTemperature.csv`

## Skills Demonstrated

- File I/O operations
- CSV parsing
- Statistical calculations
- Sorting algorithms using Math.min/Math.max
- Exception handling
- Data validation
