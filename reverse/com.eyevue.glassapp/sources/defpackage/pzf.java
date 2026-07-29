package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes7.dex */
public abstract class pzf extends l80 implements ozf {
    public String a;

    public pzf() {
        this.a = null;
    }

    public static void assertEquals(String str, Object obj, Object obj2) {
        l80.assertEquals(str, obj, obj2);
    }

    public static void assertFalse(String str, boolean z) {
        l80.assertFalse(str, z);
    }

    public static void assertNotNull(Object obj) {
        l80.assertNotNull(obj);
    }

    public static void assertNotSame(String str, Object obj, Object obj2) {
        l80.assertNotSame(str, obj, obj2);
    }

    public static void assertNull(Object obj) {
        l80.assertNull(obj);
    }

    public static void assertSame(String str, Object obj, Object obj2) {
        l80.assertSame(str, obj, obj2);
    }

    public static void assertTrue(String str, boolean z) {
        l80.assertTrue(str, z);
    }

    public static void fail(String str) {
        l80.fail(str);
    }

    public static void failNotEquals(String str, Object obj, Object obj2) {
        l80.failNotEquals(str, obj, obj2);
    }

    public static void failNotSame(String str, Object obj, Object obj2) {
        l80.failNotSame(str, obj, obj2);
    }

    public static void failSame(String str) {
        l80.failSame(str);
    }

    public static String format(String str, Object obj, Object obj2) {
        return l80.format(str, obj, obj2);
    }

    public d0g a() {
        return new d0g();
    }

    public void b() throws Throwable {
        Method method;
        assertNotNull("TestCase.fName cannot be null", this.a);
        try {
            method = getClass().getMethod(this.a, null);
        } catch (NoSuchMethodException unused) {
            fail("Method \"" + this.a + "\" not found");
            method = null;
        }
        if (!Modifier.isPublic(method.getModifiers())) {
            fail("Method \"" + this.a + "\" should be public");
        }
        try {
            method.invoke(this, null);
        } catch (IllegalAccessException e) {
            e.fillInStackTrace();
            throw e;
        } catch (InvocationTargetException e2) {
            e2.fillInStackTrace();
            throw e2.getTargetException();
        }
    }

    public void c() throws Exception {
    }

    @Override // defpackage.ozf
    public int countTestCases() {
        return 1;
    }

    public void d() throws Exception {
    }

    public String getName() {
        return this.a;
    }

    public d0g run() {
        d0g d0gVarA = a();
        run(d0gVarA);
        return d0gVarA;
    }

    public void runBare() throws Throwable {
        c();
        try {
            b();
            try {
                d();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                d();
            } catch (Throwable unused) {
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public void setName(String str) {
        this.a = str;
    }

    public String toString() {
        return getName() + wja.c + getClass().getName() + wja.d;
    }

    public static void assertEquals(Object obj, Object obj2) {
        l80.assertEquals(obj, obj2);
    }

    public static void assertFalse(boolean z) {
        l80.assertFalse(z);
    }

    public static void assertNotNull(String str, Object obj) {
        l80.assertNotNull(str, obj);
    }

    public static void assertNotSame(Object obj, Object obj2) {
        l80.assertNotSame(obj, obj2);
    }

    public static void assertNull(String str, Object obj) {
        l80.assertNull(str, obj);
    }

    public static void assertSame(Object obj, Object obj2) {
        l80.assertSame(obj, obj2);
    }

    public static void assertTrue(boolean z) {
        l80.assertTrue(z);
    }

    public static void fail() {
        l80.fail();
    }

    public pzf(String str) {
        this.a = str;
    }

    public static void assertEquals(String str, String str2, String str3) {
        l80.assertEquals(str, str2, str3);
    }

    @Override // defpackage.ozf
    public void run(d0g d0gVar) {
        d0gVar.a(this);
    }

    public static void assertEquals(String str, String str2) {
        l80.assertEquals(str, str2);
    }

    public static void assertEquals(String str, double d, double d2, double d3) {
        l80.assertEquals(str, d, d2, d3);
    }

    public static void assertEquals(double d, double d2, double d3) {
        l80.assertEquals(d, d2, d3);
    }

    public static void assertEquals(String str, float f, float f2, float f3) {
        l80.assertEquals(str, f, f2, f3);
    }

    public static void assertEquals(float f, float f2, float f3) {
        l80.assertEquals(f, f2, f3);
    }

    public static void assertEquals(String str, long j, long j2) {
        l80.assertEquals(str, j, j2);
    }

    public static void assertEquals(long j, long j2) {
        l80.assertEquals(j, j2);
    }

    public static void assertEquals(String str, boolean z, boolean z2) {
        l80.assertEquals(str, z, z2);
    }

    public static void assertEquals(boolean z, boolean z2) {
        l80.assertEquals(z, z2);
    }

    public static void assertEquals(String str, byte b, byte b2) {
        l80.assertEquals(str, b, b2);
    }

    public static void assertEquals(byte b, byte b2) {
        l80.assertEquals(b, b2);
    }

    public static void assertEquals(String str, char c, char c2) {
        l80.assertEquals(str, c, c2);
    }

    public static void assertEquals(char c, char c2) {
        l80.assertEquals(c, c2);
    }

    public static void assertEquals(String str, short s, short s2) {
        l80.assertEquals(str, s, s2);
    }

    public static void assertEquals(short s, short s2) {
        l80.assertEquals(s, s2);
    }

    public static void assertEquals(String str, int i, int i2) {
        l80.assertEquals(str, i, i2);
    }

    public static void assertEquals(int i, int i2) {
        l80.assertEquals(i, i2);
    }
}
