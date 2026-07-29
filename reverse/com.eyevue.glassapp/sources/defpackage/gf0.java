package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface gf0 {

    public static final class a {

        @l1b
        public final Handler a;

        @l1b
        public final gf0 b;

        public a(@l1b Handler handler, @l1b gf0 gf0Var) {
            this.a = gf0Var != null ? (Handler) r80.checkNotNull(handler) : null;
            this.b = gf0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$audioCodecError$9(Exception exc) {
            ((gf0) x8h.castNonNull(this.b)).onAudioCodecError(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$audioSessionIdChanged$12(int i) {
            ((gf0) x8h.castNonNull(this.b)).onAudioSessionIdChanged(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$audioSinkError$8(Exception exc) {
            ((gf0) x8h.castNonNull(this.b)).onAudioSinkError(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$audioTrackInitialized$10(pf0.a aVar) {
            ((gf0) x8h.castNonNull(this.b)).onAudioTrackInitialized(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$audioTrackReleased$11(pf0.a aVar) {
            ((gf0) x8h.castNonNull(this.b)).onAudioTrackReleased(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$decoderInitialized$1(String str, long j, long j2) {
            ((gf0) x8h.castNonNull(this.b)).onAudioDecoderInitialized(str, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$decoderReleased$5(String str) {
            ((gf0) x8h.castNonNull(this.b)).onAudioDecoderReleased(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$disabled$6(yj3 yj3Var) {
            yj3Var.ensureUpdated();
            ((gf0) x8h.castNonNull(this.b)).onAudioDisabled(yj3Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enabled$0(yj3 yj3Var) {
            ((gf0) x8h.castNonNull(this.b)).onAudioEnabled(yj3Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$inputFormatChanged$2(androidx.media3.common.a aVar, ck3 ck3Var) {
            ((gf0) x8h.castNonNull(this.b)).onAudioInputFormatChanged(aVar, ck3Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$positionAdvancing$3(long j) {
            ((gf0) x8h.castNonNull(this.b)).onAudioPositionAdvancing(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$skipSilenceEnabledChanged$7(boolean z) {
            ((gf0) x8h.castNonNull(this.b)).onSkipSilenceEnabledChanged(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$underrun$4(int i, long j, long j2) {
            ((gf0) x8h.castNonNull(this.b)).onAudioUnderrun(i, j, j2);
        }

        public void audioCodecError(final Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: af0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$audioCodecError$9(exc);
                    }
                });
            }
        }

        public void audioSessionIdChanged(final int i) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: ue0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$audioSessionIdChanged$12(i);
                    }
                });
            }
        }

        public void audioSinkError(final Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bf0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$audioSinkError$8(exc);
                    }
                });
            }
        }

        public void audioTrackInitialized(final pf0.a aVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: ye0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$audioTrackInitialized$10(aVar);
                    }
                });
            }
        }

        public void audioTrackReleased(final pf0.a aVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: ze0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$audioTrackReleased$11(aVar);
                    }
                });
            }
        }

        public void decoderInitialized(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: ef0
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
                handler.post(new Runnable() { // from class: ff0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$decoderReleased$5(str);
                    }
                });
            }
        }

        public void disabled(final yj3 yj3Var) {
            yj3Var.ensureUpdated();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: ve0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$disabled$6(yj3Var);
                    }
                });
            }
        }

        public void enabled(final yj3 yj3Var) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: te0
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
                handler.post(new Runnable() { // from class: cf0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$inputFormatChanged$2(aVar, ck3Var);
                    }
                });
            }
        }

        public void positionAdvancing(final long j) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: we0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$positionAdvancing$3(j);
                    }
                });
            }
        }

        public void skipSilenceEnabledChanged(final boolean z) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: df0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$skipSilenceEnabledChanged$7(z);
                    }
                });
            }
        }

        public void underrun(final int i, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: xe0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$underrun$4(i, j, j2);
                    }
                });
            }
        }
    }

    default void onAudioCodecError(Exception exc) {
    }

    default void onAudioDecoderInitialized(String str, long j, long j2) {
    }

    default void onAudioDecoderReleased(String str) {
    }

    default void onAudioDisabled(yj3 yj3Var) {
    }

    default void onAudioEnabled(yj3 yj3Var) {
    }

    default void onAudioInputFormatChanged(androidx.media3.common.a aVar, @l1b ck3 ck3Var) {
    }

    default void onAudioPositionAdvancing(long j) {
    }

    default void onAudioSessionIdChanged(int i) {
    }

    default void onAudioSinkError(Exception exc) {
    }

    default void onAudioTrackInitialized(pf0.a aVar) {
    }

    default void onAudioTrackReleased(pf0.a aVar) {
    }

    default void onAudioUnderrun(int i, long j, long j2) {
    }

    default void onSkipSilenceEnabledChanged(boolean z) {
    }
}
