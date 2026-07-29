package defpackage;

import androidx.media3.common.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class d2f implements p85 {
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 1024;
    public static final int n = 1024;
    public final int d;
    public final int e;
    public final String f;
    public int g;
    public int h;
    public r85 i;
    public rgg j;

    public d2f(int i, int i2, String str) {
        this.d = i;
        this.e = i2;
        this.f = str;
    }

    @wmd({"this.extractorOutput"})
    private void outputImageTrackAndSeekMap(String str) {
        rgg rggVarTrack = this.i.track(1024, 4);
        this.j = rggVarTrack;
        rggVarTrack.format(new a.b().setContainerMimeType(str).setSampleMimeType(str).build());
        this.i.endTracks();
        this.i.seekMap(new i2f(ij1.b));
        this.h = 1;
    }

    private void readSegment(q85 q85Var) throws IOException {
        int iSampleData = ((rgg) r80.checkNotNull(this.j)).sampleData((eg3) q85Var, 1024, true);
        if (iSampleData != -1) {
            this.g += iSampleData;
            return;
        }
        this.h = 2;
        this.j.sampleMetadata(0L, 1, this.g, 0, null);
        this.g = 0;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.i = r85Var;
        outputImageTrackAndSeekMap(this.f);
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        int i = this.h;
        if (i == 1) {
            readSegment(q85Var);
            return 0;
        }
        if (i == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        if (j == 0 || this.h == 1) {
            this.h = 1;
            this.g = 0;
        }
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        r80.checkState((this.d == -1 || this.e == -1) ? false : true);
        o0c o0cVar = new o0c(this.e);
        q85Var.peekFully(o0cVar.getData(), 0, this.e);
        return o0cVar.readUnsignedShort() == this.d;
    }
}
