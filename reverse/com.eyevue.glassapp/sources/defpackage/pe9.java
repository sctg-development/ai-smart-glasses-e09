package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public interface pe9 extends g22 {

    public interface a {
        default cc0 filterTransport(cc0 cc0Var) {
            return cc0Var;
        }

        void transportInUse(boolean z);

        void transportReady();

        void transportShutdown(fhf fhfVar);

        void transportTerminated();
    }

    void shutdown(fhf fhfVar);

    void shutdownNow(fhf fhfVar);

    @aw1
    @i1b
    Runnable start(a aVar);
}
