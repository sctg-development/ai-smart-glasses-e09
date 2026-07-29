package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@j65
public abstract class whe {

    @j65
    public static final class a extends whe {

        @dza
        public static final a a = new a();

        private a() {
            super(null);
        }
    }

    @j65
    public static final class b extends whe {

        @dza
        public static final b a = new b();

        private b() {
            super(null);
        }
    }

    public /* synthetic */ whe(oo3 oo3Var) {
        this();
    }

    public int hashCode() {
        return toString().hashCode();
    }

    @dza
    public String toString() {
        String simpleName = sdd.getOrCreateKotlinClass(getClass()).getSimpleName();
        t08.checkNotNull(simpleName);
        return simpleName;
    }

    private whe() {
    }
}
