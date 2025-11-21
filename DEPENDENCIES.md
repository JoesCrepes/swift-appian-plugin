# Dependencies

This document lists all required dependencies for the SWIFT Appian Plugin.

## Required Dependencies

### 1. Appian Plug-in SDK (Compile-time only)

**Purpose**: Provides Appian plugin framework annotations and interfaces

**Source**: Provided by your Appian installation

**Location**: `<APPIAN_HOME>/_admin/sdk/appian-plug-in-sdk.jar`

**Scope**: Compile-time (not bundled in plugin JAR)

**Version**: Matches your Appian installation (25.3+)

---

### 2. Prowide Core (Runtime - must be bundled)

**Purpose**: SWIFT MT message parsing and JSON conversion

**Maven Coordinates**:
```xml
<dependency>
    <groupId>com.prowidesoftware</groupId>
    <artifactId>pw-swift-core</artifactId>
    <version>9.4.0</version> <!-- or latest -->
</dependency>
```

**Download**:
- Maven Central: https://repo1.maven.org/maven2/com/prowidesoftware/pw-swift-core/
- Latest version: https://mvnrepository.com/artifact/com.prowidesoftware/pw-swift-core

**Installation**:
1. Download the JAR file (e.g., `pw-swift-core-9.4.0.jar`)
2. Place in `src/META-INF/lib/` directory
3. Add to your IDE's build path

**License**: Apache License 2.0

**Website**: https://www.prowidesoftware.com/

---

### 3. Gson (Runtime - must be bundled)

**Purpose**: JSON serialization/deserialization (used for pretty-printing)

**Maven Coordinates**:
```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version> <!-- or latest -->
</dependency>
```

**Download**:
- Maven Central: https://repo1.maven.org/maven2/com/google/code/gson/gson/
- Latest version: https://mvnrepository.com/artifact/com.google.code.gson/gson

**Installation**:
1. Download the JAR file (e.g., `gson-2.10.1.jar`)
2. Place in `src/META-INF/lib/` directory
3. Add to your IDE's build path

**License**: Apache License 2.0

**Note**: This may be transitively included by Prowide Core, but it's recommended to include it explicitly.

---

### 4. Apache Commons Lang (Prowide Core dependency - must be bundled)

**Purpose**: Utility classes used by Prowide Core

**Maven Coordinates**:
```xml
<dependency>
    <groupId>org.apache.commons</groupId>
    <artifactId>commons-lang3</artifactId>
    <version>3.14.0</version> <!-- or latest -->
</dependency>
```

**Download**:
- Maven Central: https://repo1.maven.org/maven2/org/apache/commons/commons-lang3/

**Installation**:
1. Download the JAR file
2. Place in `src/META-INF/lib/` directory
3. Add to your IDE's build path

**License**: Apache License 2.0

---

## Dependency Tree

```
swift-appian-plugin
├── appian-plug-in-sdk.jar (compile-time only)
└── [bundled in plugin JAR at src/META-INF/lib/]
    ├── pw-swift-core-9.4.0.jar
    ├── gson-2.10.1.jar
    └── commons-lang3-3.14.0.jar
```

## How to Obtain Dependencies

### Option 1: Download Manually from Maven Central

1. Visit https://mvnrepository.com/
2. Search for each dependency by name
3. Select the latest stable version
4. Click "jar" link to download
5. Place all JARs in `src/META-INF/lib/`

### Option 2: Use Maven to Download Dependencies

If you have Maven installed, you can use it to download dependencies:

```bash
# Create a temporary pom.xml
cat > temp-pom.xml << 'EOF'
<project>
  <modelVersion>4.0.0</modelVersion>
  <groupId>temp</groupId>
  <artifactId>temp</artifactId>
  <version>1.0</version>
  <dependencies>
    <dependency>
      <groupId>com.prowidesoftware</groupId>
      <artifactId>pw-swift-core</artifactId>
      <version>9.4.0</version>
    </dependency>
    <dependency>
      <groupId>com.google.code.gson</groupId>
      <artifactId>gson</artifactId>
      <version>2.10.1</version>
    </dependency>
    <dependency>
      <groupId>org.apache.commons</groupId>
      <artifactId>commons-lang3</artifactId>
      <version>3.14.0</version>
    </dependency>
  </dependencies>
</project>
EOF

# Download dependencies
mvn -f temp-pom.xml dependency:copy-dependencies -DoutputDirectory=src/META-INF/lib

# Clean up
rm temp-pom.xml
```

### Option 3: Use Gradle to Download Dependencies

If you have Gradle installed:

```bash
# Create a temporary build.gradle
cat > temp-build.gradle << 'EOF'
apply plugin: 'java'

repositories {
    mavenCentral()
}

dependencies {
    implementation 'com.prowidesoftware:pw-swift-core:9.4.0'
    implementation 'com.google.code.gson:gson:2.10.1'
    implementation 'org.apache.commons:commons-lang3:3.14.0'
}

task copyDependencies(type: Copy) {
    from configurations.runtimeClasspath
    into 'src/META-INF/lib'
}
EOF

# Download dependencies
gradle -b temp-build.gradle copyDependencies

# Clean up
rm temp-build.gradle
```

## Verifying Dependencies

After downloading all dependencies, verify your `src/META-INF/lib/` directory contains:

```
src/META-INF/lib/
├── pw-swift-core-9.4.0.jar (or similar version)
├── gson-2.10.1.jar (or similar version)
└── commons-lang3-3.14.0.jar (or similar version)
```

## Version Compatibility

| Prowide Core | Gson | Commons Lang3 | Appian |
|--------------|------|---------------|--------|
| 9.4.0+       | 2.8+ | 3.12+         | 25.3+  |
| 9.3.x        | 2.8+ | 3.12+         | 25.3+  |

**Note**: Always test with specific versions in your development environment before production deployment.

## License Compliance

All dependencies use Apache License 2.0, which is compatible with commercial use. Ensure you:

1. Include license notices in your distribution
2. Document the use of these libraries
3. Comply with Apache License 2.0 requirements

## Troubleshooting

### ClassNotFoundException at Runtime

If you encounter `ClassNotFoundException` for Prowide or Gson classes:

1. Verify JARs are in `src/META-INF/lib/`
2. Ensure JARs are included when exporting the plugin JAR
3. Check that the plugin JAR contains `META-INF/lib/` with all dependencies

### NoSuchMethodError

This usually indicates a version mismatch:

1. Ensure you're using compatible versions (see table above)
2. Remove any duplicate/conflicting versions
3. Clear your IDE's build cache and rebuild

### Download Issues

If Maven Central is inaccessible:

1. Try alternative mirrors
2. Check your network/firewall settings
3. Download from the Prowide website directly (for pw-swift-core)

## Additional Resources

- Prowide Core releases: https://github.com/prowide/prowide-core/releases
- Maven Central search: https://search.maven.org/
- Prowide documentation: https://www.prowidesoftware.com/resources
