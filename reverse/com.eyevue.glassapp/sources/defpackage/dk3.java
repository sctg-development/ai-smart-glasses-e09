package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.common.a;
import androidx.media3.exoplayer.c;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class dk3 extends c {
    public static final String N1 = "DecoderVideoRenderer";
    public static final int O1 = 0;
    public static final int P1 = 1;
    public static final int Q1 = 2;
    public int A1;
    public long B1;
    public long C1;
    public boolean D1;
    public boolean E1;
    public boolean F1;

    @l1b
    public ifh G1;
    public long H1;
    public int I1;
    public int J1;
    public int K1;
    public long L1;
    public yj3 M1;
    public final long h1;
    public final int i1;
    public final gfh.a j1;
    public final dcg<a> k1;
    public final ak3 l1;

    @l1b
    public a m1;

    @l1b
    public a n1;

    @l1b
    public wj3<ak3, ? extends ieh, ? extends zj3> o1;

    @l1b
    public ak3 p1;

    @l1b
    public ieh q1;
    public int r1;

    @l1b
    public Object s1;

    @l1b
    public Surface t1;

    @l1b
    public jeh u1;

    @l1b
    public neh v1;

    @l1b
    public oj4 w1;

    @l1b
    public oj4 x1;
    public int y1;
    public boolean z1;

    public dk3(long j, @l1b Handler handler, @l1b gfh gfhVar, int i) {
        super(2);
        this.h1 = j;
        this.i1 = i;
        this.C1 = ij1.b;
        this.k1 = new dcg<>();
        this.l1 = ak3.newNoDataInstance();
        this.j1 = new gfh.a(handler, gfhVar);
        this.y1 = 0;
        this.r1 = -1;
        this.A1 = 0;
        this.M1 = new yj3();
    }

    private boolean drainOutputBuffer(long j, long j2) throws zj3, p15 {
        if (this.q1 == null) {
            ieh iehVar = (ieh) ((wj3) r80.checkNotNull(this.o1)).dequeueOutputBuffer();
            this.q1 = iehVar;
            if (iehVar == null) {
                return false;
            }
            yj3 yj3Var = this.M1;
            int i = yj3Var.f;
            int i2 = iehVar.c;
            yj3Var.f = i + i2;
            this.K1 -= i2;
        }
        if (!this.q1.isEndOfStream()) {
            boolean zProcessOutputBuffer = processOutputBuffer(j, j2);
            if (zProcessOutputBuffer) {
                onProcessedOutputBuffer(((ieh) r80.checkNotNull(this.q1)).b);
                this.q1 = null;
            }
            return zProcessOutputBuffer;
        }
        if (this.y1 == 2) {
            releaseDecoder();
            maybeInitDecoder();
        } else {
            this.q1.release();
            this.q1 = null;
            this.F1 = true;
        }
        return false;
    }

    private boolean feedInputBuffer() throws zj3, p15 {
        wj3<ak3, ? extends ieh, ? extends zj3> wj3Var = this.o1;
        if (wj3Var == null || this.y1 == 2 || this.E1) {
            return false;
        }
        if (this.p1 == null) {
            ak3 ak3VarDequeueInputBuffer = wj3Var.dequeueInputBuffer();
            this.p1 = ak3VarDequeueInputBuffer;
            if (ak3VarDequeueInputBuffer == null) {
                return false;
            }
        }
        ak3 ak3Var = (ak3) r80.checkNotNull(this.p1);
        if (this.y1 == 1) {
            ak3Var.setFlags(4);
            ((wj3) r80.checkNotNull(this.o1)).queueInputBuffer(ak3Var);
            this.p1 = null;
            this.y1 = 2;
            return false;
        }
        te6 te6VarE = e();
        int iY = y(te6VarE, ak3Var, 0);
        if (iY == -5) {
            onInputFormatChanged(te6VarE);
            return true;
        }
        if (iY != -4) {
            if (iY == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        if (ak3Var.isEndOfStream()) {
            this.E1 = true;
            ((wj3) r80.checkNotNull(this.o1)).queueInputBuffer(ak3Var);
            this.p1 = null;
            return false;
        }
        if (this.D1) {
            this.k1.add(ak3Var.f, (a) r80.checkNotNull(this.m1));
            this.D1 = false;
        }
        ak3Var.flip();
        ak3Var.b = this.m1;
        E(ak3Var);
        ((wj3) r80.checkNotNull(this.o1)).queueInputBuffer(ak3Var);
        this.K1++;
        this.z1 = true;
        this.M1.c++;
        this.p1 = null;
        return true;
    }

    private boolean hasOutput() {
        return this.r1 != -1;
    }

    private static boolean isBufferLate(long j) {
        return j < p0a.R3;
    }

    private static boolean isBufferVeryLate(long j) {
        return j < p0a.S3;
    }

    private void lowerFirstFrameState(int i) {
        this.A1 = Math.min(this.A1, i);
    }

    private void maybeInitDecoder() throws p15 {
        v83 cryptoConfig;
        if (this.o1 != null) {
            return;
        }
        setDecoderDrmSession(this.x1);
        oj4 oj4Var = this.w1;
        if (oj4Var != null) {
            cryptoConfig = oj4Var.getCryptoConfig();
            if (cryptoConfig == null && this.w1.getError() == null) {
                return;
            }
        } else {
            cryptoConfig = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            wj3<ak3, ? extends ieh, ? extends zj3> wj3VarB = B((a) r80.checkNotNull(this.m1), cryptoConfig);
            this.o1 = wj3VarB;
            wj3VarB.setOutputStartTimeUs(g());
            H(this.r1);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.j1.decoderInitialized(((wj3) r80.checkNotNull(this.o1)).getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.M1.a++;
        } catch (OutOfMemoryError e) {
            throw a(e, this.m1, hhc.y1);
        } catch (zj3 e2) {
            q49.e(N1, "Video codec error", e2);
            this.j1.videoCodecError(e2);
            throw a(e2, this.m1, hhc.y1);
        }
    }

    private void maybeNotifyDroppedFrames() {
        if (this.I1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.j1.droppedFrames(this.I1, jElapsedRealtime - this.H1);
            this.I1 = 0;
            this.H1 = jElapsedRealtime;
        }
    }

    private void maybeNotifyRenderedFirstFrame() {
        if (this.A1 != 3) {
            this.A1 = 3;
            Object obj = this.s1;
            if (obj != null) {
                this.j1.renderedFirstFrame(obj);
            }
        }
    }

    private void maybeNotifyVideoSizeChanged(int i, int i2) {
        ifh ifhVar = this.G1;
        if (ifhVar != null && ifhVar.a == i && ifhVar.b == i2) {
            return;
        }
        ifh ifhVar2 = new ifh(i, i2);
        this.G1 = ifhVar2;
        this.j1.videoSizeChanged(ifhVar2);
    }

    private void maybeRenotifyRenderedFirstFrame() {
        Object obj;
        if (this.A1 != 3 || (obj = this.s1) == null) {
            return;
        }
        this.j1.renderedFirstFrame(obj);
    }

    private void maybeRenotifyVideoSizeChanged() {
        ifh ifhVar = this.G1;
        if (ifhVar != null) {
            this.j1.videoSizeChanged(ifhVar);
        }
    }

    private void onOutputChanged() {
        maybeRenotifyVideoSizeChanged();
        lowerFirstFrameState(1);
        if (getState() == 2) {
            setJoiningDeadlineMs();
        }
    }

    private void onOutputRemoved() {
        this.G1 = null;
        lowerFirstFrameState(1);
    }

    private void onOutputReset() {
        maybeRenotifyVideoSizeChanged();
        maybeRenotifyRenderedFirstFrame();
    }

    private boolean processOutputBuffer(long j, long j2) throws zj3, p15 {
        if (this.B1 == ij1.b) {
            this.B1 = j;
        }
        ieh iehVar = (ieh) r80.checkNotNull(this.q1);
        long j3 = iehVar.b;
        long j4 = j3 - j;
        if (!hasOutput()) {
            if (!isBufferLate(j4)) {
                return false;
            }
            L(iehVar);
            return true;
        }
        a aVarPollFloor = this.k1.pollFloor(j3);
        if (aVarPollFloor != null) {
            this.n1 = aVarPollFloor;
        } else if (this.n1 == null) {
            this.n1 = this.k1.pollFirst();
        }
        long jK = j3 - k();
        if (shouldForceRender(j4)) {
            F(iehVar, jK, (a) r80.checkNotNull(this.n1));
            return true;
        }
        if (getState() != 2 || j == this.B1 || (I(j4, j2) && D(j))) {
            return false;
        }
        if (J(j4, j2)) {
            C(iehVar);
            return true;
        }
        if (j4 < 30000) {
            F(iehVar, jK, (a) r80.checkNotNull(this.n1));
            return true;
        }
        return false;
    }

    private void setDecoderDrmSession(@l1b oj4 oj4Var) {
        oj4.replaceSession(this.w1, oj4Var);
        this.w1 = oj4Var;
    }

    private void setJoiningDeadlineMs() {
        this.C1 = this.h1 > 0 ? SystemClock.elapsedRealtime() + this.h1 : ij1.b;
    }

    private void setSourceDrmSession(@l1b oj4 oj4Var) {
        oj4.replaceSession(this.x1, oj4Var);
        this.x1 = oj4Var;
    }

    private boolean shouldForceRender(long j) {
        boolean z = getState() == 2;
        int i = this.A1;
        if (i == 0) {
            return z;
        }
        if (i == 1) {
            return true;
        }
        if (i == 3) {
            return z && K(j, x8h.msToUs(SystemClock.elapsedRealtime()) - this.L1);
        }
        throw new IllegalStateException();
    }

    public ck3 A(String str, a aVar, a aVar2) {
        return new ck3(str, aVar, aVar2, 0, 1);
    }

    public abstract wj3<ak3, ? extends ieh, ? extends zj3> B(a aVar, @l1b v83 v83Var) throws zj3;

    public void C(ieh iehVar) {
        M(0, 1);
        iehVar.release();
    }

    public boolean D(long j) throws p15 {
        int iZ = z(j);
        if (iZ == 0) {
            return false;
        }
        this.M1.j++;
        M(iZ, this.K1);
        flushDecoder();
        return true;
    }

    public void E(ak3 ak3Var) {
    }

    public void F(ieh iehVar, long j, a aVar) throws zj3 {
        neh nehVar = this.v1;
        if (nehVar != null) {
            nehVar.onVideoFrameAboutToBeRendered(j, c().nanoTime(), aVar, null);
        }
        this.L1 = x8h.msToUs(SystemClock.elapsedRealtime());
        int i = iehVar.f;
        boolean z = i == 1 && this.t1 != null;
        boolean z2 = i == 0 && this.u1 != null;
        if (!z2 && !z) {
            C(iehVar);
            return;
        }
        maybeNotifyVideoSizeChanged(iehVar.C, iehVar.F);
        if (z2) {
            ((jeh) r80.checkNotNull(this.u1)).setOutputBuffer(iehVar);
        } else {
            G(iehVar, (Surface) r80.checkNotNull(this.t1));
        }
        this.J1 = 0;
        this.M1.e++;
        maybeNotifyRenderedFirstFrame();
    }

    public abstract void G(ieh iehVar, Surface surface) throws zj3;

    public abstract void H(int i);

    public boolean I(long j, long j2) {
        return isBufferVeryLate(j);
    }

    public boolean J(long j, long j2) {
        return isBufferLate(j);
    }

    public boolean K(long j, long j2) {
        return isBufferLate(j) && j2 > 100000;
    }

    public void L(ieh iehVar) {
        this.M1.f++;
        iehVar.release();
    }

    public void M(int i, int i2) {
        yj3 yj3Var = this.M1;
        yj3Var.h += i;
        int i3 = i + i2;
        yj3Var.g += i3;
        this.I1 += i3;
        int i4 = this.J1 + i3;
        this.J1 = i4;
        yj3Var.i = Math.max(i4, yj3Var.i);
        int i5 = this.i1;
        if (i5 <= 0 || this.I1 < i5) {
            return;
        }
        maybeNotifyDroppedFrames();
    }

    @Override // androidx.media3.exoplayer.q
    public void enableMayRenderStartOfStream() {
        if (this.A1 == 0) {
            this.A1 = 1;
        }
    }

    @em1
    public void flushDecoder() throws p15 {
        this.K1 = 0;
        if (this.y1 != 0) {
            releaseDecoder();
            maybeInitDecoder();
            return;
        }
        this.p1 = null;
        ieh iehVar = this.q1;
        if (iehVar != null) {
            iehVar.release();
            this.q1 = null;
        }
        wj3 wj3Var = (wj3) r80.checkNotNull(this.o1);
        wj3Var.flush();
        wj3Var.setOutputStartTimeUs(g());
        this.z1 = false;
    }

    @Override // androidx.media3.exoplayer.c, androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
        if (i == 1) {
            setOutput(obj);
        } else if (i == 7) {
            this.v1 = (neh) obj;
        } else {
            super.handleMessage(i, obj);
        }
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isEnded() {
        return this.F1;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isReady() {
        if (this.m1 != null && ((m() || this.q1 != null) && (this.A1 == 3 || !hasOutput()))) {
            this.C1 = ij1.b;
            return true;
        }
        if (this.C1 == ij1.b) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.C1) {
            return true;
        }
        this.C1 = ij1.b;
        return false;
    }

    @Override // androidx.media3.exoplayer.c
    public void n() {
        this.m1 = null;
        this.G1 = null;
        lowerFirstFrameState(0);
        try {
            setSourceDrmSession(null);
            releaseDecoder();
        } finally {
            this.j1.disabled(this.M1);
        }
    }

    @Override // androidx.media3.exoplayer.c
    public void o(boolean z, boolean z2) throws p15 {
        yj3 yj3Var = new yj3();
        this.M1 = yj3Var;
        this.j1.enabled(yj3Var);
        this.A1 = z2 ? 1 : 0;
    }

    @em1
    public void onInputFormatChanged(te6 te6Var) throws p15 {
        this.D1 = true;
        a aVar = (a) r80.checkNotNull(te6Var.b);
        setSourceDrmSession(te6Var.a);
        a aVar2 = this.m1;
        this.m1 = aVar;
        wj3<ak3, ? extends ieh, ? extends zj3> wj3Var = this.o1;
        if (wj3Var == null) {
            maybeInitDecoder();
            this.j1.inputFormatChanged((a) r80.checkNotNull(this.m1), null);
            return;
        }
        ck3 ck3Var = this.x1 != this.w1 ? new ck3(wj3Var.getName(), (a) r80.checkNotNull(aVar2), aVar, 0, 128) : A(wj3Var.getName(), (a) r80.checkNotNull(aVar2), aVar);
        if (ck3Var.d == 0) {
            if (this.z1) {
                this.y1 = 1;
            } else {
                releaseDecoder();
                maybeInitDecoder();
            }
        }
        this.j1.inputFormatChanged((a) r80.checkNotNull(this.m1), ck3Var);
    }

    @em1
    public void onProcessedOutputBuffer(long j) {
        this.K1--;
    }

    @Override // androidx.media3.exoplayer.c
    public void q(long j, boolean z) throws p15 {
        this.E1 = false;
        this.F1 = false;
        lowerFirstFrameState(1);
        this.B1 = ij1.b;
        this.J1 = 0;
        if (this.o1 != null) {
            flushDecoder();
        }
        if (z) {
            setJoiningDeadlineMs();
        } else {
            this.C1 = ij1.b;
        }
        this.k1.clear();
    }

    @em1
    public void releaseDecoder() {
        this.p1 = null;
        this.q1 = null;
        this.y1 = 0;
        this.z1 = false;
        this.K1 = 0;
        wj3<ak3, ? extends ieh, ? extends zj3> wj3Var = this.o1;
        if (wj3Var != null) {
            this.M1.b++;
            wj3Var.release();
            this.j1.decoderReleased(this.o1.getName());
            this.o1 = null;
        }
        setDecoderDrmSession(null);
    }

    @Override // androidx.media3.exoplayer.q
    public void render(long j, long j2) throws p15 {
        if (this.F1) {
            return;
        }
        if (this.m1 == null) {
            te6 te6VarE = e();
            this.l1.clear();
            int iY = y(te6VarE, this.l1, 2);
            if (iY != -5) {
                if (iY == -4) {
                    r80.checkState(this.l1.isEndOfStream());
                    this.E1 = true;
                    this.F1 = true;
                    return;
                }
                return;
            }
            onInputFormatChanged(te6VarE);
        }
        maybeInitDecoder();
        if (this.o1 != null) {
            try {
                ggg.beginSection("drainAndFeed");
                while (drainOutputBuffer(j, j2)) {
                }
                while (feedInputBuffer()) {
                }
                ggg.endSection();
                this.M1.ensureUpdated();
            } catch (zj3 e) {
                q49.e(N1, "Video codec error", e);
                this.j1.videoCodecError(e);
                throw a(e, this.m1, hhc.A1);
            }
        }
    }

    public final void setOutput(@l1b Object obj) {
        if (obj instanceof Surface) {
            this.t1 = (Surface) obj;
            this.u1 = null;
            this.r1 = 1;
        } else if (obj instanceof jeh) {
            this.t1 = null;
            this.u1 = (jeh) obj;
            this.r1 = 0;
        } else {
            this.t1 = null;
            this.u1 = null;
            this.r1 = -1;
            obj = null;
        }
        if (this.s1 == obj) {
            if (obj != null) {
                onOutputReset();
                return;
            }
            return;
        }
        this.s1 = obj;
        if (obj == null) {
            onOutputRemoved();
            return;
        }
        if (this.o1 != null) {
            H(this.r1);
        }
        onOutputChanged();
    }

    @Override // androidx.media3.exoplayer.c
    public void u() {
        this.I1 = 0;
        this.H1 = SystemClock.elapsedRealtime();
        this.L1 = x8h.msToUs(SystemClock.elapsedRealtime());
    }

    @Override // androidx.media3.exoplayer.c
    public void v() {
        this.C1 = ij1.b;
        maybeNotifyDroppedFrames();
    }

    @Override // androidx.media3.exoplayer.c
    public void w(a[] aVarArr, long j, long j2, q8a.b bVar) throws p15 {
        super.w(aVarArr, j, j2, bVar);
    }
}
