package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class eg8 extends Error {
    public eg8() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public eg8(@k1b String str) {
        super(str);
    }

    public eg8(@k1b String str, @k1b Throwable th) {
        super(str, th);
    }

    public eg8(@k1b Throwable th) {
        super(th);
    }
}
