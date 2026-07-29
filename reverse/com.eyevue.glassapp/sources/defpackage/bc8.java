package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface bc8<R> extends vb8<R>, km6<R> {

    public static final class a {
        @nxe(version = "1.1")
        public static /* synthetic */ void isExternal$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isInfix$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isInline$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isOperator$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isSuspend$annotations() {
        }
    }

    boolean isExternal();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    @Override // defpackage.vb8
    boolean isSuspend();
}
