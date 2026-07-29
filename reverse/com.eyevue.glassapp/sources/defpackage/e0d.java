package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class e0d {

    @dza
    public final j53 a;

    @dza
    public final bn1 b;

    public e0d(@dza j53 j53Var, @dza bn1 bn1Var) {
        t08.checkNotNullParameter(j53Var, "callingRequest");
        t08.checkNotNullParameter(bn1Var, "callingAppInfo");
        this.a = j53Var;
        this.b = bn1Var;
    }

    @dza
    public final bn1 getCallingAppInfo() {
        return this.b;
    }

    @dza
    public final j53 getCallingRequest() {
        return this.a;
    }
}
