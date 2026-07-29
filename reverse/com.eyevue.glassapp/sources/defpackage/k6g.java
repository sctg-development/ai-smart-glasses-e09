package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.a;
import androidx.media3.exoplayer.c;
import androidx.media3.exoplayer.s;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class k6g extends c implements Handler.Callback {
    public static final String B1 = "TextRenderer";
    public static final int C1 = 0;
    public static final int D1 = 1;
    public static final int E1 = 2;
    public static final int F1 = 1;
    public boolean A1;
    public final e93 h1;
    public final ak3 i1;
    public l93 j1;
    public final qpf k1;
    public boolean l1;
    public int m1;

    @l1b
    public opf n1;

    @l1b
    public tpf o1;

    @l1b
    public upf p1;

    @l1b
    public upf q1;
    public int r1;

    @l1b
    public final Handler s1;
    public final v5g t1;
    public final te6 u1;
    public boolean v1;
    public boolean w1;

    @l1b
    public a x1;
    public long y1;
    public long z1;

    public k6g(v5g v5gVar, @l1b Looper looper) {
        this(v5gVar, looper, qpf.a);
    }

    @wmd({"streamFormat"})
    private void assertLegacyDecodingEnabledIfRequired() {
        r80.checkState(this.A1 || Objects.equals(this.x1.o, hfa.z0) || Objects.equals(this.x1.o, hfa.F0) || Objects.equals(this.x1.o, hfa.A0), "Legacy decoding is disabled, can't handle " + this.x1.o + " samples (expected " + hfa.T0 + ").");
    }

    private void clearOutput() {
        updateOutput(new k93(qk7.of(), getPresentationTimeUs(this.y1)));
    }

    @xse
    @wmd({"subtitle"})
    private long getCurrentEventTimeUs(long j) {
        int nextEventTimeIndex = this.p1.getNextEventTimeIndex(j);
        if (nextEventTimeIndex == 0 || this.p1.getEventTimeCount() == 0) {
            return this.p1.b;
        }
        if (nextEventTimeIndex != -1) {
            return this.p1.getEventTime(nextEventTimeIndex - 1);
        }
        upf upfVar = this.p1;
        return upfVar.getEventTime(upfVar.getEventTimeCount() - 1);
    }

    private long getNextEventTime() {
        if (this.r1 == -1) {
            return Long.MAX_VALUE;
        }
        r80.checkNotNull(this.p1);
        if (this.r1 >= this.p1.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.p1.getEventTime(this.r1);
    }

    @xse
    private long getPresentationTimeUs(long j) {
        r80.checkState(j != ij1.b);
        return j - k();
    }

    private void handleDecoderError(ppf ppfVar) {
        q49.e(B1, "Subtitle decoding failed. streamFormat=" + this.x1, ppfVar);
        clearOutput();
        replaceSubtitleDecoder();
    }

    private static boolean hasEventsAfter(@l1b npf npfVar, long j) {
        return npfVar != null && npfVar.getEventTimeCount() > 0 && npfVar.getEventTime(npfVar.getEventTimeCount() - 1) > j;
    }

    private void initSubtitleDecoder() {
        this.l1 = true;
        opf opfVarCreateDecoder = this.k1.createDecoder((a) r80.checkNotNull(this.x1));
        this.n1 = opfVarCreateDecoder;
        opfVarCreateDecoder.setOutputStartTimeUs(g());
    }

    private void invokeUpdateOutputInternal(k93 k93Var) {
        this.t1.onCues(k93Var.a);
        this.t1.onCues(k93Var);
    }

    @xse
    private static boolean isCuesWithTiming(a aVar) {
        return Objects.equals(aVar.o, hfa.T0);
    }

    @wmd({"this.cuesResolver"})
    private boolean readAndDecodeCuesWithTiming(long j) {
        if (this.v1 || y(this.u1, this.i1, 0) != -4) {
            return false;
        }
        if (this.i1.isEndOfStream()) {
            this.v1 = true;
            return false;
        }
        this.i1.flip();
        ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(this.i1.d);
        m93 m93VarDecode = this.h1.decode(this.i1.f, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.i1.clear();
        return this.j1.addCues(m93VarDecode, j);
    }

    private void releaseSubtitleBuffers() {
        this.o1 = null;
        this.r1 = -1;
        upf upfVar = this.p1;
        if (upfVar != null) {
            upfVar.release();
            this.p1 = null;
        }
        upf upfVar2 = this.q1;
        if (upfVar2 != null) {
            upfVar2.release();
            this.q1 = null;
        }
    }

    private void releaseSubtitleDecoder() {
        releaseSubtitleBuffers();
        ((opf) r80.checkNotNull(this.n1)).release();
        this.n1 = null;
        this.m1 = 0;
    }

    @wmd({"this.cuesResolver"})
    private void renderFromCuesWithTiming(long j) {
        boolean andDecodeCuesWithTiming = readAndDecodeCuesWithTiming(j);
        long nextCueChangeTimeUs = this.j1.getNextCueChangeTimeUs(this.y1);
        if (nextCueChangeTimeUs == Long.MIN_VALUE && this.v1 && !andDecodeCuesWithTiming) {
            this.w1 = true;
        }
        if (nextCueChangeTimeUs != Long.MIN_VALUE && nextCueChangeTimeUs <= j) {
            andDecodeCuesWithTiming = true;
        }
        if (andDecodeCuesWithTiming) {
            qk7<d93> cuesAtTimeUs = this.j1.getCuesAtTimeUs(j);
            long previousCueChangeTimeUs = this.j1.getPreviousCueChangeTimeUs(j);
            updateOutput(new k93(cuesAtTimeUs, getPresentationTimeUs(previousCueChangeTimeUs)));
            this.j1.discardCuesBeforeTimeUs(previousCueChangeTimeUs);
        }
        this.y1 = j;
    }

    private void renderFromSubtitles(long j) throws zj3 {
        boolean z;
        this.y1 = j;
        if (this.q1 == null) {
            ((opf) r80.checkNotNull(this.n1)).setPositionUs(j);
            try {
                this.q1 = ((opf) r80.checkNotNull(this.n1)).dequeueOutputBuffer();
            } catch (ppf e) {
                handleDecoderError(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.p1 != null) {
            long nextEventTime = getNextEventTime();
            z = false;
            while (nextEventTime <= j) {
                this.r1++;
                nextEventTime = getNextEventTime();
                z = true;
            }
        } else {
            z = false;
        }
        upf upfVar = this.q1;
        if (upfVar != null) {
            if (upfVar.isEndOfStream()) {
                if (!z && getNextEventTime() == Long.MAX_VALUE) {
                    if (this.m1 == 2) {
                        replaceSubtitleDecoder();
                    } else {
                        releaseSubtitleBuffers();
                        this.w1 = true;
                    }
                }
            } else if (upfVar.b <= j) {
                upf upfVar2 = this.p1;
                if (upfVar2 != null) {
                    upfVar2.release();
                }
                this.r1 = upfVar.getNextEventTimeIndex(j);
                this.p1 = upfVar;
                this.q1 = null;
                z = true;
            }
        }
        if (z) {
            r80.checkNotNull(this.p1);
            updateOutput(new k93(this.p1.getCues(j), getPresentationTimeUs(getCurrentEventTimeUs(j))));
        }
        if (this.m1 == 2) {
            return;
        }
        while (!this.v1) {
            try {
                tpf tpfVarDequeueInputBuffer = this.o1;
                if (tpfVarDequeueInputBuffer == null) {
                    tpfVarDequeueInputBuffer = ((opf) r80.checkNotNull(this.n1)).dequeueInputBuffer();
                    if (tpfVarDequeueInputBuffer == null) {
                        return;
                    } else {
                        this.o1 = tpfVarDequeueInputBuffer;
                    }
                }
                if (this.m1 == 1) {
                    tpfVarDequeueInputBuffer.setFlags(4);
                    ((opf) r80.checkNotNull(this.n1)).queueInputBuffer(tpfVarDequeueInputBuffer);
                    this.o1 = null;
                    this.m1 = 2;
                    return;
                }
                int iY = y(this.u1, tpfVarDequeueInputBuffer, 0);
                if (iY == -4) {
                    if (tpfVarDequeueInputBuffer.isEndOfStream()) {
                        this.v1 = true;
                        this.l1 = false;
                    } else {
                        a aVar = this.u1.b;
                        if (aVar == null) {
                            return;
                        }
                        tpfVarDequeueInputBuffer.N = aVar.t;
                        tpfVarDequeueInputBuffer.flip();
                        this.l1 &= !tpfVarDequeueInputBuffer.isKeyFrame();
                    }
                    if (!this.l1) {
                        ((opf) r80.checkNotNull(this.n1)).queueInputBuffer(tpfVarDequeueInputBuffer);
                        this.o1 = null;
                    }
                } else if (iY == -3) {
                    return;
                }
            } catch (ppf e2) {
                handleDecoderError(e2);
                return;
            }
        }
    }

    private void replaceSubtitleDecoder() {
        releaseSubtitleDecoder();
        initSubtitleDecoder();
    }

    private void updateOutput(k93 k93Var) {
        Handler handler = this.s1;
        if (handler != null) {
            handler.obtainMessage(1, k93Var).sendToTarget();
        } else {
            invokeUpdateOutputInternal(k93Var);
        }
    }

    @Deprecated
    public void experimentalSetLegacyDecodingEnabled(boolean z) {
        this.A1 = z;
    }

    @Override // androidx.media3.exoplayer.q
    public String getName() {
        return B1;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        invokeUpdateOutputInternal((k93) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isEnded() {
        return this.w1;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isReady() {
        a aVar = this.x1;
        if (aVar == null) {
            return true;
        }
        if (!isCuesWithTiming((a) r80.checkNotNull(aVar))) {
            return !this.w1 && (!this.v1 || hasEventsAfter(this.p1, this.y1) || hasEventsAfter(this.q1, this.y1) || this.o1 == null);
        }
        if (((l93) r80.checkNotNull(this.j1)).getNextCueChangeTimeUs(this.y1) != Long.MIN_VALUE) {
            return true;
        }
        try {
            maybeThrowStreamError();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // androidx.media3.exoplayer.c
    public void n() {
        this.x1 = null;
        this.z1 = ij1.b;
        clearOutput();
        this.y1 = ij1.b;
        if (this.n1 != null) {
            releaseSubtitleDecoder();
        }
    }

    @Override // androidx.media3.exoplayer.c
    public void q(long j, boolean z) {
        this.y1 = j;
        l93 l93Var = this.j1;
        if (l93Var != null) {
            l93Var.clear();
        }
        clearOutput();
        this.v1 = false;
        this.w1 = false;
        this.z1 = ij1.b;
        a aVar = this.x1;
        if (aVar == null || isCuesWithTiming(aVar)) {
            return;
        }
        if (this.m1 != 0) {
            replaceSubtitleDecoder();
            return;
        }
        releaseSubtitleBuffers();
        opf opfVar = (opf) r80.checkNotNull(this.n1);
        opfVar.flush();
        opfVar.setOutputStartTimeUs(g());
    }

    @Override // androidx.media3.exoplayer.q
    public void render(long j, long j2) throws zj3 {
        if (isCurrentStreamFinal()) {
            long j3 = this.z1;
            if (j3 != ij1.b && j >= j3) {
                releaseSubtitleBuffers();
                this.w1 = true;
            }
        }
        if (this.w1) {
            return;
        }
        if (isCuesWithTiming((a) r80.checkNotNull(this.x1))) {
            r80.checkNotNull(this.j1);
            renderFromCuesWithTiming(j);
        } else {
            assertLegacyDecodingEnabledIfRequired();
            renderFromSubtitles(j);
        }
    }

    public void setFinalStreamEndPositionUs(long j) {
        r80.checkState(isCurrentStreamFinal());
        this.z1 = j;
    }

    @Override // androidx.media3.exoplayer.s
    public int supportsFormat(a aVar) {
        if (isCuesWithTiming(aVar) || this.k1.supportsFormat(aVar)) {
            return s.create(aVar.P == 0 ? 4 : 2);
        }
        return hfa.isText(aVar.o) ? s.create(1) : s.create(0);
    }

    @Override // androidx.media3.exoplayer.c
    public void w(a[] aVarArr, long j, long j2, q8a.b bVar) {
        a aVar = aVarArr[0];
        this.x1 = aVar;
        if (isCuesWithTiming(aVar)) {
            this.j1 = this.x1.M == 1 ? new tba() : new dkd();
            return;
        }
        assertLegacyDecodingEnabledIfRequired();
        if (this.n1 != null) {
            this.m1 = 1;
        } else {
            initSubtitleDecoder();
        }
    }

    public k6g(v5g v5gVar, @l1b Looper looper, qpf qpfVar) {
        super(3);
        this.t1 = (v5g) r80.checkNotNull(v5gVar);
        this.s1 = looper == null ? null : x8h.createHandler(looper, this);
        this.k1 = qpfVar;
        this.h1 = new e93();
        this.i1 = new ak3(1);
        this.u1 = new te6();
        this.z1 = ij1.b;
        this.y1 = ij1.b;
        this.A1 = false;
    }
}
