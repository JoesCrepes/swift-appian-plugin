package com.joescrepes.appian.swift;

import com.appiancorp.suiteapi.common.exceptions.AppianException;
import com.appiancorp.suiteapi.expression.annotations.Function;
import com.appiancorp.suiteapi.expression.annotations.Parameter;
import com.prowidesoftware.swift.model.mt.AbstractMT;
import com.prowidesoftware.swift.model.field.Field;

/**
 * Appian Custom Function Plugin for SWIFT MT Message Processing.
 *
 * This plugin provides functions to parse and convert SWIFT MT messages to JSON
 * using the Prowide Core library. All functions are thread-safe, stateless, and
 * have no side effects.
 *
 * @author JoesCrepes
 * @version 1.0.0
 */
@SwiftCategory
public class SwiftFunctions {

    /**
     * Converts a SWIFT MT message to compact JSON format.
     *
     * @param mtMessage The SWIFT MT message text in standard FIN format
     * @return JSON representation of the MT message (compact format)
     * @throws AppianException if the message cannot be parsed or converted
     */
    @Function
    public String mtToJson(@Parameter String mtMessage) throws AppianException {
        validateInput(mtMessage, "mtMessage");

        try {
            AbstractMT mt = AbstractMT.parse(mtMessage);
            if (mt == null) {
                throw new AppianException("Unable to parse SWIFT MT message. Message format may be invalid.");
            }
            return mt.toJson();
        } catch (Exception e) {
            throw new AppianException("Error converting MT message to JSON: " + e.getMessage(), e);
        }
    }

    /**
     * Converts a SWIFT MT message to formatted (pretty-printed) JSON.
     *
     * @param mtMessage The SWIFT MT message text in standard FIN format
     * @return JSON representation of the MT message (formatted with indentation)
     * @throws AppianException if the message cannot be parsed or converted
     */
    @Function
    public String mtToJsonPretty(@Parameter String mtMessage) throws AppianException {
        validateInput(mtMessage, "mtMessage");

        try {
            AbstractMT mt = AbstractMT.parse(mtMessage);
            if (mt == null) {
                throw new AppianException("Unable to parse SWIFT MT message. Message format may be invalid.");
            }
            // Use Gson for pretty printing
            com.google.gson.Gson gson = new com.google.gson.GsonBuilder().setPrettyPrinting().create();
            Object jsonObject = gson.fromJson(mt.toJson(), Object.class);
            return gson.toJson(jsonObject);
        } catch (Exception e) {
            throw new AppianException("Error converting MT message to pretty JSON: " + e.getMessage(), e);
        }
    }

    /**
     * Extracts a specific field value from a SWIFT MT message.
     *
     * @param mtMessage The SWIFT MT message text in standard FIN format
     * @param fieldTag The field tag to extract (e.g., "20", "32A", "50K")
     * @return The field value as a string, or null if the field is not found
     * @throws AppianException if the message cannot be parsed
     */
    @Function
    public String parseMtField(@Parameter String mtMessage, @Parameter String fieldTag) throws AppianException {
        validateInput(mtMessage, "mtMessage");
        validateInput(fieldTag, "fieldTag");

        try {
            AbstractMT mt = AbstractMT.parse(mtMessage);
            if (mt == null) {
                throw new AppianException("Unable to parse SWIFT MT message. Message format may be invalid.");
            }

            Field field = mt.getSwiftMessage().getBlock4().getFieldByName(fieldTag);
            return field != null ? field.getValue() : null;
        } catch (Exception e) {
            throw new AppianException("Error parsing MT field '" + fieldTag + "': " + e.getMessage(), e);
        }
    }

