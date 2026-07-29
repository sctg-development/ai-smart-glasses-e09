package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class on implements p85 {
    public static final int D = 20;
    public static final int E = 16000;
    public static final int F = 8000;
    public static final int G = 20000;
    public static final int w = 1;
    public static final int x = 2;
    public static final int y = 4;
    public final byte[] d;
    public final int e;
    public final rgg f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public long k;
    public int l;
    public int m;
    public long n;
    public r85 o;
    public rgg p;
    public rgg q;
    public lbe r;
    public boolean s;
    public long t;
    public boolean u;
    public static final u85 v = new u85() { // from class: nn
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return on.lambda$static$0();
        }
    };
    public static final int[] z = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] A = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] B = x8h.getUtf8Bytes("#!AMR\n");
    public static final byte[] C = x8h.getUtf8Bytes("#!AMR-WB\n");

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public on() {
        this(0);
    }

    @su4({"extractorOutput", "realTrackOutput"})
    private void assertInitialized() {
        r80.checkStateNotNull(this.p);
        x8h.castNonNull(this.o);
    }

    public static byte[] b() {
        byte[] bArr = B;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public static byte[] c() {
        byte[] bArr = C;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public static int d(int i) {
        return z[i];
    }

    public static int e(int i) {
        return A[i];
    }

    private static int getBitrateFromFrameSize(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    private lbe getConstantBitrateSeekMap(long j, boolean z2) {
        return new tt2(j, this.k, getBitrateFromFrameSize(this.l, 20000L), this.l, z2);
    }

    private int getFrameSizeInBytes(int i) throws b1c {
        if (isValidFrameType(i)) {
            return this.g ? A[i] : z[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.g ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw b1c.createForMalformedContainer(sb.toString(), null);
    }

    private boolean isNarrowBandValidFrameType(int i) {
        return !this.g && (i < 12 || i > 14);
    }

    private boolean isSeekTimeUsWithinRange(long j, long j2) {
        return Math.abs(j2 - j) < 20000;
    }

    private boolean isValidFrameType(int i) {
        return i >= 0 && i <= 15 && (isWideBandValidFrameType(i) || isNarrowBandValidFrameType(i));
    }

    private boolean isWideBandValidFrameType(int i) {
        return this.g && (i < 10 || i > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$0() {
        return new p85[]{new on()};
    }

    @wmd({"realTrackOutput"})
    private void maybeOutputFormat() {
        if (this.u) {
            return;
        }
        this.u = true;
        boolean z2 = this.g;
        String str = hfa.f0;
        String str2 = z2 ? hfa.f0 : hfa.d0;
        if (!z2) {
            str = hfa.e0;
        }
        this.p.format(new androidx.media3.common.a.b().setContainerMimeType(str2).setSampleMimeType(str).setMaxInputSize(z2 ? A[8] : z[7]).setChannelCount(1).setSampleRate(z2 ? 16000 : 8000).build());
    }

    @wmd({"extractorOutput", "realTrackOutput"})
    private void maybeOutputSeekMap(long j, int i) {
        int i2;
        if (this.r != null) {
            return;
        }
        int i3 = this.e;
        if ((i3 & 4) != 0) {
            this.r = new vn7(new long[]{this.k}, new long[]{0}, ij1.b);
        } else if ((i3 & 1) == 0 || !((i2 = this.l) == -1 || i2 == this.i)) {
            this.r = new lbe.b(ij1.b);
        } else if (this.m >= 20 || i == -1) {
            lbe constantBitrateSeekMap = getConstantBitrateSeekMap(j, (i3 & 2) != 0);
            this.r = constantBitrateSeekMap;
            this.p.durationUs(constantBitrateSeekMap.getDurationUs());
        }
        lbe lbeVar = this.r;
        if (lbeVar != null) {
            this.o.seekMap(lbeVar);
        }
    }

    private static boolean peekAmrSignature(q85 q85Var, byte[] bArr) throws IOException {
        q85Var.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        q85Var.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int peekNextSampleSize(q85 q85Var) throws IOException {
        q85Var.resetPeekPosition();
        q85Var.peekFully(this.d, 0, 1);
        byte b = this.d[0];
        if ((b & 131) <= 0) {
            return getFrameSizeInBytes((b >> 3) & 15);
        }
        throw b1c.createForMalformedContainer("Invalid padding bits for frame header " + ((int) b), null);
    }

    private boolean readAmrHeader(q85 q85Var) throws IOException {
        byte[] bArr = B;
        if (peekAmrSignature(q85Var, bArr)) {
            this.g = false;
            q85Var.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = C;
        if (!peekAmrSignature(q85Var, bArr2)) {
            return false;
        }
        this.g = true;
        q85Var.skipFully(bArr2.length);
        return true;
    }

    @wmd({"realTrackOutput"})
    private int readSample(q85 q85Var) throws IOException {
        if (this.j == 0) {
            try {
                int iPeekNextSampleSize = peekNextSampleSize(q85Var);
                this.i = iPeekNextSampleSize;
                this.j = iPeekNextSampleSize;
                if (this.l == -1) {
                    this.k = q85Var.getPosition();
                    this.l = this.i;
                }
                if (this.l == this.i) {
                    this.m++;
                }
                lbe lbeVar = this.r;
                if (lbeVar instanceof vn7) {
                    vn7 vn7Var = (vn7) lbeVar;
                    long j = this.n + this.h + 20000;
                    long position = q85Var.getPosition() + ((long) this.i);
                    if (!vn7Var.isTimeUsInIndex(j, 100000L)) {
                        vn7Var.addSeekPoint(j, position);
                    }
                    if (this.s && isSeekTimeUsWithinRange(j, this.t)) {
                        this.s = false;
                        this.q = this.p;
                    }
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iSampleData = this.q.sampleData((eg3) q85Var, this.j, true);
        if (iSampleData == -1) {
            return -1;
        }
        int i = this.j - iSampleData;
        this.j = i;
        if (i > 0) {
            return 0;
        }
        this.q.sampleMetadata(this.n + this.h, 1, this.i, 0, null);
        this.h += 20000;
        return 0;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.o = r85Var;
        rgg rggVarTrack = r85Var.track(0, 1);
        this.p = rggVarTrack;
        this.q = rggVarTrack;
        r85Var.endTracks();
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        assertInitialized();
        if (q85Var.getPosition() == 0 && !readAmrHeader(q85Var)) {
            throw b1c.createForMalformedContainer("Could not find AMR header.", null);
        }
        maybeOutputFormat();
        int sample = readSample(q85Var);
        maybeOutputSeekMap(q85Var.getLength(), sample);
        if (sample == -1) {
            lbe lbeVar = this.r;
            if (lbeVar instanceof vn7) {
                long j = this.n + this.h;
                ((vn7) lbeVar).setDurationUs(j);
                this.o.seekMap(this.r);
                this.p.durationUs(j);
            }
        }
        return sample;
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        this.h = 0L;
        this.i = 0;
        this.j = 0;
        this.t = j2;
        lbe lbeVar = this.r;
        if (!(lbeVar instanceof vn7)) {
            if (j == 0 || !(lbeVar instanceof tt2)) {
                this.n = 0L;
                return;
            } else {
                this.n = ((tt2) lbeVar).getTimeUsAtPosition(j);
                return;
            }
        }
        long timeUs = ((vn7) lbeVar).getTimeUs(j);
        this.n = timeUs;
        if (isSeekTimeUsWithinRange(timeUs, this.t)) {
            return;
        }
        this.s = true;
        this.q = this.f;
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        return readAmrHeader(q85Var);
    }

    public on(int i) {
        this.e = (i & 2) != 0 ? i | 1 : i;
        this.d = new byte[1];
        this.l = -1;
        b74 b74Var = new b74();
        this.f = b74Var;
        this.q = b74Var;
    }
}
