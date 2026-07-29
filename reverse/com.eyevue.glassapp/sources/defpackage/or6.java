package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class or6 extends Exception {

    @dza
    public final String a;

    @k1b
    public final CharSequence b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public or6(@dza String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
        t08.checkNotNullParameter(str, "type");
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @k1b
    public CharSequence getErrorMessage() {
        return this.b;
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public String getType() {
        return this.a;
    }

    public /* synthetic */ or6(String str, CharSequence charSequence, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? null : charSequence);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public or6(@dza String str, @k1b CharSequence charSequence) {
        super(charSequence != null ? charSequence.toString() : null);
        t08.checkNotNullParameter(str, "type");
        this.a = str;
        this.b = charSequence;
    }
}
