package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qc4 {

    @dza
    public final String a;

    public qc4(@dza String str) {
        t08.checkNotNullParameter(str, "type");
        this.a = str;
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    @mkh(otherwise = 3)
    public String getType() {
        return this.a;
    }
}
