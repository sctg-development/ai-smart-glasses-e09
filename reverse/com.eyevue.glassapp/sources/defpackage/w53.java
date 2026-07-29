package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCreatePublicKeyCredentialException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreatePublicKeyCredentialException.kt\nandroidx/credentials/exceptions/publickeycredential/CreatePublicKeyCredentialException\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
public class w53 extends f53 {

    @dza
    public static final a d = new a(null);

    @dza
    public final String c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY})
        public final f53 createFrom(@dza String str, @k1b String str2) {
            t08.checkNotNullParameter(str, "type");
            try {
                if (zlf.contains$default((CharSequence) str, (CharSequence) "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false, 2, (Object) null)) {
                    return v53.f.createFrom(str, str2);
                }
                throw new mj6();
            } catch (mj6 unused) {
                return new e53(str, str2);
            }
        }

        private a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public w53(@dza String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
        t08.checkNotNullParameter(str, "type");
    }

    @lb8
    @dza
    @fpd({fpd.a.LIBRARY})
    public static final f53 createFrom(@dza String str, @k1b String str2) {
        return d.createFrom(str, str2);
    }

    @Override // defpackage.f53
    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public String getType() {
        return this.c;
    }

    public /* synthetic */ w53(String str, CharSequence charSequence, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? null : charSequence);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public w53(@dza String str, @k1b CharSequence charSequence) {
        super(str, charSequence);
        t08.checkNotNullParameter(str, "type");
        this.c = str;
        if (getType().length() <= 0) {
            throw new IllegalArgumentException("type must not be empty");
        }
    }
}
