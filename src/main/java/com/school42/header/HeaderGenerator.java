package com.school42.header;

import com.school42.header.settings.HeaderSettings;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HeaderGenerator {

    private static final int TOTAL = 80;
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

    // Fixed right-side suffixes (verified to produce exactly 80-char lines)
    private static final String R_EMPTY = "*/";
    private static final String R_LINE2 = ":::      ::::::::   */";
    private static final String R_LINE3 = ":+:      :+:    :+:   */";
    private static final String R_LINE4 = "    +:+ +:+         +:+     */";
    private static final String R_LINE5 = "+#+  +:+       +#+        */";
    private static final String R_LINE6 = "+#+#+#+#+#+   +#+           */";
    private static final String R_LINE7 = "#+#    #+#             */";
    private static final String R_LINE8 = "###   ########.fr       */";

    public static String generate(String filename) {
        HeaderSettings s = HeaderSettings.getInstance();
        String now = now();
        return build(filename, s.getLogin(), s.getEmail(), now, now);
    }

    public static String generateWithDates(String filename, String createdAt) {
        HeaderSettings s = HeaderSettings.getInstance();
        return build(filename, s.getLogin(), s.getEmail(), createdAt, now());
    }

    private static String build(String filename, String login, String email,
                                String createdAt, String updatedAt) {
        String sep = "/* " + "*".repeat(74) + " */";
        String l1  = pad("/*", R_EMPTY);
        String l2  = pad("/*", R_LINE2);
        String l3  = pad("/*   " + filename, R_LINE3);
        String l4  = pad("/*", R_LINE4);
        String l5  = pad("/*   By: " + login + " <" + email + ">", R_LINE5);
        String l6  = pad("/*", R_LINE6);
        String l7  = pad("/*   Created: " + createdAt + " by " + login, R_LINE7);
        String l8  = pad("/*   Updated: " + updatedAt + " by " + login, R_LINE8);

        return sep + "\n" +
               l1  + "\n" +
               l2  + "\n" +
               l3  + "\n" +
               l4  + "\n" +
               l5  + "\n" +
               l6  + "\n" +
               l7  + "\n" +
               l8  + "\n" +
               l1  + "\n" +
               sep + "\n";
    }

    private static String pad(String left, String right) {
        int spaces = TOTAL - left.length() - right.length();
        if (spaces < 1) spaces = 1;
        return left + " ".repeat(spaces) + right;
    }

    public static String now() {
        return LocalDateTime.now().format(FMT);
    }
}
