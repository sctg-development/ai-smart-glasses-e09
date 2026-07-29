package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class je6 {
    public static final String a = "ForcedSender";

    private je6() {
    }

    @ayh
    @nrf({"DiscouragedApi"})
    public static void sendBlocking(jqg<?> jqgVar, guc gucVar) {
        if (!(jqgVar instanceof rqg)) {
            l69.w(a, "Expected instance of `TransportImpl`, got `%s`.", jqgVar);
        } else {
            xqg.getInstance().getUploader().logAndUpdateState(((rqg) jqgVar).b().withPriority(gucVar), 1);
        }
    }
}
