# SWIFT MT to JSON Appian Plugin

An Appian custom function plugin that integrates the [Prowide Core](https://github.com/prowide/prowide-core) library to parse and convert SWIFT MT messages to JSON format.

## Overview

This plugin provides custom expression functions for working with SWIFT MT messages in Appian. It allows you to:

- Parse SWIFT MT messages (MT103, MT202, MT940, etc.)
- Convert MT messages to JSON format
- Extract specific fields from MT messages
- Validate MT message structure
- Retrieve sender, receiver, and transaction reference information

## Features

- **Thread-safe and stateless**: All functions can be safely used in parallel processing
- **No side effects**: Pure read-only operations suitable for Appian expressions
- **Comprehensive error handling**: Clear error messages for debugging
- **Support for all MT message types**: MT103, MT202, MT940, MT950, and more
- **Integration with Prowide Core**: Industry-standard SWIFT message processing library

## Available Functions

All functions appear in the **SWIFT Functions** category in the Appian Expression Editor.

### 1. `mtToJson(mtMessage)`

Converts a SWIFT MT message to compact JSON format.

**Parameters:**
- `mtMessage` (Text): The SWIFT MT message in standard FIN format

**Returns:** Text (JSON string)

**Example:**
```javascript
mtToJson(
  "{1:F01BANKBEBBAXXX0000000000}{2:O1031234567890BANKDEFFAXXX00000000001234567890N}{3:{108:REF123}}{4:
:20:REF123
:23B:CRED
:32A:231121EUR1000,00
:50K:JOHN DOE
:59:JANE SMITH
:71A:SHA
-}"
)
```

### 2. `mtToJsonPretty(mtMessage)`

Converts a SWIFT MT message to formatted JSON with proper indentation.

**Parameters:**
- `mtMessage` (Text): The SWIFT MT message in standard FIN format

**Returns:** Text (Pretty-printed JSON string)

**Example:**
```javascript
mtToJsonPretty(ri!swiftMessage)
```

### 3. `parseMtField(mtMessage, fieldTag)`

Extracts a specific field value from a SWIFT MT message.

**Parameters:**
- `mtMessage` (Text): The SWIFT MT message in standard FIN format
- `fieldTag` (Text): The field tag to extract (e.g., "20", "32A", "50K")

**Returns:** Text (Field value, or null if not found)

**Example:**
```javascript
parseMtField(ri!swiftMessage, "20")  /* Returns transaction reference */
parseMtField(ri!swiftMessage, "32A") /* Returns value date/currency/amount */
```

### 4. `getMtType(mtMessage)`

Returns the message type (e.g., "103", "202", "940").

**Parameters:**
- `mtMessage` (Text): The SWIFT MT message in standard FIN format

**Returns:** Text (Message type)

**Example:**
```javascript
getMtType(ri!swiftMessage)  /* Returns "103" for MT103 */
```

### 5. `validateMt(mtMessage)`

Validates the structure of a SWIFT MT message.

**Parameters:**
- `mtMessage` (Text): The SWIFT MT message in standard FIN format

**Returns:** Boolean (true if valid, false otherwise)

**Example:**
```javascript
if(
  validateMt(ri!swiftMessage),
  mtToJson(ri!swiftMessage),
  "Invalid MT message format"
)
```

### 6. `getMtSender(mtMessage)`

Extracts the sender BIC code from the message header.

**Parameters:**
- `mtMessage` (Text): The SWIFT MT message in standard FIN format

**Returns:** Text (Sender BIC code)

**Example:**
```javascript
getMtSender(ri!swiftMessage)  /* Returns "BANKBEBBAXXX" */
```

### 7. `getMtReceiver(mtMessage)`

Extracts the receiver BIC code from the message header.

**Parameters:**
- `mtMessage` (Text): The SWIFT MT message in standard FIN format

**Returns:** Text (Receiver BIC code)

**Example:**
```javascript
getMtReceiver(ri!swiftMessage)  /* Returns "BANKDEFFAXXX" */
```

### 8. `getMtReference(mtMessage)`

Extracts the transaction reference (field 20) from the message.

**Parameters:**
- `mtMessage` (Text): The SWIFT MT message in standard FIN format

**Returns:** Text (Transaction reference)

**Example:**
```javascript
getMtReference(ri!swiftMessage)  /* Returns the value of field 20 */
```

## Common Use Cases

### Parse and Display MT Message Data

```javascript
a!localVariables(
  local!mtMessage: ri!uploadedSwiftMessage,
  local!isValid: validateMt(local!mtMessage),

  if(
    local!isValid,
    {
      a!textField(
        label: "Message Type",
        value: "MT" & getMtType(local!mtMessage),
        readOnly: true
      ),
      a!textField(
        label: "Sender",
        value: getMtSender(local!mtMessage),
        readOnly: true
      ),
      a!textField(
        label: "Receiver",
        value: getMtReceiver(local!mtMessage),
        readOnly: true
      ),
      a!textField(
        label: "Reference",
        value: getMtReference(local!mtMessage),
        readOnly: true
      ),
      a!textField(
        label: "JSON Representation",
        value: mtToJsonPretty(local!mtMessage),
        readOnly: true,
        height: "TALL"
      )
    },
    a!textField(
      label: "Error",
      value: "Invalid SWIFT MT message format",
      readOnly: true
    )
  )
)
```

### Extract Specific Fields for Processing

```javascript
a!localVariables(
  local!mtMessage: ri!swiftMessage,
  local!amount: parseMtField(local!mtMessage, "32A"),
  local!orderingCustomer: parseMtField(local!mtMessage, "50K"),
  local!beneficiary: parseMtField(local!mtMessage, "59"),

  /* Use extracted data for business logic */
  a!save(
    ri!transaction,
    type!Transaction(
      amount: local!amount,
      sender: local!orderingCustomer,
      receiver: local!beneficiary,
      reference: getMtReference(local!mtMessage)
    )
  )
)
```

## Supported MT Message Types

This plugin supports all SWIFT MT message types that can be parsed by Prowide Core, including:

- **MT1xx**: Customer Payments (MT103, MT101, etc.)
- **MT2xx**: Financial Institution Transfers (MT202, MT210, etc.)
- **MT3xx**: Treasury Markets (MT300, MT320, etc.)
- **MT5xx**: Securities Markets (MT515, MT535, etc.)
- **MT7xx**: Documentary Credits (MT700, MT710, etc.)
- **MT9xx**: Cash Management & Customer Status (MT940, MT950, etc.)

## Installation

See [BUILD.md](BUILD.md) for detailed build and deployment instructions.

## Requirements

- **Appian**: Version 25.3 or higher
- **Java**: Java 8 or higher
- **Prowide Core**: Version 9.x or higher (bundled in plugin JAR)

## Dependencies

This plugin uses the following libraries:

- **Prowide Core** (`com.prowidesoftware:pw-swift-core`): SWIFT MT message parsing and conversion
- **Gson** (transitively included): JSON formatting for pretty-print functionality
- **Appian Plug-in SDK**: Provided by Appian installation

## Error Handling

All functions throw `AppianException` with clear error messages when:

- The MT message format is invalid or cannot be parsed
- Required parameters are null or empty
- Internal processing errors occur

Functions that validate data (`validateMt`) return false instead of throwing exceptions.

## Security Considerations

- **No data persistence**: Functions do not store or log SWIFT message content
- **Input validation**: All inputs are validated before processing
- **Read-only operations**: No side effects or data modifications
- **Thread-safe**: Safe for concurrent execution in Appian expressions

## License

This plugin integrates with Prowide Core, which is licensed under Apache License 2.0.

## Support

For issues and questions:

- **Plugin Issues**: Create an issue in this repository
- **Prowide Core Documentation**: https://www.prowidesoftware.com/
- **Appian Documentation**: https://docs.appian.com/

## Version History

### 1.0.0 (2025-11-21)
- Initial release
- Support for MT message parsing and JSON conversion
- Eight core functions for SWIFT message processing
- Integration with Prowide Core library
