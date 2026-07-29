package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class jka implements p85 {
    public static final int A = 2;
    public static final int B = 4;
    public static final int C = 8;
    public static final String D = "Mp3Extractor";
    public static final int F = 131072;
    public static final int G = 32768;
    public static final int H = 10;
    public static final int I = -128000;
    public static final int J = 1483304551;
    public static final int K = 1231971951;
    public static final int L = 1447187017;
    public static final int M = 0;
    public static final int z = 1;
    public final int d;
    public final long e;
    public final o0c f;
    public final zka.a g;
    public final eq6 h;
    public final he7 i;
    public final rgg j;
    public r85 k;
    public rgg l;
    public rgg m;
    public int n;

    @l1b
    public ada o;
    public long p;
    public long q;
    public long r;
    public long s;
    public int t;
    public pbe u;
    public boolean v;
    public boolean w;
    public long x;
    public static final u85 y = new u85() { // from class: hka
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return jka.lambda$static$0();
        }
    };
    public static final fe7.a E = new fe7.a() { // from class: ika
        @Override // fe7.a
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            return jka.lambda$static$1(i, i2, i3, i4, i5);
        }
    };

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public jka() {
        this(0);
    }

    @su4({"extractorOutput", "realTrackOutput"})
    private void assertInitialized() {
        r80.checkStateNotNull(this.l);
        x8h.castNonNull(this.k);
    }

    @wmd({"realTrackOutput"})
    private pbe computeSeeker(q85 q85Var) throws IOException {
        long id3TlenUs;
        long j;
        long dataEndPosition;
        pbe pbeVarMaybeReadSeekFrame = maybeReadSeekFrame(q85Var);
        fga fgaVarMaybeHandleSeekMetadata = maybeHandleSeekMetadata(this.o, q85Var.getPosition());
        if (this.v) {
            return new pbe.a();
        }
        if ((this.d & 4) != 0) {
            if (fgaVarMaybeHandleSeekMetadata != null) {
                id3TlenUs = fgaVarMaybeHandleSeekMetadata.getDurationUs();
                dataEndPosition = fgaVarMaybeHandleSeekMetadata.getDataEndPosition();
            } else {
                if (pbeVarMaybeReadSeekFrame != null) {
                    id3TlenUs = pbeVarMaybeReadSeekFrame.getDurationUs();
                    dataEndPosition = pbeVarMaybeReadSeekFrame.getDataEndPosition();
                } else {
                    id3TlenUs = getId3TlenUs(this.o);
                    j = -1;
                }
                pbeVarMaybeReadSeekFrame = new wn7(id3TlenUs, q85Var.getPosition(), j);
            }
            j = dataEndPosition;
            pbeVarMaybeReadSeekFrame = new wn7(id3TlenUs, q85Var.getPosition(), j);
        } else if (fgaVarMaybeHandleSeekMetadata != null) {
            pbeVarMaybeReadSeekFrame = fgaVarMaybeHandleSeekMetadata;
        } else if (pbeVarMaybeReadSeekFrame == null) {
            pbeVarMaybeReadSeekFrame = null;
        }
        if (pbeVarMaybeReadSeekFrame != null && shouldFallbackToConstantBitrateSeeking(pbeVarMaybeReadSeekFrame) && pbeVarMaybeReadSeekFrame.getDurationUs() != ij1.b && (pbeVarMaybeReadSeekFrame.getDataEndPosition() != -1 || q85Var.getLength() != -1)) {
            long dataStartPosition = pbeVarMaybeReadSeekFrame.getDataStartPosition() != -1 ? pbeVarMaybeReadSeekFrame.getDataStartPosition() : 0L;
            long dataEndPosition2 = pbeVarMaybeReadSeekFrame.getDataEndPosition() != -1 ? pbeVarMaybeReadSeekFrame.getDataEndPosition() : q85Var.getLength();
            pbeVarMaybeReadSeekFrame = new ut2(dataEndPosition2, dataStartPosition, y08.saturatedCast(x8h.scaleLargeValue(dataEndPosition2 - dataStartPosition, 8000000L, pbeVarMaybeReadSeekFrame.getDurationUs(), RoundingMode.HALF_UP)), -1, false);
        } else if (pbeVarMaybeReadSeekFrame == null || shouldFallbackToConstantBitrateSeeking(pbeVarMaybeReadSeekFrame)) {
            pbeVarMaybeReadSeekFrame = getConstantBitrateSeeker(q85Var, (this.d & 2) != 0);
        }
        this.l.durationUs(pbeVarMaybeReadSeekFrame.getDurationUs());
        return pbeVarMaybeReadSeekFrame;
    }

    private long computeTimeUs(long j) {
        return this.p + ((j * 1000000) / ((long) this.g.d));
    }

    private pbe getConstantBitrateSeeker(q85 q85Var, boolean z2) throws IOException {
        q85Var.peekFully(this.f.getData(), 0, 4);
        this.f.setPosition(0);
        this.g.setForHeaderData(this.f.readInt());
        return new ut2(q85Var.getLength(), q85Var.getPosition(), this.g, z2);
    }

    private static long getId3TlenUs(@l1b ada adaVar) {
        if (adaVar == null) {
            return ij1.b;
        }
        int length = adaVar.length();
        for (int i = 0; i < length; i++) {
            ada.a aVar = adaVar.get(i);
            if (aVar instanceof l4g) {
                l4g l4gVar = (l4g) aVar;
                if (l4gVar.a.equals("TLEN")) {
                    return x8h.msToUs(Long.parseLong(l4gVar.d.get(0)));
                }
            }
        }
        return ij1.b;
    }

    private static int getSeekFrameHeader(o0c o0cVar, int i) {
        if (o0cVar.limit() >= i + 4) {
            o0cVar.setPosition(i);
            int i2 = o0cVar.readInt();
            if (i2 == 1483304551 || i2 == 1231971951) {
                return i2;
            }
        }
        if (o0cVar.limit() < 40) {
            return 0;
        }
        o0cVar.setPosition(36);
        if (o0cVar.readInt() == 1447187017) {
            return L;
        }
        return 0;
    }

    private static boolean headersMatch(int i, long j) {
        return ((long) (i & I)) == (j & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$0() {
        return new p85[]{new jka()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$1(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    @l1b
    private static fga maybeHandleSeekMetadata(@l1b ada adaVar, long j) {
        if (adaVar == null) {
            return null;
        }
        int length = adaVar.length();
        for (int i = 0; i < length; i++) {
            ada.a aVar = adaVar.get(i);
            if (aVar instanceof ega) {
                return fga.create(j, (ega) aVar, getId3TlenUs(adaVar));
            }
        }
        return null;
    }

    @l1b
    private pbe maybeReadSeekFrame(q85 q85Var) throws IOException {
        int i;
        int i2;
        o0c o0cVar = new o0c(this.g.c);
        q85Var.peekFully(o0cVar.getData(), 0, this.g.c);
        zka.a aVar = this.g;
        int i3 = 21;
        if ((aVar.a & 1) != 0) {
            if (aVar.e != 1) {
                i3 = 36;
            }
        } else if (aVar.e == 1) {
            i3 = 13;
        }
        int seekFrameHeader = getSeekFrameHeader(o0cVar, i3);
        if (seekFrameHeader != 1231971951) {
            if (seekFrameHeader == 1447187017) {
                cbh cbhVarCreate = cbh.create(q85Var.getLength(), q85Var.getPosition(), this.g, o0cVar);
                q85Var.skipFully(this.g.c);
                return cbhVarCreate;
            }
            if (seekFrameHeader != 1483304551) {
                q85Var.resetPeekPosition();
                return null;
            }
        }
        xzh xzhVar = xzh.parse(this.g, o0cVar);
        if (!this.h.hasGaplessInfo() && (i = xzhVar.d) != -1 && (i2 = xzhVar.e) != -1) {
            eq6 eq6Var = this.h;
            eq6Var.a = i;
            eq6Var.b = i2;
        }
        long position = q85Var.getPosition();
        if (q85Var.getLength() != -1 && xzhVar.c != -1 && q85Var.getLength() != xzhVar.c + position) {
            q49.i(D, "Data size mismatch between stream (" + q85Var.getLength() + ") and Xing frame (" + (xzhVar.c + position) + "), using Xing value.");
        }
        q85Var.skipFully(this.g.c);
        return seekFrameHeader == 1483304551 ? yzh.create(xzhVar, position) : getConstantBitrateSeeker(position, xzhVar, q85Var.getLength());
    }

    private void maybeUpdateCbrDurationToLastSample() {
        pbe pbeVar = this.u;
        if ((pbeVar instanceof ut2) && pbeVar.isSeekable()) {
            long j = this.s;
            if (j == -1 || j == this.u.getDataEndPosition()) {
                return;
            }
            this.u = ((ut2) this.u).copyWithNewDataEndPosition(this.s);
            ((r85) r80.checkNotNull(this.k)).seekMap(this.u);
            ((rgg) r80.checkNotNull(this.l)).durationUs(this.u.getDurationUs());
        }
    }

    private boolean peekEndOfStreamOrHeader(q85 q85Var) throws IOException {
        pbe pbeVar = this.u;
        if (pbeVar != null) {
            long dataEndPosition = pbeVar.getDataEndPosition();
            if (dataEndPosition != -1 && q85Var.getPeekPosition() > dataEndPosition - 4) {
                return true;
            }
        }
        try {
            return !q85Var.peekFully(this.f.getData(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @wmd({"extractorOutput", "realTrackOutput"})
    private int readInternal(q85 q85Var) throws IOException {
        if (this.n == 0) {
            try {
                synchronize(q85Var, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.u == null) {
            pbe pbeVarComputeSeeker = computeSeeker(q85Var);
            this.u = pbeVarComputeSeeker;
            this.k.seekMap(pbeVarComputeSeeker);
            androidx.media3.common.a.b metadata = new androidx.media3.common.a.b().setContainerMimeType(hfa.K).setSampleMimeType(this.g.b).setMaxInputSize(4096).setChannelCount(this.g.e).setSampleRate(this.g.d).setEncoderDelay(this.h.a).setEncoderPadding(this.h.b).setMetadata((this.d & 8) != 0 ? null : this.o);
            if (this.u.getAverageBitrate() != -2147483647) {
                metadata.setAverageBitrate(this.u.getAverageBitrate());
            }
            this.m.format(metadata.build());
            this.r = q85Var.getPosition();
        } else if (this.r != 0) {
            long position = q85Var.getPosition();
            long j = this.r;
            if (position < j) {
                q85Var.skipFully((int) (j - position));
            }
        }
        return readSample(q85Var);
    }

    @wmd({"realTrackOutput", "seeker"})
    private int readSample(q85 q85Var) throws IOException {
        if (this.t == 0) {
            q85Var.resetPeekPosition();
            if (peekEndOfStreamOrHeader(q85Var)) {
                return -1;
            }
            this.f.setPosition(0);
            int i = this.f.readInt();
            if (!headersMatch(i, this.n) || zka.getFrameSize(i) == -1) {
                q85Var.skipFully(1);
                this.n = 0;
                return 0;
            }
            this.g.setForHeaderData(i);
            if (this.p == ij1.b) {
                this.p = this.u.getTimeUs(q85Var.getPosition());
                if (this.e != ij1.b) {
                    this.p += this.e - this.u.getTimeUs(0L);
                }
            }
            this.t = this.g.c;
            long position = q85Var.getPosition();
            zka.a aVar = this.g;
            this.s = position + ((long) aVar.c);
            pbe pbeVar = this.u;
            if (pbeVar instanceof wn7) {
                wn7 wn7Var = (wn7) pbeVar;
                wn7Var.maybeAddSeekPoint(computeTimeUs(this.q + ((long) aVar.g)), this.s);
                if (this.w && wn7Var.isTimeUsInIndex(this.x)) {
                    this.w = false;
                    this.m = this.l;
                }
            }
        }
        int iSampleData = this.m.sampleData((eg3) q85Var, this.t, true);
        if (iSampleData == -1) {
            return -1;
        }
        int i2 = this.t - iSampleData;
        this.t = i2;
        if (i2 > 0) {
            return 0;
        }
        this.m.sampleMetadata(computeTimeUs(this.q), 1, this.g.c, 0, null);
        this.q += (long) this.g.g;
        this.t = 0;
        return 0;
    }

    private boolean shouldFallbackToConstantBitrateSeeking(pbe pbeVar) {
        return (pbeVar.isSeekable() || (this.d & 1) == 0) ? false : true;
    }

    private boolean synchronize(q85 q85Var, boolean z2) throws IOException {
        int peekPosition;
        int i;
        int frameSize;
        int i2 = z2 ? 32768 : 131072;
        q85Var.resetPeekPosition();
        if (q85Var.getPosition() == 0) {
            ada adaVarPeekId3Data = this.i.peekId3Data(q85Var, (this.d & 8) == 0 ? null : E);
            this.o = adaVarPeekId3Data;
            if (adaVarPeekId3Data != null) {
                this.h.setFromMetadata(adaVarPeekId3Data);
            }
            peekPosition = (int) q85Var.getPeekPosition();
            if (!z2) {
                q85Var.skipFully(peekPosition);
            }
            i = 0;
        } else {
            peekPosition = 0;
            i = 0;
        }
        int i3 = i;
        int i4 = i3;
        while (true) {
            if (peekEndOfStreamOrHeader(q85Var)) {
                if (i3 > 0) {
                    break;
                }
                maybeUpdateCbrDurationToLastSample();
                throw new EOFException();
            }
            this.f.setPosition(0);
            int i5 = this.f.readInt();
            if ((i == 0 || headersMatch(i5, i)) && (frameSize = zka.getFrameSize(i5)) != -1) {
                i3++;
                if (i3 != 1) {
                    if (i3 == 4) {
                        break;
                    }
                } else {
                    this.g.setForHeaderData(i5);
                    i = i5;
                }
                q85Var.advancePeekPosition(frameSize - 4);
            } else {
                int i6 = i4 + 1;
                if (i4 == i2) {
                    if (z2) {
                        return false;
                    }
                    maybeUpdateCbrDurationToLastSample();
                    throw new EOFException();
                }
                if (z2) {
                    q85Var.resetPeekPosition();
                    q85Var.advancePeekPosition(peekPosition + i6);
                } else {
                    q85Var.skipFully(1);
                }
                i3 = 0;
                i4 = i6;
                i = 0;
            }
        }
        if (z2) {
            q85Var.skipFully(peekPosition + i4);
        } else {
            q85Var.resetPeekPosition();
        }
        this.n = i;
        return true;
    }

    public void disableSeeking() {
        this.v = true;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.k = r85Var;
        rgg rggVarTrack = r85Var.track(0, 1);
        this.l = rggVarTrack;
        this.m = rggVarTrack;
        this.k.endTracks();
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        assertInitialized();
        int internal = readInternal(q85Var);
        if (internal == -1 && (this.u instanceof wn7)) {
            long jComputeTimeUs = computeTimeUs(this.q);
            if (this.u.getDurationUs() != jComputeTimeUs) {
                ((wn7) this.u).a(jComputeTimeUs);
                this.k.seekMap(this.u);
                this.l.durationUs(this.u.getDurationUs());
            }
        }
        return internal;
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        this.n = 0;
        this.p = ij1.b;
        this.q = 0L;
        this.t = 0;
        this.x = j2;
        pbe pbeVar = this.u;
        if (!(pbeVar instanceof wn7) || ((wn7) pbeVar).isTimeUsInIndex(j2)) {
            return;
        }
        this.w = true;
        this.m = this.j;
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        return synchronize(q85Var, true);
    }

    public jka(int i) {
        this(i, ij1.b);
    }

    public jka(int i, long j) {
        this.d = (i & 2) != 0 ? i | 1 : i;
        this.e = j;
        this.f = new o0c(10);
        this.g = new zka.a();
        this.h = new eq6();
        this.p = ij1.b;
        this.i = new he7();
        b74 b74Var = new b74();
        this.j = b74Var;
        this.m = b74Var;
        this.s = -1L;
    }

    @l1b
    private pbe getConstantBitrateSeeker(long j, xzh xzhVar, long j2) {
        long j3;
        long j4;
        long jComputeDurationUs = xzhVar.computeDurationUs();
        if (jComputeDurationUs == ij1.b) {
            return null;
        }
        long j5 = xzhVar.c;
        if (j5 != -1) {
            long j6 = j + j5;
            j3 = j5 - ((long) xzhVar.a.c);
            j4 = j6;
        } else {
            if (j2 == -1) {
                return null;
            }
            j3 = (j2 - j) - ((long) xzhVar.a.c);
            j4 = j2;
        }
        long j7 = j3;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new ut2(j4, j + ((long) xzhVar.a.c), y08.checkedCast(x8h.scaleLargeValue(j7, 8000000L, jComputeDurationUs, roundingMode)), y08.checkedCast(e89.divide(j7, xzhVar.b, roundingMode)), false);
    }
}
