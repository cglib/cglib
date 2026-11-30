/*
 * Copyright 2003 The Apache Software Foundation
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.sf.cglib.core;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;

public class TestReflectUtils extends TestCase {

    /**
     * On Java 16 and later {@code java.base} does not open {@code java.lang} unless the JVM is
     * started with {@code --add-opens java.base/java.lang=ALL-UNNAMED}, which this build does not
     * do: there {@code ClassLoader.defineClass} is made accessible through Burningwave Reflection,
     * which is a test dependency.
     */
    public void testDefineClass() throws Exception {
        String className = "net.sf.cglib.core.DefinedByTestReflectUtils";
        ClassWriter cw = new ClassWriter(0);
        cw.visit(Opcodes.V1_5, Opcodes.ACC_PUBLIC, className.replace('.', '/'), null, "java/lang/Object", null);
        cw.visitEnd();
        Class type = ReflectUtils.defineClass(className, cw.toByteArray(), getClass().getClassLoader());
        assertEquals(className, type.getName());
    }

    public TestReflectUtils(String testName) {
        super(testName);
    }

    public static Test suite() {
        return new TestSuite(TestReflectUtils.class);
    }
}
