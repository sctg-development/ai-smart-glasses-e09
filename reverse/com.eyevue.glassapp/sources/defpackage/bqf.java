package defpackage;

import androidx.media3.common.a;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class bqf implements rgg {
    public static final String n = "SubtitleTranscodingTO";
    public final rgg d;
    public final xpf.a e;

    @l1b
    public xpf k;
    public a l;
    public boolean m;
    public final g93 f = new g93();
    public int h = 0;
    public int i = 0;
    public byte[] j = x8h.f;
    public final o0c g = new o0c();

    public bqf(rgg rggVar, xpf.a aVar) {
        this.d = rggVar;
        this.e = aVar;
    }

    private void ensureSampleDataCapacity(int i) {
        int length = this.j.length;
        int i2 = this.i;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.h;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.j;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.h, bArr2, 0, i3);
        this.h = 0;
        this.i = i3;
        this.j = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: outputSample, reason: merged with bridge method [inline-methods] */
    public void lambda$sampleMetadata$0(m93 m93Var, long j, int i) {
        r80.checkStateNotNull(this.l);
        byte[] bArrEncode = this.f.encode(m93Var.a, m93Var.c);
        this.g.reset(bArrEncode);
        this.d.sampleData(this.g, bArrEncode.length);
        long j2 = m93Var.b;
        if (j2 == ij1.b) {
            r80.checkState(this.l.t == Long.MAX_VALUE);
        } else {
            long j3 = this.l.t;
            j = j3 == Long.MAX_VALUE ? j + j2 : j2 + j3;
        }
        this.d.sampleMetadata(j, i | 1, bArrEncode.length, 0, null);
    }

    @Override // defpackage.rgg
    public void format(a aVar) {
        r80.checkNotNull(aVar.o);
        r80.checkArgument(hfa.getTrackType(aVar.o) == 3);
        if (!aVar.equals(this.l)) {
            this.l = aVar;
            this.k = this.e.supportsFormat(aVar) ? this.e.create(aVar) : null;
        }
        if (this.k == null) {
            this.d.format(aVar);
        } else {
            this.d.format(aVar.buildUpon().setSampleMimeType(hfa.T0).setCodecs(aVar.o).setSubsampleOffsetUs(Long.MAX_VALUE).setCueReplacementBehavior(this.e.getCueReplacementBehavior(aVar)).build());
        }
    }

    public void resetSubtitleParser() {
        xpf xpfVar = this.k;
        if (xpfVar != null) {
            xpfVar.reset();
        }
    }

    @Override // defpackage.rgg
    public int sampleData(eg3 eg3Var, int i, boolean z, int i2) throws IOException {
        if (this.k == null) {
            return this.d.sampleData(eg3Var, i, z, i2);
        }
        ensureSampleDataCapacity(i);
        int i3 = eg3Var.read(this.j, this.i, i);
        if (i3 != -1) {
            this.i += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.rgg
    public void sampleMetadata(final long j, final int i, int i2, int i3, @l1b rgg.a aVar) {
        if (this.k == null) {
            this.d.sampleMetadata(j, i, i2, i3, aVar);
            return;
        }
        r80.checkArgument(aVar == null, "DRM on subtitles is not supported");
        int i4 = (this.i - i3) - i2;
        try {
            this.k.parse(this.j, i4, i2, xpf.b.allCues(), new qu2() { // from class: aqf
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$sampleMetadata$0(j, i, (m93) obj);
                }
            });
        } catch (RuntimeException e) {
            if (!this.m) {
                throw e;
            }
            q49.w(n, "Parsing subtitles failed, ignoring sample.", e);
        }
        int i5 = i4 + i2;
        this.h = i5;
        if (i5 == this.i) {
            this.h = 0;
            this.i = 0;
        }
    }

    public void shouldSuppressParsingErrors(boolean z) {
        this.m = z;
    }

    @Override // defpackage.rgg
    public void sampleData(o0c o0cVar, int i, int i2) {
        if (this.k == null) {
            this.d.sampleData(o0cVar, i, i2);
            return;
        }
        ensureSampleDataCapacity(i);
        o0cVar.readBytes(this.j, this.i, i);
        this.i += i;
    }
}
