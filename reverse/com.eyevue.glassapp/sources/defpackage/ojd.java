package defpackage;

import androidx.media3.common.a;
import androidx.media3.exoplayer.f;
import androidx.media3.exoplayer.l;
import androidx.media3.exoplayer.q;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class ojd {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final int l = 1;
    public static final int m = 2;
    public final q a;
    public final int b;

    @l1b
    public final q c;
    public int d = 0;
    public boolean e = false;
    public boolean f = false;

    public ojd(q qVar, @l1b q qVar2, int i2) {
        this.a = qVar;
        this.b = i2;
        this.c = qVar2;
    }

    private void disableRenderer(q qVar, f fVar) {
        r80.checkState(this.a == qVar || this.c == qVar);
        if (isRendererEnabled(qVar)) {
            fVar.onRendererDisabled(qVar);
            ensureStopped(qVar);
            qVar.disable();
        }
    }

    private void ensureStopped(q qVar) {
        if (qVar.getState() == 2) {
            qVar.stop();
        }
    }

    private static a[] getFormats(@l1b l45 l45Var) {
        int length = l45Var != null ? l45Var.length() : 0;
        a[] aVarArr = new a[length];
        for (int i2 = 0; i2 < length; i2++) {
            aVarArr[i2] = ((l45) r80.checkNotNull(l45Var)).getFormat(i2);
        }
        return aVarArr;
    }

    @l1b
    private q getRendererReadingFromPeriod(@l1b l lVar) {
        if (lVar != null && lVar.c[this.b] != null) {
            if (this.a.getStream() == lVar.c[this.b]) {
                return this.a;
            }
            q qVar = this.c;
            if (qVar != null && qVar.getStream() == lVar.c[this.b]) {
                return this.c;
            }
        }
        return null;
    }

    private boolean hasFinishedReadingFromPeriodInternal(l lVar, @l1b q qVar) {
        if (qVar == null) {
            return true;
        }
        y2e y2eVar = lVar.c[this.b];
        if (qVar.getStream() == null) {
            return true;
        }
        if (qVar.getStream() == y2eVar && (y2eVar == null || qVar.hasReadStreamToEnd() || hasReachedServerSideInsertedAdsTransition(qVar, lVar))) {
            return true;
        }
        l next = lVar.getNext();
        return next != null && next.c[this.b] == qVar.getStream();
    }

    private boolean hasReachedServerSideInsertedAdsTransition(q qVar, l lVar) {
        l next = lVar.getNext();
        return lVar.h.g && next != null && next.f && ((qVar instanceof k6g) || (qVar instanceof yda) || qVar.getReadingPositionUs() >= next.getStartPositionRendererTime());
    }

    private boolean isPrimaryRendererPrewarming() {
        int i2 = this.d;
        return i2 == 2 || i2 == 4;
    }

    private boolean isSecondaryRendererPrewarming() {
        return this.d == 3;
    }

    private void maybeDisableOrResetPositionInternal(q qVar, y2e y2eVar, f fVar, long j2, boolean z) throws p15 {
        if (isRendererEnabled(qVar)) {
            if (y2eVar != qVar.getStream()) {
                disableRenderer(qVar, fVar);
            } else if (z) {
                qVar.resetPosition(j2);
            }
        }
    }

    private void maybeResetRenderer(boolean z) {
        if (z) {
            if (this.e) {
                this.a.reset();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ((q) r80.checkNotNull(this.c)).reset();
            this.f = false;
        }
    }

    private int replaceStreamsOrDisableRendererForTransitionInternal(@l1b q qVar, l lVar, ehg ehgVar, f fVar) throws p15 {
        if (qVar == null || !isRendererEnabled(qVar) || ((qVar == this.a && isPrimaryRendererPrewarming()) || (qVar == this.c && isSecondaryRendererPrewarming()))) {
            return 1;
        }
        y2e stream = qVar.getStream();
        y2e[] y2eVarArr = lVar.c;
        int i2 = this.b;
        boolean z = stream != y2eVarArr[i2];
        boolean zIsRendererEnabled = ehgVar.isRendererEnabled(i2);
        if (zIsRendererEnabled && !z) {
            return 1;
        }
        if (!qVar.isCurrentStreamFinal()) {
            qVar.replaceStream(getFormats(ehgVar.c[this.b]), (y2e) r80.checkNotNull(lVar.c[this.b]), lVar.getStartPositionRendererTime(), lVar.getRendererOffset(), lVar.h.a);
            return 3;
        }
        if (!qVar.isEnded()) {
            return 0;
        }
        disableRenderer(qVar, fVar);
        if (!zIsRendererEnabled || isPrewarming()) {
            maybeResetRenderer(qVar == this.a);
        }
        return 1;
    }

    private void setCurrentStreamFinalInternal(q qVar, long j2) {
        qVar.setCurrentStreamFinal();
        if (qVar instanceof k6g) {
            ((k6g) qVar).setFinalStreamEndPositionUs(j2);
        }
    }

    private void transferResources(boolean z) throws p15 {
        if (z) {
            ((q) r80.checkNotNull(this.c)).handleMessage(17, this.a);
        } else {
            this.a.handleMessage(17, r80.checkNotNull(this.c));
        }
    }

    public boolean allowsPlayback(l lVar) {
        q rendererReadingFromPeriod = getRendererReadingFromPeriod(lVar);
        return rendererReadingFromPeriod == null || rendererReadingFromPeriod.hasReadStreamToEnd() || rendererReadingFromPeriod.isReady() || rendererReadingFromPeriod.isEnded();
    }

    public void disable(f fVar) throws p15 {
        disableRenderer(this.a, fVar);
        q qVar = this.c;
        if (qVar != null) {
            boolean z = isRendererEnabled(qVar) && this.d != 3;
            disableRenderer(this.c, fVar);
            maybeResetRenderer(false);
            if (z) {
                transferResources(true);
            }
        }
        this.d = 0;
    }

    public void disablePrewarming(f fVar) {
        if (isPrewarming()) {
            int i2 = this.d;
            boolean z = i2 == 4 || i2 == 2;
            int i3 = i2 != 4 ? 0 : 1;
            disableRenderer(z ? this.a : (q) r80.checkNotNull(this.c), fVar);
            maybeResetRenderer(z);
            this.d = i3;
        }
    }

    public void enable(njd njdVar, l45 l45Var, y2e y2eVar, long j2, boolean z, boolean z2, long j3, long j4, q8a.b bVar, f fVar) throws p15 {
        a[] formats = getFormats(l45Var);
        int i2 = this.d;
        if (i2 == 0 || i2 == 2 || i2 == 4) {
            this.e = true;
            this.a.enable(njdVar, formats, y2eVar, j2, z, z2, j3, j4, bVar);
            fVar.onRendererEnabled(this.a);
        } else {
            this.f = true;
            ((q) r80.checkNotNull(this.c)).enable(njdVar, formats, y2eVar, j2, z, z2, j3, j4, bVar);
            fVar.onRendererEnabled(this.c);
        }
    }

    public void enableMayRenderStartOfStream() {
        if (isRendererEnabled(this.a)) {
            this.a.enableMayRenderStartOfStream();
            return;
        }
        q qVar = this.c;
        if (qVar == null || !isRendererEnabled(qVar)) {
            return;
        }
        this.c.enableMayRenderStartOfStream();
    }

    public int getEnabledRendererCount() {
        boolean zIsRendererEnabled = isRendererEnabled(this.a);
        q qVar = this.c;
        return (zIsRendererEnabled ? 1 : 0) + ((qVar == null || !isRendererEnabled(qVar)) ? 0 : 1);
    }

    public long getMinDurationToProgressUs(long j2, long j3) {
        long durationToProgressUs = isRendererEnabled(this.a) ? this.a.getDurationToProgressUs(j2, j3) : Long.MAX_VALUE;
        q qVar = this.c;
        return (qVar == null || !isRendererEnabled(qVar)) ? durationToProgressUs : Math.min(durationToProgressUs, this.c.getDurationToProgressUs(j2, j3));
    }

    public long getReadingPositionUs(@l1b l lVar) {
        q rendererReadingFromPeriod = getRendererReadingFromPeriod(lVar);
        Objects.requireNonNull(rendererReadingFromPeriod);
        return rendererReadingFromPeriod.getReadingPositionUs();
    }

    public int getTrackType() {
        return this.a.getTrackType();
    }

    public void handleMessage(int i2, @l1b Object obj, l lVar) throws p15 {
        ((q) r80.checkNotNull(getRendererReadingFromPeriod(lVar))).handleMessage(i2, obj);
    }

    public boolean hasFinishedReadingFromPeriod(l lVar) {
        return hasFinishedReadingFromPeriodInternal(lVar, this.a) && hasFinishedReadingFromPeriodInternal(lVar, this.c);
    }

    public boolean hasReadPeriodToEnd(l lVar) {
        return ((q) r80.checkNotNull(getRendererReadingFromPeriod(lVar))).hasReadStreamToEnd();
    }

    public boolean hasSecondary() {
        return this.c != null;
    }

    public boolean isEnded() {
        boolean zIsEnded = isRendererEnabled(this.a) ? this.a.isEnded() : true;
        q qVar = this.c;
        return (qVar == null || !isRendererEnabled(qVar)) ? zIsEnded : zIsEnded & this.c.isEnded();
    }

    public boolean isPrewarming() {
        return isPrimaryRendererPrewarming() || isSecondaryRendererPrewarming();
    }

    public boolean isPrewarmingPeriod(l lVar) {
        return (isPrimaryRendererPrewarming() && getRendererReadingFromPeriod(lVar) == this.a) || (isSecondaryRendererPrewarming() && getRendererReadingFromPeriod(lVar) == this.c);
    }

    public boolean isReadingFromPeriod(@l1b l lVar) {
        return getRendererReadingFromPeriod(lVar) != null;
    }

    public boolean isRendererEnabled() {
        int i2 = this.d;
        return (i2 == 0 || i2 == 2 || i2 == 4) ? isRendererEnabled(this.a) : isRendererEnabled((q) r80.checkNotNull(this.c));
    }

    public void maybeDisableOrResetPosition(y2e y2eVar, f fVar, long j2, boolean z) throws p15 {
        maybeDisableOrResetPositionInternal(this.a, y2eVar, fVar, j2, z);
        q qVar = this.c;
        if (qVar != null) {
            maybeDisableOrResetPositionInternal(qVar, y2eVar, fVar, j2, z);
        }
    }

    public void maybeHandlePrewarmingTransition() throws p15 {
        int i2 = this.d;
        if (i2 == 3 || i2 == 4) {
            transferResources(i2 == 4);
            this.d = this.d != 4 ? 1 : 0;
        } else if (i2 == 2) {
            this.d = 0;
        }
    }

    public void maybeSetOldStreamToFinal(ehg ehgVar, ehg ehgVar2, long j2) {
        int i2;
        boolean zIsRendererEnabled = ehgVar.isRendererEnabled(this.b);
        boolean zIsRendererEnabled2 = ehgVar2.isRendererEnabled(this.b);
        q qVar = (this.c == null || (i2 = this.d) == 3 || (i2 == 0 && isRendererEnabled(this.a))) ? this.a : (q) r80.checkNotNull(this.c);
        if (!zIsRendererEnabled || qVar.isCurrentStreamFinal()) {
            return;
        }
        boolean z = getTrackType() == -2;
        njd[] njdVarArr = ehgVar.b;
        int i3 = this.b;
        njd njdVar = njdVarArr[i3];
        njd njdVar2 = ehgVar2.b[i3];
        if (!zIsRendererEnabled2 || !Objects.equals(njdVar2, njdVar) || z || isPrewarming()) {
            setCurrentStreamFinalInternal(qVar, j2);
        }
    }

    public void maybeThrowStreamError(l lVar) throws IOException {
        ((q) r80.checkNotNull(getRendererReadingFromPeriod(lVar))).maybeThrowStreamError();
    }

    public void release() {
        this.a.release();
        this.e = false;
        q qVar = this.c;
        if (qVar != null) {
            qVar.release();
            this.f = false;
        }
    }

    public void render(long j2, long j3) throws p15 {
        if (isRendererEnabled(this.a)) {
            this.a.render(j2, j3);
        }
        q qVar = this.c;
        if (qVar == null || !isRendererEnabled(qVar)) {
            return;
        }
        this.c.render(j2, j3);
    }

    public int replaceStreamsOrDisableRendererForTransition(l lVar, ehg ehgVar, f fVar) throws p15 {
        int iReplaceStreamsOrDisableRendererForTransitionInternal = replaceStreamsOrDisableRendererForTransitionInternal(this.a, lVar, ehgVar, fVar);
        return iReplaceStreamsOrDisableRendererForTransitionInternal == 1 ? replaceStreamsOrDisableRendererForTransitionInternal(this.c, lVar, ehgVar, fVar) : iReplaceStreamsOrDisableRendererForTransitionInternal;
    }

    public void reset() {
        if (!isRendererEnabled(this.a)) {
            maybeResetRenderer(true);
        }
        q qVar = this.c;
        if (qVar == null || isRendererEnabled(qVar)) {
            return;
        }
        maybeResetRenderer(false);
    }

    public void resetPosition(l lVar, long j2) throws p15 {
        q rendererReadingFromPeriod = getRendererReadingFromPeriod(lVar);
        if (rendererReadingFromPeriod != null) {
            rendererReadingFromPeriod.resetPosition(j2);
        }
    }

    public void setAllNonPrewarmingRendererStreamsFinal(long j2) {
        int i2;
        if (isRendererEnabled(this.a) && (i2 = this.d) != 4 && i2 != 2) {
            setCurrentStreamFinalInternal(this.a, j2);
        }
        q qVar = this.c;
        if (qVar == null || !isRendererEnabled(qVar) || this.d == 3) {
            return;
        }
        setCurrentStreamFinalInternal(this.c, j2);
    }

    public void setCurrentStreamFinal(l lVar, long j2) {
        setCurrentStreamFinalInternal((q) r80.checkNotNull(getRendererReadingFromPeriod(lVar)), j2);
    }

    public void setPlaybackSpeed(float f, float f2) throws p15 {
        this.a.setPlaybackSpeed(f, f2);
        q qVar = this.c;
        if (qVar != null) {
            qVar.setPlaybackSpeed(f, f2);
        }
    }

    public void setScrubbingMode(@l1b o9e o9eVar) throws p15 {
        this.a.handleMessage(18, o9eVar);
        q qVar = this.c;
        if (qVar != null) {
            qVar.handleMessage(18, o9eVar);
        }
    }

    public void setTimeline(gcg gcgVar) {
        this.a.setTimeline(gcgVar);
        q qVar = this.c;
        if (qVar != null) {
            qVar.setTimeline(gcgVar);
        }
    }

    public void setVideoFrameMetadataListener(neh nehVar) throws p15 {
        if (getTrackType() != 2) {
            return;
        }
        this.a.handleMessage(7, nehVar);
        q qVar = this.c;
        if (qVar != null) {
            qVar.handleMessage(7, nehVar);
        }
    }

    public void setVideoOutput(@l1b Object obj) throws p15 {
        if (getTrackType() != 2) {
            return;
        }
        int i2 = this.d;
        if (i2 == 4 || i2 == 1) {
            ((q) r80.checkNotNull(this.c)).handleMessage(1, obj);
        } else {
            this.a.handleMessage(1, obj);
        }
    }

    public void setVolume(float f) throws p15 {
        if (getTrackType() != 1) {
            return;
        }
        this.a.handleMessage(2, Float.valueOf(f));
        q qVar = this.c;
        if (qVar != null) {
            qVar.handleMessage(2, Float.valueOf(f));
        }
    }

    public void start() throws p15 {
        if (this.a.getState() == 1 && this.d != 4) {
            this.a.start();
            return;
        }
        q qVar = this.c;
        if (qVar == null || qVar.getState() != 1 || this.d == 3) {
            return;
        }
        this.c.start();
    }

    public void startPrewarming() {
        int i2;
        r80.checkState(!isPrewarming());
        if (isRendererEnabled(this.a)) {
            i2 = 3;
        } else {
            q qVar = this.c;
            i2 = (qVar == null || !isRendererEnabled(qVar)) ? 2 : 4;
        }
        this.d = i2;
    }

    public void stop() {
        if (isRendererEnabled(this.a)) {
            ensureStopped(this.a);
        }
        q qVar = this.c;
        if (qVar == null || !isRendererEnabled(qVar)) {
            return;
        }
        ensureStopped(this.c);
    }

    private static boolean isRendererEnabled(q qVar) {
        return qVar.getState() != 0;
    }
}
