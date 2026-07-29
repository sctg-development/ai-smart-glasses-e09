package androidx.media3.exoplayer;

import defpackage.khc;
import defpackage.l1b;
import defpackage.nz9;
import defpackage.p15;
import defpackage.r80;
import defpackage.udf;
import defpackage.v22;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements nz9 {
    public final udf a;
    public final a b;

    @l1b
    public q c;

    @l1b
    public nz9 d;
    public boolean e = true;
    public boolean f;

    public interface a {
        void onPlaybackParametersChanged(khc khcVar);
    }

    public f(a aVar, v22 v22Var) {
        this.b = aVar;
        this.a = new udf(v22Var);
    }

    private boolean shouldUseStandaloneClock(boolean z) {
        q qVar = this.c;
        return qVar == null || qVar.isEnded() || (z && this.c.getState() != 2) || (!this.c.isReady() && (z || this.c.hasReadStreamToEnd()));
    }

    private void syncClocks(boolean z) {
        if (shouldUseStandaloneClock(z)) {
            this.e = true;
            if (this.f) {
                this.a.start();
                return;
            }
            return;
        }
        nz9 nz9Var = (nz9) r80.checkNotNull(this.d);
        long positionUs = nz9Var.getPositionUs();
        if (this.e) {
            if (positionUs < this.a.getPositionUs()) {
                this.a.stop();
                return;
            } else {
                this.e = false;
                if (this.f) {
                    this.a.start();
                }
            }
        }
        this.a.resetPosition(positionUs);
        khc playbackParameters = nz9Var.getPlaybackParameters();
        if (playbackParameters.equals(this.a.getPlaybackParameters())) {
            return;
        }
        this.a.setPlaybackParameters(playbackParameters);
        this.b.onPlaybackParametersChanged(playbackParameters);
    }

    @Override // defpackage.nz9
    public khc getPlaybackParameters() {
        nz9 nz9Var = this.d;
        return nz9Var != null ? nz9Var.getPlaybackParameters() : this.a.getPlaybackParameters();
    }

    @Override // defpackage.nz9
    public long getPositionUs() {
        return this.e ? this.a.getPositionUs() : ((nz9) r80.checkNotNull(this.d)).getPositionUs();
    }

    @Override // defpackage.nz9
    public boolean hasSkippedSilenceSinceLastCall() {
        return this.e ? this.a.hasSkippedSilenceSinceLastCall() : ((nz9) r80.checkNotNull(this.d)).hasSkippedSilenceSinceLastCall();
    }

    public void onRendererDisabled(q qVar) {
        if (qVar == this.c) {
            this.d = null;
            this.c = null;
            this.e = true;
        }
    }

    public void onRendererEnabled(q qVar) throws p15 {
        nz9 nz9Var;
        nz9 mediaClock = qVar.getMediaClock();
        if (mediaClock == null || mediaClock == (nz9Var = this.d)) {
            return;
        }
        if (nz9Var != null) {
            throw p15.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.d = mediaClock;
        this.c = qVar;
        mediaClock.setPlaybackParameters(this.a.getPlaybackParameters());
    }

    public void resetPosition(long j) {
        this.a.resetPosition(j);
    }

    @Override // defpackage.nz9
    public void setPlaybackParameters(khc khcVar) {
        nz9 nz9Var = this.d;
        if (nz9Var != null) {
            nz9Var.setPlaybackParameters(khcVar);
            khcVar = this.d.getPlaybackParameters();
        }
        this.a.setPlaybackParameters(khcVar);
    }

    public void start() {
        this.f = true;
        this.a.start();
    }

    public void stop() {
        this.f = false;
        this.a.stop();
    }

    public long syncAndGetPositionUs(boolean z) {
        syncClocks(z);
        return getPositionUs();
    }
}
