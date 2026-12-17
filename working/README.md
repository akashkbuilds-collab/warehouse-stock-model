# Warehouse Stock Movement Model (Task 01)

## Overview
Java domain model for warehouse items (`Item`) and stock movements (`StockMovement`) using synthetic warehouse data.

## Domain Rules & Assumptions
- Identifiers (`sku` on `Item`, `movementId` on `StockMovement`) and movement fields are immutable (`private final` with getters only).
- Required text fields (`movementId`, `sku`, `warehouse`, `direction`) cannot be `null` or blank.
- `direction` must be `"in"` or `"out"` (case-insensitive input normalised to lowercase).
- `quantity` must be greater than `0`.
- Invalid or missing values throw `IllegalArgumentException` rather than silently replacing data.
- Original files in `raw-input/` remain untouched; working files and test results live in `working/`.

## How to Compile and Run
From the `working` folder in your terminal:
```bash
javac *.java
java Main