package defpackage;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface gfh {

    public static final class a {

        @l1b
        public final Handler a;

        @l1b
        public final gfh b;

        public a(@l1b Handler handler, @l1b gfh gfhVar) {
            this.a = gfhVar != null ? (Handler) r80.checkNotNull(handler) : null;
            this.b = gfhVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$decoderInitialized$1(String str, long j, long j2) {
            ((gfh) x8h.castNonNull(this.b)).onVideoDecoderInitialized(str, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$decoderReleased$7(String str) {
            ((gfh) x8h.castNonNull(this.b)).onVideoDecoderReleased(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$disabled$8(yj3 yj3Var) {
            yj3Var.ensureUpdated();
            ((gfh) x8h.castNonNull(this.b)).onVideoDisabled(yj3Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$droppedFrames$3(int i, long j) {
            ((gfh) x8h.castNonNull(this.b)).onDroppedFrames(i, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enabled$0(yj3 yj3Var) {
            ((gfh) x8h.castNonNull(this.b)).onVideoEnabled(yj3Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$inputFormatChanged$2(androidx.media3.common.a aVar, ck3 ck3Var) {
            ((gfh) x8h.castNonNull(this.b)).onVideoInputFormatChanged(aVar, ck3Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$renderedFirstFrame$6(Object obj, long j) {
            ((gfh) x8h.castNonNull(this.b)).onRenderedFirstFrame(obj, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$reportVideoFrameProcessingOffset$4(long j, int i) {
            ((gfh) x8h.castNonNull(this.b)).onVideoFrameProcessingOffset(j, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$videoCodecError$9(Exception exc) {
            ((gfh) x8h.castNonNull(this.b)).onVideoCodecError(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$videoSizeChanged$5(ifh ifhVar) {
            ((gfh) x8h.castNonNull(this.b)).onVideoSizeChanged(ifhVar);
        }

        public void decoderInitialized(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: weh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$decoderInitialized$1(str, j, j2);
                    }
                });
            }
        }

        public void decoderReleased(final String str) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: ffh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$decoderReleased$7(str);
                    }
                });
            }
        }

        public void disabled(final yj3 yj3Var) {
            yj3Var.ensureUpdated();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: efh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$disabled$8(yj3Var);
                    }
                });
            }
        }

        public void droppedFrames(final int i, final long j) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: yeh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$droppedFrames$3(i, j);
                    }
                });
            }
        }

        public void enabled(final yj3 yj3Var) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: cfh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$enabled$0(yj3Var);
                    }
                });
            }
        }

        public void inputFormatChanged(final androidx.media3.common.a aVar, @l1b final ck3 ck3Var) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: dfh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$inputFormatChanged$2(aVar, ck3Var);
                    }
                });
            }
        }

        public void renderedFirstFrame(final Object obj) {
            if (this.a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.a.post(new Runnable() { // from class: zeh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$renderedFirstFrame$6(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void reportVideoFrameProcessingOffset(final long j, final int i) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: afh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$reportVideoFrameProcessingOffset$4(j, i);
                    }
                });
            }
        }

        public void videoCodecError(final Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bfh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$videoCodecError$9(exc);
                    }
                });
            }
        }

        public void videoSizeChanged(final ifh ifhVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: xeh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$videoSizeChanged$5(ifhVar);
                    }
                });
            }
        }
    }

    default void onDroppedFrames(int i, long j) {
    }

    default void onRenderedFirstFrame(Object obj, long j) {
    }

    default void onVideoCodecError(Exception exc) {
    }

    default void onVideoDecoderInitialized(String str, long j, long j2) {
    }

    default void onVideoDecoderReleased(String str) {
    }

    default void onVideoDisabled(yj3 yj3Var) {
    }

    default void onVideoEnabled(yj3 yj3Var) {
    }

    default void onVideoFrameProcessingOffset(long j, int i) {
    }

    default void onVideoInputFormatChanged(androidx.media3.common.a aVar, @l1b ck3 ck3Var) {
    }

    default void onVideoSizeChanged(ifh ifhVar) {
    }
}
