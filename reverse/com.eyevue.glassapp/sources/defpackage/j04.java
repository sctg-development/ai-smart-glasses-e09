package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class j04 implements Serializable {
    private static final long serialVersionUID = 1;
    public final Collection<j04> a;
    public final String b;
    public final Serializable c;
    public final Annotation[] d;
    public volatile Class<?> e;
    public static final Pattern f = Pattern.compile("([\\s\\S]*)\\((.*)\\)");
    public static final j04 m = new j04(null, "No Tests", new Annotation[0]);
    public static final j04 C = new j04(null, "Test mechanism", new Annotation[0]);

    private j04(Class<?> cls, String str, Annotation... annotationArr) {
        this(cls, str, str, annotationArr);
    }

    public static j04 createSuiteDescription(String str, Annotation... annotationArr) {
        return new j04(null, str, annotationArr);
    }

    public static j04 createTestDescription(String str, String str2, Annotation... annotationArr) {
        return new j04(null, formatDisplayName(str2, str), annotationArr);
    }

    private static String formatDisplayName(String str, String str2) {
        return String.format("%s(%s)", str, str2);
    }

    private String methodAndClassNamePatternGroupOrDefault(int i, String str) {
        Matcher matcher = f.matcher(toString());
        return matcher.matches() ? matcher.group(i) : str;
    }

    public void addChild(j04 j04Var) {
        this.a.add(j04Var);
    }

    public j04 childlessCopy() {
        return new j04(this.e, this.b, this.d);
    }

    public boolean equals(Object obj) {
        if (obj instanceof j04) {
            return this.c.equals(((j04) obj).c);
        }
        return false;
    }

    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        for (Annotation annotation : this.d) {
            if (annotation.annotationType().equals(cls)) {
                return cls.cast(annotation);
            }
        }
        return null;
    }

    public Collection<Annotation> getAnnotations() {
        return Arrays.asList(this.d);
    }

    public ArrayList<j04> getChildren() {
        return new ArrayList<>(this.a);
    }

    public String getClassName() {
        return this.e != null ? this.e.getName() : methodAndClassNamePatternGroupOrDefault(2, toString());
    }

    public String getDisplayName() {
        return this.b;
    }

    public String getMethodName() {
        return methodAndClassNamePatternGroupOrDefault(1, null);
    }

    public Class<?> getTestClass() {
        if (this.e != null) {
            return this.e;
        }
        String className = getClassName();
        if (className == null) {
            return null;
        }
        try {
            this.e = Class.forName(className, false, getClass().getClassLoader());
            return this.e;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public boolean isEmpty() {
        return equals(m);
    }

    public boolean isSuite() {
        return !isTest();
    }

    public boolean isTest() {
        return this.a.isEmpty();
    }

    public int testCount() {
        if (isTest()) {
            return 1;
        }
        Iterator<j04> it = this.a.iterator();
        int iTestCount = 0;
        while (it.hasNext()) {
            iTestCount += it.next().testCount();
        }
        return iTestCount;
    }

    public String toString() {
        return getDisplayName();
    }

    private j04(Class<?> cls, String str, Serializable serializable, Annotation... annotationArr) {
        this.a = new ConcurrentLinkedQueue();
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("The display name must not be empty.");
        }
        if (serializable == null) {
            throw new IllegalArgumentException("The unique id must not be null.");
        }
        this.e = cls;
        this.b = str;
        this.c = serializable;
        this.d = annotationArr;
    }

    public static j04 createSuiteDescription(String str, Serializable serializable, Annotation... annotationArr) {
        return new j04(null, str, serializable, annotationArr);
    }

    public static j04 createTestDescription(Class<?> cls, String str, Annotation... annotationArr) {
        return new j04(cls, formatDisplayName(str, cls.getName()), annotationArr);
    }

    public static j04 createSuiteDescription(Class<?> cls) {
        return new j04(cls, cls.getName(), cls.getAnnotations());
    }

    public static j04 createTestDescription(Class<?> cls, String str) {
        return new j04(cls, formatDisplayName(str, cls.getName()), new Annotation[0]);
    }

    public static j04 createTestDescription(String str, String str2, Serializable serializable) {
        return new j04(null, formatDisplayName(str2, str), serializable, new Annotation[0]);
    }
}
