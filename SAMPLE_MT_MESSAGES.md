# Sample SWIFT MT Messages for Testing

This file contains sample SWIFT MT messages that can be used to test the plugin functionality.

## MT103 - Single Customer Credit Transfer

A common message type for customer payments.

```
{1:F01BANKBEBBAXXX0000000000}{2:O1031234567890BANKDEFFAXXX00000000001234567890N}{3:{108:REF123}}{4:
:20:REF123456789
:23B:CRED
:32A:231121EUR1000,00
:50K:/123456789
JOHN DOE
123 MAIN STREET
BRUSSELS
:52A:BANKBEBBXXX
:57A:BANKDEFFXXX
:59:/DE89370400440532013000
JANE SMITH
456 HIGH STREET
FRANKFURT
:70:INVOICE PAYMENT 12345
:71A:SHA
-}
```

**Key Fields:**
- **20**: Transaction Reference (REF123456789)
- **32A**: Value Date, Currency, Amount (2023-11-21, EUR, 1000.00)
- **50K**: Ordering Customer (John Doe)
- **59**: Beneficiary (Jane Smith)
- **70**: Remittance Information (Invoice Payment 12345)
- **71A**: Charge Code (SHA - Shared)

---

## MT202 - General Financial Institution Transfer

Used for bank-to-bank transfers.

```
{1:F01CHASUS33AXXX0000000000}{2:O2021234567890DEUTDEFFAXXX00000000001234567890N}{3:{108:202REF}}{4:
:20:FT23112100001
:21:RELREF123
:32A:231121USD50000,00
:52A:CHASUS33XXX
:53A:IRVTUS3NXXX
:57A:DEUTDEFFXXX
:58A:BNPAFRPPXXX
:72:/BNF/SETTLEMENT OF SECURITIES
-}
```

**Key Fields:**
- **20**: Transaction Reference (FT23112100001)
- **21**: Related Reference (RELREF123)
- **32A**: Value Date, Currency, Amount (2023-11-21, USD, 50000.00)
- **52A**: Ordering Institution (Chase Bank)
- **57A**: Account With Institution (Deutsche Bank)
- **58A**: Beneficiary Institution (BNP Paribas)

---

## MT940 - Customer Statement Message

Bank account statement.

```
{1:F01BANKBEBBAXXX0000000000}{2:I940CUSTOMERXXXN}{3:{108:STMT001}}{4:
:20:STATEMENT123
:25:BE12345678901234
:28C:00001/001
:60F:C231120EUR5000,00
:61:2311211121DR500,00NTRFNONREF//PAYMENT
:86:PAYMENT FOR INVOICE 12345
:61:2311211121CR1500,00NTRFNONREF//RECEIPT
:86:CUSTOMER PAYMENT RECEIVED
:62F:C231121EUR6000,00
:64:C231121EUR6000,00
-}
```

**Key Fields:**
- **20**: Transaction Reference (STATEMENT123)
- **25**: Account Number (BE12345678901234)
- **60F**: Opening Balance (Credit 5000.00 EUR on 2023-11-20)
- **61**: Statement Line (Debit/Credit transactions)
- **62F**: Closing Balance (Credit 6000.00 EUR on 2023-11-21)

---

## MT950 - Statement Message

More detailed statement message.

```
{1:F01BANKDEFFAXXX0000000000}{2:I950CUSTOMERXXXN}{3:{108:STMT002}}{4:
:20:950REFERENCE
:25:DE89370400440532013000
:28C:00012/001
:60F:C231120EUR10000,00
:61:2311211121DR250,00NMSCNONREF//8327634
:86:702CHARGES FOR NOV 2023
:62F:C231121EUR9750,00
-}
```

**Key Fields:**
- **20**: Transaction Reference (950REFERENCE)
- **25**: Account Number (DE89370400440532013000)
- **60F**: Opening Balance (Credit 10000.00 EUR)
- **61**: Transaction Details (Debit 250.00)
- **62F**: Closing Balance (Credit 9750.00 EUR)

---

## MT700 - Issue of a Documentary Credit

Letter of credit issuance.

