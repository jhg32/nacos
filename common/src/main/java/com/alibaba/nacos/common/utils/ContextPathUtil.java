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

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Shared context-path validation utility.
 *
 * <p>Consolidates the duplicated {@code CONTEXT_PATH_MATCH} pattern previously defined in both
 * {@code com.alibaba.nacos.common.http.HttpUtils} and
 * {@code com.alibaba.nacos.client.utils.ValidatorUtils}.
 *
 * @author Nacos
 */
public final class ContextPathUtil {
    
    /**
     * Pattern that matches consecutive duplicate forward-slashes.
     */
    public static final Pattern CONTEXT_PATH_MATCH = Pattern.compile("(\\/)\\1+");
    
    private ContextPathUtil() {
    }
    
    /**
     * Checks that a context path does not contain consecutive duplicate forward-slashes.
     *
     * @param contextPath the context path to validate
     * @throws IllegalArgumentException if the path contains consecutive slashes
     */
    public static void checkContextPath(String contextPath) {
        if (contextPath == null) {
            return;
        }
        Matcher matcher = CONTEXT_PATH_MATCH.matcher(contextPath);
        if (matcher.find()) {
            throw new IllegalArgumentException("Illegal url path expression : " + contextPath);
        }
    }
}
