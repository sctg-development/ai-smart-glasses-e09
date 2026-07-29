package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class vg6 implements oz9 {
    public final oz9 a;

    public vg6(oz9 oz9Var) {
        this.a = oz9Var;
    }

    @Override // defpackage.oz9
    public int dequeueInputBufferIndex() {
        return this.a.dequeueInputBufferIndex();
    }

    @Override // defpackage.oz9
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        return this.a.dequeueOutputBufferIndex(bufferInfo);
    }

    @Override // defpackage.oz9
    @smd(35)
    public void detachOutputSurface() {
        this.a.detachOutputSurface();
    }

    @Override // defpackage.oz9
    public void flush() {
        this.a.flush();
    }

    @Override // defpackage.oz9
    @l1b
    public ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // defpackage.oz9
    @smd(26)
    public PersistableBundle getMetrics() {
        return this.a.getMetrics();
    }

    @Override // defpackage.oz9
    @l1b
    public ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // defpackage.oz9
    public MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // defpackage.oz9
    public boolean needsReconfiguration() {
        return this.a.needsReconfiguration();
    }

    @Override // defpackage.oz9
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // defpackage.oz9
    public void queueSecureInputBuffer(int i, int i2, x83 x83Var, long j, int i3) {
        this.a.queueSecureInputBuffer(i, i2, x83Var, j, i3);
    }

    @Override // defpackage.oz9
    public boolean registerOnBufferAvailableListener(oz9.c cVar) {
        return this.a.registerOnBufferAvailableListener(cVar);
    }

    @Override // defpackage.oz9
    public void release() {
        this.a.release();
    }

    @Override // defpackage.oz9
    public void releaseOutputBuffer(int i, boolean z) {
        this.a.releaseOutputBuffer(i, z);
    }

    @Override // defpackage.oz9
    @smd(23)
    public void setOnFrameRenderedListener(oz9.d dVar, Handler handler) {
        this.a.setOnFrameRenderedListener(dVar, handler);
    }

    @Override // defpackage.oz9
    @smd(23)
    public void setOutputSurface(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // defpackage.oz9
    public void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // defpackage.oz9
    public void setVideoScalingMode(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // defpackage.oz9
    public void releaseOutputBuffer(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }
}