```
{1:F01BANKGB2LAXXX0000000000}{2:O7001234567890BANKCNSHAXXX00000000001234567890N}{3:{108:LC001}}{4:
:27:1/1
:40A:IRREVOCABLE
:20:LC23112100001
:31C:231130
:31D:240531
:50:IMPORTER LTD
LONDON
UNITED KINGDOM
:59:EXPORTER CO
SHANGHAI
CHINA
:32B:USD100000,00
:39A:10
:41A:BANKCNSHAXXX
:42C:DRAFTS AT SIGHT
:43P:SHANGHAI
:44A:ELECTRONIC COMPONENTS
:45A:1000 UNITS PART NO ABC123
:46A:COMMERCIAL INVOICE IN 3 COPIES
PACKING LIST IN 2 COPIES
:47A:SHIPMENT FROM SHANGHAI TO LONDON
:71B:ALL CHARGES OUTSIDE GB FOR ACCOUNT OF BENEFICIARY
-}
```

**Key Fields:**
- **20**: Documentary Credit Number (LC23112100001)
- **31C**: Date of Issue (2023-11-30)
- **31D**: Date of Expiry (2024-05-31)
- **32B**: Currency Code, Amount (USD 100,000.00)
- **50**: Applicant (Importer Ltd)
- **59**: Beneficiary (Exporter Co)

---

## MT101 - Request for Transfer

Customer-initiated payment instruction.

```
{1:F01BANKBEBBAXXX0000000000}{2:O1011234567890BANKBEBBAXXX00000000001234567890N}{3:{108:BATCH001}}{4:
:20:BATCH20231121001
:28D:00001/00001
:50H:/BE12345678901234
COMPANY ABC
BRUSSELS
:30:231122
:21:PAY001
:32B:EUR5000,00
:59:/DE89370400440532013000
SUPPLIER XYZ
FRANKFURT
:70:INVOICE 98765
:21:PAY002
:32B:EUR3000,00
:59:/FR1420041010050500013M02606
VENDOR 123
PARIS
:70:SERVICES RENDERED
-}
```

**Key Fields:**
- **20**: Transaction Reference (BATCH20231121001)
- **28D**: Message Index/Total (1/1)
- **50H**: Ordering Customer (Company ABC)
- **21**: Transaction Reference (PAY001, PAY002)
- **32B**: Amount (EUR 5000.00, EUR 3000.00)
- **59**: Beneficiary

---

## Testing the Plugin

Use these messages to test the plugin functions:

### Test 1: Validate MT Message

```javascript
validateMt(local!mt103Sample)  // Should return true
```

### Test 2: Get Message Type

```javascript
getMtType(local!mt103Sample)  // Should return "103"
getMtType(local!mt202Sample)  // Should return "202"
```

### Test 3: Extract Sender/Receiver

```javascript
getMtSender(local!mt103Sample)    // Should return "BANKBEBBAXXX"
getMtReceiver(local!mt103Sample)  // Should return "BANKDEFFAXXX"
```

### Test 4: Parse Specific Fields

```javascript
parseMtField(local!mt103Sample, "20")  // Returns "REF123456789"
parseMtField(local!mt103Sample, "32A") // Returns "231121EUR1000,00"
parseMtField(local!mt103Sample, "70")  // Returns "INVOICE PAYMENT 12345"
```

### Test 5: Convert to JSON

```javascript
mtToJson(local!mt103Sample)       // Returns compact JSON
mtToJsonPretty(local!mt103Sample) // Returns formatted JSON
```

### Test 6: Get Reference

```javascript
getMtReference(local!mt103Sample)  // Returns "REF123456789"
getMtReference(local!mt202Sample)  // Returns "FT23112100001"
```

---

## Invalid Message Tests

Test error handling with invalid messages:

```javascript
// Empty message
validateMt("")  // Should return false

// Malformed message
validateMt("{1:INVALID}")  // Should return false

// Incomplete message
validateMt("{1:F01BANKBEBBAXXX0000000000}")  // Should return false
```

---

## Notes

1. **Format**: These messages are in standard SWIFT FIN format
2. **BIC Codes**: The BIC codes used are examples (some may not be real banks)
3. **Amounts**: Formatted as YYMMDDCCCAA,DD (Date, Currency, Amount with comma decimal separator)
4. **Line Breaks**: In actual SWIFT messages, blocks are typically on single lines
5. **Testing**: Always sanitize real SWIFT messages before using in development/testing

## Additional Resources

- [SWIFT MT Message Reference](https://www2.swift.com/knowledgecentre/publications/usgf_20230720/index.htm)
- [SWIFT Standards](https://www.swift.com/standards/mt-message-standards)
- [Prowide Core Examples](https://github.com/prowide/prowide-core-examples)
