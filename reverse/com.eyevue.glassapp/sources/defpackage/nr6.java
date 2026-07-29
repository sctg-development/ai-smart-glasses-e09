package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nGetCredentialCustomException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetCredentialCustomException.kt\nandroidx/credentials/exceptions/GetCredentialCustomException\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class nr6 extends or6 {

    @dza
    public final String c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public nr6(@dza String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
        t08.checkNotNullParameter(str, "type");
    }

    @Override // defpackage.or6
    @dza
    public String getType() {
        return this.c;
    }

    public /* synthetic */ nr6(String str, CharSequence charSequence, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? null : charSequence);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public nr6(@dza String str, @k1b CharSequence charSequence) {
        super(str, charSequence);
        t08.checkNotNullParameter(str, "type");
        this.c = str;
        if (getType().length() <= 0) {
            throw new IllegalArgumentException("type must not be empty");
        }
    }
}
