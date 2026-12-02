# Java car rental

Java object-oriented post-test simulating a car rental receipt, availability updates, and duration-based discounts.

## Coursework identity

Original repository: `sanalif/105223004_PostTest_W4`. This README retains the original assignment identifier. Repository name: `java-car-rental`.

## Features

- Car and customer models with a rental association
- In-memory availability change on successful rental
- Ten-percent discount for rentals longer than five days
- Receipt output with a custom rupiah formatter

## Source map

- `Main.java`
- `Mobil.java`
- `Pelanggan.java`
- `Sewa.java`
- `Utility.java`

## Requirements

- JDK with javac and java; exact supported version is not specified
- Java standard library only; no external library imports found

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations and review findings

- Rental duration and daily rate are not validated, allowing zero/negative totals (Sewa.java:7-14; Mobil.java:11-15).
- The same Sewa instance can be processed again and then print a failure after its earlier success; no transaction state is stored (Sewa.java:17-23).
- Currency formatting uses truncation/casts with floating-point arithmetic, risking precision loss and large-value overflow (Utility.java:6-8).
- Customer identity/contact fields are printed unmasked (Pelanggan.java:12-15); use synthetic data only in public demos.
- No project-specific README is supplied.
- No automated tests or build-tool manifest are present in the collected snapshot.

## Suggested follow-up (not implemented)

- Validate positive rental duration and non-negative rates.
- Track rental processing state or explicitly prevent repeated processing.
- Use BigDecimal and locale-aware currency formatting if expanded beyond the exercise.
- Keep demonstration customer data synthetic and mask sensitive identity fields.
- Add project-specific setup notes and focused tests while retaining the original assignment identifier.

## Review scope and evidence

Static review of the downloaded default-branch snapshot only; no commit-history scan, dependency installation, compilation, or runtime execution was performed. No source files or remote repositories were modified.

- `Main.java:3-24`
- `Mobil.java:7-25`
- `Pelanggan.java:6-15`
- `Sewa.java:7-36`
- `Utility.java:2-8`

## Attribution and licensing

This is documentation for the existing coursework in `sanalif/105223004_PostTest_W4`; it does not assert new authorship or relicense the code. No license file was present in the collected snapshot. No license changes are proposed or applied; confirm reuse permissions with the owner.
## Repository identity

Current repository: `sanalif/java-car-rental`. Original repository identifier: `105223004_PostTest_W4`. The original coursework context and contribution history are retained.
