package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 1)
public final class jsd {

    @dza
    public static final jsd a = new jsd();

    @dza
    public static final String b = "RomUtils--->";
    public static final int c = 0;

    private jsd() {
    }

    @lb8
    public static final double getEmuiVersion() throws Throwable {
        try {
            String systemProperty = getSystemProperty("ro.build.version.emui");
            t08.checkNotNull(systemProperty);
            String strSubstring = systemProperty.substring(zlf.indexOf$default((CharSequence) systemProperty, j43.m, 0, false, 6, (Object) null) + 1);
            t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Double.parseDouble(strSubstring);
        } catch (Exception e) {
            e.printStackTrace();
            return 4.0d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0044: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:11:0x0044 */
    @lb8
    @k1b
    public static final String getSystemProperty(@dza String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        t08.checkNotNullParameter(str, "propName");
        BufferedReader bufferedReader3 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        Log.e(b, "Exception while closing InputStream", e);
                    }
                    return line;
                } catch (Exception e2) {
                    e = e2;
                    Log.e(b, "Unable to read sysprop " + str, e);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            Log.e(b, "Exception while closing InputStream", e3);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader3 = bufferedReader2;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e4) {
                        Log.e(b, "Exception while closing InputStream", e4);
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader3 != null) {
                bufferedReader3.close();
            }
            throw th;
        }
    }

    public final boolean checkIs360Rom() {
        String str = Build.MANUFACTURER;
        t08.checkNotNullExpressionValue(str, "MANUFACTURER");
        if (!zlf.contains$default((CharSequence) str, (CharSequence) "QiKU", false, 2, (Object) null)) {
            t08.checkNotNullExpressionValue(str, "MANUFACTURER");
            if (!zlf.contains$default((CharSequence) str, (CharSequence) "360", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean checkIsHuaweiRom() {
        String str = Build.MANUFACTURER;
        t08.checkNotNullExpressionValue(str, "MANUFACTURER");
        return zlf.contains$default((CharSequence) str, (CharSequence) bh9.a.a, false, 2, (Object) null);
    }

    public final boolean checkIsMeizuRom() throws Throwable {
        String systemProperty = getSystemProperty("ro.build.display.id");
        if (TextUtils.isEmpty(systemProperty)) {
            return false;
        }
        t08.checkNotNull(systemProperty);
        if (!zlf.contains$default((CharSequence) systemProperty, (CharSequence) "flyme", false, 2, (Object) null)) {
            String lowerCase = systemProperty.toLowerCase(Locale.ROOT);
            t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!zlf.contains$default((CharSequence) lowerCase, (CharSequence) "flyme", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean checkIsMiuiRom() {
        return !TextUtils.isEmpty(getSystemProperty(xbc.l));
    }

    public final boolean checkIsOppoRom() {
        String str = Build.MANUFACTURER;
        t08.checkNotNullExpressionValue(str, "MANUFACTURER");
        if (!zlf.contains$default((CharSequence) str, (CharSequence) bh9.a.c, false, 2, (Object) null)) {
            t08.checkNotNullExpressionValue(str, "MANUFACTURER");
            if (!zlf.contains$default((CharSequence) str, (CharSequence) "oppo", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean checkIsVivoRom() {
        String str = Build.MANUFACTURER;
        t08.checkNotNullExpressionValue(str, "MANUFACTURER");
        if (!zlf.contains$default((CharSequence) str, (CharSequence) bh9.a.d, false, 2, (Object) null)) {
            t08.checkNotNullExpressionValue(str, "MANUFACTURER");
            if (!zlf.contains$default((CharSequence) str, (CharSequence) "vivo", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }
}
