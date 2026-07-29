package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.blankj.utilcode.util.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
public final class xbc {
    public static final String l = "ro.miui.ui.version.name";
    public static final String m = "ro.build.version.emui";
    public static final String n = "ro.vivo.os.build.display.id";
    public static final String o = "ro.build.version.incremental";
    public static final String q = "ro.letv.release.version";
    public static final String r = "ro.build.uiversion";
    public static final String s = "ro.build.MiFavor_version";
    public static final String t = "ro.rom.version";
    public static final String u = "ro.build.rom.id";
    public static final String[] a = {"huawei"};
    public static final String[] b = {"vivo"};
    public static final String[] c = {"xiaomi"};
    public static final String[] d = {"oppo"};
    public static final String[] e = {"leeco", "letv"};
    public static final String[] f = {"360", "qiku"};
    public static final String[] g = {"zte"};
    public static final String[] h = {"oneplus"};
    public static final String[] i = {"nubia"};
    public static final String[] j = {te9.b};
    public static final String[] k = {"honor"};
    public static final String[] p = {i.x, "ro.build.version.oplusrom.display"};
    public static final String[] v = {"msc.config.magic.version", "ro.build.version.magic"};

    private xbc() {
    }

    @l1b
    public static String a() {
        String brand = getBrand();
        String manufacturer = getManufacturer();
        if (isRightRom(brand, manufacturer, a)) {
            String propertyName = getPropertyName("ro.build.version.emui");
            String[] strArrSplit = propertyName.split(j43.m);
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
            return propertyName.contains("EmotionUI") ? propertyName.replaceFirst("EmotionUI\\s*", "") : propertyName;
        }
        if (isRightRom(brand, manufacturer, b)) {
            return getPropertyName("ro.vivo.os.build.display.id");
        }
        if (isRightRom(brand, manufacturer, c)) {
            return getPropertyName("ro.build.version.incremental");
        }
        int i2 = 0;
        if (isRightRom(brand, manufacturer, d)) {
            String[] strArr = p;
            int length = strArr.length;
            while (i2 < length) {
                String str = strArr[i2];
                String propertyName2 = getPropertyName(str);
                if (!TextUtils.isEmpty(str)) {
                    return propertyName2;
                }
                i2++;
            }
            return "";
        }
        if (isRightRom(brand, manufacturer, e)) {
            return getPropertyName("ro.letv.release.version");
        }
        if (isRightRom(brand, manufacturer, f)) {
            return getPropertyName("ro.build.uiversion");
        }
        if (isRightRom(brand, manufacturer, g)) {
            return getPropertyName("ro.build.MiFavor_version");
        }
        if (isRightRom(brand, manufacturer, h)) {
            return getPropertyName("ro.rom.version");
        }
        if (isRightRom(brand, manufacturer, i)) {
            return getPropertyName("ro.build.rom.id");
        }
        if (!isRightRom(brand, manufacturer, k)) {
            return getPropertyName("");
        }
        String[] strArr2 = v;
        int length2 = strArr2.length;
        while (i2 < length2) {
            String str2 = strArr2[i2];
            String propertyName3 = getPropertyName(str2);
            if (!TextUtils.isEmpty(str2)) {
                return propertyName3;
            }
            i2++;
        }
        return "";
    }

    public static boolean b() {
        for (String str : p) {
            if (!TextUtils.isEmpty(getPropertyName(str))) {
                return true;
            }
        }
        return false;
    }

    public static boolean c() {
        return !TextUtils.isEmpty(getPropertyName("ro.build.version.emui"));
    }

    public static boolean d() {
        if (!bw.c()) {
            return false;
        }
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "Harmony".equalsIgnoreCase(String.valueOf(cls.getMethod("getOsBrand", null).invoke(cls, null)));
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean e() {
        return isRightRom(getBrand(), getManufacturer(), k);
    }

    public static boolean f() {
        return !TextUtils.isEmpty(getPropertyName(l));
    }

    @nrf({"PrivateApi"})
    public static boolean g() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return Boolean.parseBoolean(String.valueOf(cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(cls, "persist.sys.miui_optimization", Boolean.valueOf(!"1".equals(String.valueOf(cls.getMethod("get", String.class, String.class).invoke(cls, "ro.miui.cts", "")))))));
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return true;
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            return true;
        } catch (NoSuchMethodException e4) {
            e4.printStackTrace();
            return true;
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            return true;
        }
    }

    private static String getBrand() {
        return Build.BRAND.toLowerCase();
    }

    private static String getManufacturer() {
        return Build.MANUFACTURER.toLowerCase();
    }

    private static String getPropertyName(String str) {
        return !TextUtils.isEmpty(str) ? getSystemProperty(str) : "";
    }

    private static String getSystemProperty(String str) throws Throwable {
        String systemPropertyByShell = getSystemPropertyByShell(str);
        if (!TextUtils.isEmpty(systemPropertyByShell)) {
            return systemPropertyByShell;
        }
        String systemPropertyByStream = getSystemPropertyByStream(str);
        return (TextUtils.isEmpty(systemPropertyByStream) && Build.VERSION.SDK_INT < 28) ? getSystemPropertyByReflect(str) : systemPropertyByStream;
    }

    @nrf({"PrivateApi"})
    private static String getSystemPropertyByReflect(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return "";
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            return "";
        } catch (NoSuchMethodException e4) {
            e4.printStackTrace();
            return "";
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            return "";
        }
    }

    private static String getSystemPropertyByShell(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            bufferedReader2.close();
                            return "";
                        }
                        try {
                            bufferedReader2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return line;
                    } catch (IOException e3) {
                        e = e3;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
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
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e6) {
            e6.printStackTrace();
            return "";
        }
    }

    private static String getSystemPropertyByStream(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return "";
        } catch (IOException e3) {
            e3.printStackTrace();
            return "";
        }
    }

    @nrf({"PrivateApi"})
    public static boolean h() {
        return isRightRom(getBrand(), getManufacturer(), j);
    }

    public static boolean i() {
        return !TextUtils.isEmpty(getPropertyName("ro.vivo.os.build.display.id"));
    }

    private static boolean isRightRom(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }
}
