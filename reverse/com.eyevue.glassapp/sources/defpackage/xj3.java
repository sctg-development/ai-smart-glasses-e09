package defpackage;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.s;
import defpackage.wj3;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class xj3<T extends wj3<ak3, ? extends rwe, ? extends zj3>> extends androidx.media3.exoplayer.c implements nz9 {
    public static final String J1 = "DecoderAudioRenderer";
    public static final int K1 = 0;
    public static final int L1 = 1;
    public static final int M1 = 2;
    public static final int N1 = 10;
    public boolean A1;
    public long B1;
    public final long[] C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public long G1;
    public long H1;
    public long I1;
    public final gf0.a h1;
    public final pf0 i1;
    public final ak3 j1;
    public yj3 k1;
    public androidx.media3.common.a l1;
    public int m1;
    public int n1;
    public boolean o1;

    @l1b
    public T p1;

    @l1b
    public ak3 q1;

    @l1b
    public rwe r1;

    @l1b
    public oj4 s1;

    @l1b
    public oj4 t1;
    public int u1;
    public boolean v1;
    public boolean w1;
    public long x1;
    public boolean y1;
    public boolean z1;

    @smd(23)
    public static final class b {
        private b() {
        }

        public static void setAudioSinkPreferredDevice(pf0 pf0Var, @l1b Object obj) {
            pf0Var.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    public final class c implements pf0.d {
        private c() {
        }

        @Override // pf0.d
        public void onAudioCapabilitiesChanged() {
            xj3.this.s();
        }

        @Override // pf0.d
        public void onAudioSessionIdChanged(int i) {
            xj3.this.h1.audioSessionIdChanged(i);
        }

        @Override // pf0.d
        public void onAudioSinkError(Exception exc) {
            q49.e(xj3.J1, "Audio sink error", exc);
            xj3.this.h1.audioSinkError(exc);
        }

        @Override // pf0.d
        public void onAudioTrackInitialized(pf0.a aVar) {
            xj3.this.h1.audioTrackInitialized(aVar);
        }

        @Override // pf0.d
        public void onAudioTrackReleased(pf0.a aVar) {
            xj3.this.h1.audioTrackReleased(aVar);
        }

        @Override // pf0.d
        public void onPositionAdvancing(long j) {
            xj3.this.h1.positionAdvancing(j);
        }

        @Override // pf0.d
        public void onPositionDiscontinuity() {
            xj3.this.I();
        }

        @Override // pf0.d
        public void onSilenceSkipped() {
            xj3.this.E1 = true;
        }

        @Override // pf0.d
        public void onSkipSilenceEnabledChanged(boolean z) {
            xj3.this.h1.skipSilenceEnabledChanged(z);
        }

        @Override // pf0.d
        public void onUnderrun(int i, long j, long j2) {
            xj3.this.h1.underrun(i, j, j2);
        }
    }

    public xj3() {
        this((Handler) null, (gf0) null, new ie0[0]);
    }

    private boolean drainOutputBuffer() throws pf0.c, pf0.b, zj3, p15, pf0.h {
        if (this.r1 == null) {
            rwe rweVar = (rwe) this.p1.dequeueOutputBuffer();
            this.r1 = rweVar;
            if (rweVar == null) {
                return false;
            }
            int i = rweVar.c;
            if (i > 0) {
                this.k1.f += i;
                this.i1.handleDiscontinuity();
            }
            if (this.r1.isFirstSample()) {
                processFirstSampleOfStream();
            }
        }
        if (this.r1.isEndOfStream()) {
            if (this.u1 == 2) {
                releaseDecoder();
                maybeInitDecoder();
                this.w1 = true;
            } else {
                this.r1.release();
                this.r1 = null;
                try {
                    processEndOfStream();
                } catch (pf0.h e) {
                    throw b(e, e.c, e.b, hhc.F1);
                }
            }
            return false;
        }
        this.I1 = ij1.b;
        if (this.w1) {
            this.i1.configure(G(this.p1).buildUpon().setEncoderDelay(this.m1).setEncoderPadding(this.n1).setMetadata(this.l1.l).setCustomData(this.l1.m).setId(this.l1.a).setLabel(this.l1.b).setLabels(this.l1.c).setLanguage(this.l1.d).setSelectionFlags(this.l1.e).setRoleFlags(this.l1.f).build(), 0, F(this.p1));
            this.w1 = false;
        }
        pf0 pf0Var = this.i1;
        rwe rweVar2 = this.r1;
        if (!pf0Var.handleBuffer(rweVar2.f, rweVar2.b, 1)) {
            this.I1 = this.r1.b;
            return false;
        }
        this.k1.e++;
        this.r1.release();
        this.r1 = null;
        return true;
    }

    private boolean feedInputBuffer() throws zj3, p15 {
        T t = this.p1;
        if (t == null || this.u1 == 2 || this.z1) {
            return false;
        }
        if (this.q1 == null) {
            ak3 ak3Var = (ak3) t.dequeueInputBuffer();
            this.q1 = ak3Var;
            if (ak3Var == null) {
                return false;
            }
        }
        if (this.u1 == 1) {
            this.q1.setFlags(4);
            this.p1.queueInputBuffer(this.q1);
            this.q1 = null;
            this.u1 = 2;
            return false;
        }
        te6 te6VarE = e();
        int iY = y(te6VarE, this.q1, 0);
        if (iY == -5) {
            onInputFormatChanged(te6VarE);
            return true;
        }
        if (iY != -4) {
            if (iY != -3) {
                throw new IllegalStateException();
            }
            if (hasReadStreamToEnd()) {
                this.H1 = this.G1;
            }
            return false;
        }
        if (this.q1.isEndOfStream()) {
            this.z1 = true;
            this.H1 = this.G1;
            this.p1.queueInputBuffer(this.q1);
            this.q1 = null;
            return false;
        }
        if (!this.o1) {
            this.o1 = true;
            this.q1.addFlag(134217728);
        }
        this.G1 = this.q1.f;
        if (hasReadStreamToEnd() || this.q1.isLastSample()) {
            this.H1 = this.G1;
        }
        this.q1.flip();
        ak3 ak3Var2 = this.q1;
        ak3Var2.b = this.l1;
        this.p1.queueInputBuffer(ak3Var2);
        this.v1 = true;
        this.k1.c++;
        this.q1 = null;
        return true;
    }

    private void flushDecoder() throws p15 {
        if (this.u1 != 0) {
            releaseDecoder();
            maybeInitDecoder();
            return;
        }
        this.q1 = null;
        rwe rweVar = this.r1;
        if (rweVar != null) {
            rweVar.release();
            this.r1 = null;
        }
        wj3 wj3Var = (wj3) r80.checkNotNull(this.p1);
        wj3Var.flush();
        wj3Var.setOutputStartTimeUs(g());
        this.v1 = false;
    }

    private void maybeInitDecoder() throws p15 {
        v83 cryptoConfig;
        if (this.p1 != null) {
            return;
        }
        setDecoderDrmSession(this.t1);
        oj4 oj4Var = this.s1;
        if (oj4Var != null) {
            cryptoConfig = oj4Var.getCryptoConfig();
            if (cryptoConfig == null && this.s1.getError() == null) {
                return;
            }
        } else {
            cryptoConfig = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ggg.beginSection("createAudioDecoder");
            T t = (T) E(this.l1, cryptoConfig);
            this.p1 = t;
            t.setOutputStartTimeUs(g());
            ggg.endSection();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.h1.decoderInitialized(this.p1.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.k1.a++;
        } catch (OutOfMemoryError e) {
            throw a(e, this.l1, hhc.y1);
        } catch (zj3 e2) {
            q49.e(J1, "Audio codec error", e2);
            this.h1.audioCodecError(e2);
            throw a(e2, this.l1, hhc.y1);
        }
    }

    private void onInputFormatChanged(te6 te6Var) throws p15 {
        androidx.media3.common.a aVar = (androidx.media3.common.a) r80.checkNotNull(te6Var.b);
        setSourceDrmSession(te6Var.a);
        androidx.media3.common.a aVar2 = this.l1;
        this.l1 = aVar;
        this.m1 = aVar.J;
        this.n1 = aVar.K;
        T t = this.p1;
        if (t == null) {
            maybeInitDecoder();
            this.h1.inputFormatChanged(this.l1, null);
            return;
        }
        ck3 ck3Var = this.t1 != this.s1 ? new ck3(t.getName(), aVar2, aVar, 0, 128) : D(t.getName(), aVar2, aVar);
        if (ck3Var.d == 0) {
            if (this.v1) {
                this.u1 = 1;
            } else {
                releaseDecoder();
                maybeInitDecoder();
                this.w1 = true;
            }
        }
        this.h1.inputFormatChanged(this.l1, ck3Var);
    }

    private void processEndOfStream() throws pf0.h {
        this.A1 = true;
        this.i1.playToEndOfStream();
        this.I1 = this.H1;
    }

    private void processFirstSampleOfStream() {
        this.i1.handleDiscontinuity();
        if (this.D1 != 0) {
            setOutputStreamOffsetUs(this.C1[0]);
            int i = this.D1 - 1;
            this.D1 = i;
            long[] jArr = this.C1;
            System.arraycopy(jArr, 1, jArr, 0, i);
        }
    }

    private void releaseDecoder() {
        this.q1 = null;
        this.r1 = null;
        this.u1 = 0;
        this.v1 = false;
        this.G1 = ij1.b;
        this.H1 = ij1.b;
        T t = this.p1;
        if (t != null) {
            this.k1.b++;
            t.release();
            this.h1.decoderReleased(this.p1.getName());
            this.p1 = null;
        }
        setDecoderDrmSession(null);
    }

    private void setDecoderDrmSession(@l1b oj4 oj4Var) {
        oj4.replaceSession(this.s1, oj4Var);
        this.s1 = oj4Var;
    }

    private void setOutputStreamOffsetUs(long j) {
        this.B1 = j;
        if (j != ij1.b) {
            this.i1.setOutputStreamOffsetUs(j);
        }
    }

    private void setSourceDrmSession(@l1b oj4 oj4Var) {
        oj4.replaceSession(this.t1, oj4Var);
        this.t1 = oj4Var;
    }

    private void updateCurrentPosition() {
        long currentPositionUs = this.i1.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.y1) {
                currentPositionUs = Math.max(this.x1, currentPositionUs);
            }
            this.x1 = currentPositionUs;
            this.y1 = false;
        }
    }

    @de6
    public ck3 D(String str, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        return new ck3(str, aVar, aVar2, 0, 1);
    }

    @de6
    public abstract T E(androidx.media3.common.a aVar, @l1b v83 v83Var) throws zj3;

    @l1b
    @de6
    public int[] F(T t) {
        return null;
    }

    @de6
    public abstract androidx.media3.common.a G(T t);

    public final int H(androidx.media3.common.a aVar) {
        return this.i1.getFormatSupport(aVar);
    }

    @em1
    @de6
    public void I() {
        this.y1 = true;
    }

    public final boolean J(androidx.media3.common.a aVar) {
        return this.i1.supportsFormat(aVar);
    }

    @de6
    public abstract int K(androidx.media3.common.a aVar);

    @Override // androidx.media3.exoplayer.q
    public long getDurationToProgressUs(long j, long j2) {
        boolean z = this.I1 != ij1.b;
        if (!this.F1) {
            return (z || this.A1) ? 1000000L : 10000L;
        }
        long audioTrackBufferSizeUs = this.i1.getAudioTrackBufferSizeUs();
        if (!z || audioTrackBufferSizeUs == ij1.b) {
            return 10000L;
        }
        return Math.max(10000L, ((long) ((Math.min(audioTrackBufferSizeUs, this.I1 - j) / (getPlaybackParameters() != null ? getPlaybackParameters().a : 1.0f)) / 2.0f)) - (x8h.msToUs(c().elapsedRealtime()) - j2));
    }

    @Override // androidx.media3.exoplayer.c, androidx.media3.exoplayer.q
    @l1b
    public nz9 getMediaClock() {
        return this;
    }

    @Override // defpackage.nz9
    public khc getPlaybackParameters() {
        return this.i1.getPlaybackParameters();
    }

    @Override // defpackage.nz9
    public long getPositionUs() {
        if (getState() == 2) {
            updateCurrentPosition();
        }
        return this.x1;
    }

    @Override // androidx.media3.exoplayer.c, androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
        if (i == 2) {
            this.i1.setVolume(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            this.i1.setAudioAttributes((dc0) obj);
            return;
        }
        if (i == 6) {
            this.i1.setAuxEffectInfo((zk0) obj);
        } else {
            if (i == 12) {
                b.setAudioSinkPreferredDevice(this.i1, obj);
                return;
            }
            if (i == 9) {
                this.i1.setSkipSilenceEnabled(((Boolean) obj).booleanValue());
            } else if (i != 10) {
                super.handleMessage(i, obj);
            } else {
                this.i1.setAudioSessionId(((Integer) obj).intValue());
            }
        }
    }

    @Override // defpackage.nz9
    public boolean hasSkippedSilenceSinceLastCall() {
        boolean z = this.E1;
        this.E1 = false;
        return z;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isEnded() {
        return this.A1 && this.i1.isEnded();
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isReady() {
        return this.i1.hasPendingData() || (this.l1 != null && (m() || this.r1 != null));
    }

    @Override // androidx.media3.exoplayer.c
    public void n() {
        this.l1 = null;
        this.w1 = true;
        setOutputStreamOffsetUs(ij1.b);
        this.E1 = false;
        this.I1 = ij1.b;
        try {
            setSourceDrmSession(null);
            releaseDecoder();
            this.i1.reset();
        } finally {
            this.h1.disabled(this.k1);
        }
    }

    @Override // androidx.media3.exoplayer.c
    public void o(boolean z, boolean z2) throws p15 {
        yj3 yj3Var = new yj3();
        this.k1 = yj3Var;
        this.h1.enabled(yj3Var);
        if (d().b) {
            this.i1.enableTunnelingV21();
        } else {
            this.i1.disableTunneling();
        }
        this.i1.setPlayerId(i());
        this.i1.setClock(c());
    }

    @Override // androidx.media3.exoplayer.c
    public void q(long j, boolean z) throws p15 {
        this.i1.flush();
        this.x1 = j;
        this.I1 = ij1.b;
        this.E1 = false;
        this.y1 = true;
        this.z1 = false;
        this.A1 = false;
        if (this.p1 != null) {
            flushDecoder();
        }
    }

    @Override // androidx.media3.exoplayer.q
    public void render(long j, long j2) throws p15 {
        if (this.A1) {
            try {
                this.i1.playToEndOfStream();
                this.I1 = this.H1;
                return;
            } catch (pf0.h e) {
                throw b(e, e.c, e.b, hhc.F1);
            }
        }
        if (this.l1 == null) {
            te6 te6VarE = e();
            this.j1.clear();
            int iY = y(te6VarE, this.j1, 2);
            if (iY != -5) {
                if (iY == -4) {
                    r80.checkState(this.j1.isEndOfStream());
                    this.z1 = true;
                    try {
                        processEndOfStream();
                        return;
                    } catch (pf0.h e2) {
                        throw a(e2, null, hhc.F1);
                    }
                }
                return;
            }
            onInputFormatChanged(te6VarE);
        }
        maybeInitDecoder();
        if (this.p1 != null) {
            try {
                ggg.beginSection("drainAndFeed");
                while (drainOutputBuffer()) {
                }
                while (feedInputBuffer()) {
                }
                ggg.endSection();
                this.k1.ensureUpdated();
            } catch (pf0.b e3) {
                throw a(e3, e3.a, hhc.E1);
            } catch (pf0.c e4) {
                throw b(e4, e4.c, e4.b, hhc.E1);
            } catch (pf0.h e5) {
                throw b(e5, e5.c, e5.b, hhc.F1);
            } catch (zj3 e6) {
                q49.e(J1, "Audio codec error", e6);
                this.h1.audioCodecError(e6);
                throw a(e6, this.l1, hhc.A1);
            }
        }
    }

    @Override // defpackage.nz9
    public void setPlaybackParameters(khc khcVar) {
        this.i1.setPlaybackParameters(khcVar);
    }

    @Override // androidx.media3.exoplayer.s
    public final int supportsFormat(androidx.media3.common.a aVar) {
        if (!hfa.isAudio(aVar.o)) {
            return s.create(0);
        }
        int iK = K(aVar);
        return iK <= 2 ? s.create(iK) : s.create(iK, 8, 32);
    }

    @Override // androidx.media3.exoplayer.c
    public void u() {
        this.i1.play();
        this.F1 = true;
    }

    @Override // androidx.media3.exoplayer.c
    public void v() {
        updateCurrentPosition();
        this.i1.pause();
        this.F1 = false;
    }

    @Override // androidx.media3.exoplayer.c
    public void w(androidx.media3.common.a[] aVarArr, long j, long j2, q8a.b bVar) throws p15 {
        super.w(aVarArr, j, j2, bVar);
        this.o1 = false;
        if (this.B1 == ij1.b) {
            setOutputStreamOffsetUs(j2);
            return;
        }
        int i = this.D1;
        if (i == this.C1.length) {
            q49.w(J1, "Too many stream changes, so dropping offset: " + this.C1[this.D1 - 1]);
        } else {
            this.D1 = i + 1;
        }
        this.C1[this.D1 - 1] = j2;
    }

    public xj3(@l1b Handler handler, @l1b gf0 gf0Var, ie0... ie0VarArr) {
        this(handler, gf0Var, null, ie0VarArr);
    }

    public xj3(@l1b Handler handler, @l1b gf0 gf0Var, oc0 oc0Var, ie0... ie0VarArr) {
        this(handler, gf0Var, new zn3.h().setAudioCapabilities((oc0) tia.firstNonNull(oc0Var, oc0.e)).setAudioProcessors(ie0VarArr).build());
    }

    public xj3(@l1b Handler handler, @l1b gf0 gf0Var, pf0 pf0Var) {
        super(1);
        this.h1 = new gf0.a(handler, gf0Var);
        this.i1 = pf0Var;
        pf0Var.setListener(new c());
        this.j1 = ak3.newNoDataInstance();
        this.u1 = 0;
        this.w1 = true;
        setOutputStreamOffsetUs(ij1.b);
        this.C1 = new long[10];
        this.G1 = ij1.b;
        this.H1 = ij1.b;
        this.I1 = ij1.b;
    }
}