    /**
     * Gets the message type of a SWIFT MT message (e.g., "103", "202", "940").
     *
     * @param mtMessage The SWIFT MT message text in standard FIN format
     * @return The message type as a string (e.g., "103" for MT103)
     * @throws AppianException if the message cannot be parsed
     */
    @Function
    public String getMtType(@Parameter String mtMessage) throws AppianException {
        validateInput(mtMessage, "mtMessage");

        try {
            AbstractMT mt = AbstractMT.parse(mtMessage);
            if (mt == null) {
                throw new AppianException("Unable to parse SWIFT MT message. Message format may be invalid.");
            }
            return mt.getMessageType();
        } catch (Exception e) {
            throw new AppianException("Error getting MT message type: " + e.getMessage(), e);
        }
    }

    /**
     * Validates the structure of a SWIFT MT message.
     *
     * @param mtMessage The SWIFT MT message text in standard FIN format
     * @return true if the message is valid, false otherwise
     */
    @Function
    public Boolean validateMt(@Parameter String mtMessage) {
        if (mtMessage == null || mtMessage.trim().isEmpty()) {
            return false;
        }

        try {
            AbstractMT mt = AbstractMT.parse(mtMessage);
            return mt != null && mt.getSwiftMessage() != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Extracts the sender BIC (Bank Identifier Code) from a SWIFT MT message.
     *
     * @param mtMessage The SWIFT MT message text in standard FIN format
     * @return The sender BIC code, or null if not found
     * @throws AppianException if the message cannot be parsed
     */
    @Function
    public String getMtSender(@Parameter String mtMessage) throws AppianException {
        validateInput(mtMessage, "mtMessage");

        try {
            AbstractMT mt = AbstractMT.parse(mtMessage);
            if (mt == null) {
                throw new AppianException("Unable to parse SWIFT MT message. Message format may be invalid.");
            }
            return mt.getSender();
        } catch (Exception e) {
            throw new AppianException("Error getting MT sender: " + e.getMessage(), e);
        }
    }

    /**
     * Extracts the receiver BIC (Bank Identifier Code) from a SWIFT MT message.
     *
     * @param mtMessage The SWIFT MT message text in standard FIN format
     * @return The receiver BIC code, or null if not found
     * @throws AppianException if the message cannot be parsed
     */
    @Function
    public String getMtReceiver(@Parameter String mtMessage) throws AppianException {
        validateInput(mtMessage, "mtMessage");

        try {
            AbstractMT mt = AbstractMT.parse(mtMessage);
            if (mt == null) {
                throw new AppianException("Unable to parse SWIFT MT message. Message format may be invalid.");
            }
            return mt.getReceiver();
        } catch (Exception e) {
            throw new AppianException("Error getting MT receiver: " + e.getMessage(), e);
        }
    }

    /**
     * Extracts the transaction reference from a SWIFT MT message (typically field 20).
     *
     * @param mtMessage The SWIFT MT message text in standard FIN format
     * @return The transaction reference, or null if not found
     * @throws AppianException if the message cannot be parsed
     */
    @Function
    public String getMtReference(@Parameter String mtMessage) throws AppianException {
        validateInput(mtMessage, "mtMessage");

        try {
            AbstractMT mt = AbstractMT.parse(mtMessage);
            if (mt == null) {
                throw new AppianException("Unable to parse SWIFT MT message. Message format may be invalid.");
            }

            // Field 20 is the standard transaction reference field in most MT messages
            Field field20 = mt.getSwiftMessage().getBlock4().getFieldByName("20");
            return field20 != null ? field20.getValue() : null;
        } catch (Exception e) {
            throw new AppianException("Error getting MT reference: " + e.getMessage(), e);
        }
    }

    /**
     * Validates that an input parameter is not null or empty.
     *
     * @param input The input string to validate
     * @param paramName The parameter name for error messaging
     * @throws AppianException if the input is null or empty
     */
    private void validateInput(String input, String paramName) throws AppianException {
        if (input == null || input.trim().isEmpty()) {
            throw new AppianException("Parameter '" + paramName + "' cannot be null or empty.");
        }
    }
}
