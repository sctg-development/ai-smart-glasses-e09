package defpackage;

import android.util.Pair;
import java.io.IOException;
import org.tensorflow.lite.schema.BuiltinOperator;
import org.videolan.libvlc.RendererDiscoverer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class soh implements p85 {
    public static final String k = "WavExtractor";
    public static final int l = 10;
    public static final u85 m = new u85() { // from class: roh
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return soh.lambda$static$0();
        }
    };
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 3;
    public static final int r = 4;
    public r85 d;
    public rgg e;
    public b h;
    public int f = 0;
    public long g = -1;
    public int i = -1;
    public long j = -1;

    public static final class a implements b {
        public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, BuiltinOperator.GATHER_ND, 118, 130, 143, 157, 173, 190, 209, rb2.l, 253, 279, 307, 337, 371, yy4.d, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, RendererDiscoverer.Event.ItemAdded, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
        public final r85 a;
        public final rgg b;
        public final toh c;
        public final int d;
        public final byte[] e;
        public final o0c f;
        public final int g;
        public final androidx.media3.common.a h;
        public int i;
        public long j;
        public int k;
        public long l;

        public a(r85 r85Var, rgg rggVar, toh tohVar) throws b1c {
            this.a = r85Var;
            this.b = rggVar;
            this.c = tohVar;
            int iMax = Math.max(1, tohVar.c / 10);
            this.g = iMax;
            o0c o0cVar = new o0c(tohVar.g);
            o0cVar.readLittleEndianUnsignedShort();
            int littleEndianUnsignedShort = o0cVar.readLittleEndianUnsignedShort();
            this.d = littleEndianUnsignedShort;
            int i = tohVar.b;
            int i2 = (((tohVar.e - (i * 4)) * 8) / (tohVar.f * i)) + 1;
            if (littleEndianUnsignedShort == i2) {
                int iCeilDivide = x8h.ceilDivide(iMax, littleEndianUnsignedShort);
                this.e = new byte[tohVar.e * iCeilDivide];
                this.f = new o0c(iCeilDivide * numOutputFramesToBytes(littleEndianUnsignedShort, i));
                int i3 = ((tohVar.c * tohVar.e) * 8) / littleEndianUnsignedShort;
                this.h = new androidx.media3.common.a.b().setSampleMimeType(hfa.P).setAverageBitrate(i3).setPeakBitrate(i3).setMaxInputSize(numOutputFramesToBytes(iMax, i)).setChannelCount(tohVar.b).setSampleRate(tohVar.c).setPcmEncoding(2).build();
                return;
            }
            throw b1c.createForMalformedContainer("Expected frames per block: " + i2 + "; got: " + littleEndianUnsignedShort, null);
        }

        private void decode(byte[] bArr, int i, o0c o0cVar) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.c.b; i3++) {
                    decodeBlockForChannel(bArr, i2, i3, o0cVar.getData());
                }
            }
            int iNumOutputFramesToBytes = numOutputFramesToBytes(this.d * i);
            o0cVar.setPosition(0);
            o0cVar.setLimit(iNumOutputFramesToBytes);
        }

        private void decodeBlockForChannel(byte[] bArr, int i, int i2, byte[] bArr2) {
            toh tohVar = this.c;
            int i3 = tohVar.e;
            int i4 = tohVar.b;
            int i5 = (i * i3) + (i2 * 4);
            int i6 = (i4 * 4) + i5;
            int i7 = (i3 / i4) - 4;
            int iConstrainValue = (short) (((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255));
            int iMin = Math.min(bArr[i5 + 2] & 255, 88);
            int i8 = n[iMin];
            int i9 = ((i * this.d * i4) + i2) * 2;
            bArr2[i9] = (byte) (iConstrainValue & 255);
            bArr2[i9 + 1] = (byte) (iConstrainValue >> 8);
            for (int i10 = 0; i10 < i7 * 2; i10++) {
                byte b = bArr[((i10 / 8) * i4 * 4) + i6 + ((i10 / 2) % 4)];
                int i11 = i10 % 2 == 0 ? b & 15 : (b & 255) >> 4;
                int i12 = ((((i11 & 7) * 2) + 1) * i8) >> 3;
                if ((i11 & 8) != 0) {
                    i12 = -i12;
                }
                iConstrainValue = x8h.constrainValue(iConstrainValue + i12, -32768, 32767);
                i9 += i4 * 2;
                bArr2[i9] = (byte) (iConstrainValue & 255);
                bArr2[i9 + 1] = (byte) (iConstrainValue >> 8);
                int i13 = iMin + m[i11];
                int[] iArr = n;
                iMin = x8h.constrainValue(i13, 0, iArr.length - 1);
                i8 = iArr[iMin];
            }
        }

        private int numOutputBytesToFrames(int i) {
            return i / (this.c.b * 2);
        }

        private int numOutputFramesToBytes(int i) {
            return numOutputFramesToBytes(i, this.c.b);
        }

        private void writeSampleMetadata(int i) {
            long jScaleLargeTimestamp = this.j + x8h.scaleLargeTimestamp(this.l, 1000000L, this.c.c);
            int iNumOutputFramesToBytes = numOutputFramesToBytes(i);
            this.b.sampleMetadata(jScaleLargeTimestamp, 1, iNumOutputFramesToBytes, this.k - iNumOutputFramesToBytes, null);
            this.l += (long) i;
            this.k -= iNumOutputFramesToBytes;
        }

        @Override // soh.b
        public void init(int i, long j) {
            voh vohVar = new voh(this.c, this.d, i, j);
            this.a.seekMap(vohVar);
            this.b.format(this.h);
            this.b.durationUs(vohVar.getDurationUs());
        }

        @Override // soh.b
        public void reset(long j) {
            this.i = 0;
            this.j = j;
            this.k = 0;
            this.l = 0L;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // soh.b
        public boolean sampleData(defpackage.q85 r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.g
                int r1 = r6.k
                int r1 = r6.numOutputBytesToFrames(r1)
                int r0 = r0 - r1
                int r1 = r6.d
                int r0 = defpackage.x8h.ceilDivide(r0, r1)
                toh r1 = r6.c
                int r1 = r1.e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.e
                int r5 = r6.i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.i
                int r4 = r4 + r3
                r6.i = r4
                goto L1e
            L3e:
                int r7 = r6.i
                toh r8 = r6.c
                int r8 = r8.e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.e
                o0c r9 = r6.f
                r6.decode(r8, r7, r9)
                int r8 = r6.i
                toh r9 = r6.c
                int r9 = r9.e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.i = r8
                o0c r7 = r6.f
                int r7 = r7.limit()
                rgg r8 = r6.b
                o0c r9 = r6.f
                r8.sampleData(r9, r7)
                int r8 = r6.k
                int r8 = r8 + r7
                r6.k = r8
                int r7 = r6.numOutputBytesToFrames(r8)
                int r8 = r6.g
                if (r7 < r8) goto L75
                r6.writeSampleMetadata(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.k
                int r7 = r6.numOutputBytesToFrames(r7)
                if (r7 <= 0) goto L82
                r6.writeSampleMetadata(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: soh.a.sampleData(q85, long):boolean");
        }

        private static int numOutputFramesToBytes(int i, int i2) {
            return i * 2 * i2;
        }
    }

    public interface b {
        void init(int i, long j) throws b1c;

        void reset(long j);

        boolean sampleData(q85 q85Var, long j) throws IOException;
    }

    public static final class c implements b {
        public final r85 a;
        public final rgg b;
        public final toh c;
        public final androidx.media3.common.a d;
        public final int e;
        public long f;
        public int g;
        public long h;

        public c(r85 r85Var, rgg rggVar, toh tohVar, String str, int i) throws b1c {
            this.a = r85Var;
            this.b = rggVar;
            this.c = tohVar;
            int i2 = (tohVar.b * tohVar.f) / 8;
            if (tohVar.e == i2) {
                int i3 = tohVar.c;
                int i4 = i3 * i2 * 8;
                int iMax = Math.max(i2, (i3 * i2) / 10);
                this.e = iMax;
                this.d = new androidx.media3.common.a.b().setContainerMimeType(hfa.k0).setSampleMimeType(str).setAverageBitrate(i4).setPeakBitrate(i4).setMaxInputSize(iMax).setChannelCount(tohVar.b).setSampleRate(tohVar.c).setPcmEncoding(i).build();
                return;
            }
            throw b1c.createForMalformedContainer("Expected block size: " + i2 + "; got: " + tohVar.e, null);
        }

        @Override // soh.b
        public void init(int i, long j) {
            voh vohVar = new voh(this.c, 1, i, j);
            this.a.seekMap(vohVar);
            this.b.format(this.d);
            this.b.durationUs(vohVar.getDurationUs());
        }

        @Override // soh.b
        public void reset(long j) {
            this.f = j;
            this.g = 0;
            this.h = 0L;
        }

        @Override // soh.b
        public boolean sampleData(q85 q85Var, long j) throws IOException {
            int i;
            int i2;
            long j2 = j;
            while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
                int iSampleData = this.b.sampleData((eg3) q85Var, (int) Math.min(i2 - i, j2), true);
                if (iSampleData == -1) {
                    j2 = 0;
                } else {
                    this.g += iSampleData;
                    j2 -= (long) iSampleData;
                }
            }
            toh tohVar = this.c;
            int i3 = tohVar.e;
            int i4 = this.g / i3;
            if (i4 > 0) {
                long jScaleLargeTimestamp = this.f + x8h.scaleLargeTimestamp(this.h, 1000000L, tohVar.c);
                int i5 = i4 * i3;
                int i6 = this.g - i5;
                this.b.sampleMetadata(jScaleLargeTimestamp, 1, i5, i6, null);
                this.h += (long) i4;
                this.g = i6;
            }
            return j2 <= 0;
        }
    }

    @su4({"extractorOutput", "trackOutput"})
    private void assertInitialized() {
        r80.checkStateNotNull(this.e);
        x8h.castNonNull(this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$0() {
        return new p85[]{new soh()};
    }

    private void readFileType(q85 q85Var) throws IOException {
        r80.checkState(q85Var.getPosition() == 0);
        int i = this.i;
        if (i != -1) {
            q85Var.skipFully(i);
            this.f = 4;
        } else {
            if (!uoh.checkFileType(q85Var)) {
                throw b1c.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
            }
            q85Var.skipFully((int) (q85Var.getPeekPosition() - q85Var.getPosition()));
            this.f = 1;
        }
    }

    @wmd({"extractorOutput", "trackOutput"})
    private void readFormat(q85 q85Var) throws IOException {
        toh format = uoh.readFormat(q85Var);
        int i = format.a;
        if (i == 17) {
            this.h = new a(this.d, this.e, format);
        } else if (i == 6) {
            this.h = new c(this.d, this.e, format, hfa.Q, -1);
        } else if (i == 7) {
            this.h = new c(this.d, this.e, format, hfa.R, -1);
        } else {
            int pcmEncodingForType = woh.getPcmEncodingForType(i, format.f);
            if (pcmEncodingForType == 0) {
                throw b1c.createForUnsupportedContainerFeature("Unsupported WAV format type: " + format.a);
            }
            this.h = new c(this.d, this.e, format, hfa.P, pcmEncodingForType);
        }
        this.f = 3;
    }

    private void readRf64SampleDataSize(q85 q85Var) throws IOException {
        this.g = uoh.readRf64SampleDataSize(q85Var);
        this.f = 2;
    }

    private int readSampleData(q85 q85Var) throws IOException {
        r80.checkState(this.j != -1);
        return ((b) r80.checkNotNull(this.h)).sampleData(q85Var, this.j - q85Var.getPosition()) ? -1 : 0;
    }

    private void skipToSampleData(q85 q85Var) throws IOException {
        Pair<Long, Long> pairSkipToSampleData = uoh.skipToSampleData(q85Var);
        this.i = ((Long) pairSkipToSampleData.first).intValue();
        long jLongValue = ((Long) pairSkipToSampleData.second).longValue();
        long j = this.g;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        this.j = ((long) this.i) + jLongValue;
        long length = q85Var.getLength();
        if (length != -1 && this.j > length) {
            q49.w(k, "Data exceeds input length: " + this.j + ", " + length);
            this.j = length;
        }
        ((b) r80.checkNotNull(this.h)).init(this.i, this.j);
        this.f = 4;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.d = r85Var;
        this.e = r85Var.track(0, 1);
        r85Var.endTracks();
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        assertInitialized();
        int i = this.f;
        if (i == 0) {
            readFileType(q85Var);
            return 0;
        }
        if (i == 1) {
            readRf64SampleDataSize(q85Var);
            return 0;
        }
        if (i == 2) {
            readFormat(q85Var);
            return 0;
        }
        if (i == 3) {
            skipToSampleData(q85Var);
            return 0;
        }
        if (i == 4) {
            return readSampleData(q85Var);
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        this.f = j == 0 ? 0 : 4;
        b bVar = this.h;
        if (bVar != null) {
            bVar.reset(j2);
        }
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        return uoh.checkFileType(q85Var);
    }
}
