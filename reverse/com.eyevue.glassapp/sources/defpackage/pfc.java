package defpackage;

import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@d17(emulated = true)
@vp4
public final class pfc {
    public static final v3c a = loadPatternCompiler();

    public static final class b implements v3c {
        private b() {
        }

        @Override // defpackage.v3c
        public lc2 compile(String pattern) {
            return new p68(Pattern.compile(pattern));
        }

        @Override // defpackage.v3c
        public boolean isPcreLike() {
            return true;
        }
    }

    private pfc() {
    }

    public static lc2 a(String pattern) {
        bqc.checkNotNull(pattern);
        return a.compile(pattern);
    }

    @tv1
    public static String b(@tv1 String string) {
        if (h(string)) {
            return null;
        }
        return string;
    }

    public static String c(double value) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(value));
    }

    public static <T extends Enum<T>> cqb<T> d(Class<T> enumClass, String value) {
        WeakReference<? extends Enum<?>> weakReference = iw4.a(enumClass).get(value);
        return weakReference == null ? cqb.absent() : cqb.fromNullable(enumClass.cast(weakReference.get()));
    }

    public static String e(@tv1 String string) {
        return string == null ? "" : string;
    }

    public static boolean f() {
        return a.isPcreLike();
    }

    public static ut1 g(ut1 matcher) {
        return matcher.b();
    }

    public static boolean h(@tv1 String string) {
        return string == null || string.isEmpty();
    }

    private static v3c loadPatternCompiler() {
        return new b();
    }
}
