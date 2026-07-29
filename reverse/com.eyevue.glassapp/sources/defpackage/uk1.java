package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uk1, still in use, count: 1, list:
  (r0v1 uk1) from 0x0032: SPUT (r0v1 uk1) uk1.b uk1
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes7.dex */
public final class uk1 {
    SPARSE_ARRAY,
    HASH_MAP,
    NO_CACHE;

    public static final /* synthetic */ qv4 m = sv4.enumEntries(values());

    @dza
    public static final a a = new a(null);

    @dza
    public static final uk1 b = new uk1();

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final uk1 getDEFAULT() {
            return uk1.b;
        }

        private a() {
        }
    }

    static {
    }

    private uk1() {
        super(str, i);
    }

    @dza
    public static qv4<uk1> getEntries() {
        return m;
    }

    public static uk1 valueOf(String str) {
        return (uk1) Enum.valueOf(uk1.class, str);
    }

    public static uk1[] values() {
        return (uk1[]) f.clone();
    }
}
