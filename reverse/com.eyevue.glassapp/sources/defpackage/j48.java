package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class j48 extends agc {

    @p9f({"SMAP\nJDK7PlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JDK7PlatformImplementations.kt\nkotlin/internal/jdk7/JDK7PlatformImplementations$ReflectSdkVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
    public static final class a {

        @dza
        public static final a a = new a();

        @cb8
        @k1b
        public static final Integer b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            b = num2;
        }

        private a() {
        }
    }

    private final boolean sdkIsNullOrAtLeast(int i) {
        Integer num = a.b;
        return num == null || num.intValue() >= i;
    }

    @Override // defpackage.agc
    public void addSuppressed(@dza Throwable th, @dza Throwable th2) throws IllegalAccessException, InvocationTargetException {
        t08.checkNotNullParameter(th, "cause");
        t08.checkNotNullParameter(th2, "exception");
        if (sdkIsNullOrAtLeast(19)) {
            th.addSuppressed(th2);
        } else {
            super.addSuppressed(th, th2);
        }
    }

    @Override // defpackage.agc
    @dza
    public List<Throwable> getSuppressed(@dza Throwable th) {
        t08.checkNotNullParameter(th, "exception");
        if (!sdkIsNullOrAtLeast(19)) {
            return super.getSuppressed(th);
        }
        Throwable[] suppressed = th.getSuppressed();
        t08.checkNotNullExpressionValue(suppressed, "getSuppressed(...)");
        return q70.asList(suppressed);
    }
}
