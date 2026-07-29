package defpackage;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public interface ble extends ey7<kx7.l> {
    ScheduledExecutorService getScheduledExecutorService();

    void shutdown();

    void shutdownNow(fhf fhfVar);
}
