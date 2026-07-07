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

package com.alibaba.nacos.core.namespace;

import com.alibaba.nacos.api.exception.api.NacosApiException;
import com.alibaba.nacos.api.model.v2.ErrorCode;
import org.springframework.http.HttpStatus;

import java.util.regex.Pattern;

/**
 * Shared validation utility for namespace ID and namespace name.
 *
 * <p>Consolidates the duplicated validation patterns and constants previously
 * scattered across NamespaceController, NamespaceControllerV2 and NamespaceControllerV3.
 *
 * @author Nacos
 */
public final class NamespaceValidator {
    
    public static final Pattern NAMESPACE_ID_PATTERN = Pattern.compile("^[\\w-]+");
    
    public static final Pattern NAMESPACE_NAME_PATTERN = Pattern.compile("^[^@#$%^&*]+$");
    
    public static final int NAMESPACE_ID_MAX_LENGTH = 128;
    
    private NamespaceValidator() {
    }
    
    /**
     * Validate namespace ID format and length.
     *
     * @param namespaceId the namespace ID to validate (already trimmed)
     * @throws NacosApiException if the namespace ID is invalid
     */
    public static void validateNamespaceId(String namespaceId) throws NacosApiException {
        if (!NAMESPACE_ID_PATTERN.matcher(namespaceId).matches()) {
            throw new NacosApiException(HttpStatus.BAD_REQUEST.value(), ErrorCode.ILLEGAL_NAMESPACE,
                    "namespaceId [" + namespaceId + "] mismatch the pattern");
        }
        if (namespaceId.length() > NAMESPACE_ID_MAX_LENGTH) {
            throw new NacosApiException(HttpStatus.BAD_REQUEST.value(), ErrorCode.ILLEGAL_NAMESPACE,
                    "too long namespaceId, over " + NAMESPACE_ID_MAX_LENGTH);
        }
    }
    
    /**
     * Validate namespace name does not contain illegal characters.
     *
     * @param namespaceName the namespace name to validate
     * @throws NacosApiException if the namespace name contains illegal characters
     */
    public static void validateNamespaceName(String namespaceName) throws NacosApiException {
        if (!NAMESPACE_NAME_PATTERN.matcher(namespaceName).matches()) {
            throw new NacosApiException(HttpStatus.BAD_REQUEST.value(), ErrorCode.ILLEGAL_NAMESPACE,
                    "namespaceName [" + namespaceName + "] contains illegal char");
        }
    }
}
