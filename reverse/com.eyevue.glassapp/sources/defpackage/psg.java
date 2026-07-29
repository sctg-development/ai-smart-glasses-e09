package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class psg {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public void outputPendingSampleMetadata(rgg rggVar, @l1b rgg.a aVar) {
        if (this.c > 0) {
            rggVar.sampleMetadata(this.d, this.e, this.f, this.g, aVar);
            this.c = 0;
        }
    }

    public void reset() {
        this.b = false;
        this.c = 0;
    }

    public void sampleMetadata(rgg rggVar, long j, int i, int i2, int i3, @l1b rgg.a aVar) {
        r80.checkState(this.g <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                outputPendingSampleMetadata(rggVar, aVar);
            }
        }
    }

    public void startSample(q85 q85Var) throws IOException {
        if (this.b) {
            return;
        }
        q85Var.peekFully(this.a, 0, 10);
        q85Var.resetPeekPosition();
        if (x5.parseTrueHdSyncframeAudioSampleCount(this.a) == 0) {
            return;
        }
        this.b = true;
    }
}
