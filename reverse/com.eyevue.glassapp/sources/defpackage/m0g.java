package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes7.dex */
public class m0g implements ozf {
    public String a;
    public Vector<ozf> b;

    public static class a extends pzf {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(str);
            this.b = str2;
        }

        @Override // defpackage.pzf
        public void b() {
            pzf.fail(this.b);
        }
    }

    public m0g() {
        this.b = new Vector<>(10);
    }

    private void addTestMethod(Method method, List<String> list, Class<?> cls) {
        String name = method.getName();
        if (list.contains(name)) {
            return;
        }
        if (isPublicTestMethod(method)) {
            list.add(name);
            addTest(createTest(cls, name));
        } else if (isTestMethod(method)) {
            addTest(warning("Test method isn't public: " + method.getName() + wja.c + cls.getCanonicalName() + wja.d));
        }
    }

    private void addTestsFromTestCase(Class<?> cls) {
        this.a = cls.getName();
        try {
            getTestConstructor(cls);
            if (!Modifier.isPublic(cls.getModifiers())) {
                addTest(warning("Class " + cls.getName() + " is not public"));
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Class<?> superclass = cls; ozf.class.isAssignableFrom(superclass); superclass = superclass.getSuperclass()) {
                for (Method method : nea.getDeclaredMethods(superclass)) {
                    addTestMethod(method, arrayList, cls);
                }
            }
            if (this.b.size() == 0) {
                addTest(warning("No tests found in " + cls.getName()));
            }
        } catch (NoSuchMethodException unused) {
            addTest(warning("Class " + cls.getName() + " has no public constructor TestCase(String name) or TestCase()"));
        }
    }

    public static ozf createTest(Class<?> cls, String str) {
        Object objNewInstance;
        try {
            Constructor<?> testConstructor = getTestConstructor(cls);
            try {
                if (testConstructor.getParameterTypes().length == 0) {
                    objNewInstance = testConstructor.newInstance(null);
                    if (objNewInstance instanceof pzf) {
                        ((pzf) objNewInstance).setName(str);
                    }
                } else {
                    objNewInstance = testConstructor.newInstance(str);
                }
                return (ozf) objNewInstance;
            } catch (IllegalAccessException e) {
                return warning("Cannot access test case: " + str + " (" + exceptionToString(e) + wja.d);
            } catch (InstantiationException e2) {
                return warning("Cannot instantiate test case: " + str + " (" + exceptionToString(e2) + wja.d);
            } catch (InvocationTargetException e3) {
                return warning("Exception in constructor: " + str + " (" + exceptionToString(e3.getTargetException()) + wja.d);
            }
        } catch (NoSuchMethodException unused) {
            return warning("Class " + cls.getName() + " has no public constructor TestCase(String name) or TestCase()");
        }
    }

    private static String exceptionToString(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static Constructor<?> getTestConstructor(Class<?> cls) throws NoSuchMethodException {
        try {
            return cls.getConstructor(String.class);
        } catch (NoSuchMethodException unused) {
            return cls.getConstructor(null);
        }
    }

    private boolean isPublicTestMethod(Method method) {
        return isTestMethod(method) && Modifier.isPublic(method.getModifiers());
    }

    private boolean isTestMethod(Method method) {
        return method.getParameterTypes().length == 0 && method.getName().startsWith("test") && method.getReturnType().equals(Void.TYPE);
    }

    private ozf testCaseForClass(Class<?> cls) {
        if (pzf.class.isAssignableFrom(cls)) {
            return new m0g(cls.asSubclass(pzf.class));
        }
        return warning(cls.getCanonicalName() + " does not extend TestCase");
    }

    public static ozf warning(String str) {
        return new a("warning", str);
    }

    public void addTest(ozf ozfVar) {
        this.b.add(ozfVar);
    }

    public void addTestSuite(Class<? extends pzf> cls) {
        addTest(new m0g(cls));
    }

    @Override // defpackage.ozf
    public int countTestCases() {
        Iterator<ozf> it = this.b.iterator();
        int iCountTestCases = 0;
        while (it.hasNext()) {
            iCountTestCases += it.next().countTestCases();
        }
        return iCountTestCases;
    }

    public String getName() {
        return this.a;
    }

    @Override // defpackage.ozf
    public void run(d0g d0gVar) {
        for (ozf ozfVar : this.b) {
            if (d0gVar.shouldStop()) {
                return;
            } else {
                runTest(ozfVar, d0gVar);
            }
        }
    }

    public void runTest(ozf ozfVar, d0g d0gVar) {
        ozfVar.run(d0gVar);
    }

    public void setName(String str) {
        this.a = str;
    }

    public ozf testAt(int i) {
        return this.b.get(i);
    }

    public int testCount() {
        return this.b.size();
    }

    public Enumeration<ozf> tests() {
        return this.b.elements();
    }

    public String toString() {
        return getName() != null ? getName() : super.toString();
    }

    public m0g(Class<?> cls) {
        this.b = new Vector<>(10);
        addTestsFromTestCase(cls);
    }

    public m0g(Class<? extends pzf> cls, String str) {
        this(cls);
        setName(str);
    }

    public m0g(String str) {
        this.b = new Vector<>(10);
        setName(str);
    }

    public m0g(Class<?>... clsArr) {
        this.b = new Vector<>(10);
        for (Class<?> cls : clsArr) {
            addTest(testCaseForClass(cls));
        }
    }

    public m0g(Class<? extends pzf>[] clsArr, String str) {
        this(clsArr);
        setName(str);
    }
}
