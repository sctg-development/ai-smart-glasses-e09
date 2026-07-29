package defpackage;

import android.util.Log;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class l10 {
    public static final String c = "ApiUtils";
    public Map<Class, c> a;
    public Map<Class, Class> b;

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.CLASS)
    public @interface b {
        boolean isMock() default false;
    }

    public static class c {
    }

    public static class d {
        public static final l10 a = new l10();

        private d() {
        }
    }

    @l1b
    public static <T extends c> T getApi(@kya Class<T> cls) {
        if (cls != null) {
            return (T) getInstance().getApiInner(cls);
        }
        throw new NullPointerException("Argument 'apiClass' of type Class<T> (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <Result> Result getApiInner(Class cls) {
        Result result = (Result) ((c) this.a.get(cls));
        if (result != null) {
            return result;
        }
        synchronized (cls) {
            try {
                Result result2 = (Result) ((c) this.a.get(cls));
                if (result2 != null) {
                    return result2;
                }
                Class cls2 = this.b.get(cls);
                if (cls2 == null) {
                    Log.e(c, "The <" + cls + "> doesn't implement.");
                    return null;
                }
                try {
                    Result result3 = (Result) ((c) cls2.newInstance());
                    this.a.put(cls, (c) result3);
                    return result3;
                } catch (Exception unused) {
                    Log.e(c, "The <" + cls2 + "> has no parameterless constructor.");
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static l10 getInstance() {
        return d.a;
    }

    private void init() {
    }

    public static void register(@l1b Class<? extends c> cls) {
        if (cls == null) {
            return;
        }
        getInstance().registerImpl(cls);
    }

    private void registerImpl(Class cls) {
        this.b.put(cls.getSuperclass(), cls);
    }

    @kya
    public static String toString_() {
        String string = getInstance().toString();
        if (string != null) {
            return string;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ApiUtils.toString_() marked by @androidx.annotation.NonNull");
    }

    public String toString() {
        return "ApiUtils: " + this.b;
    }

    private l10() {
        this.a = new ConcurrentHashMap();
        this.b = new HashMap();
        init();
    }
}
