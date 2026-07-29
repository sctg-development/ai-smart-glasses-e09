package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import defpackage.j43;
import defpackage.qqh;
import defpackage.te9;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public static final String A = "ro.build.MiFavor_version";
    public static final String B = "ro.rom.version";
    public static final String C = "ro.build.rom.id";
    public static final String D = "unknown";
    public static final String u = "ro.build.version.emui";
    public static final String v = "ro.vivo.os.build.display.id";
    public static final String w = "ro.build.version.incremental";
    public static final String x = "ro.build.version.opporom";
    public static final String y = "ro.letv.release.version";
    public static final String z = "ro.build.uiversion";
    public static final String[] a = {"huawei"};
    public static final String[] b = {"vivo"};
    public static final String[] c = {"xiaomi"};
    public static final String[] d = {"oppo"};
    public static final String[] e = {"leeco", "letv"};
    public static final String[] f = {"360", "qiku"};
    public static final String[] g = {"zte"};
    public static final String[] h = {"oneplus"};
    public static final String[] i = {"nubia"};
    public static final String[] j = {"coolpad", "yulong"};
    public static final String[] k = {"lg", te9.a};
    public static final String[] l = {"google"};
    public static final String[] m = {te9.b};
    public static final String[] n = {te9.c};
    public static final String[] o = {"lenovo"};
    public static final String[] p = {"smartisan", "deltainno"};
    public static final String[] q = {"htc"};
    public static final String[] r = {"sony"};
    public static final String[] s = {"gionee", "amigo"};
    public static final String[] t = {"motorola"};
    public static a E = null;

    public static class a {
        public String a;
        public String b;

        public String getName() {
            return this.a;
        }

        public String getVersion() {
            return this.b;
        }

        public String toString() {
            return "RomInfo{name=" + this.a + ", version=" + this.b + qqh.e;
        }
    }

    private i() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    private static String getBrand() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    private static String getManufacturer() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static a getRomInfo() {
        a aVar = E;
        if (aVar != null) {
            return aVar;
        }
        E = new a();
        String brand = getBrand();
        String manufacturer = getManufacturer();
        String[] strArr = a;
        if (isRightRom(brand, manufacturer, strArr)) {
            E.a = strArr[0];
            String romVersion = getRomVersion("ro.build.version.emui");
            String[] strArrSplit = romVersion.split(j43.m);
            if (strArrSplit.length > 1) {
                E.b = strArrSplit[1];
            } else {
                E.b = romVersion;
            }
            return E;
        }
        String[] strArr2 = b;
        if (isRightRom(brand, manufacturer, strArr2)) {
            E.a = strArr2[0];
            E.b = getRomVersion("ro.vivo.os.build.display.id");
            return E;
        }
        String[] strArr3 = c;
        if (isRightRom(brand, manufacturer, strArr3)) {
            E.a = strArr3[0];
            E.b = getRomVersion("ro.build.version.incremental");
            return E;
        }
        String[] strArr4 = d;
        if (isRightRom(brand, manufacturer, strArr4)) {
            E.a = strArr4[0];
            E.b = getRomVersion(x);
            return E;
        }
        String[] strArr5 = e;
        if (isRightRom(brand, manufacturer, strArr5)) {
            E.a = strArr5[0];
            E.b = getRomVersion("ro.letv.release.version");
            return E;
        }
        String[] strArr6 = f;
        if (isRightRom(brand, manufacturer, strArr6)) {
            E.a = strArr6[0];
            E.b = getRomVersion("ro.build.uiversion");
            return E;
        }
        String[] strArr7 = g;
        if (isRightRom(brand, manufacturer, strArr7)) {
            E.a = strArr7[0];
            E.b = getRomVersion("ro.build.MiFavor_version");
            return E;
        }
        String[] strArr8 = h;
        if (isRightRom(brand, manufacturer, strArr8)) {
            E.a = strArr8[0];
            E.b = getRomVersion("ro.rom.version");
            return E;
        }
        String[] strArr9 = i;
        if (isRightRom(brand, manufacturer, strArr9)) {
            E.a = strArr9[0];
            E.b = getRomVersion("ro.build.rom.id");
            return E;
        }
        String[] strArr10 = j;
        if (isRightRom(brand, manufacturer, strArr10)) {
            E.a = strArr10[0];
        } else {
            String[] strArr11 = k;
            if (isRightRom(brand, manufacturer, strArr11)) {
                E.a = strArr11[0];
            } else {
                String[] strArr12 = l;
                if (isRightRom(brand, manufacturer, strArr12)) {
                    E.a = strArr12[0];
                } else {
                    String[] strArr13 = m;
                    if (isRightRom(brand, manufacturer, strArr13)) {
                        E.a = strArr13[0];
                    } else {
                        String[] strArr14 = n;
                        if (isRightRom(brand, manufacturer, strArr14)) {
                            E.a = strArr14[0];
                        } else {
                            String[] strArr15 = o;
                            if (isRightRom(brand, manufacturer, strArr15)) {
                                E.a = strArr15[0];
                            } else {
                                String[] strArr16 = p;
                                if (isRightRom(brand, manufacturer, strArr16)) {
                                    E.a = strArr16[0];
                                } else {
                                    String[] strArr17 = q;
                                    if (isRightRom(brand, manufacturer, strArr17)) {
                                        E.a = strArr17[0];
                                    } else {
                                        String[] strArr18 = r;
                                        if (isRightRom(brand, manufacturer, strArr18)) {
                                            E.a = strArr18[0];
                                        } else {
                                            String[] strArr19 = s;
                                            if (isRightRom(brand, manufacturer, strArr19)) {
                                                E.a = strArr19[0];
                                            } else {
                                                String[] strArr20 = t;
                                                if (isRightRom(brand, manufacturer, strArr20)) {
                                                    E.a = strArr20[0];
                                                } else {
                                                    E.a = manufacturer;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        E.b = getRomVersion("");
        return E;
    }

    private static String getRomVersion(String str) {
        String systemProperty = !TextUtils.isEmpty(str) ? getSystemProperty(str) : "";
        if (TextUtils.isEmpty(systemProperty) || systemProperty.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    systemProperty = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(systemProperty) ? "unknown" : systemProperty;
    }

    private static String getSystemProperty(String str) throws Throwable {
        String systemPropertyByShell = getSystemPropertyByShell(str);
        if (!TextUtils.isEmpty(systemPropertyByShell)) {
            return systemPropertyByShell;
        }
        String systemPropertyByStream = getSystemPropertyByStream(str);
        return (TextUtils.isEmpty(systemPropertyByStream) && Build.VERSION.SDK_INT < 28) ? getSystemPropertyByReflect(str) : systemPropertyByStream;
    }

    private static String getSystemPropertyByReflect(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getSystemPropertyByShell(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused) {
                        }
                        return line;
                    }
                    bufferedReader2.close();
                    return "";
                } catch (IOException unused2) {
                    bufferedReader = bufferedReader2;
                    if (bufferedReader == null) {
                        return "";
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
                return "";
            }
        } catch (IOException unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String getSystemPropertyByStream(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean is360() {
        return f[0].equals(getRomInfo().a);
    }

    public static boolean isCoolpad() {
        return j[0].equals(getRomInfo().a);
    }

    public static boolean isGionee() {
        return s[0].equals(getRomInfo().a);
    }

    public static boolean isGoogle() {
        return l[0].equals(getRomInfo().a);
    }

    public static boolean isHtc() {
        return q[0].equals(getRomInfo().a);
    }

    public static boolean isHuawei() {
        return a[0].equals(getRomInfo().a);
    }

    public static boolean isLeeco() {
        return e[0].equals(getRomInfo().a);
    }

    public static boolean isLenovo() {
        return o[0].equals(getRomInfo().a);
    }

    public static boolean isLg() {
        return k[0].equals(getRomInfo().a);
    }

    public static boolean isMeizu() {
        return n[0].equals(getRomInfo().a);
    }

    public static boolean isMotorola() {
        return t[0].equals(getRomInfo().a);
    }

    public static boolean isNubia() {
        return i[0].equals(getRomInfo().a);
    }

    public static boolean isOneplus() {
        return h[0].equals(getRomInfo().a);
    }

    public static boolean isOppo() {
        return d[0].equals(getRomInfo().a);
    }

    private static boolean isRightRom(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isSamsung() {
        return m[0].equals(getRomInfo().a);
    }

    public static boolean isSmartisan() {
        return p[0].equals(getRomInfo().a);
    }

    public static boolean isSony() {
        return r[0].equals(getRomInfo().a);
    }

    public static boolean isVivo() {
        return b[0].equals(getRomInfo().a);
    }

    public static boolean isXiaomi() {
        return c[0].equals(getRomInfo().a);
    }

    public static boolean isZte() {
        return g[0].equals(getRomInfo().a);
    }
}
