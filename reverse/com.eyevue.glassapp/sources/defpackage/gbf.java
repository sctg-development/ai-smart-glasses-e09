package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gbf implements ie0 {
    public final Object b;
    public final hbf c;
    public final ktf d;

    @k07("lock")
    public final k79 e;

    @k07("lock")
    public final Queue<ucg> f;
    public float g;
    public long h;
    public boolean i;

    @k07("lock")
    public ie0.a j;
    public ie0.a k;
    public ie0.a l;
    public boolean m;

    public gbf(hbf hbfVar) {
        ie0.a aVar = ie0.a.e;
        this.k = aVar;
        this.l = aVar;
        this.j = aVar;
        this.c = hbfVar;
        Object obj = new Object();
        this.b = obj;
        this.d = new ktf(obj, true);
        this.e = new k79();
        this.f = new ArrayDeque();
        resetInternalState(true);
    }

    @mkh
    public static long a(hbf hbfVar, @nu7(from = 1) int i, @nu7(from = 0) long j) {
        r80.checkArgument(i > 0);
        r80.checkArgument(j >= 0);
        long j2 = j;
        long jB = 0;
        while (j2 > 0) {
            long nextSpeedChangeSamplePosition = ibf.getNextSpeedChangeSamplePosition(hbfVar, jB, i);
            float sampleAlignedSpeed = ibf.getSampleAlignedSpeed(hbfVar, jB, i);
            long expectedFrameCountAfterProcessorApplied = t8f.getExpectedFrameCountAfterProcessorApplied(i, i, sampleAlignedSpeed, sampleAlignedSpeed, nextSpeedChangeSamplePosition - jB);
            if (nextSpeedChangeSamplePosition == -1 || expectedFrameCountAfterProcessorApplied > j2) {
                jB += t8f.b(i, i, sampleAlignedSpeed, sampleAlignedSpeed, j2);
                j2 = 0;
            } else {
                j2 -= expectedFrameCountAfterProcessorApplied;
                jB = nextSpeedChangeSamplePosition;
            }
        }
        return jB;
    }

    private static long getDurationUsAfterProcessorApplied(hbf hbfVar, int i, long j) {
        return x8h.sampleCountToDurationUs(getSampleCountAfterProcessorApplied(hbfVar, i, x8h.scaleLargeValue(j, i, 1000000L, RoundingMode.HALF_EVEN)), i);
    }

    public static long getSampleCountAfterProcessorApplied(hbf hbfVar, @nu7(from = 1) int i, @nu7(from = 0) long j) {
        r80.checkArgument(hbfVar != null);
        r80.checkArgument(i > 0);
        long j2 = 0;
        r80.checkArgument(j >= 0);
        long expectedFrameCountAfterProcessorApplied = 0;
        while (j2 < j) {
            long nextSpeedChangeSamplePosition = ibf.getNextSpeedChangeSamplePosition(hbfVar, j2, i);
            if (nextSpeedChangeSamplePosition == -1 || nextSpeedChangeSamplePosition > j) {
                nextSpeedChangeSamplePosition = j;
            }
            float sampleAlignedSpeed = ibf.getSampleAlignedSpeed(hbfVar, j2, i);
            expectedFrameCountAfterProcessorApplied += t8f.getExpectedFrameCountAfterProcessorApplied(i, i, sampleAlignedSpeed, sampleAlignedSpeed, nextSpeedChangeSamplePosition - j2);
            j2 = nextSpeedChangeSamplePosition;
        }
        return expectedFrameCountAfterProcessorApplied;
    }

    private void processPendingCallbacks() {
        synchronized (this.b) {
            try {
                if (this.j.a == -1) {
                    return;
                }
                while (!this.f.isEmpty()) {
                    this.f.remove().onTimestamp(getDurationUsAfterProcessorApplied(this.c, this.j.a, this.e.remove()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void resetInternalState(boolean z) {
        if (z) {
            this.g = 1.0f;
        }
        this.h = 0L;
        this.i = false;
    }

    private void updateSpeed(float f) {
        if (f != this.g) {
            this.g = f;
            this.d.setSpeed(f);
            this.d.setPitch(f);
            this.d.flush();
            this.i = false;
        }
    }

    @Override // defpackage.ie0
    public ie0.a configure(ie0.a aVar) throws ie0.b {
        this.k = aVar;
        ie0.a aVarConfigure = this.d.configure(aVar);
        this.l = aVarConfigure;
        return aVarConfigure;
    }

    @Override // defpackage.ie0
    public void flush() {
        this.m = false;
        resetInternalState(false);
        synchronized (this.b) {
            this.j = this.k;
            this.d.flush();
            processPendingCallbacks();
        }
    }

    @Override // defpackage.ie0
    public long getDurationAfterProcessorApplied(long j) {
        return ibf.getDurationAfterSpeedProviderApplied(this.c, j);
    }

    public long getMediaDurationUs(long j) {
        int i;
        synchronized (this.b) {
            i = this.j.a;
        }
        if (i == -1) {
            return j;
        }
        return x8h.sampleCountToDurationUs(a(this.c, i, x8h.scaleLargeValue(j, i, 1000000L, RoundingMode.HALF_EVEN)), i);
    }

    @Override // defpackage.ie0
    public ByteBuffer getOutput() {
        return this.d.getOutput();
    }

    public void getSpeedAdjustedTimeAsync(long j, ucg ucgVar) {
        synchronized (this.b) {
            try {
                int i = this.j.a;
                if (i != -1) {
                    ucgVar.onTimestamp(getDurationUsAfterProcessorApplied(this.c, i, j));
                } else {
                    this.e.add(j);
                    this.f.add(ucgVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ie0
    public boolean isActive() {
        return !this.l.equals(ie0.a.e);
    }

    @Override // defpackage.ie0
    public boolean isEnded() {
        return this.m && this.d.isEnded();
    }

    @Override // defpackage.ie0
    public void queueEndOfStream() {
        this.m = true;
        if (this.i) {
            return;
        }
        this.d.queueEndOfStream();
        this.i = true;
    }

    @Override // defpackage.ie0
    public void queueInput(ByteBuffer byteBuffer) {
        ie0.a aVar;
        int i;
        synchronized (this.b) {
            aVar = this.j;
        }
        float sampleAlignedSpeed = ibf.getSampleAlignedSpeed(this.c, this.h, aVar.a);
        long nextSpeedChangeSamplePosition = ibf.getNextSpeedChangeSamplePosition(this.c, this.h, aVar.a);
        updateSpeed(sampleAlignedSpeed);
        int iLimit = byteBuffer.limit();
        if (nextSpeedChangeSamplePosition != -1) {
            i = (int) ((nextSpeedChangeSamplePosition - this.h) * ((long) aVar.d));
            byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + i));
        } else {
            i = -1;
        }
        long jPosition = byteBuffer.position();
        this.d.queueInput(byteBuffer);
        if (i != -1 && ((long) byteBuffer.position()) - jPosition == i) {
            this.d.queueEndOfStream();
            this.i = true;
        }
        long jPosition2 = ((long) byteBuffer.position()) - jPosition;
        r80.checkState(jPosition2 % ((long) aVar.d) == 0, "A frame was not queued completely.");
        this.h += jPosition2 / ((long) aVar.d);
        byteBuffer.limit(iLimit);
    }

    @Override // defpackage.ie0
    public void reset() {
        flush();
        ie0.a aVar = ie0.a.e;
        this.k = aVar;
        this.l = aVar;
        synchronized (this.b) {
            this.j = aVar;
            this.e.clear();
            this.f.clear();
        }
        resetInternalState(true);
        this.d.reset();
    }
}
