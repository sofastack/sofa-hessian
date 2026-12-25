/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alipay.hessian.internal;

import org.junit.Assert;
import org.junit.Test;

import java.io.IOException;

/**
 * The blacklist covers scala.sys.process (the gadget family of CVE-2022-36944).
 */
public class InternalNameBlackListFilterScalaTest {

    @Test
    public void scalaProcessIsRejected() {
        InternalNameBlackListFilter filter = new InternalNameBlackListFilter(16);
        String className = "scala.sys.process.ProcessBuilderImpl";
        try {
            filter.resolve(className);
            Assert.fail(className + " was not rejected");
        } catch (IOException expected) {
            Assert.assertTrue(expected.getMessage().contains("blacklist"));
        }
    }
}
