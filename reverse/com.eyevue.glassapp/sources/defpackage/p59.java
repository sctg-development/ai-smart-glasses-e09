package defpackage;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class p59 {
    public static boolean a = true;
    public static final String b = "A.I.Kit";
    public static final String c = System.getProperty("line.separator");
    public static final int d = 4;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 4;
    public static final int i = 5;
    public static final int j = 6;
    public static final int k = 7;

    public static void a() {
        printLog(6, null, b);
    }

    public static void d() {
        printLog(2, null, b);
    }

    public static void e() {
        printLog(5, null, b);
    }

    public static void i() {
        printLog(3, null, b);
    }

    public static void init(boolean z) {
        a = z;
    }

    public static void json(String str) {
        printLog(7, null, str);
    }

    private static void printLine(String str, boolean z) {
        q1i.e(str, z ? "╔═══════════════════════════════════════════════════════════════════════════════════════" : "╚═══════════════════════════════════════════════════════════════════════════════════════");
    }

    private static void printLog(int i2, String str, Object obj) {
        if (a) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String fileName = stackTrace[4].getFileName();
            String methodName = stackTrace[4].getMethodName();
            int lineNumber = stackTrace[4].getLineNumber();
            if (str == null) {
                str = fileName;
            }
            String str2 = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
            StringBuilder sb = new StringBuilder();
            sb.append("[ (");
            sb.append(fileName);
            sb.append(j9h.c);
            sb.append(lineNumber);
            sb.append(")#");
            sb.append(str2);
            sb.append(" ] ");
            String string = obj == null ? "Log with null Object" : obj.toString();
            if (string != null && i2 != 7) {
                sb.append(string);
            }
            String string2 = sb.toString();
            switch (i2) {
                case 1:
                    q1i.d(str, string2);
                    break;
                case 2:
                    q1i.a(str, string2);
                    break;
                case 3:
                    q1i.c(str, string2);
                    break;
                case 4:
                    q1i.e(str, string2);
                    break;
                case 5:
                    q1i.b(str, string2);
                    break;
                case 6:
                    q1i.f(str, string2);
                    break;
                case 7:
                    if (TextUtils.isEmpty(string)) {
                        q1i.a(str, "Empty or Null json content");
                    } else {
                        try {
                            String string3 = string.startsWith("{") ? new JSONObject(string).toString(4) : string.startsWith("[") ? new JSONArray(string).toString(4) : null;
                            printLine(str, true);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(string2);
                            String str3 = c;
                            sb2.append(str3);
                            sb2.append(string3);
                            String[] strArrSplit = sb2.toString().split(str3);
                            StringBuilder sb3 = new StringBuilder();
                            for (String str4 : strArrSplit) {
                                sb3.append("║ ");
                                sb3.append(str4);
                                sb3.append(c);
                            }
                            if (sb3.toString().length() > 3200) {
                                q1i.e(str, "jsonContent.length = " + sb3.toString().length());
                                int length = sb3.toString().length() / 3200;
                                int i3 = 0;
                                while (i3 <= length) {
                                    int i4 = i3 + 1;
                                    int i5 = i4 * 3200;
                                    q1i.e(str, i5 >= sb3.toString().length() ? sb3.toString().substring(i3 * 3200) : sb3.toString().substring(i3 * 3200, i5));
                                    i3 = i4;
                                }
                            } else {
                                q1i.e(str, sb3.toString());
                            }
                            printLine(str, false);
                        } catch (JSONException e2) {
                            e(str, e2.getCause().getMessage() + "\n" + string);
                            return;
                        }
                    }
                    break;
            }
        }
    }

    public static void v() {
        printLog(1, null, b);
    }

    public static void w() {
        printLog(4, null, b);
    }

    public static void a(Object obj) {
        printLog(6, null, obj);
    }

    public static void d(Object obj) {
        printLog(2, null, obj);
    }

    public static void e(Object obj) {
        printLog(5, null, obj);
    }

    public static void i(Object obj) {
        printLog(3, null, obj);
    }

    public static void json(String str, String str2) {
        printLog(7, str, str2);
    }

    public static void v(Object obj) {
        printLog(1, null, obj);
    }

    public static void w(Object obj) {
        printLog(4, null, obj);
    }

    public static void a(String str, Object obj) {
        printLog(6, str, obj);
    }

    public static void d(String str, Object obj) {
        printLog(2, str, obj);
    }

    public static void e(String str, Object obj) {
        printLog(5, str, obj);
    }

    public static void i(String str, Object obj) {
        printLog(3, str, obj);
    }

    public static void v(String str, String str2) {
        printLog(1, str, str2);
    }

    public static void w(String str, Object obj) {
        printLog(4, str, obj);
    }
}
