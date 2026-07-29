package defpackage;

import eif.b;

/* JADX INFO: loaded from: classes5.dex */
public interface eif<CallbackType extends b> {

    public enum a {
        Initial,
        Starting,
        Open,
        Healthy,
        Error,
        Backoff
    }

    public interface b {
        void onClose(fhf fhfVar);

        void onOpen();
    }

    void inhibitBackoff();

    boolean isOpen();

    boolean isStarted();

    void start();

    void stop();
}
