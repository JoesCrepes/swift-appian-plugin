========================================
SWIFT Appian Plugin - Dependencies
========================================

This directory must contain the following JAR files before building the plugin:

REQUIRED DEPENDENCIES:
----------------------

1. pw-swift-core-[version].jar
   - Download from: https://repo1.maven.org/maven2/com/prowidesoftware/pw-swift-core/
   - Recommended version: 9.4.0 or later
   - License: Apache License 2.0

2. gson-[version].jar
   - Download from: https://repo1.maven.org/maven2/com/google/code/gson/gson/
   - Recommended version: 2.10.1 or later
   - License: Apache License 2.0

3. commons-lang3-[version].jar
   - Download from: https://repo1.maven.org/maven2/org/apache/commons/commons-lang3/
   - Recommended version: 3.14.0 or later
   - License: Apache License 2.0

INSTALLATION:
-------------

1. Download each JAR file from the URLs above
2. Place all JAR files in this directory (src/META-INF/lib/)
3. Add the JAR files to your IDE's build path
4. Rebuild the plugin

For detailed instructions, see:
- DEPENDENCIES.md in the project root
- BUILD.md for complete build instructions

VERIFICATION:
-------------

Before building, this directory should contain:
  src/META-INF/lib/
  ├── pw-swift-core-9.4.0.jar
  ├── gson-2.10.1.jar
  └── commons-lang3-3.14.0.jar

NOTE:
-----
These JAR files are NOT included in the Git repository due to file size
and licensing considerations. You must download them separately.

The .gitignore file is configured to exclude *.jar files from this
directory to prevent accidental commits of binary files.
