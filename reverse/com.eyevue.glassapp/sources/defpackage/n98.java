package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@zhe(with = q98.class)
public abstract class n98 extends a88 {

    @dza
    public static final a Companion = new a(null);

    public static final class a {
        private a() {
        }

        @dza
        public final tc8<n98> serializer() {
            return q98.a;
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }
    }

    public /* synthetic */ n98(oo3 oo3Var) {
        this();
    }

    @dza
    public abstract String getContent();

    public abstract boolean isString();

    @dza
    public String toString() {
        return getContent();
    }

    private n98() {
        super(null);
    }
}
