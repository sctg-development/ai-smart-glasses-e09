package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class ve8 {

    @dza
    public final oc3.a a;

    private ve8(oc3.a aVar) {
        this.a = aVar;
    }

    @dza
    public final oc3 build$com_google_firebase_firebase_crashlytics() {
        oc3 oc3VarBuild = this.a.build();
        t08.checkNotNullExpressionValue(oc3VarBuild, "build(...)");
        return oc3VarBuild;
    }

    public final void key(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "key");
        this.a.putBoolean(str, z);
    }

    public final void key(@dza String str, double d) {
        t08.checkNotNullParameter(str, "key");
        this.a.putDouble(str, d);
    }

    public ve8() {
        this(new oc3.a());
    }

    public final void key(@dza String str, float f) {
        t08.checkNotNullParameter(str, "key");
        this.a.putFloat(str, f);
    }

    public final void key(@dza String str, int i) {
        t08.checkNotNullParameter(str, "key");
        this.a.putInt(str, i);
    }

    public final void key(@dza String str, long j) {
        t08.checkNotNullParameter(str, "key");
        this.a.putLong(str, j);
    }

    public final void key(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(str2, "value");
        this.a.putString(str, str2);
    }
}
