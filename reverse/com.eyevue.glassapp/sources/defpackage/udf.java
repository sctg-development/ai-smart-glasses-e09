package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class udf implements nz9 {
    public final v22 a;
    public boolean b;
    public long c;
    public long d;
    public khc e = khc.d;

    public udf(v22 v22Var) {
        this.a = v22Var;
    }

    @Override // defpackage.nz9
    public khc getPlaybackParameters() {
        return this.e;
    }

    @Override // defpackage.nz9
    public long getPositionUs() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long jElapsedRealtime = this.a.elapsedRealtime() - this.d;
        khc khcVar = this.e;
        return j + (khcVar.a == 1.0f ? x8h.msToUs(jElapsedRealtime) : khcVar.getMediaTimeUsForPlayoutTimeMs(jElapsedRealtime));
    }

    public void resetPosition(long j) {
        this.c = j;
        if (this.b) {
            this.d = this.a.elapsedRealtime();
        }
    }

    @Override // defpackage.nz9
    public void setPlaybackParameters(khc khcVar) {
        if (this.b) {
            resetPosition(getPositionUs());
        }
        this.e = khcVar;
    }

    public void start() {
        if (this.b) {
            return;
        }
        this.d = this.a.elapsedRealtime();
        this.b = true;
    }

    public void stop() {
        if (this.b) {
            resetPosition(getPositionUs());
            this.b = false;
        }
    }
}
