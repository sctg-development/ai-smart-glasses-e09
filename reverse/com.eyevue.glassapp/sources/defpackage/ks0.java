package defpackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.text.NumberFormat;
import java.util.Properties;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ks0 implements wzf {
    public static final String b = "suite";
    public static Properties c = null;
    public static int d = getPreference("maxmessage", 500);
    public static boolean e = true;
    public boolean a = true;

    public static boolean b(String str) {
        String[] strArr = {"junit.framework.TestCase", "junit.framework.TestResult", "junit.framework.TestSuite", "junit.framework.Assert.", "junit.swingui.TestRunner", "junit.awtui.TestRunner", "junit.textui.TestRunner", "java.lang.reflect.Method.invoke("};
        for (int i = 0; i < 8; i++) {
            if (str.indexOf(strArr[i]) > 0) {
                return true;
            }
        }
        return false;
    }

    public static Properties c() throws Throwable {
        if (c == null) {
            Properties properties = new Properties();
            c = properties;
            properties.put("loading", "true");
            c.put("filterstack", "true");
            readPreferences();
        }
        return c;
    }

    public static void g(Properties properties) {
        c = properties;
    }

    public static String getFilteredTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return getFilteredTrace(stringWriter.toString());
    }

    public static String getPreference(String str) {
        return c().getProperty(str);
    }

    private static File getPreferencesFile() {
        return new File(System.getProperty("user.home"), "junit.properties");
    }

    public static boolean h() {
        return (getPreference("filterstack").equals("true") && e) ? false : true;
    }

    private static void readPreferences() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(getPreferencesFile());
                try {
                    g(new Properties(c()));
                    c().load(fileInputStream);
                    fileInputStream.close();
                } catch (IOException unused) {
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 == null) {
                    } else {
                        fileInputStream2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
    }

    public static void savePreferences() throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(getPreferencesFile());
        try {
            c().store(fileOutputStream, "");
        } finally {
            fileOutputStream.close();
        }
    }

    public static void setPreference(String str, String str2) {
        c().put(str, str2);
    }

    public static String truncate(String str) {
        if (d == -1 || str.length() <= d) {
            return str;
        }
        return str.substring(0, d) + "...";
    }

    public void a() {
    }

    @Override // defpackage.wzf
    public synchronized void addError(ozf ozfVar, Throwable th) {
        testFailed(1, ozfVar, th);
    }

    @Override // defpackage.wzf
    public synchronized void addFailure(ozf ozfVar, q80 q80Var) {
        testFailed(2, ozfVar, q80Var);
    }

    public Class<?> d(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    public String e(String[] strArr) {
        String strExtractClassName = null;
        int i = 0;
        while (i < strArr.length) {
            if (strArr[i].equals("-noloading")) {
                setLoading(false);
            } else if (strArr[i].equals("-nofilterstack")) {
                e = false;
            } else if (strArr[i].equals("-c")) {
                i++;
                if (strArr.length > i) {
                    strExtractClassName = extractClassName(strArr[i]);
                } else {
                    System.out.println("Missing Test class name");
                }
            } else {
                strExtractClassName = strArr[i];
            }
            i++;
        }
        return strExtractClassName;
    }

    public String elapsedTimeAsString(long j) {
        return NumberFormat.getInstance().format(j / 1000.0d);
    }

    @Override // defpackage.wzf
    public synchronized void endTest(ozf ozfVar) {
        testEnded(ozfVar.toString());
    }

    public String extractClassName(String str) {
        return str.startsWith("Default package for") ? str.substring(str.lastIndexOf(".") + 1) : str;
    }

    public abstract void f(String str);

    public ozf getTest(String str) {
        if (str.length() <= 0) {
            a();
            return null;
        }
        try {
            Class<?> clsD = d(str);
            try {
                Method method = clsD.getMethod(b, null);
                if (!Modifier.isStatic(method.getModifiers())) {
                    f("Suite() method must be static");
                    return null;
                }
                try {
                    ozf ozfVar = (ozf) method.invoke(null, null);
                    if (ozfVar == null) {
                        return ozfVar;
                    }
                    a();
                    return ozfVar;
                } catch (IllegalAccessException e2) {
                    f("Failed to invoke suite():" + e2.toString());
                    return null;
                } catch (InvocationTargetException e3) {
                    f("Failed to invoke suite():" + e3.getTargetException().toString());
                    return null;
                }
            } catch (Exception unused) {
                a();
                return new m0g(clsD);
            }
        } catch (ClassNotFoundException e4) {
            String message = e4.getMessage();
            if (message != null) {
                str = message;
            }
            f("Class not found \"" + str + "\"");
            return null;
        } catch (Exception e5) {
            f("Error: " + e5.toString());
            return null;
        }
    }

    public boolean i() {
        return getPreference("loading").equals("true") && this.a;
    }

    public void setLoading(boolean z) {
        this.a = z;
    }

    @Override // defpackage.wzf
    public synchronized void startTest(ozf ozfVar) {
        testStarted(ozfVar.toString());
    }

    public abstract void testEnded(String str);

    public abstract void testFailed(int i, ozf ozfVar, Throwable th);

    public abstract void testStarted(String str);

    public static int getPreference(String str, int i) {
        String preference = getPreference(str);
        if (preference == null) {
            return i;
        }
        try {
            return Integer.parseInt(preference);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static String getFilteredTrace(String str) {
        if (h()) {
            return str;
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (!b(line)) {
                        printWriter.println(line);
                    }
                } else {
                    return stringWriter.toString();
                }
            } catch (Exception unused) {
                return str;
            }
        }
    }
}
