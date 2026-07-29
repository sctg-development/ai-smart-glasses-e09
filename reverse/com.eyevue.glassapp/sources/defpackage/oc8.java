package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface oc8 extends ub8 {

    public static final class a {
        @nxe(version = "1.1")
        public static /* synthetic */ void isVararg$annotations() {
        }
    }

    public enum b {
        INSTANCE,
        EXTENSION_RECEIVER,
        VALUE;

        public static final /* synthetic */ qv4 e = sv4.enumEntries(values());

        @dza
        public static qv4<b> getEntries() {
            return e;
        }
    }

    int getIndex();

    @dza
    b getKind();

    @k1b
    String getName();

    @dza
    uc8 getType();

    boolean isOptional();

    boolean isVararg();
}
