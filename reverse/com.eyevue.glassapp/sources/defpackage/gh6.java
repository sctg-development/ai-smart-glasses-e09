package defpackage;

import androidx.media3.common.a;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.s;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class gh6 implements q {
    public final q a;

    public gh6(q qVar) {
        this.a = qVar;
    }

    @Override // androidx.media3.exoplayer.q
    public void disable() {
        this.a.disable();
    }

    @Override // androidx.media3.exoplayer.q
    public void enable(njd njdVar, a[] aVarArr, y2e y2eVar, long j, boolean z, boolean z2, long j2, long j3, q8a.b bVar) throws p15 {
        this.a.enable(njdVar, aVarArr, y2eVar, j, z, z2, j2, j3, bVar);
    }

    @Override // androidx.media3.exoplayer.q
    public void enableMayRenderStartOfStream() {
        this.a.enableMayRenderStartOfStream();
    }

    @Override // androidx.media3.exoplayer.q
    public s getCapabilities() {
        return this.a.getCapabilities();
    }

    @Override // androidx.media3.exoplayer.q
    public long getDurationToProgressUs(long j, long j2) {
        return this.a.getDurationToProgressUs(j, j2);
    }

    @Override // androidx.media3.exoplayer.q
    @l1b
    public nz9 getMediaClock() {
        return this.a.getMediaClock();
    }

    @Override // androidx.media3.exoplayer.q
    public String getName() {
        return this.a.getName();
    }

    @Override // androidx.media3.exoplayer.q
    public long getReadingPositionUs() {
        return this.a.getReadingPositionUs();
    }

    @Override // androidx.media3.exoplayer.q
    public int getState() {
        return this.a.getState();
    }

    @Override // androidx.media3.exoplayer.q
    @l1b
    public y2e getStream() {
        return this.a.getStream();
    }

    @Override // androidx.media3.exoplayer.q, androidx.media3.exoplayer.s
    public int getTrackType() {
        return this.a.getTrackType();
    }

    @Override // androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
        this.a.handleMessage(i, obj);
    }

    @Override // androidx.media3.exoplayer.q
    public boolean hasReadStreamToEnd() {
        return this.a.hasReadStreamToEnd();
    }

    @Override // androidx.media3.exoplayer.q
    public void init(int i, uic uicVar, v22 v22Var) {
        this.a.init(i, uicVar, v22Var);
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isCurrentStreamFinal() {
        return this.a.isCurrentStreamFinal();
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isEnded() {
        return this.a.isEnded();
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isReady() {
        return this.a.isReady();
    }

    @Override // androidx.media3.exoplayer.q
    public void maybeThrowStreamError() throws IOException {
        this.a.maybeThrowStreamError();
    }

    @Override // androidx.media3.exoplayer.q
    public void release() {
        this.a.release();
    }

    @Override // androidx.media3.exoplayer.q
    public void render(long j, long j2) throws p15 {
        this.a.render(j, j2);
    }

    @Override // androidx.media3.exoplayer.q
    public void replaceStream(a[] aVarArr, y2e y2eVar, long j, long j2, q8a.b bVar) throws p15 {
        this.a.replaceStream(aVarArr, y2eVar, j, j2, bVar);
    }

    @Override // androidx.media3.exoplayer.q
    public void reset() {
        this.a.reset();
    }

    @Override // androidx.media3.exoplayer.q
    public void resetPosition(long j) throws p15 {
        this.a.resetPosition(j);
    }

    @Override // androidx.media3.exoplayer.q
    public void setCurrentStreamFinal() {
        this.a.setCurrentStreamFinal();
    }

    @Override // androidx.media3.exoplayer.q
    public void setPlaybackSpeed(float f, float f2) throws p15 {
        this.a.setPlaybackSpeed(f, f2);
    }

    @Override // androidx.media3.exoplayer.q
    public void setTimeline(gcg gcgVar) {
        this.a.setTimeline(gcgVar);
    }

    @Override // androidx.media3.exoplayer.q
    public void start() throws p15 {
        this.a.start();
    }

    @Override // androidx.media3.exoplayer.q
    public void stop() {
        this.a.stop();
    }
}
