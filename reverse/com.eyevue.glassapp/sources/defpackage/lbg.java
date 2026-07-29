package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public final class lbg implements kbg {

    @dza
    public static final lbg a = new lbg();

    private lbg() {
    }

    @Override // defpackage.kbg
    @dza
    public pag currentTime() {
        return new pag(System.currentTimeMillis());
    }

    @Override // defpackage.kbg
    /* JADX INFO: renamed from: elapsedRealtime-UwyO8pc */
    public long mo2570elapsedRealtimeUwyO8pc() {
        dl4.a aVar = dl4.b;
        return hl4.toDuration(SystemClock.elapsedRealtime(), nl4.MILLISECONDS);
    }
}
