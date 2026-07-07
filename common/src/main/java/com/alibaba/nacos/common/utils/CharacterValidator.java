/*
 * Copyright 1999-2025 Alibaba Group Holding Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.alibaba.nacos.common.utils;

/**
 * Shared character-level validation for Nacos identifiers (dataId, group, tenant, etc.).
 *
 * <p>Consolidates the duplicated {@code isValid} / {@code isValidChar} logic previously
 * present in both {@code com.alibaba.nacos.client.config.utils.ParamUtils} and
 * {@code com.alibaba.nacos.config.server.utils.ParamUtils}.
 *
 * @author Nacos
 */
public final class CharacterValidator {
    
    private static final char[] VALID_CHARS = new char[] {'_', '-', '.', ':'};
    
    private CharacterValidator() {
    }
    
    /**
     * Whitelist check: valid parameters can only contain letters, numbers, and characters in
     * {@link #VALID_CHARS}, and cannot be {@code null}.
     *
     * @param param the parameter string to validate
     * @return {@code true} if every character is a letter, digit, or one of {@code _ - . :}
     */
    public static boolean isValid(String param) {
        if (param == null) {
            return false;
        }
        int length = param.length();
        for (int i = 0; i < length; i++) {
            char ch = param.charAt(i);
            if (!Character.isLetterOrDigit(ch) && !isValidChar(ch)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean isValidChar(char ch) {
        for (char c : VALID_CHARS) {
            if (c == ch) {
                return true;
            }
        }
        return false;
    }
}
