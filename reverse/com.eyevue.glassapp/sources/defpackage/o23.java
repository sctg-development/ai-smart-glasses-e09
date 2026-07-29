package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class o23 {

    @dza
    public static final o23 a = new o23();
    public static gre b;

    private o23() {
    }

    @mkh
    public static /* synthetic */ void getSharedSessionRepository$com_google_firebase_firebase_sessions$annotations() {
    }

    @lb8
    public static final void notifyCrashOccurred() {
        try {
            if (b == null) {
                a.setSharedSessionRepository$com_google_firebase_firebase_sessions(gre.a.getInstance());
            }
            o23 o23Var = a;
            if (o23Var.getSharedSessionRepository$com_google_firebase_firebase_sessions().isInForeground()) {
                o23Var.getSharedSessionRepository$com_google_firebase_firebase_sessions().appBackground();
            }
        } catch (Exception unused) {
        }
    }

    @dza
    public final gre getSharedSessionRepository$com_google_firebase_firebase_sessions() {
        gre greVar = b;
        if (greVar != null) {
            return greVar;
        }
        t08.throwUninitializedPropertyAccessException("sharedSessionRepository");
        return null;
    }

    public final void setSharedSessionRepository$com_google_firebase_firebase_sessions(@dza gre greVar) {
        t08.checkNotNullParameter(greVar, "<set-?>");
        b = greVar;
    }
}
