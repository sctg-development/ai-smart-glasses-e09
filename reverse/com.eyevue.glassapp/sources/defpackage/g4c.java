package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class g4c extends sx3 implements f4c {
    public final a4c c;

    public g4c(a4c a4cVar, ScheduledExecutorService scheduledExecutorService) {
        super(a4cVar, scheduledExecutorService);
        this.c = a4cVar;
    }

    @Override // defpackage.y3c
    public boolean isPaused() {
        return this.c.isPaused();
    }

    @Override // defpackage.y3c
    public void pause() {
        this.c.pause();
    }

    @Override // defpackage.y3c
    public void resume() {
        this.c.resume();
    }

    @Override // defpackage.sx3, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.sx3, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }
}
