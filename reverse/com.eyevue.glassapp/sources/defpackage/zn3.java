package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.ExoPlayer;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zn3 implements pf0 {
    public static final int A0 = 20;
    public static final float B0 = 1.0f;
    public static final float C0 = 0.1f;
    public static final float D0 = 8.0f;
    public static final float E0 = 0.1f;
    public static final float F0 = 8.0f;
    public static final boolean G0 = false;
    public static final int H0 = 0;
    public static final int I0 = 1;
    public static final int J0 = 2;
    public static final int K0 = -32;
    public static final String L0 = "DefaultAudioSink";
    public static boolean M0 = false;
    public static final Object N0 = new Object();

    @k07("releaseExecutorLock")
    @l1b
    public static ScheduledExecutorService O0 = null;

    @k07("releaseExecutorLock")
    public static int P0 = 0;
    public static final int x0 = 1000000;
    public static final int y0 = 300000;
    public static final int z0 = 100;
    public final int A;

    @l1b
    public uic B;

    @l1b
    public pf0.d C;

    @l1b
    public i D;
    public i E;
    public he0 F;

    @l1b
    public AudioTrack G;
    public oc0 H;
    public sc0 I;

    @l1b
    public m J;
    public dc0 K;

    @l1b
    public l L;
    public l M;
    public khc N;
    public boolean O;

    @l1b
    public ByteBuffer P;
    public int Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public int V;
    public boolean W;
    public boolean X;
    public long Y;
    public float Z;

    @l1b
    public ByteBuffer a0;
    public int b0;

    @l1b
    public ByteBuffer c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;

    @l1b
    public final Context h;
    public boolean h0;
    public final je0 i;
    public int i0;
    public final boolean j;
    public boolean j0;
    public final qs1 k;
    public zk0 k0;
    public final lsg l;

    @l1b
    public ad0 l0;
    public final tdg m;
    public boolean m0;
    public final sdg n;
    public long n0;
    public final qk7<ie0> o;
    public long o0;
    public final uf0 p;
    public boolean p0;
    public final ArrayDeque<l> q;
    public boolean q0;
    public final boolean r;

    @l1b
    public Looper r0;
    public int s;
    public long s0;
    public q t;
    public long t0;
    public final o<pf0.c> u;
    public Handler u0;
    public final o<pf0.h> v;

    @l1b
    public Context v0;
    public final f w;
    public boolean w0;
    public final d x;

    @l1b
    public final ExoPlayer.a y;
    public final g z;

    @smd(23)
    public static final class b {
        private b() {
        }

        public static long getAudioTrackBufferSizeUs(AudioTrack audioTrack, i iVar) {
            return iVar.c == 0 ? iVar.framesToDurationUs(audioTrack.getBufferSizeInFrames()) : x8h.scaleLargeValue(audioTrack.getBufferSizeInFrames(), 1000000L, zn3.getNonPcmMaximumEncodedRateBytesPerSecond(iVar.g), RoundingMode.DOWN);
        }

        public static void setPreferredDeviceOnAudioTrack(AudioTrack audioTrack, @l1b ad0 ad0Var) {
            audioTrack.setPreferredDevice(ad0Var == null ? null : ad0Var.a);
        }
    }

    @smd(31)
    public static final class c {
        private c() {
        }

        public static void setLogSessionIdOnAudioTrack(AudioTrack audioTrack, uic uicVar) {
            LogSessionId logSessionId = uicVar.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionId);
        }
    }

    public interface d {
        sd0 getAudioOffloadSupport(androidx.media3.common.a aVar, dc0 dc0Var);
    }

    @Deprecated
    public interface e extends je0 {
    }

    public interface f {
        public static final f a = new eo3.a().build();

        int getBufferSizeInBytes(int i, int i2, int i3, int i4, int i5, int i6, double d);
    }

    public interface g {
        public static final g a = new ho3();

        AudioTrack getAudioTrack(pf0.a aVar, dc0 dc0Var, int i, @l1b Context context);

        default int getAudioTrackChannelConfig(int i) {
            return x8h.getAudioTrackChannelConfig(i);
        }
    }

    public static final class i {
        public final androidx.media3.common.a a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final he0 i;
        public final boolean j;
        public final boolean k;
        public final boolean l;

        public i(androidx.media3.common.a aVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, he0 he0Var, boolean z, boolean z2, boolean z3) {
            this.a = aVar;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7;
            this.i = he0Var;
            this.j = z;
            this.k = z2;
            this.l = z3;
        }

        public pf0.a buildAudioTrackConfig() {
            return new pf0.a(this.g, this.e, this.f, this.l, this.c == 1, this.h);
        }

        public boolean canReuseAudioTrack(i iVar) {
            return iVar.c == this.c && iVar.g == this.g && iVar.e == this.e && iVar.f == this.f && iVar.d == this.d && iVar.j == this.j && iVar.k == this.k;
        }

        public i copyWithBufferSize(int i) {
            return new i(this.a, this.b, this.c, this.d, this.e, this.f, this.g, i, this.i, this.j, this.k, this.l);
        }

        public long framesToDurationUs(long j) {
            return x8h.sampleCountToDurationUs(j, this.e);
        }

        public long inputFramesToDurationUs(long j) {
            return x8h.sampleCountToDurationUs(j, this.a.H);
        }

        public boolean outputModeIsOffload() {
            return this.c == 1;
        }
    }

    public static class j implements e {
        public final ie0[] a;
        public final ote b;
        public final u8f c;

        public j(ie0... ie0VarArr) {
            this(ie0VarArr, new ote(), new u8f());
        }

        @Override // defpackage.je0
        public khc applyPlaybackParameters(khc khcVar) {
            this.c.setSpeed(khcVar.a);
            this.c.setPitch(khcVar.b);
            return khcVar;
        }

        @Override // defpackage.je0
        public boolean applySkipSilenceEnabled(boolean z) {
            this.b.setEnabled(z);
            return z;
        }

        @Override // defpackage.je0
        public ie0[] getAudioProcessors() {
            return this.a;
        }

        @Override // defpackage.je0
        public long getMediaDuration(long j) {
            return this.c.isActive() ? this.c.getMediaDuration(j) : j;
        }

        @Override // defpackage.je0
        public long getSkippedOutputFrameCount() {
            return this.b.getSkippedFrames();
        }

        public j(ie0[] ie0VarArr, ote oteVar, u8f u8fVar) {
            ie0[] ie0VarArr2 = new ie0[ie0VarArr.length + 2];
            this.a = ie0VarArr2;
            System.arraycopy(ie0VarArr, 0, ie0VarArr2, 0, ie0VarArr.length);
            this.b = oteVar;
            this.c = u8fVar;
            ie0VarArr2[ie0VarArr.length] = oteVar;
            ie0VarArr2[ie0VarArr.length + 1] = u8fVar;
        }
    }

    public static final class k extends RuntimeException {
        private k(String str) {
            super(str);
        }
    }

    public static final class l {
        public final khc a;
        public final long b;
        public final long c;
        public long d;

        private l(khc khcVar, long j, long j2) {
            this.a = khcVar;
            this.b = j;
            this.c = j2;
        }
    }

    @smd(24)
    public static final class m {
        public final AudioTrack a;
        public final sc0 b;

        @l1b
        public AudioRouting.OnRoutingChangedListener c = new AudioRouting.OnRoutingChangedListener() { // from class: bo3
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.a.onRoutingChanged(audioRouting);
            }
        };

        public m(AudioTrack audioTrack, sc0 sc0Var) {
            this.a = audioTrack;
            this.b = sc0Var;
            audioTrack.addOnRoutingChangedListener(this.c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onRoutingChanged(AudioRouting audioRouting) {
            AudioDeviceInfo routedDevice;
            if (this.c == null || (routedDevice = audioRouting.getRoutedDevice()) == null) {
                return;
            }
            this.b.setRoutedDevice(routedDevice);
        }

        public void release() {
            this.a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r80.checkNotNull(this.c));
            this.c = null;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface n {
    }

    public static final class o<T extends Exception> {
        public static final int d = 200;
        public static final int e = 50;

        @l1b
        public T a;
        public long b = ij1.b;
        public long c = ij1.b;

        public void clear() {
            this.a = null;
            this.b = ij1.b;
            this.c = ij1.b;
        }

        public boolean shouldWaitBeforeRetry() {
            if (this.a == null) {
                return false;
            }
            return zn3.hasPendingAudioTrackReleases() || SystemClock.elapsedRealtime() < this.c;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void throwExceptionIfDeadlineIsReached(T t) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.a == null) {
                this.a = t;
            }
            if (this.b == ij1.b && !zn3.hasPendingAudioTrackReleases()) {
                this.b = 200 + jElapsedRealtime;
            }
            long j = this.b;
            if (j == ij1.b || jElapsedRealtime < j) {
                this.c = jElapsedRealtime + 50;
                return;
            }
            T t2 = this.a;
            if (t2 != t) {
                t2.addSuppressed(t);
            }
            T t3 = this.a;
            clear();
            throw t3;
        }
    }

    public final class p implements uf0.a {
        private p() {
        }

        @Override // uf0.a
        public void onInvalidLatency(long j) {
            q49.w(zn3.L0, "Ignoring impossibly large audio latency: " + j);
        }

        @Override // uf0.a
        public void onPositionAdvancing(long j) {
            if (zn3.this.C != null) {
                zn3.this.C.onPositionAdvancing(j);
            }
        }

        @Override // uf0.a
        public void onPositionFramesMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + zn3.this.getSubmittedFrames() + ", " + zn3.this.getWrittenFrames();
            if (zn3.M0) {
                throw new k(str);
            }
            q49.w(zn3.L0, str);
        }

        @Override // uf0.a
        public void onSystemTimeUsMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + zn3.this.getSubmittedFrames() + ", " + zn3.this.getWrittenFrames();
            if (zn3.M0) {
                throw new k(str);
            }
            q49.w(zn3.L0, str);
        }

        @Override // uf0.a
        public void onUnderrun(int i, long j) {
            if (zn3.this.C != null) {
                zn3.this.C.onUnderrun(i, j, SystemClock.elapsedRealtime() - zn3.this.o0);
            }
        }
    }

    @smd(29)
    public final class q {
        public final Handler a = new Handler(Looper.myLooper());
        public final AudioTrack$StreamEventCallback b;

        public class a extends AudioTrack$StreamEventCallback {
            public final /* synthetic */ zn3 a;

            public a(zn3 zn3Var) {
                this.a = zn3Var;
            }

            public void onDataRequest(AudioTrack audioTrack, int i) {
                if (audioTrack.equals(zn3.this.G) && zn3.this.C != null && zn3.this.g0) {
                    zn3.this.C.onOffloadBufferEmptying();
                }
            }

            public void onPresentationEnded(AudioTrack audioTrack) {
                if (audioTrack.equals(zn3.this.G)) {
                    zn3.this.f0 = true;
                }
            }

            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(zn3.this.G) && zn3.this.C != null && zn3.this.g0) {
                    zn3.this.C.onOffloadBufferEmptying();
                }
            }
        }

        public q() {
            this.b = new a(zn3.this);
        }

        public void register(AudioTrack audioTrack) {
            Handler handler = this.a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ip2(handler), this.b);
        }

        public void unregister(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.b);
            this.a.removeCallbacksAndMessages(null);
        }
    }

    private void applyAudioProcessorPlaybackParametersAndSkipSilence(long j2) {
        khc khcVarApplyPlaybackParameters;
        if (useAudioTrackPlaybackParams()) {
            khcVarApplyPlaybackParameters = khc.d;
        } else {
            khcVarApplyPlaybackParameters = shouldApplyAudioProcessorPlaybackParameters() ? this.i.applyPlaybackParameters(this.N) : khc.d;
            this.N = khcVarApplyPlaybackParameters;
        }
        khc khcVar = khcVarApplyPlaybackParameters;
        this.O = shouldApplyAudioProcessorPlaybackParameters() ? this.i.applySkipSilenceEnabled(this.O) : false;
        this.q.add(new l(khcVar, Math.max(0L, j2), this.E.framesToDurationUs(getWrittenFrames())));
        setupAudioProcessors();
        pf0.d dVar = this.C;
        if (dVar != null) {
            dVar.onSkipSilenceEnabledChanged(this.O);
        }
    }

    private long applyMediaPositionParameters(long j2) {
        while (!this.q.isEmpty() && j2 >= this.q.getFirst().c) {
            this.M = this.q.remove();
        }
        l lVar = this.M;
        long j3 = j2 - lVar.c;
        long mediaDurationForPlayoutDuration = x8h.getMediaDurationForPlayoutDuration(j3, lVar.a.a);
        if (!this.q.isEmpty()) {
            l lVar2 = this.M;
            return lVar2.b + mediaDurationForPlayoutDuration + lVar2.d;
        }
        long mediaDuration = this.i.getMediaDuration(j3);
        l lVar3 = this.M;
        long j4 = lVar3.b + mediaDuration;
        lVar3.d = mediaDuration - mediaDurationForPlayoutDuration;
        return j4;
    }

    private long applySkipping(long j2) {
        long skippedOutputFrameCount = this.i.getSkippedOutputFrameCount();
        long jFramesToDurationUs = j2 + this.E.framesToDurationUs(skippedOutputFrameCount);
        long j3 = this.s0;
        if (skippedOutputFrameCount > j3) {
            long jFramesToDurationUs2 = this.E.framesToDurationUs(skippedOutputFrameCount - j3);
            this.s0 = skippedOutputFrameCount;
            handleSkippedSilence(jFramesToDurationUs2);
        }
        return jFramesToDurationUs;
    }

    private AudioTrack buildAudioTrack(i iVar) throws pf0.c {
        int i2;
        Context context;
        Context context2;
        try {
            int i3 = this.i0;
            int i4 = this.A;
            if (i4 == -1 || (context2 = this.h) == null || Build.VERSION.SDK_INT < 34) {
                i2 = i3;
                context = null;
            } else {
                if (this.v0 == null) {
                    this.v0 = context2.createDeviceContext(i4);
                }
                context = this.v0;
                i2 = 0;
            }
            AudioTrack audioTrackBuildAudioTrack = buildAudioTrack(iVar.buildAudioTrackConfig(), this.K, i2, iVar.a, context);
            ExoPlayer.a aVar = this.y;
            if (aVar != null) {
                aVar.onOffloadedPlayback(isOffloadedPlayback(audioTrackBuildAudioTrack));
            }
            return audioTrackBuildAudioTrack;
        } catch (pf0.c e2) {
            pf0.d dVar = this.C;
            if (dVar != null) {
                dVar.onAudioSinkError(e2);
            }
            throw e2;
        }
    }

    private AudioTrack buildAudioTrackWithRetry() throws pf0.c {
        try {
            return buildAudioTrack((i) r80.checkNotNull(this.E));
        } catch (pf0.c e2) {
            i iVar = this.E;
            if (iVar.h > 1000000) {
                i iVarCopyWithBufferSize = iVar.copyWithBufferSize(1000000);
                try {
                    AudioTrack audioTrackBuildAudioTrack = buildAudioTrack(iVarCopyWithBufferSize);
                    this.E = iVarCopyWithBufferSize;
                    return audioTrackBuildAudioTrack;
                } catch (pf0.c e3) {
                    e2.addSuppressed(e3);
                    maybeDisableOffload();
                    throw e2;
                }
            }
            maybeDisableOffload();
            throw e2;
        }
    }

    private void drainOutputBuffer(long j2) throws Exception {
        int iWriteNonBlocking;
        pf0.d dVar;
        if (this.c0 == null || this.v.shouldWaitBeforeRetry()) {
            return;
        }
        int iRemaining = this.c0.remaining();
        boolean z = false;
        if (this.m0) {
            r80.checkState(j2 != ij1.b);
            if (j2 == Long.MIN_VALUE) {
                j2 = this.n0;
            } else {
                this.n0 = j2;
            }
            iWriteNonBlocking = writeNonBlockingWithAvSync(this.G, this.c0, iRemaining, j2);
        } else {
            iWriteNonBlocking = writeNonBlocking(this.G, this.c0, iRemaining);
        }
        this.o0 = SystemClock.elapsedRealtime();
        if (iWriteNonBlocking < 0) {
            if (isAudioTrackDeadObject(iWriteNonBlocking)) {
                if (getWrittenFrames() > 0) {
                    z = true;
                } else if (isOffloadedPlayback(this.G)) {
                    maybeDisableOffload();
                    z = true;
                }
            }
            pf0.h hVar = new pf0.h(iWriteNonBlocking, this.E.a, z);
            pf0.d dVar2 = this.C;
            if (dVar2 != null) {
                dVar2.onAudioSinkError(hVar);
            }
            if (!hVar.b || this.h == null) {
                this.v.throwExceptionIfDeadlineIsReached(hVar);
                return;
            }
            oc0 oc0Var = oc0.e;
            this.H = oc0Var;
            this.I.overrideCapabilities(oc0Var);
            throw hVar;
        }
        this.v.clear();
        if (isOffloadedPlayback(this.G)) {
            if (this.U > 0) {
                this.q0 = false;
            }
            if (this.g0 && (dVar = this.C) != null && iWriteNonBlocking < iRemaining && !this.q0) {
                dVar.onOffloadBufferFull();
            }
        }
        int i2 = this.E.c;
        if (i2 == 0) {
            this.T += (long) iWriteNonBlocking;
        }
        if (iWriteNonBlocking == iRemaining) {
            if (i2 != 0) {
                r80.checkState(this.c0 == this.a0);
                this.U += ((long) this.V) * ((long) this.b0);
            }
            this.c0 = null;
        }
    }

    private boolean drainToEndOfStream() throws Exception {
        if (!this.F.isOperational()) {
            drainOutputBuffer(Long.MIN_VALUE);
            return this.c0 == null;
        }
        this.F.queueEndOfStream();
        processBuffers(Long.MIN_VALUE);
        if (!this.F.isEnded()) {
            return false;
        }
        ByteBuffer byteBuffer = this.c0;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    private static int getAudioTrackMinBufferSize(int i2, int i3, int i4) {
        int minBufferSize = AudioTrack.getMinBufferSize(i2, i3, i4);
        r80.checkState(minBufferSize != -2);
        return minBufferSize;
    }

    @smd(34)
    private static int getDeviceIdFromContext(Context context) {
        int deviceId = context.getDeviceId();
        if (deviceId == 0 || deviceId == -1) {
            return -1;
        }
        return deviceId;
    }

    private static int getFramesPerEncodedSample(int i2, ByteBuffer byteBuffer) {
        if (i2 == 20) {
            return qqb.parseOggPacketAudioSampleCount(byteBuffer);
        }
        if (i2 != 30) {
            switch (i2) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int mpegAudioFrameSampleCount = zka.parseMpegAudioFrameSampleCount(x8h.getBigEndianInt(byteBuffer, byteBuffer.position()));
                    if (mpegAudioFrameSampleCount != -1) {
                        return mpegAudioFrameSampleCount;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i2) {
                        case 14:
                            int iFindTrueHdSyncframeOffset = x5.findTrueHdSyncframeOffset(byteBuffer);
                            if (iFindTrueHdSyncframeOffset == -1) {
                                return 0;
                            }
                            return x5.parseTrueHdSyncframeAudioSampleCount(byteBuffer, iFindTrueHdSyncframeOffset) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return b6.parseAc4SyncframeAudioSampleCount(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i2);
                    }
                    break;
            }
            return x5.parseAc3SyncframeAudioSampleCount(byteBuffer);
        }
        return sk4.parseDtsAudioSampleCount(byteBuffer);
    }

    private static String getLooperThreadName(@l1b Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getNonPcmMaximumEncodedRateBytesPerSecond(int i2) {
        int maximumEncodedRateBytesPerSecond = s85.getMaximumEncodedRateBytesPerSecond(i2);
        r80.checkState(maximumEncodedRateBytesPerSecond != -2147483647);
        return maximumEncodedRateBytesPerSecond;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getSubmittedFrames() {
        i iVar = this.E;
        return iVar.c == 0 ? this.R / ((long) iVar.b) : this.S;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getWrittenFrames() {
        i iVar = this.E;
        return iVar.c == 0 ? x8h.ceilDivide(this.T, iVar.d) : this.U;
    }

    private void handleSkippedSilence(long j2) {
        this.t0 += j2;
        if (this.u0 == null) {
            this.u0 = new Handler(Looper.myLooper());
        }
        this.u0.removeCallbacksAndMessages(null);
        this.u0.postDelayed(new Runnable() { // from class: wn3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.maybeReportSkippedSilence();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasPendingAudioTrackReleases() {
        boolean z;
        synchronized (N0) {
            z = P0 > 0;
        }
        return z;
    }

    private boolean initializeAudioTrack() throws pf0.c {
        uic uicVar;
        if (this.u.shouldWaitBeforeRetry()) {
            return false;
        }
        AudioTrack audioTrackBuildAudioTrackWithRetry = buildAudioTrackWithRetry();
        this.G = audioTrackBuildAudioTrackWithRetry;
        if (isOffloadedPlayback(audioTrackBuildAudioTrackWithRetry)) {
            registerStreamEventCallbackV29(this.G);
            i iVar = this.E;
            if (iVar.k) {
                AudioTrack audioTrack = this.G;
                androidx.media3.common.a aVar = iVar.a;
                audioTrack.setOffloadDelayPadding(aVar.J, aVar.K);
            }
        }
        if (Build.VERSION.SDK_INT >= 31 && (uicVar = this.B) != null) {
            c.setLogSessionIdOnAudioTrack(this.G, uicVar);
        }
        uf0 uf0Var = this.p;
        AudioTrack audioTrack2 = this.G;
        i iVar2 = this.E;
        uf0Var.setAudioTrack(audioTrack2, iVar2.c == 2, iVar2.g, iVar2.d, iVar2.h, this.w0);
        setVolumeInternal();
        int i2 = this.k0.a;
        if (i2 != 0) {
            this.G.attachAuxEffect(i2);
            this.G.setAuxEffectSendLevel(this.k0.b);
        }
        ad0 ad0Var = this.l0;
        if (ad0Var != null) {
            b.setPreferredDeviceOnAudioTrack(this.G, ad0Var);
            sc0 sc0Var = this.I;
            if (sc0Var != null) {
                sc0Var.setRoutedDevice(this.l0.a);
            }
        }
        sc0 sc0Var2 = this.I;
        if (sc0Var2 != null) {
            this.J = new m(this.G, sc0Var2);
        }
        this.X = true;
        int audioSessionId = this.G.getAudioSessionId();
        boolean z = audioSessionId != this.i0;
        this.i0 = audioSessionId;
        pf0.d dVar = this.C;
        if (dVar != null) {
            dVar.onAudioTrackInitialized(this.E.buildAudioTrackConfig());
            if (z) {
                this.j0 = true;
                this.C.onAudioSessionIdChanged(this.i0);
            }
        }
        return true;
    }

    private static boolean isAudioTrackDeadObject(int i2) {
        return i2 == -6 || i2 == -32;
    }

    private boolean isAudioTrackInitialized() {
        return this.G != null;
    }

    private static boolean isOffloadedPlayback(AudioTrack audioTrack) {
        return Build.VERSION.SDK_INT >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$releaseAudioTrackAsync$1(AudioTrack audioTrack, final pf0.d dVar, Handler handler, final pf0.a aVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: yn3
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.onAudioTrackReleased(aVar);
                    }
                });
            }
            synchronized (N0) {
                try {
                    int i2 = P0 - 1;
                    P0 = i2;
                    if (i2 == 0) {
                        O0.shutdown();
                        O0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: yn3
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.onAudioTrackReleased(aVar);
                    }
                });
            }
            synchronized (N0) {
                try {
                    int i3 = P0 - 1;
                    P0 = i3;
                    if (i3 == 0) {
                        O0.shutdown();
                        O0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private void maybeDisableOffload() {
        if (this.E.outputModeIsOffload()) {
            this.p0 = true;
        }
    }

    private ByteBuffer maybeRampUpVolume(ByteBuffer byteBuffer) {
        if (this.E.c != 0) {
            return byteBuffer;
        }
        int iDurationUsToSampleCount = (int) x8h.durationUsToSampleCount(x8h.msToUs(20L), this.E.e);
        long writtenFrames = getWrittenFrames();
        if (writtenFrames >= iDurationUsToSampleCount) {
            return byteBuffer;
        }
        i iVar = this.E;
        return j4c.rampUpVolume(byteBuffer, iVar.g, iVar.d, (int) writtenFrames, iDurationUsToSampleCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeReportSkippedSilence() {
        if (this.t0 >= 300000) {
            this.C.onSilenceSkipped();
            this.t0 = 0L;
        }
    }

    @su4({"audioCapabilities"})
    private void maybeStartAudioCapabilitiesReceiver() {
        Context context;
        Looper looperMyLooper = Looper.myLooper();
        r80.checkState(this.I == null || this.r0 == looperMyLooper, "DefaultAudioSink accessed on multiple threads: " + getLooperThreadName(this.r0) + " and " + getLooperThreadName(looperMyLooper));
        if (this.I == null && (context = this.h) != null) {
            this.r0 = looperMyLooper;
            sc0 sc0Var = new sc0(context, new sc0.f() { // from class: xn3
                @Override // sc0.f
                public final void onAudioCapabilitiesChanged(oc0 oc0Var) {
                    this.a.onAudioCapabilitiesChanged(oc0Var);
                }
            }, this.K, this.l0);
            this.I = sc0Var;
            this.H = sc0Var.register();
        }
        r80.checkNotNull(this.H);
    }

    private void playPendingData() {
        if (this.e0) {
            return;
        }
        this.e0 = true;
        this.p.handleEndOfStream(getWrittenFrames());
        if (isOffloadedPlayback(this.G)) {
            this.f0 = false;
        }
        this.G.stop();
        this.Q = 0;
    }

    private void processBuffers(long j2) throws Exception {
        drainOutputBuffer(j2);
        if (this.c0 != null) {
            return;
        }
        if (!this.F.isOperational()) {
            ByteBuffer byteBuffer = this.a0;
            if (byteBuffer != null) {
                setOutputBuffer(byteBuffer);
                drainOutputBuffer(j2);
                return;
            }
            return;
        }
        while (!this.F.isEnded()) {
            do {
                ByteBuffer output = this.F.getOutput();
                if (output.hasRemaining()) {
                    setOutputBuffer(output);
                    drainOutputBuffer(j2);
                } else {
                    ByteBuffer byteBuffer2 = this.a0;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.F.queueInput(this.a0);
                    }
                }
            } while (this.c0 == null);
            return;
        }
    }

    @smd(29)
    private void registerStreamEventCallbackV29(AudioTrack audioTrack) {
        if (this.t == null) {
            this.t = new q();
        }
        this.t.register(audioTrack);
    }

    private static void releaseAudioTrackAsync(final AudioTrack audioTrack, @l1b final pf0.d dVar, final pf0.a aVar) {
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (N0) {
            try {
                if (O0 == null) {
                    O0 = x8h.newSingleThreadScheduledExecutor("ExoPlayer:AudioTrackReleaseThread");
                }
                P0++;
                O0.schedule(new Runnable() { // from class: vn3
                    @Override // java.lang.Runnable
                    public final void run() {
                        zn3.lambda$releaseAudioTrackAsync$1(audioTrack, dVar, handler, aVar);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void resetSinkStateForFlush() {
        this.R = 0L;
        this.S = 0L;
        this.T = 0L;
        this.U = 0L;
        this.q0 = false;
        this.V = 0;
        this.M = new l(this.N, 0L, 0L);
        this.Y = 0L;
        this.L = null;
        this.q.clear();
        this.a0 = null;
        this.b0 = 0;
        this.c0 = null;
        this.e0 = false;
        this.d0 = false;
        this.f0 = false;
        this.P = null;
        this.Q = 0;
        this.l.resetTrimmedFrameCount();
        setupAudioProcessors();
    }

    private void setAudioProcessorPlaybackParameters(khc khcVar) {
        l lVar = new l(khcVar, ij1.b, ij1.b);
        if (isAudioTrackInitialized()) {
            this.L = lVar;
        } else {
            this.M = lVar;
        }
    }

    @smd(23)
    private void setAudioTrackPlaybackParametersV23() {
        if (isAudioTrackInitialized()) {
            try {
                this.G.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.N.a).setPitch(this.N.b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e2) {
                q49.w(L0, "Failed to set playback params", e2);
            }
            khc khcVar = new khc(this.G.getPlaybackParams().getSpeed(), this.G.getPlaybackParams().getPitch());
            this.N = khcVar;
            this.p.setAudioTrackPlaybackSpeed(khcVar.a);
        }
    }

    private void setOutputBuffer(ByteBuffer byteBuffer) {
        r80.checkState(this.c0 == null);
        if (byteBuffer.hasRemaining()) {
            this.c0 = maybeRampUpVolume(byteBuffer);
        }
    }

    private void setVolumeInternal() {
        if (isAudioTrackInitialized()) {
            this.G.setVolume(this.Z);
        }
    }

    private void setupAudioProcessors() {
        he0 he0Var = this.E.i;
        this.F = he0Var;
        he0Var.flush();
    }

    private boolean shouldApplyAudioProcessorPlaybackParameters() {
        if (!this.m0) {
            i iVar = this.E;
            if (iVar.c == 0 && !shouldUseFloatOutput(iVar.a.I)) {
                return true;
            }
        }
        return false;
    }

    private boolean shouldUseFloatOutput(int i2) {
        return this.j && x8h.isEncodingHighResolutionPcm(i2);
    }

    private boolean useAudioTrackPlaybackParams() {
        i iVar = this.E;
        return iVar != null && iVar.j;
    }

    private static int writeNonBlocking(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2) {
        return audioTrack.write(byteBuffer, i2, 1);
    }

    private int writeNonBlockingWithAvSync(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2, long j2) {
        return audioTrack.write(byteBuffer, i2, 1, j2 * 1000);
    }

    @Override // defpackage.pf0
    public void configure(androidx.media3.common.a aVar, int i2, @l1b int[] iArr) throws pf0.b {
        he0 he0Var;
        int pcmFrameSize;
        int pcmFrameSize2;
        boolean z;
        int i3;
        int iIntValue;
        int i4;
        boolean z2;
        int i5;
        int bufferSizeInBytes;
        maybeStartAudioCapabilitiesReceiver();
        if (hfa.P.equals(aVar.o)) {
            r80.checkArgument(x8h.isEncodingLinearPcm(aVar.I));
            pcmFrameSize = x8h.getPcmFrameSize(aVar.I, aVar.G);
            qk7.a aVar2 = new qk7.a();
            aVar2.addAll((Iterable) this.o);
            if (shouldUseFloatOutput(aVar.I)) {
                aVar2.add(this.n);
            } else {
                aVar2.add(this.m);
                aVar2.add((Object[]) this.i.getAudioProcessors());
            }
            he0 he0Var2 = new he0(aVar2.build());
            if (he0Var2.equals(this.F)) {
                he0Var2 = this.F;
            }
            this.l.setTrimFrameCount(aVar.J, aVar.K);
            this.k.setChannelMap(iArr);
            try {
                ie0.a aVarConfigure = he0Var2.configure(new ie0.a(aVar));
                int i6 = aVarConfigure.c;
                int i7 = aVarConfigure.a;
                int audioTrackChannelConfig = this.z.getAudioTrackChannelConfig(aVarConfigure.b);
                i5 = 0;
                z = false;
                pcmFrameSize2 = x8h.getPcmFrameSize(i6, aVarConfigure.b);
                he0Var = he0Var2;
                i3 = i7;
                iIntValue = audioTrackChannelConfig;
                z2 = this.r;
                i4 = i6;
            } catch (ie0.b e2) {
                throw new pf0.b(e2, aVar);
            }
        } else {
            he0 he0Var3 = new he0(qk7.of());
            int i8 = aVar.H;
            sd0 formatOffloadSupport = this.s != 0 ? getFormatOffloadSupport(aVar) : sd0.d;
            if (this.s == 0 || !formatOffloadSupport.a) {
                Pair<Integer, Integer> encodingAndChannelConfigForPassthrough = this.H.getEncodingAndChannelConfigForPassthrough(aVar, this.K);
                if (encodingAndChannelConfigForPassthrough == null) {
                    throw new pf0.b("Unable to configure passthrough for: " + aVar, aVar);
                }
                int iIntValue2 = ((Integer) encodingAndChannelConfigForPassthrough.first).intValue();
                he0Var = he0Var3;
                pcmFrameSize = -1;
                pcmFrameSize2 = -1;
                z = false;
                i3 = i8;
                iIntValue = ((Integer) encodingAndChannelConfigForPassthrough.second).intValue();
                i4 = iIntValue2;
                z2 = this.r;
                i5 = 2;
            } else {
                int encoding = hfa.getEncoding((String) r80.checkNotNull(aVar.o), aVar.k);
                int audioTrackChannelConfig2 = this.z.getAudioTrackChannelConfig(aVar.G);
                he0Var = he0Var3;
                i5 = 1;
                z2 = true;
                pcmFrameSize = -1;
                pcmFrameSize2 = -1;
                i3 = i8;
                z = formatOffloadSupport.b;
                i4 = encoding;
                iIntValue = audioTrackChannelConfig2;
            }
        }
        if (i4 == 0) {
            throw new pf0.b("Invalid output encoding (mode=" + i5 + ") for: " + aVar, aVar);
        }
        if (iIntValue == 0) {
            throw new pf0.b("Invalid output channel config (mode=" + i5 + ") for: " + aVar, aVar);
        }
        int i9 = aVar.j;
        if (hfa.Z.equals(aVar.o) && i9 == -1) {
            i9 = 768000;
        }
        int i10 = i9;
        if (i2 != 0) {
            bufferSizeInBytes = i2;
        } else {
            bufferSizeInBytes = this.w.getBufferSizeInBytes(getAudioTrackMinBufferSize(i3, iIntValue, i4), i4, i5, pcmFrameSize2 != -1 ? pcmFrameSize2 : 1, i3, i10, z2 ? 8.0d : 1.0d);
        }
        this.p0 = false;
        i iVar = new i(aVar, pcmFrameSize, i5, pcmFrameSize2, i3, iIntValue, i4, bufferSizeInBytes, he0Var, z2, z, this.m0);
        if (isAudioTrackInitialized()) {
            this.D = iVar;
        } else {
            this.E = iVar;
        }
    }

    @Override // defpackage.pf0
    public void disableTunneling() {
        if (this.m0) {
            this.m0 = false;
            flush();
        }
    }

    @Override // defpackage.pf0
    public void enableTunnelingV21() {
        r80.checkState(this.h0);
        if (this.m0) {
            return;
        }
        this.m0 = true;
        flush();
    }

    @Override // defpackage.pf0
    public void flush() {
        if (isAudioTrackInitialized()) {
            resetSinkStateForFlush();
            if (this.p.isPlaying()) {
                this.G.pause();
            }
            if (isOffloadedPlayback(this.G)) {
                ((q) r80.checkNotNull(this.t)).unregister(this.G);
            }
            pf0.a aVarBuildAudioTrackConfig = this.E.buildAudioTrackConfig();
            i iVar = this.D;
            if (iVar != null) {
                this.E = iVar;
                this.D = null;
            }
            this.p.reset();
            m mVar = this.J;
            if (mVar != null) {
                mVar.release();
                this.J = null;
            }
            releaseAudioTrackAsync(this.G, this.C, aVarBuildAudioTrackConfig);
            this.G = null;
        }
        this.v.clear();
        this.u.clear();
        this.s0 = 0L;
        this.t0 = 0L;
        Handler handler = this.u0;
        if (handler != null) {
            ((Handler) r80.checkNotNull(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // defpackage.pf0
    public dc0 getAudioAttributes() {
        return this.K;
    }

    @Override // defpackage.pf0
    public long getAudioTrackBufferSizeUs() {
        return !isAudioTrackInitialized() ? ij1.b : b.getAudioTrackBufferSizeUs(this.G, this.E);
    }

    @Override // defpackage.pf0
    public long getCurrentPositionUs(boolean z) {
        if (!isAudioTrackInitialized() || this.X) {
            return Long.MIN_VALUE;
        }
        return applySkipping(applyMediaPositionParameters(Math.min(this.p.getCurrentPositionUs(), this.E.framesToDurationUs(getWrittenFrames()))));
    }

    @Override // defpackage.pf0
    public sd0 getFormatOffloadSupport(androidx.media3.common.a aVar) {
        return this.p0 ? sd0.d : this.x.getAudioOffloadSupport(aVar, this.K);
    }

    @Override // defpackage.pf0
    public int getFormatSupport(androidx.media3.common.a aVar) {
        maybeStartAudioCapabilitiesReceiver();
        if (!hfa.P.equals(aVar.o)) {
            return this.H.isPassthroughPlaybackSupported(aVar, this.K) ? 2 : 0;
        }
        if (x8h.isEncodingLinearPcm(aVar.I)) {
            int i2 = aVar.I;
            return (i2 == 2 || (this.j && i2 == 4)) ? 2 : 1;
        }
        q49.w(L0, "Invalid PCM encoding: " + aVar.I);
        return 0;
    }

    @Override // defpackage.pf0
    public khc getPlaybackParameters() {
        return this.N;
    }

    @Override // defpackage.pf0
    public boolean getSkipSilenceEnabled() {
        return this.O;
    }

    @Override // defpackage.pf0
    public boolean handleBuffer(ByteBuffer byteBuffer, long j2, int i2) throws Exception {
        ByteBuffer byteBuffer2 = this.a0;
        r80.checkArgument(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.D != null) {
            if (!drainToEndOfStream()) {
                return false;
            }
            if (this.D.canReuseAudioTrack(this.E)) {
                this.E = this.D;
                this.D = null;
                AudioTrack audioTrack = this.G;
                if (audioTrack != null && isOffloadedPlayback(audioTrack) && this.E.k) {
                    if (this.G.getPlayState() == 3) {
                        this.G.setOffloadEndOfStream();
                        this.p.expectRawPlaybackHeadReset();
                    }
                    AudioTrack audioTrack2 = this.G;
                    androidx.media3.common.a aVar = this.E.a;
                    audioTrack2.setOffloadDelayPadding(aVar.J, aVar.K);
                    this.q0 = true;
                }
            } else {
                playPendingData();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            applyAudioProcessorPlaybackParametersAndSkipSilence(j2);
        }
        if (!isAudioTrackInitialized()) {
            try {
                if (!initializeAudioTrack()) {
                    return false;
                }
            } catch (pf0.c e2) {
                if (e2.b) {
                    throw e2;
                }
                this.u.throwExceptionIfDeadlineIsReached(e2);
                return false;
            }
        }
        this.u.clear();
        if (this.X) {
            this.Y = Math.max(0L, j2);
            this.W = false;
            this.X = false;
            if (useAudioTrackPlaybackParams()) {
                setAudioTrackPlaybackParametersV23();
            }
            applyAudioProcessorPlaybackParametersAndSkipSilence(j2);
            if (this.g0) {
                play();
            }
        }
        if (!this.p.mayHandleBuffer(getWrittenFrames())) {
            return false;
        }
        if (this.a0 == null) {
            r80.checkArgument(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            i iVar = this.E;
            if (iVar.c != 0 && this.V == 0) {
                int framesPerEncodedSample = getFramesPerEncodedSample(iVar.g, byteBuffer);
                this.V = framesPerEncodedSample;
                if (framesPerEncodedSample == 0) {
                    return true;
                }
            }
            if (this.L != null) {
                if (!drainToEndOfStream()) {
                    return false;
                }
                applyAudioProcessorPlaybackParametersAndSkipSilence(j2);
                this.L = null;
            }
            long jInputFramesToDurationUs = this.Y + this.E.inputFramesToDurationUs(getSubmittedFrames() - this.l.getTrimmedFrameCount());
            if (!this.W && Math.abs(jInputFramesToDurationUs - j2) > 200000) {
                pf0.d dVar = this.C;
                if (dVar != null) {
                    dVar.onAudioSinkError(new pf0.g(j2, jInputFramesToDurationUs));
                }
                this.W = true;
            }
            if (this.W) {
                if (!drainToEndOfStream()) {
                    return false;
                }
                long j3 = j2 - jInputFramesToDurationUs;
                this.Y += j3;
                this.W = false;
                applyAudioProcessorPlaybackParametersAndSkipSilence(j2);
                pf0.d dVar2 = this.C;
                if (dVar2 != null && j3 != 0) {
                    dVar2.onPositionDiscontinuity();
                }
            }
            if (this.E.c == 0) {
                this.R += (long) byteBuffer.remaining();
            } else {
                this.S += ((long) this.V) * ((long) i2);
            }
            this.a0 = byteBuffer;
            this.b0 = i2;
        }
        processBuffers(j2);
        if (!this.a0.hasRemaining()) {
            this.a0 = null;
            this.b0 = 0;
            return true;
        }
        if (!this.p.isStalled(getWrittenFrames())) {
            return false;
        }
        q49.w(L0, "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // defpackage.pf0
    public void handleDiscontinuity() {
        this.W = true;
    }

    @Override // defpackage.pf0
    public boolean hasPendingData() {
        return isAudioTrackInitialized() && !(Build.VERSION.SDK_INT >= 29 && this.G.isOffloadedPlayback() && this.f0) && this.p.hasPendingData(getWrittenFrames());
    }

    @Override // defpackage.pf0
    public boolean isEnded() {
        return !isAudioTrackInitialized() || (this.d0 && !hasPendingData());
    }

    public void onAudioCapabilitiesChanged(oc0 oc0Var) {
        Looper looperMyLooper = Looper.myLooper();
        r80.checkState(this.r0 == looperMyLooper, "Current looper (" + getLooperThreadName(looperMyLooper) + ") is not the playback looper (" + getLooperThreadName(this.r0) + wja.d);
        oc0 oc0Var2 = this.H;
        if (oc0Var2 == null || oc0Var.equals(oc0Var2)) {
            return;
        }
        this.H = oc0Var;
        pf0.d dVar = this.C;
        if (dVar != null) {
            dVar.onAudioCapabilitiesChanged();
        }
    }

    @Override // defpackage.pf0
    public void pause() {
        this.g0 = false;
        if (isAudioTrackInitialized()) {
            this.p.pause();
            if (!this.e0 || isOffloadedPlayback(this.G)) {
                this.G.pause();
            }
        }
    }

    @Override // defpackage.pf0
    public void play() {
        this.g0 = true;
        if (isAudioTrackInitialized()) {
            this.p.start();
            if (!this.e0 || isOffloadedPlayback(this.G)) {
                this.G.play();
            }
        }
    }

    @Override // defpackage.pf0
    public void playToEndOfStream() throws pf0.h {
        if (!this.d0 && isAudioTrackInitialized() && drainToEndOfStream()) {
            playPendingData();
            this.d0 = true;
        }
    }

    @Override // defpackage.pf0
    public void release() {
        sc0 sc0Var = this.I;
        if (sc0Var != null) {
            sc0Var.unregister();
        }
    }

    @Override // defpackage.pf0
    public void reset() {
        flush();
        i3h<ie0> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        this.m.reset();
        this.n.reset();
        he0 he0Var = this.F;
        if (he0Var != null) {
            he0Var.reset();
        }
        this.g0 = false;
        this.p0 = false;
    }

    @Override // defpackage.pf0
    public void setAudioAttributes(dc0 dc0Var) {
        if (this.K.equals(dc0Var)) {
            return;
        }
        this.K = dc0Var;
        if (this.m0) {
            return;
        }
        sc0 sc0Var = this.I;
        if (sc0Var != null) {
            sc0Var.setAudioAttributes(dc0Var);
        }
        flush();
    }

    @Override // defpackage.pf0
    public void setAudioSessionId(int i2) {
        if (this.j0) {
            if (this.i0 != i2) {
                return;
            } else {
                this.j0 = false;
            }
        }
        if (this.i0 != i2) {
            this.i0 = i2;
            this.h0 = i2 != 0;
            flush();
        }
    }

    @Override // defpackage.pf0
    public void setAuxEffectInfo(zk0 zk0Var) {
        if (this.k0.equals(zk0Var)) {
            return;
        }
        int i2 = zk0Var.a;
        float f2 = zk0Var.b;
        AudioTrack audioTrack = this.G;
        if (audioTrack != null) {
            if (this.k0.a != i2) {
                audioTrack.attachAuxEffect(i2);
            }
            if (i2 != 0) {
                this.G.setAuxEffectSendLevel(f2);
            }
        }
        this.k0 = zk0Var;
    }

    @Override // defpackage.pf0
    public void setClock(v22 v22Var) {
        this.p.setClock(v22Var);
    }

    @Override // defpackage.pf0
    public void setListener(pf0.d dVar) {
        this.C = dVar;
    }

    @Override // defpackage.pf0
    @smd(29)
    public void setOffloadDelayPadding(int i2, int i3) {
        i iVar;
        AudioTrack audioTrack = this.G;
        if (audioTrack == null || !isOffloadedPlayback(audioTrack) || (iVar = this.E) == null || !iVar.k) {
            return;
        }
        this.G.setOffloadDelayPadding(i2, i3);
    }

    @Override // defpackage.pf0
    @smd(29)
    public void setOffloadMode(int i2) {
        r80.checkState(Build.VERSION.SDK_INT >= 29);
        this.s = i2;
    }

    @Override // defpackage.pf0
    public void setPlaybackParameters(khc khcVar) {
        this.N = new khc(x8h.constrainValue(khcVar.a, 0.1f, 8.0f), x8h.constrainValue(khcVar.b, 0.1f, 8.0f));
        if (useAudioTrackPlaybackParams()) {
            setAudioTrackPlaybackParametersV23();
        } else {
            setAudioProcessorPlaybackParameters(khcVar);
        }
    }

    @Override // defpackage.pf0
    public void setPlayerId(@l1b uic uicVar) {
        this.B = uicVar;
    }

    @Override // defpackage.pf0
    @smd(23)
    public void setPreferredDevice(@l1b AudioDeviceInfo audioDeviceInfo) {
        this.l0 = audioDeviceInfo == null ? null : new ad0(audioDeviceInfo);
        sc0 sc0Var = this.I;
        if (sc0Var != null) {
            sc0Var.setRoutedDevice(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.G;
        if (audioTrack != null) {
            b.setPreferredDeviceOnAudioTrack(audioTrack, this.l0);
        }
    }

    @Override // defpackage.pf0
    public void setSkipSilenceEnabled(boolean z) {
        this.O = z;
        setAudioProcessorPlaybackParameters(useAudioTrackPlaybackParams() ? khc.d : this.N);
    }

    @Override // defpackage.pf0
    public void setVolume(float f2) {
        if (this.Z != f2) {
            this.Z = f2;
            setVolumeInternal();
        }
    }

    @Override // defpackage.pf0
    public boolean supportsFormat(androidx.media3.common.a aVar) {
        return getFormatSupport(aVar) != 0;
    }

    @wmd({"#1.audioProcessorChain"})
    private zn3(h hVar) {
        Context applicationContext = hVar.a == null ? null : hVar.a.getApplicationContext();
        this.h = applicationContext;
        this.K = dc0.h;
        this.H = applicationContext != null ? null : hVar.b;
        this.i = hVar.c;
        this.j = hVar.d;
        int i2 = Build.VERSION.SDK_INT;
        this.r = hVar.e;
        this.s = 0;
        this.w = hVar.g;
        this.x = (d) r80.checkNotNull(hVar.i);
        this.p = new uf0(new p());
        qs1 qs1Var = new qs1();
        this.k = qs1Var;
        lsg lsgVar = new lsg();
        this.l = lsgVar;
        this.m = new tdg();
        this.n = new sdg();
        this.o = qk7.of((qs1) lsgVar, qs1Var);
        this.Z = 1.0f;
        this.i0 = 0;
        this.k0 = new zk0(0, 0.0f);
        khc khcVar = khc.d;
        this.M = new l(khcVar, 0L, 0L);
        this.N = khcVar;
        this.O = false;
        this.q = new ArrayDeque<>();
        this.u = new o<>();
        this.v = new o<>();
        this.y = hVar.k;
        this.z = hVar.h;
        this.A = (i2 < 34 || hVar.a == null) ? -1 : getDeviceIdFromContext(hVar.a);
        this.w0 = hVar.j;
    }

    public static final class h {

        @l1b
        public final Context a;
        public oc0 b;

        @l1b
        public je0 c;
        public boolean d;
        public boolean e;
        public boolean f;
        public f g;
        public g h;
        public d i;
        public boolean j;

        @l1b
        public ExoPlayer.a k;

        @Deprecated
        public h() {
            this.j = true;
            this.a = null;
            this.b = oc0.e;
            this.g = f.a;
            this.h = g.a;
        }

        public zn3 build() {
            r80.checkState(!this.f);
            this.f = true;
            if (this.c == null) {
                this.c = new j(new ie0[0]);
            }
            if (this.i == null) {
                this.i = new on3(this.a);
            }
            return new zn3(this);
        }

        @vn1
        @Deprecated
        public h setAudioCapabilities(oc0 oc0Var) {
            r80.checkNotNull(oc0Var);
            this.b = oc0Var;
            return this;
        }

        @vn1
        public h setAudioOffloadSupportProvider(d dVar) {
            this.i = dVar;
            return this;
        }

        @vn1
        public h setAudioProcessorChain(je0 je0Var) {
            r80.checkNotNull(je0Var);
            this.c = je0Var;
            return this;
        }

        @vn1
        public h setAudioProcessors(ie0[] ie0VarArr) {
            r80.checkNotNull(ie0VarArr);
            return setAudioProcessorChain(new j(ie0VarArr));
        }

        @vn1
        public h setAudioTrackBufferSizeProvider(f fVar) {
            this.g = fVar;
            return this;
        }

        @vn1
        public h setAudioTrackProvider(g gVar) {
            this.h = gVar;
            return this;
        }

        @vn1
        public h setEnableAudioTrackPlaybackParams(boolean z) {
            this.e = z;
            return this;
        }

        @vn1
        public h setEnableFloatOutput(boolean z) {
            this.d = z;
            return this;
        }

        @vn1
        public h setEnableOnAudioPositionAdvancingFix(boolean z) {
            this.j = z;
            return this;
        }

        @vn1
        public h setExperimentalAudioOffloadListener(@l1b ExoPlayer.a aVar) {
            this.k = aVar;
            return this;
        }

        public h(Context context) {
            this.j = true;
            this.a = context;
            this.b = oc0.e;
            this.g = f.a;
            this.h = g.a;
        }
    }

    private AudioTrack buildAudioTrack(pf0.a aVar, dc0 dc0Var, int i2, androidx.media3.common.a aVar2, @l1b Context context) throws pf0.c {
        try {
            AudioTrack audioTrack = this.z.getAudioTrack(aVar, dc0Var, i2, context);
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new pf0.c(state, aVar.b, aVar.c, aVar.a, aVar.f, aVar2, aVar.e, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e2) {
            throw new pf0.c(0, aVar.b, aVar.c, aVar.a, aVar.f, aVar2, aVar.e, e2);
        }
    }
}
