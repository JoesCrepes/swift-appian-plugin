package com.joescrepes.appian.swift;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.appiancorp.suiteapi.expression.annotations.Category;

/**
 * Custom category annotation for SWIFT MT message functions.
 *
 * This annotation marks functions that belong to the SWIFT Functions category
 * in the Appian Expression Editor.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.TYPE})
@Category("swiftCategory")
public @interface SwiftCategory {
}
