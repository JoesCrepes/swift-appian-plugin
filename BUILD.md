# Build and Deployment Guide

This guide provides step-by-step instructions for building and deploying the SWIFT MT to JSON Appian Plugin.

## Prerequisites

### Required Software

1. **Java Development Kit (JDK)**
   - Version: Java 8 or higher
   - Download: https://adoptium.net/

2. **IDE** (Choose one)
   - Eclipse (recommended for following Appian documentation)
   - IntelliJ IDEA
   - VS Code with Java extensions

3. **Appian Installation**
   - Local Appian installation (for development and testing)
   - Access to `<APPIAN_HOME>/_admin/sdk/appian-plug-in-sdk.jar`

### Required Libraries

1. **Appian Plug-in SDK**
   - Location: `<APPIAN_HOME>/_admin/sdk/appian-plug-in-sdk.jar`
   - This is provided by your Appian installation

2. **Prowide Core Library**
   - Download from Maven Central: https://mvnrepository.com/artifact/com.prowidesoftware/pw-swift-core
   - Recommended version: 9.x or latest
   - Direct download link: https://repo1.maven.org/maven2/com/prowidesoftware/pw-swift-core/
   - **Note**: Download the JAR file and all its dependencies

3. **Gson Library** (Prowide Core dependency)
   - Download from Maven Central: https://mvnrepository.com/artifact/com.google.code.gson/gson
   - This may be transitively included with Prowide Core

## Project Structure

```
swift-appian-plugin/
├── src/
│   ├── com/
│   │   └── joescrepes/
│   │       └── appian/
│   │           └── swift/
│   │               ├── SwiftFunctions.java
│   │               ├── SwiftCategory.java
│   │               ├── SwiftCategory_en_US.properties
│   │               └── swiftFunctions_en_US.properties
│   ├── META-INF/
│   │   └── lib/
│   │       ├── pw-swift-core-[version].jar
│   │       ├── gson-[version].jar
│   │       └── [other dependencies...]
│   └── appian-plugin.xml
├── README.md
└── BUILD.md
```

## Build Instructions

### Option 1: Using Eclipse (Recommended)

#### Step 1: Import or Create Project

1. Open Eclipse
2. Click **File > New > Java Project**
3. Enter project name: `swift-appian-plugin`
4. Click **Finish**
5. Copy all files from this repository into the project

#### Step 2: Configure Java Build Path

1. Right-click the project and select **Properties**
2. Navigate to **Java Build Path**
3. Select the **Libraries** tab
4. Click **Add External JARs…**
5. Add the following JAR:
   - `<APPIAN_HOME>/_admin/sdk/appian-plug-in-sdk.jar`
6. Click **Add JARs…** (for project-internal JARs)
7. Navigate to `src/META-INF/lib/` and add:
   - `pw-swift-core-[version].jar`
   - `gson-[version].jar`
   - Any other dependencies
8. Click **OK**

#### Step 3: Add Required Libraries

1. Download **Prowide Core** JAR and dependencies
2. Place all JAR files in `src/META-INF/lib/` directory
3. Refresh the Eclipse project (F5)
4. Verify there are no compilation errors

#### Step 4: Export as JAR

1. Right-click the project and select **Export…**
2. Select **Java > JAR file**
3. Click **Next**
4. In **Resources to export**, ensure the following are selected:
   - ✅ `src/` (all Java files and properties)
   - ✅ `src/META-INF/lib/` (all dependency JARs)
   - ✅ `src/appian-plugin.xml`
   - ❌ `.classpath` (uncheck)
   - ❌ `.project` (uncheck)
5. Set **JAR file destination**:
   - For local testing: `<APPIAN_HOME>/_admin/plugins/swift-appian-plugin-1.0.0.jar`
   - For distribution: Choose a local directory
6. Click **Finish**

### Option 2: Using IntelliJ IDEA

#### Step 1: Open Project

1. Open IntelliJ IDEA
2. Click **File > Open**
3. Select the `swift-appian-plugin` directory
4. Click **OK**

#### Step 2: Configure Project SDK

1. Go to **File > Project Structure**
2. Select **Project**
3. Set **Project SDK** to Java 8 or higher
4. Click **OK**

#### Step 3: Add Libraries

1. Go to **File > Project Structure**
2. Select **Libraries**
3. Click **+** (Add)
4. Select **Java**
5. Navigate to and add:
   - `<APPIAN_HOME>/_admin/sdk/appian-plug-in-sdk.jar`
   - `src/META-INF/lib/pw-swift-core-[version].jar`
   - `src/META-INF/lib/gson-[version].jar`
6. Click **OK**

#### Step 4: Build JAR Artifact

1. Go to **File > Project Structure**
2. Select **Artifacts**
3. Click **+** (Add) > **JAR > From modules with dependencies**
4. Select the main module
5. Configure:
   - **JAR files from libraries**: Extract to the target JAR
   - **Directory for META-INF/MANIFEST.MF**: Use default
6. Add files to include:
   - All compiled classes
   - `appian-plugin.xml`
   - Properties files
   - `META-INF/lib/` directory with all JARs
7. Click **Build > Build Artifacts**
8. The JAR will be created in the `out/artifacts/` directory

### Option 3: Using Command Line with javac

#### Step 1: Set Up Classpath

```bash
# Set APPIAN_HOME environment variable
export APPIAN_HOME=/path/to/appian

# Set classpath
export CLASSPATH=".:src:$APPIAN_HOME/_admin/sdk/appian-plug-in-sdk.jar:src/META-INF/lib/*"
```

