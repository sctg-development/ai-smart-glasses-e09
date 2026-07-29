package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class ktf implements ie0 {
    public final Object b;
    public final u8f c;

    public ktf(Object obj, boolean z) {
        this.b = obj;
        this.c = new u8f(z);
    }

    @Override // defpackage.ie0
    public final ie0.a configure(ie0.a aVar) throws ie0.b {
        ie0.a aVarConfigure;
        synchronized (this.b) {
            aVarConfigure = this.c.configure(aVar);
        }
        return aVarConfigure;
    }

    @Override // defpackage.ie0
    public final void flush() {
        synchronized (this.b) {
            this.c.flush();
        }
    }

    @Override // defpackage.ie0
    public long getDurationAfterProcessorApplied(long j) {
        return getPlayoutDuration(j);
    }

    public final long getMediaDuration(long j) {
        long mediaDuration;
        synchronized (this.b) {
            mediaDuration = this.c.getMediaDuration(j);
        }
        return mediaDuration;
    }

    @Override // defpackage.ie0
    public final ByteBuffer getOutput() {
        ByteBuffer output;
        synchronized (this.b) {
            output = this.c.getOutput();
        }
        return output;
    }

    public final long getPlayoutDuration(long j) {
        long playoutDuration;
        synchronized (this.b) {
            playoutDuration = this.c.getPlayoutDuration(j);
        }
        return playoutDuration;
    }

    public final long getProcessedInputBytes() {
        long processedInputBytes;
        synchronized (this.b) {
            processedInputBytes = this.c.getProcessedInputBytes();
        }
        return processedInputBytes;
    }

    @Override // defpackage.ie0
    public final boolean isActive() {
        boolean zIsActive;
        synchronized (this.b) {
            zIsActive = this.c.isActive();
        }
        return zIsActive;
    }

    @Override // defpackage.ie0
    public final boolean isEnded() {
        boolean zIsEnded;
        synchronized (this.b) {
            zIsEnded = this.c.isEnded();
        }
        return zIsEnded;
    }

    @Override // defpackage.ie0
    public final void queueEndOfStream() {
        synchronized (this.b) {
            this.c.queueEndOfStream();
        }
    }

    @Override // defpackage.ie0
    public final void queueInput(ByteBuffer byteBuffer) {
        synchronized (this.b) {
            this.c.queueInput(byteBuffer);
        }
    }

    @Override // defpackage.ie0
    public final void reset() {
        synchronized (this.b) {
            this.c.reset();
        }
    }

    public final void setOutputSampleRateHz(int i) {
        synchronized (this.b) {
            this.c.setOutputSampleRateHz(i);
        }
    }

    public final void setPitch(float f) {
        synchronized (this.b) {
            this.c.setPitch(f);
        }
    }

    public final void setSpeed(float f) {
        synchronized (this.b) {
            this.c.setSpeed(f);
        }
    }
}
