package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.exoplayer.q;
import com.arthenica.ffmpegkit.StreamInformation;
import com.eyevue.glassapp.view.setting.EyevueTOtaActivity;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class zz9 extends androidx.media3.exoplayer.c {
    public static final int A2 = 0;
    public static final int B2 = 1;
    public static final int C2 = 2;
    public static final int D2 = 0;
    public static final int E2 = 1;
    public static final int F2 = 2;
    public static final int G2 = 0;
    public static final int H2 = 1;
    public static final int I2 = 2;
    public static final int J2 = 3;
    public static final int K2 = 0;
    public static final int L2 = 1;
    public static final int M2 = 2;
    public static final byte[] N2 = {0, 0, 1, 103, BuiltinOptions.SquareOptions, b15.o7, 11, b15.B7, 37, -112, 0, 0, 1, BuiltinOptions.BroadcastToOptions, b15.z7, 15, 19, 32, 0, 0, 1, BuiltinOptions.BatchMatMulOptions, -120, -124, 13, b15.z7, 113, 24, EyevueTOtaActivity.E1, 0, 47, -65, 28, 49, b15.r7, 39, BuiltinOptions.WhileOptions, 120};
    public static final int O2 = 32;
    public static final float x2 = -1.0f;
    public static final String y2 = "MediaCodecRenderer";
    public static final long z2 = 1000;
    public float A1;

    @l1b
    public oz9 B1;

    @l1b
    public androidx.media3.common.a C1;

    @l1b
    public MediaFormat D1;
    public boolean E1;
    public float F1;

    @l1b
    public ArrayDeque<sz9> G1;

    @l1b
    public c H1;

    @l1b
    public sz9 I1;
    public int J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public boolean P1;
    public long Q1;
    public boolean R1;
    public long S1;
    public int T1;
    public int U1;

    @l1b
    public ByteBuffer V1;
    public boolean W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public int e2;
    public boolean f2;
    public boolean g2;
    public final oz9.b h1;
    public boolean h2;
    public final d0a i1;
    public long i2;
    public final boolean j1;
    public long j2;
    public final float k1;
    public boolean k2;
    public final ak3 l1;
    public boolean l2;
    public final ak3 m1;
    public boolean m2;
    public final ak3 n1;
    public boolean n2;
    public final ku0 o1;

    @l1b
    public p15 o2;
    public final MediaCodec.BufferInfo p1;
    public yj3 p2;
    public final ArrayDeque<e> q1;
    public e q2;
    public final wib r1;
    public long r2;

    @l1b
    public androidx.media3.common.a s1;
    public boolean s2;
    public androidx.media3.common.a t1;
    public boolean t2;

    @l1b
    public oj4 u1;
    public boolean u2;

    @l1b
    public oj4 v1;
    public long v2;
    public q.c w1;
    public long w2;

    @l1b
    public MediaCrypto x1;
    public long y1;
    public float z1;

    @smd(31)
    public static final class b {
        private b() {
        }

        public static void setLogSessionIdToMediaCodecFormat(oz9.a aVar, uic uicVar) {
            LogSessionId logSessionId = uicVar.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.b.setString("log-session-id", logSessionId.getStringId());
        }
    }

    public final class d implements oz9.c {
        private d() {
        }

        @Override // oz9.c
        public void onInputBufferAvailable() {
            if (zz9.this.w1 != null) {
                zz9.this.w1.onWakeup();
            }
        }

        @Override // oz9.c
        public void onOutputBufferAvailable() {
            if (zz9.this.w1 != null) {
                zz9.this.w1.onWakeup();
            }
        }
    }

    public static final class e {
        public static final e e = new e(ij1.b, ij1.b, ij1.b);
        public final long a;
        public final long b;
        public final long c;
        public final dcg<androidx.media3.common.a> d = new dcg<>();

        public e(long j, long j2, long j3) {
            this.a = j;
            this.b = j2;
            this.c = j3;
        }
    }

    public zz9(int i, oz9.b bVar, d0a d0aVar, boolean z, float f) {
        super(i);
        this.h1 = bVar;
        this.i1 = (d0a) r80.checkNotNull(d0aVar);
        this.j1 = z;
        this.k1 = f;
        this.l1 = ak3.newNoDataInstance();
        this.m1 = new ak3(0);
        this.n1 = new ak3(2);
        ku0 ku0Var = new ku0();
        this.o1 = ku0Var;
        this.p1 = new MediaCodec.BufferInfo();
        this.z1 = 1.0f;
        this.A1 = 1.0f;
        this.y1 = ij1.b;
        this.q1 = new ArrayDeque<>();
        this.q2 = e.e;
        ku0Var.ensureSpaceForWrite(0);
        ku0Var.d.order(ByteOrder.nativeOrder());
        this.r1 = new wib();
        this.F1 = -1.0f;
        this.J1 = 0;
        this.c2 = 0;
        this.T1 = -1;
        this.U1 = -1;
        this.S1 = ij1.b;
        this.i2 = ij1.b;
        this.j2 = ij1.b;
        this.r2 = ij1.b;
        this.Q1 = ij1.b;
        this.d2 = 0;
        this.e2 = 0;
        this.p2 = new yj3();
        this.v2 = ij1.b;
        this.w2 = ij1.b;
    }

    private void bypassRead() throws p15 {
        r80.checkState(!this.k2);
        te6 te6VarE = e();
        this.n1.clear();
        do {
            this.n1.clear();
            int iY = y(te6VarE, this.n1, 0);
            if (iY == -5) {
                d0(te6VarE);
                return;
            }
            if (iY == -4) {
                if (!this.n1.isEndOfStream()) {
                    this.i2 = Math.max(this.i2, this.n1.f);
                    if (hasReadStreamToEnd() || this.m1.isLastSample()) {
                        this.j2 = this.i2;
                    }
                    if (this.m2) {
                        androidx.media3.common.a aVar = (androidx.media3.common.a) r80.checkNotNull(this.s1);
                        this.t1 = aVar;
                        if (Objects.equals(aVar.o, hfa.c0) && !this.t1.r.isEmpty()) {
                            this.t1 = this.t1.buildUpon().setEncoderDelay(qqb.getPreSkipSamples(this.t1.r.get(0))).build();
                        }
                        e0(this.t1, null);
                        this.m2 = false;
                    }
                    this.n1.flip();
                    androidx.media3.common.a aVar2 = this.t1;
                    if (aVar2 != null && Objects.equals(aVar2.o, hfa.c0)) {
                        if (this.n1.hasSupplementalData()) {
                            ak3 ak3Var = this.n1;
                            ak3Var.b = this.t1;
                            U(ak3Var);
                        }
                        if (qqb.needToDecodeOpusFrame(g(), this.n1.f)) {
                            this.r1.packetize(this.n1, this.t1.r);
                        }
                    }
                    if (!haveBypassBatchBufferAndNewSampleSameDecodeOnlyState()) {
                        break;
                    }
                } else {
                    this.k2 = true;
                    this.j2 = this.i2;
                    return;
                }
            } else {
                if (iY != -3) {
                    throw new IllegalStateException();
                }
                if (hasReadStreamToEnd()) {
                    this.j2 = this.i2;
                    return;
                }
                return;
            }
        } while (this.o1.append(this.n1));
        this.Z1 = true;
    }

    private boolean bypassRender(long j, long j2) throws p15 {
        boolean z;
        r80.checkState(!this.l2);
        if (this.o1.hasSamples()) {
            ku0 ku0Var = this.o1;
            if (!i0(j, j2, null, ku0Var.d, this.U1, 0, ku0Var.getSampleCount(), this.o1.getFirstSampleTimeUs(), isDecodeOnly(g(), this.o1.getLastSampleTimeUs()), this.o1.isEndOfStream(), (androidx.media3.common.a) r80.checkNotNull(this.t1))) {
                return false;
            }
            onProcessedOutputBuffer(this.o1.getLastSampleTimeUs());
            this.o1.clear();
            z = false;
        } else {
            z = false;
        }
        if (this.k2) {
            this.l2 = true;
            return z;
        }
        if (this.Z1) {
            r80.checkState(this.o1.append(this.n1));
            this.Z1 = z;
        }
        if (this.a2) {
            if (this.o1.hasSamples()) {
                return true;
            }
            disableBypass();
            this.a2 = z;
            Y();
            if (!this.Y1) {
                return z;
            }
        }
        bypassRead();
        if (this.o1.hasSamples()) {
            this.o1.flip();
        }
        if (this.o1.hasSamples() || this.k2 || this.a2) {
            return true;
        }
        return z;
    }

    private int codecAdaptationWorkaroundMode(String str) {
        return 0;
    }

    private static boolean codecNeedsEosFlushWorkaround(String str) {
        return false;
    }

    private static boolean codecNeedsEosOutputExceptionWorkaround(String str) {
        return false;
    }

    private static boolean codecNeedsEosPropagationWorkaround(sz9 sz9Var) {
        String str = sz9Var.a;
        return (Build.VERSION.SDK_INT <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && sz9Var.g);
    }

    private static boolean codecNeedsSosFlushWorkaround(String str) {
        return Build.VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void disableBypass() {
        this.Y1 = false;
        resetBypassState();
    }

    private boolean drainAndFlushCodec() {
        if (this.f2) {
            this.d2 = 1;
            if (this.L1) {
                this.e2 = 3;
                return false;
            }
            this.e2 = 1;
        }
        return true;
    }

    private void drainAndReinitializeCodec() throws p15 {
        if (!this.f2) {
            reinitializeCodec();
        } else {
            this.d2 = 1;
            this.e2 = 3;
        }
    }

    @pxf(23)
    private boolean drainAndUpdateCodecDrmSessionV23() throws p15 {
        if (this.f2) {
            this.d2 = 1;
            if (this.L1) {
                this.e2 = 3;
                return false;
            }
            this.e2 = 2;
        } else {
            updateDrmSessionV23();
        }
        return true;
    }

    private boolean drainOutputBuffer(long j, long j2) throws p15 {
        boolean z;
        boolean zI0;
        int iDequeueOutputBufferIndex;
        oz9 oz9Var = (oz9) r80.checkNotNull(this.B1);
        if (!hasOutputBuffer()) {
            if (this.M1 && this.g2) {
                try {
                    iDequeueOutputBufferIndex = oz9Var.dequeueOutputBufferIndex(this.p1);
                } catch (IllegalStateException unused) {
                    processEndOfStream();
                    if (this.l2) {
                        j0();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBufferIndex = oz9Var.dequeueOutputBufferIndex(this.p1);
            }
            if (iDequeueOutputBufferIndex < 0) {
                if (iDequeueOutputBufferIndex == -2) {
                    processOutputMediaFormatChanged();
                    return true;
                }
                if (this.P1 && (this.k2 || this.d2 == 2)) {
                    processEndOfStream();
                }
                long j3 = this.Q1;
                if (j3 != ij1.b && j3 + 100 < c().currentTimeMillis()) {
                    processEndOfStream();
                }
                return false;
            }
            if (this.O1) {
                this.O1 = false;
                oz9Var.releaseOutputBuffer(iDequeueOutputBufferIndex, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.p1;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                processEndOfStream();
                return false;
            }
            this.U1 = iDequeueOutputBufferIndex;
            ByteBuffer outputBuffer = oz9Var.getOutputBuffer(iDequeueOutputBufferIndex);
            this.V1 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.p1.offset);
                ByteBuffer byteBuffer = this.V1;
                MediaCodec.BufferInfo bufferInfo2 = this.p1;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            z0(this.p1.presentationTimeUs);
        }
        this.W1 = this.p1.presentationTimeUs < g();
        long j4 = this.j2;
        this.X1 = j4 != ij1.b && j4 <= this.p1.presentationTimeUs;
        if (this.u2) {
            long j5 = this.v2;
            if (j5 == ij1.b || this.p1.presentationTimeUs > j5) {
                this.v2 = this.p1.presentationTimeUs;
                this.W1 = true;
                this.X1 = false;
            } else {
                this.u2 = false;
                this.v2 = ij1.b;
            }
        }
        if (this.M1 && this.g2) {
            try {
                ByteBuffer byteBuffer2 = this.V1;
                int i = this.U1;
                MediaCodec.BufferInfo bufferInfo3 = this.p1;
                z = false;
                try {
                    zI0 = i0(j, j2, oz9Var, byteBuffer2, i, bufferInfo3.flags, 1, bufferInfo3.presentationTimeUs, this.W1, this.X1, (androidx.media3.common.a) r80.checkNotNull(this.t1));
                } catch (IllegalStateException unused2) {
                    processEndOfStream();
                    if (this.l2) {
                        j0();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            ByteBuffer byteBuffer3 = this.V1;
            int i2 = this.U1;
            MediaCodec.BufferInfo bufferInfo4 = this.p1;
            zI0 = i0(j, j2, oz9Var, byteBuffer3, i2, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.W1, this.X1, (androidx.media3.common.a) r80.checkNotNull(this.t1));
        }
        if (zI0) {
            onProcessedOutputBuffer(this.p1.presentationTimeUs);
            boolean z3 = (this.p1.flags & 4) != 0 ? true : z;
            if (!z3 && this.g2 && this.X1) {
                this.Q1 = c().currentTimeMillis();
            }
            resetOutputBuffer();
            if (!z3) {
                return r14;
            }
            processEndOfStream();
        }
        return z;
    }

    private boolean drmNeedsCodecReinitialization(sz9 sz9Var, androidx.media3.common.a aVar, @l1b oj4 oj4Var, @l1b oj4 oj4Var2) throws p15 {
        v83 cryptoConfig;
        v83 cryptoConfig2;
        if (oj4Var == oj4Var2) {
            return false;
        }
        if (oj4Var2 != null && oj4Var != null && (cryptoConfig = oj4Var2.getCryptoConfig()) != null && (cryptoConfig2 = oj4Var.getCryptoConfig()) != null && cryptoConfig.getClass().equals(cryptoConfig2.getClass())) {
            if (!(cryptoConfig instanceof nj6)) {
                return false;
            }
            if (!oj4Var2.getSchemeUuid().equals(oj4Var.getSchemeUuid())) {
                return true;
            }
            UUID uuid = ij1.o2;
            if (!uuid.equals(oj4Var.getSchemeUuid()) && !uuid.equals(oj4Var2.getSchemeUuid())) {
                if (sz9Var.g) {
                    return false;
                }
                return oj4Var2.getState() == 2 || ((oj4Var2.getState() == 3 || oj4Var2.getState() == 4) && oj4Var2.requiresSecureDecoder((String) r80.checkNotNull(aVar.o)));
            }
        }
        return true;
    }

    private boolean feedInputBuffer() throws p15 {
        int i;
        if (this.B1 == null || (i = this.d2) == 2 || this.k2) {
            return false;
        }
        if (i == 0 && s0()) {
            drainAndReinitializeCodec();
        }
        oz9 oz9Var = (oz9) r80.checkNotNull(this.B1);
        if (this.T1 < 0) {
            int iDequeueInputBufferIndex = oz9Var.dequeueInputBufferIndex();
            this.T1 = iDequeueInputBufferIndex;
            if (iDequeueInputBufferIndex < 0) {
                return false;
            }
            this.m1.d = oz9Var.getInputBuffer(iDequeueInputBufferIndex);
            this.m1.clear();
        }
        if (this.d2 == 1) {
            if (!this.P1) {
                this.g2 = true;
                oz9Var.queueInputBuffer(this.T1, 0, 0, 0L, 4);
                resetInputBuffer();
            }
            this.d2 = 2;
            return false;
        }
        if (this.N1) {
            this.N1 = false;
            ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(this.m1.d);
            byte[] bArr = N2;
            byteBuffer.put(bArr);
            oz9Var.queueInputBuffer(this.T1, 0, bArr.length, 0L, 0);
            resetInputBuffer();
            this.f2 = true;
            return true;
        }
        if (this.c2 == 1) {
            for (int i2 = 0; i2 < ((androidx.media3.common.a) r80.checkNotNull(this.C1)).r.size(); i2++) {
                ((ByteBuffer) r80.checkNotNull(this.m1.d)).put(this.C1.r.get(i2));
            }
            this.c2 = 2;
        }
        int iPosition = ((ByteBuffer) r80.checkNotNull(this.m1.d)).position();
        te6 te6VarE = e();
        try {
            int iY = y(te6VarE, this.m1, 0);
            if (iY == -3) {
                if (hasReadStreamToEnd()) {
                    this.j2 = this.i2;
                }
                return false;
            }
            if (iY == -5) {
                if (this.c2 == 2) {
                    this.m1.clear();
                    this.c2 = 1;
                }
                d0(te6VarE);
                return true;
            }
            if (this.m1.isEndOfStream()) {
                this.j2 = this.i2;
                if (this.c2 == 2) {
                    this.m1.clear();
                    this.c2 = 1;
                }
                this.k2 = true;
                if (!this.f2) {
                    processEndOfStream();
                    return false;
                }
                if (!this.P1) {
                    this.g2 = true;
                    oz9Var.queueInputBuffer(this.T1, 0, 0, 0L, 4);
                    resetInputBuffer();
                }
                return false;
            }
            if (!this.f2 && !this.m1.isKeyFrame()) {
                this.m1.clear();
                if (this.c2 == 2) {
                    this.c2 = 1;
                }
                return true;
            }
            if (p0(this.m1)) {
                return true;
            }
            boolean zIsEncrypted = this.m1.isEncrypted();
            if (zIsEncrypted) {
                this.m1.c.increaseClearDataFirstSubSampleBy(iPosition);
            }
            long j = this.m1.f;
            if (this.m2) {
                if (this.q1.isEmpty()) {
                    this.q2.d.add(j, (androidx.media3.common.a) r80.checkNotNull(this.s1));
                } else {
                    this.q1.peekLast().d.add(j, (androidx.media3.common.a) r80.checkNotNull(this.s1));
                }
                this.m2 = false;
            }
            this.i2 = Math.max(this.i2, j);
            if (hasReadStreamToEnd() || this.m1.isLastSample()) {
                this.j2 = this.i2;
            }
            this.m1.flip();
            if (this.m1.hasSupplementalData()) {
                U(this.m1);
            }
            h0(this.m1);
            int iF = F(this.m1);
            if ((Build.VERSION.SDK_INT < 34 || (iF & 32) == 0) && !d().b) {
                this.w2 = Math.max(this.w2, this.m1.f);
            }
            if (zIsEncrypted) {
                ((oz9) r80.checkNotNull(oz9Var)).queueSecureInputBuffer(this.T1, 0, this.m1.c, j, iF);
            } else {
                ((oz9) r80.checkNotNull(oz9Var)).queueInputBuffer(this.T1, 0, ((ByteBuffer) r80.checkNotNull(this.m1.d)).limit(), j, iF);
            }
            resetInputBuffer();
            this.f2 = true;
            this.c2 = 0;
            this.p2.c++;
            return true;
        } catch (ak3.b e2) {
            a0(e2);
            readSourceOmittingSampleData(0);
            flushCodec();
            return true;
        }
    }

    private void flushCodec() {
        try {
            ((oz9) r80.checkStateNotNull(this.B1)).flush();
        } finally {
            l0();
        }
    }

    private boolean flushOrReleaseCodec() {
        if (this.B1 == null) {
            return false;
        }
        if (t0()) {
            j0();
            return true;
        }
        if (q0()) {
            flushCodec();
        } else {
            onSkippedFlushCodec();
        }
        return false;
    }

    private List<sz9> getAvailableCodecInfos(boolean z) throws n0a.c {
        androidx.media3.common.a aVar = (androidx.media3.common.a) r80.checkNotNull(this.s1);
        List<sz9> listM = M(this.i1, aVar, z);
        if (listM.isEmpty() && z) {
            listM = M(this.i1, aVar, false);
            if (!listM.isEmpty()) {
                q49.w(y2, "Drm session requires secure decoder for " + aVar.o + ", but no secure decoder available. Trying to proceed with " + listM + ".");
            }
        }
        return listM;
    }

    private boolean hasOutputBuffer() {
        return this.U1 >= 0;
    }

    private boolean haveBypassBatchBufferAndNewSampleSameDecodeOnlyState() {
        if (!this.o1.hasSamples()) {
            return true;
        }
        long jG = g();
        return isDecodeOnly(jG, this.o1.getLastSampleTimeUs()) == isDecodeOnly(jG, this.n1.f);
    }

    private void initBypass(androidx.media3.common.a aVar) {
        disableBypass();
        String str = aVar.o;
        if (hfa.H.equals(str) || hfa.K.equals(str) || hfa.c0.equals(str)) {
            this.o1.setMaxSampleCount(32);
        } else {
            this.o1.setMaxSampleCount(1);
        }
        this.Y1 = true;
    }

    private void initCodec(sz9 sz9Var, @l1b MediaCrypto mediaCrypto) throws Exception {
        this.I1 = sz9Var;
        androidx.media3.common.a aVar = (androidx.media3.common.a) r80.checkNotNull(this.s1);
        String str = sz9Var.a;
        int i = Build.VERSION.SDK_INT;
        float fK = K(this.A1, aVar, j());
        if (fK <= this.k1) {
            fK = -1.0f;
        }
        long jElapsedRealtime = c().elapsedRealtime();
        oz9.a aVarP = P(sz9Var, aVar, mediaCrypto, fK);
        if (i >= 31) {
            b.setLogSessionIdToMediaCodecFormat(aVarP, i());
        }
        try {
            ggg.beginSection("createCodec:" + str);
            oz9 oz9VarCreateAdapter = this.h1.createAdapter(aVarP);
            this.B1 = oz9VarCreateAdapter;
            this.R1 = oz9VarCreateAdapter.registerOnBufferAvailableListener(new d());
            ggg.endSection();
            long jElapsedRealtime2 = c().elapsedRealtime();
            if (!sz9Var.isFormatSupported(aVar)) {
                q49.w(y2, x8h.formatInvariant("Format exceeds selected codec's capabilities [%s, %s]", androidx.media3.common.a.toLogString(aVar), str));
            }
            this.F1 = fK;
            this.C1 = aVar;
            this.J1 = codecAdaptationWorkaroundMode(str);
            this.K1 = codecNeedsSosFlushWorkaround(str);
            this.L1 = codecNeedsEosFlushWorkaround(str);
            this.M1 = codecNeedsEosOutputExceptionWorkaround(str);
            this.P1 = codecNeedsEosPropagationWorkaround(sz9Var) || I();
            if (((oz9) r80.checkNotNull(this.B1)).needsReconfiguration()) {
                this.b2 = true;
                this.c2 = 1;
                this.N1 = this.J1 != 0;
            }
            if (getState() == 2) {
                this.S1 = c().elapsedRealtime() + 1000;
            }
            this.p2.a++;
            b0(str, aVarP, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            ggg.endSection();
            throw th;
        }
    }

    @wmd({"this.codecDrmSession"})
    private boolean initMediaCryptoIfDrmSessionReady() throws p15 {
        r80.checkState(this.x1 == null);
        oj4 oj4Var = this.u1;
        v83 cryptoConfig = oj4Var.getCryptoConfig();
        if (nj6.d && (cryptoConfig instanceof nj6)) {
            int state = oj4Var.getState();
            if (state == 1) {
                oj4.a aVar = (oj4.a) r80.checkNotNull(oj4Var.getError());
                throw a(aVar, this.s1, aVar.a);
            }
            if (state != 4) {
                return false;
            }
        }
        if (cryptoConfig == null) {
            return oj4Var.getError() != null;
        }
        if (cryptoConfig instanceof nj6) {
            nj6 nj6Var = (nj6) cryptoConfig;
            try {
                this.x1 = new MediaCrypto(nj6Var.a, nj6Var.b);
            } catch (MediaCryptoException e2) {
                throw a(e2, this.s1, hhc.O1);
            }
        }
        return true;
    }

    private boolean isDecodeOnly(long j, long j2) {
        androidx.media3.common.a aVar;
        return j2 < j && !((aVar = this.t1) != null && Objects.equals(aVar.o, hfa.c0) && qqb.needToDecodeOpusFrame(j, j2));
    }

    private static boolean isMediaCodecException(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private void maybeInitCodecWithFallback(@l1b MediaCrypto mediaCrypto, boolean z) throws p15, c {
        androidx.media3.common.a aVar = (androidx.media3.common.a) r80.checkNotNull(this.s1);
        if (this.G1 == null) {
            try {
                List<sz9> availableCodecInfos = getAvailableCodecInfos(z);
                ArrayDeque<sz9> arrayDeque = new ArrayDeque<>();
                this.G1 = arrayDeque;
                if (this.j1) {
                    arrayDeque.addAll(availableCodecInfos);
                } else if (!availableCodecInfos.isEmpty()) {
                    this.G1.add(availableCodecInfos.get(0));
                }
                this.H1 = null;
            } catch (n0a.c e2) {
                throw new c(aVar, e2, z, c.C);
            }
        }
        if (this.G1.isEmpty()) {
            throw new c(aVar, (Throwable) null, z, c.m);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) r80.checkNotNull(this.G1);
        while (this.B1 == null) {
            sz9 sz9Var = (sz9) r80.checkNotNull((sz9) arrayDeque2.peekFirst());
            if (!Z(aVar) || !r0(sz9Var)) {
                return;
            }
            try {
                initCodec(sz9Var, mediaCrypto);
            } catch (Exception e3) {
                q49.w(y2, "Failed to initialize decoder: " + sz9Var, e3);
                arrayDeque2.removeFirst();
                c cVar = new c(aVar, e3, z, sz9Var);
                a0(cVar);
                if (this.H1 == null) {
                    this.H1 = cVar;
                } else {
                    this.H1 = this.H1.copyWithFallbackException(cVar);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.H1;
                }
            }
        }
        this.G1 = null;
    }

    private void onSkippedFlushCodec() {
        if (this.w2 != ij1.b) {
            long jG = g();
            long j = this.w2;
            if (jG > j || this.r2 >= j) {
                return;
            }
            this.u2 = true;
            this.w2 = ij1.b;
        }
    }

    @pxf(23)
    private void processEndOfStream() throws p15 {
        int i = this.e2;
        if (i == 1) {
            flushCodec();
            return;
        }
        if (i == 2) {
            flushCodec();
            updateDrmSessionV23();
        } else if (i == 3) {
            reinitializeCodec();
        } else {
            this.l2 = true;
            k0();
        }
    }

    private void processOutputMediaFormatChanged() {
        this.h2 = true;
        MediaFormat outputFormat = ((oz9) r80.checkNotNull(this.B1)).getOutputFormat();
        if (this.J1 != 0 && outputFormat.getInteger(StreamInformation.KEY_WIDTH) == 32 && outputFormat.getInteger(StreamInformation.KEY_HEIGHT) == 32) {
            this.O1 = true;
        } else {
            this.D1 = outputFormat;
            this.E1 = true;
        }
    }

    private boolean readSourceOmittingSampleData(int i) throws p15 {
        te6 te6VarE = e();
        this.l1.clear();
        int iY = y(te6VarE, this.l1, i | 4);
        if (iY == -5) {
            d0(te6VarE);
            return true;
        }
        if (iY != -4 || !this.l1.isEndOfStream()) {
            return false;
        }
        this.k2 = true;
        processEndOfStream();
        return false;
    }

    private void reinitializeCodec() throws p15 {
        j0();
        Y();
    }

    private void resetBypassState() {
        resetCommonStateForFlush();
        this.a2 = false;
        this.o1.clear();
        this.n1.clear();
        this.Z1 = false;
        this.r1.reset();
    }

    private void resetCommonStateForFlush() {
        this.i2 = ij1.b;
        this.j2 = ij1.b;
        this.r2 = ij1.b;
    }

    private void resetInputBuffer() {
        this.T1 = -1;
        this.m1.d = null;
    }

    private void resetOutputBuffer() {
        this.U1 = -1;
        this.V1 = null;
    }

    private void setCodecDrmSession(@l1b oj4 oj4Var) {
        oj4.replaceSession(this.u1, oj4Var);
        this.u1 = oj4Var;
    }

    private void setOutputStreamInfo(e eVar) {
        this.q2 = eVar;
        long j = eVar.c;
        if (j != ij1.b) {
            this.s2 = true;
            f0(j);
        }
    }

    private void setSourceDrmSession(@l1b oj4 oj4Var) {
        oj4.replaceSession(this.v1, oj4Var);
        this.v1 = oj4Var;
    }

    private boolean shouldContinueRendering(long j) {
        return this.y1 == ij1.b || c().elapsedRealtime() - j < this.y1;
    }

    private boolean updateCodecOperatingRate(@l1b androidx.media3.common.a aVar) throws p15 {
        if (this.B1 != null && this.e2 != 3 && getState() != 0) {
            float fK = K(this.A1, (androidx.media3.common.a) r80.checkNotNull(aVar), j());
            float f = this.F1;
            if (f == fK) {
                return true;
            }
            if (fK == -1.0f) {
                drainAndReinitializeCodec();
                return false;
            }
            if (f == -1.0f && fK <= this.k1) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fK);
            ((oz9) r80.checkNotNull(this.B1)).setParameters(bundle);
            this.F1 = fK;
        }
        return true;
    }

    @smd(23)
    private void updateDrmSessionV23() throws p15 {
        v83 cryptoConfig = ((oj4) r80.checkNotNull(this.v1)).getCryptoConfig();
        if (cryptoConfig instanceof nj6) {
            try {
                ((MediaCrypto) r80.checkNotNull(this.x1)).setMediaDrmSession(((nj6) cryptoConfig).b);
            } catch (MediaCryptoException e2) {
                throw a(e2, this.s1, hhc.O1);
            }
        }
        setCodecDrmSession(this.v1);
        this.d2 = 0;
        this.e2 = 0;
    }

    public static boolean x0(androidx.media3.common.a aVar) {
        int i = aVar.P;
        return i == 0 || i == 2;
    }

    public ck3 B(sz9 sz9Var, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        return new ck3(sz9Var.a, aVar, aVar2, 0, 1);
    }

    public rz9 C(Throwable th, @l1b sz9 sz9Var) {
        return new rz9(th, sz9Var);
    }

    public final boolean D() throws p15 {
        boolean zFlushOrReleaseCodec = flushOrReleaseCodec();
        if (zFlushOrReleaseCodec) {
            Y();
        }
        return zFlushOrReleaseCodec;
    }

    @l1b
    public final oz9 E() {
        return this.B1;
    }

    public int F(ak3 ak3Var) {
        return 0;
    }

    @l1b
    public final sz9 G() {
        return this.I1;
    }

    @l1b
    public final androidx.media3.common.a H() {
        return this.C1;
    }

    public boolean I() {
        return false;
    }

    public float J() {
        return this.F1;
    }

    public float K(float f, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        return -1.0f;
    }

    @l1b
    public final MediaFormat L() {
        return this.D1;
    }

    public abstract List<sz9> M(d0a d0aVar, androidx.media3.common.a aVar, boolean z) throws n0a.c;

    public long N(long j, long j2, boolean z) {
        return super.getDurationToProgressUs(j, j2);
    }

    public long O() {
        return this.j2;
    }

    public abstract oz9.a P(sz9 sz9Var, androidx.media3.common.a aVar, @l1b MediaCrypto mediaCrypto, float f);

    public final long Q() {
        return this.q2.c;
    }

    public final long R() {
        return this.q2.b;
    }

    public float S() {
        return this.z1;
    }

    @l1b
    public final q.c T() {
        return this.w1;
    }

    public void U(ak3 ak3Var) throws p15 {
    }

    public boolean V() {
        return this.u2;
    }

    public final boolean W() {
        return this.Y1;
    }

    public final boolean X(androidx.media3.common.a aVar) {
        return this.v1 == null && v0(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    public final void Y() throws p15 {
        androidx.media3.common.a aVar;
        boolean z;
        if (this.B1 != null || this.Y1 || (aVar = this.s1) == null) {
            return;
        }
        if (X(aVar)) {
            initBypass(aVar);
            return;
        }
        setCodecDrmSession(this.v1);
        if (this.u1 == null || initMediaCryptoIfDrmSessionReady()) {
            try {
                oj4 oj4Var = this.u1;
                if (oj4Var == null || !(oj4Var.getState() == 3 || this.u1.getState() == 4)) {
                    z = false;
                } else if (this.u1.requiresSecureDecoder((String) r80.checkStateNotNull(aVar.o))) {
                    z = true;
                } else {
                    z = false;
                }
                maybeInitCodecWithFallback(this.x1, z);
            } catch (c e2) {
                throw a(e2, aVar, hhc.y1);
            }
        }
        MediaCrypto mediaCrypto = this.x1;
        if (mediaCrypto == null || this.B1 != null) {
            return;
        }
        mediaCrypto.release();
        this.x1 = null;
    }

    public boolean Z(androidx.media3.common.a aVar) throws p15 {
        return true;
    }

    public void a0(Exception exc) {
    }

    public void b0(String str, oz9.a aVar, long j, long j2) {
    }

    public void c0(String str) {
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    @em1
    @l1b
    public ck3 d0(te6 te6Var) throws p15 {
        int i;
        boolean z = true;
        this.m2 = true;
        androidx.media3.common.a aVarBuild = (androidx.media3.common.a) r80.checkNotNull(te6Var.b);
        String str = aVarBuild.o;
        if (str == null) {
            throw a(new IllegalArgumentException("Sample MIME type is null."), aVarBuild, hhc.C1);
        }
        if ((Objects.equals(str, hfa.o) || Objects.equals(aVarBuild.o, hfa.n)) && !aVarBuild.r.isEmpty()) {
            aVarBuild = aVarBuild.buildUpon().setInitializationData(null).build();
        }
        androidx.media3.common.a aVar = aVarBuild;
        setSourceDrmSession(te6Var.a);
        this.s1 = aVar;
        if (this.Y1) {
            this.a2 = true;
            return null;
        }
        oz9 oz9Var = this.B1;
        if (oz9Var == null) {
            this.G1 = null;
            Y();
            return null;
        }
        sz9 sz9Var = (sz9) r80.checkNotNull(this.I1);
        androidx.media3.common.a aVar2 = (androidx.media3.common.a) r80.checkNotNull(this.C1);
        if (drmNeedsCodecReinitialization(sz9Var, aVar, this.u1, this.v1)) {
            drainAndReinitializeCodec();
            return new ck3(sz9Var.a, aVar2, aVar, 0, 128);
        }
        boolean z3 = this.v1 != this.u1;
        r80.checkState(true);
        ck3 ck3VarB = B(sz9Var, aVar2, aVar);
        int i2 = ck3VarB.d;
        if (i2 != 0) {
            i = 16;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (updateCodecOperatingRate(aVar)) {
                        this.C1 = aVar;
                        if (z3 && !drainAndUpdateCodecDrmSessionV23()) {
                            i = 2;
                        }
                    }
                } else if (updateCodecOperatingRate(aVar)) {
                    this.b2 = true;
                    this.c2 = 1;
                    int i3 = this.J1;
                    if (i3 != 2 && (i3 != 1 || aVar.v != aVar2.v || aVar.w != aVar2.w)) {
                        z = false;
                    }
                    this.N1 = z;
                    this.C1 = aVar;
                    if (z3 && !drainAndUpdateCodecDrmSessionV23()) {
                        i = 2;
                    }
                }
            } else if (updateCodecOperatingRate(aVar)) {
                this.C1 = aVar;
                if (!z3 ? !drainAndFlushCodec() : !drainAndUpdateCodecDrmSessionV23()) {
                    i = 2;
                }
            }
            return (ck3VarB.d != 0 || (this.B1 == oz9Var && this.e2 != 3)) ? ck3VarB : new ck3(sz9Var.a, aVar2, aVar, 0, i);
        }
        drainAndReinitializeCodec();
        i = 0;
        if (ck3VarB.d != 0) {
        }
    }

    public void e0(androidx.media3.common.a aVar, @l1b MediaFormat mediaFormat) throws p15 {
    }

    public void experimentalEnableProcessedStreamChangedAtStart() {
        this.t2 = true;
    }

    public void f0(long j) {
    }

    public void g0() {
    }

    @Override // androidx.media3.exoplayer.q
    public final long getDurationToProgressUs(long j, long j2) {
        return N(j, j2, this.R1);
    }

    public void h0(ak3 ak3Var) throws p15 {
    }

    @Override // androidx.media3.exoplayer.c, androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
        if (i == 11) {
            this.w1 = (q.c) r80.checkNotNull((q.c) obj);
        } else {
            super.handleMessage(i, obj);
        }
    }

    public abstract boolean i0(long j, long j2, @l1b oz9 oz9Var, @l1b ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z3, androidx.media3.common.a aVar) throws p15;

    @Override // androidx.media3.exoplayer.q
    public boolean isEnded() {
        return this.l2;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isReady() {
        return this.s1 != null && (m() || hasOutputBuffer() || (this.S1 != ij1.b && c().elapsedRealtime() < this.S1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j0() {
        try {
            oz9 oz9Var = this.B1;
            if (oz9Var != null) {
                oz9Var.release();
                this.p2.b++;
                c0(((sz9) r80.checkNotNull(this.I1)).a);
            }
            this.B1 = null;
            try {
                MediaCrypto mediaCrypto = this.x1;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.x1 = null;
                setCodecDrmSession(null);
                m0();
            }
        } catch (Throwable th) {
            this.B1 = null;
            try {
                MediaCrypto mediaCrypto2 = this.x1;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.x1 = null;
                setCodecDrmSession(null);
                m0();
            }
        }
    }

    public void k0() throws p15 {
    }

    @em1
    public void l0() {
        resetInputBuffer();
        resetOutputBuffer();
        resetCommonStateForFlush();
        this.S1 = ij1.b;
        this.g2 = false;
        this.Q1 = ij1.b;
        this.f2 = false;
        this.N1 = false;
        this.O1 = false;
        this.W1 = false;
        this.X1 = false;
        this.d2 = 0;
        this.e2 = 0;
        this.c2 = this.b2 ? 1 : 0;
        this.u2 = false;
        this.v2 = ij1.b;
        this.w2 = ij1.b;
    }

    @em1
    public void m0() {
        l0();
        this.o2 = null;
        this.G1 = null;
        this.I1 = null;
        this.C1 = null;
        this.D1 = null;
        this.E1 = false;
        this.h2 = false;
        this.F1 = -1.0f;
        this.J1 = 0;
        this.K1 = false;
        this.L1 = false;
        this.M1 = false;
        this.P1 = false;
        this.R1 = false;
        this.b2 = false;
        this.c2 = 0;
    }

    @Override // androidx.media3.exoplayer.c
    public void n() {
        this.s1 = null;
        setOutputStreamInfo(e.e);
        this.q1.clear();
        if (this.Y1) {
            disableBypass();
        } else {
            flushOrReleaseCodec();
        }
    }

    public final void n0() {
        this.n2 = true;
    }

    @Override // androidx.media3.exoplayer.c
    public void o(boolean z, boolean z3) throws p15 {
        this.p2 = new yj3();
    }

    public final void o0(p15 p15Var) {
        this.o2 = p15Var;
    }

    @em1
    public void onProcessedOutputBuffer(long j) {
        this.r2 = j;
        while (!this.q1.isEmpty() && j >= this.q1.peek().a) {
            setOutputStreamInfo((e) r80.checkNotNull(this.q1.poll()));
            g0();
        }
    }

    public boolean p0(ak3 ak3Var) {
        if (!u0(ak3Var)) {
            return false;
        }
        ak3Var.clear();
        this.p2.d++;
        return true;
    }

    @Override // androidx.media3.exoplayer.c
    public void q(long j, boolean z) throws p15 {
        this.k2 = false;
        this.l2 = false;
        this.n2 = false;
        if (this.Y1) {
            resetBypassState();
        } else {
            D();
        }
        if (this.q2.d.size() > 0) {
            this.m2 = true;
        }
        this.q2.d.clear();
        this.q1.clear();
    }

    public boolean q0() {
        return true;
    }

    public boolean r0(sz9 sz9Var) {
        return true;
    }

    @Override // androidx.media3.exoplayer.q
    public void render(long j, long j2) throws p15 {
        boolean z = false;
        if (this.n2) {
            this.n2 = false;
            processEndOfStream();
        }
        p15 p15Var = this.o2;
        if (p15Var != null) {
            this.o2 = null;
            throw p15Var;
        }
        try {
            if (this.l2) {
                k0();
                return;
            }
            if (this.s1 != null || readSourceOmittingSampleData(2)) {
                Y();
                if (this.Y1) {
                    ggg.beginSection("bypassRender");
                    while (bypassRender(j, j2)) {
                    }
                    ggg.endSection();
                } else if (this.B1 != null) {
                    long jElapsedRealtime = c().elapsedRealtime();
                    ggg.beginSection("drainAndFeed");
                    while (drainOutputBuffer(j, j2) && shouldContinueRendering(jElapsedRealtime)) {
                    }
                    while (feedInputBuffer() && shouldContinueRendering(jElapsedRealtime)) {
                    }
                    ggg.endSection();
                } else {
                    this.p2.d += z(j);
                    readSourceOmittingSampleData(1);
                }
                this.p2.ensureUpdated();
            }
        } catch (MediaCodec.CryptoException e2) {
            throw a(e2, this.s1, x8h.getErrorCodeForMediaDrmErrorCode(e2.getErrorCode()));
        } catch (IllegalStateException e3) {
            if (!isMediaCodecException(e3)) {
                throw e3;
            }
            a0(e3);
            if ((e3 instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e3).isRecoverable()) {
                z = true;
            }
            if (z) {
                j0();
            }
            rz9 rz9VarC = C(e3, G());
            throw b(rz9VarC, this.s1, z, rz9VarC.c == 1101 ? hhc.D1 : hhc.A1);
        }
    }

    public boolean s0() {
        return false;
    }

    @Override // androidx.media3.exoplayer.q
    public void setPlaybackSpeed(float f, float f2) throws p15 {
        this.z1 = f;
        this.A1 = f2;
        updateCodecOperatingRate(this.C1);
    }

    public void setRenderTimeLimitMs(long j) {
        this.y1 = j;
    }

    @Override // androidx.media3.exoplayer.s
    public final int supportsFormat(androidx.media3.common.a aVar) throws p15 {
        try {
            return w0(this.i1, aVar);
        } catch (n0a.c e2) {
            throw a(e2, aVar, hhc.z1);
        }
    }

    @Override // androidx.media3.exoplayer.c, androidx.media3.exoplayer.s
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    @Override // androidx.media3.exoplayer.c
    public void t() {
        try {
            disableBypass();
            j0();
        } finally {
            setSourceDrmSession(null);
        }
    }

    public boolean t0() {
        int i = this.e2;
        if (i == 3 || ((this.K1 && !this.h2) || (this.L1 && this.g2))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        r80.checkState(true);
        try {
            updateDrmSessionV23();
            return false;
        } catch (p15 e2) {
            q49.w(y2, "Failed to update the DRM session, releasing the codec instead.", e2);
            return true;
        }
    }

    @Override // androidx.media3.exoplayer.c
    public void u() {
    }

    public boolean u0(ak3 ak3Var) {
        return false;
    }

    @Override // androidx.media3.exoplayer.c
    public void v() {
    }

    public boolean v0(androidx.media3.common.a aVar) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r5 >= r1) goto L15;
     */
    @Override // androidx.media3.exoplayer.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void w(androidx.media3.common.a[] r13, long r14, long r16, q8a.b r18) throws defpackage.p15 {
        /*
            r12 = this;
            r0 = r12
            zz9$e r1 = r0.q2
            long r1 = r1.c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L27
            zz9$e r1 = new zz9$e
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.setOutputStreamInfo(r1)
            boolean r1 = r0.t2
            if (r1 == 0) goto L6c
            r12.g0()
            goto L6c
        L27:
            java.util.ArrayDeque<zz9$e> r1 = r0.q1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L5c
            long r1 = r0.i2
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L3f
            long r5 = r0.r2
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L5c
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 < 0) goto L5c
        L3f:
            zz9$e r1 = new zz9$e
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.setOutputStreamInfo(r1)
            zz9$e r1 = r0.q2
            long r1 = r1.c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L6c
            r12.g0()
            goto L6c
        L5c:
            java.util.ArrayDeque<zz9$e> r1 = r0.q1
            zz9$e r9 = new zz9$e
            long r3 = r0.i2
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz9.w(androidx.media3.common.a[], long, long, q8a$b):void");
    }

    public abstract int w0(d0a d0aVar, androidx.media3.common.a aVar) throws n0a.c;

    public final boolean y0() throws p15 {
        return updateCodecOperatingRate(this.C1);
    }

    public final void z0(long j) throws p15 {
        androidx.media3.common.a aVarPollFloor = this.q2.d.pollFloor(j);
        if (aVarPollFloor == null && this.s2 && this.D1 != null) {
            aVarPollFloor = this.q2.d.pollFirst();
        }
        if (aVarPollFloor != null) {
            this.t1 = aVarPollFloor;
        } else if (!this.E1 || this.t1 == null) {
            return;
        }
        e0((androidx.media3.common.a) r80.checkNotNull(this.t1), this.D1);
        this.E1 = false;
        this.s2 = false;
    }

    public static class c extends Exception {
        public static final int C = -49998;
        public static final int f = -50000;
        public static final int m = -49999;

        @l1b
        public final String a;
        public final boolean b;

        @l1b
        public final sz9 c;

        @l1b
        public final String d;

        @l1b
        public final c e;

        public c(androidx.media3.common.a aVar, @l1b Throwable th, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + aVar, th, aVar.o, z, null, buildCustomDiagnosticInfo(i), null);
        }

        private static String buildCustomDiagnosticInfo(int i) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @vv1
        public c copyWithFallbackException(c cVar) {
            return new c(getMessage(), getCause(), this.a, this.b, this.c, this.d, cVar);
        }

        public c(androidx.media3.common.a aVar, @l1b Throwable th, boolean z, sz9 sz9Var) {
            this("Decoder init failed: " + sz9Var.a + ", " + aVar, th, aVar.o, z, sz9Var, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, null);
        }

        private c(@l1b String str, @l1b Throwable th, @l1b String str2, boolean z, @l1b sz9 sz9Var, @l1b String str3, @l1b c cVar) {
            super(str, th);
            this.a = str2;
            this.b = z;
            this.c = sz9Var;
            this.d = str3;
            this.e = cVar;
        }
    }
}