#### Step 2: Compile Java Files

```bash
# Create output directory
mkdir -p bin

# Compile all Java files
javac -d bin -cp $CLASSPATH src/com/joescrepes/appian/swift/*.java
```

#### Step 3: Create JAR

```bash
# Copy resources to bin directory
cp src/appian-plugin.xml bin/
cp -r src/META-INF bin/
cp src/com/joescrepes/appian/swift/*.properties bin/com/joescrepes/appian/swift/

# Create JAR file
cd bin
jar cf swift-appian-plugin-1.0.0.jar *
cd ..

# Copy to Appian plugins directory
cp bin/swift-appian-plugin-1.0.0.jar $APPIAN_HOME/_admin/plugins/
```

## Deployment

### For Local Development and Testing

1. **Build the JAR** using one of the methods above

2. **Deploy to Appian**
   ```bash
   cp swift-appian-plugin-1.0.0.jar <APPIAN_HOME>/_admin/plugins/
   ```

3. **Restart Appian Application Server**
   - The `_admin/plugins/` directory is scanned during server startup
   - Stop and start your Appian application server

4. **Verify Deployment**
   - Log in to Appian as an administrator
   - Navigate to **Admin Console > Plug-ins**
   - Verify "SWIFT MT Functions" appears in the plug-ins list
   - Check version and status

5. **Test in Expression Editor**
   - Open any interface, rule, or process model
   - Open the Expression Editor
   - Look for the "SWIFT Functions" category
   - Test the `validateMt()` function with sample data

### For Appian Cloud Customers

**Important**: Appian Cloud customers cannot directly deploy custom plug-ins.

1. **Build and Test Locally**
   - Develop and test the plug-in on a local Appian installation
   - Ensure all functions work as expected
   - Document any configuration requirements

2. **Contact Appian Technical Support**
   - Provide the built JAR file
   - Include documentation and test cases
   - Specify the target Appian Cloud environment

3. **Timeline**
   - Custom plug-ins are typically deployed within one week
   - Coordinate with Appian Technical Support for scheduling

4. **Maintenance**
   - You are responsible for maintaining custom plug-ins
   - Test updates locally before requesting deployment
   - Appian Technical Support is not responsible for custom code issues

## Verification

### Test the Plugin

1. **Create a test interface** in Appian:

```javascript
a!localVariables(
  local!testMT: "{1:F01BANKBEBBAXXX0000000000}{2:O1031234567890BANKDEFFAXXX00000000001234567890N}{4:
:20:REF123
:23B:CRED
:32A:231121EUR1000,00
:50K:JOHN DOE
:59:JANE SMITH
:71A:SHA
-}",

  {
    a!textField(
      label: "Is Valid",
      value: validateMt(local!testMT),
      readOnly: true
    ),
    a!textField(
      label: "Message Type",
      value: getMtType(local!testMT),
      readOnly: true
    ),
    a!textField(
      label: "JSON Output",
      value: mtToJsonPretty(local!testMT),
      readOnly: true,
      height: "TALL"
    )
  }
)
```

2. **Expected Results**:
   - Is Valid: `true`
   - Message Type: `103`
   - JSON Output: Formatted JSON representation of the MT message

### Troubleshooting

#### Plugin Not Appearing in Admin Console

- Verify the JAR is in `<APPIAN_HOME>/_admin/plugins/`
- Check that `appian-plugin.xml` is included in the JAR root
- Review application server logs for errors
- Ensure the JAR includes all required dependencies

#### Functions Not Appearing in Expression Editor

- Users may need to sign out and sign back in (browser cache)
- Verify the plugin is active in Admin Console
- Check that the category is properly defined in internationalization files

#### Compilation Errors

- Ensure `appian-plug-in-sdk.jar` is in the build path
- Verify all Prowide Core dependencies are included
- Check Java version compatibility (Java 8+)

#### Runtime Errors

- Check application server logs for detailed error messages
- Verify Prowide Core JAR is in `META-INF/lib/` within the plugin JAR
- Test with valid SWIFT MT message samples
- Ensure no conflicting versions of dependencies

## Updating the Plugin

1. **Increment Version** in `appian-plugin.xml`:
   ```xml
   <version>1.1.0</version>
   ```

2. **Rebuild JAR** with new version number in filename:
   ```bash
   swift-appian-plugin-1.1.0.jar
   ```

3. **Deploy** to `_admin/plugins/` directory
   - The new version will override the old version

4. **Restart** Appian application server

5. **Test** updated functionality

## Best Practices

1. **Version Control**: Keep the source code in Git
2. **Testing**: Always test on a local/dev instance before production
3. **Documentation**: Document any changes to function signatures
4. **Backward Compatibility**: Avoid breaking changes to existing functions
5. **Dependencies**: Keep Prowide Core library up to date for security patches
6. **Logging**: Monitor Appian logs during initial deployment

## Additional Resources

- [Appian Plug-in Documentation](https://docs.appian.com/suite/help/25.4/Custom_Function_Plug-ins.html)
- [Prowide Core Documentation](https://www.prowidesoftware.com/)
- [Prowide Core GitHub](https://github.com/prowide/prowide-core)
- [Prowide Core Javadoc](https://javadoc.io/doc/com.prowidesoftware/pw-swift-core)

## Support

For build and deployment issues, please create an issue in this repository with:
- Build environment details (IDE, Java version, Appian version)
- Complete error messages and logs
- Steps to reproduce the issue
