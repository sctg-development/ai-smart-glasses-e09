package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class tn5 extends pm5 {

    @kya
    public final a a;

    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public tn5(@kya a aVar) {
        this.a = aVar;
    }

    @kya
    public a getStatus() {
        return this.a;
    }

    public tn5(@kya String str, @kya a aVar) {
        super(str);
        this.a = aVar;
    }

    public tn5(@kya String str, @kya a aVar, @kya Throwable th) {
        super(str, th);
        this.a = aVar;
    }
}
