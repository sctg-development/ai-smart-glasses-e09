package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.f4h;
import defpackage.gcg;
import defpackage.ij1;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.o1a;
import defpackage.r80;
import defpackage.sjd;
import defpackage.x8h;
import defpackage.yhc;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class LegacyPlayerControlView extends FrameLayout {
    public static final int V1 = 5000;
    public static final int W1 = 0;
    public static final int X1 = 200;
    public static final int Y1 = 100;
    public static final int Z1 = 1000;
    public boolean A1;
    public boolean B1;

    @l1b
    public final View C;
    public boolean C1;
    public boolean D1;
    public boolean E1;

    @l1b
    public final ImageView F;
    public int F1;
    public int G1;

    @l1b
    public final ImageView H;
    public int H1;
    public boolean I1;
    public boolean J1;
    public boolean K1;

    @l1b
    public final View L;
    public boolean L1;

    @l1b
    public final TextView M;
    public boolean M1;

    @l1b
    public final TextView N;
    public long N1;
    public long[] O1;
    public boolean[] P1;

    @l1b
    public final g Q;
    public long[] Q1;
    public boolean[] R1;
    public long S1;
    public long T1;
    public long U1;
    public final b a;
    public final CopyOnWriteArrayList<d> b;

    @l1b
    public final View c;

    @l1b
    public final View d;

    @l1b
    public final View e;

    @l1b
    public final View f;
    public final StringBuilder g1;
    public final Formatter h1;
    public final gcg.b i1;
    public final gcg.d j1;
    public final Runnable k1;
    public final Runnable l1;

    @l1b
    public final View m;
    public final Drawable m1;
    public final Drawable n1;
    public final Drawable o1;
    public final String p1;
    public final String q1;
    public final String r1;
    public final Drawable s1;
    public final Drawable t1;
    public final float u1;
    public final float v1;
    public final String w1;
    public final String x1;

    @l1b
    public yhc y1;

    @l1b
    public c z1;

    public final class b implements yhc.g, g.a, View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            yhc yhcVar = LegacyPlayerControlView.this.y1;
            if (yhcVar == null) {
                return;
            }
            if (LegacyPlayerControlView.this.d == view) {
                yhcVar.seekToNext();
                return;
            }
            if (LegacyPlayerControlView.this.c == view) {
                yhcVar.seekToPrevious();
                return;
            }
            if (LegacyPlayerControlView.this.m == view) {
                if (yhcVar.getPlaybackState() != 4) {
                    yhcVar.seekForward();
                    return;
                }
                return;
            }
            if (LegacyPlayerControlView.this.C == view) {
                yhcVar.seekBack();
                return;
            }
            if (LegacyPlayerControlView.this.e == view) {
                x8h.handlePlayButtonAction(yhcVar);
                return;
            }
            if (LegacyPlayerControlView.this.f == view) {
                x8h.handlePauseButtonAction(yhcVar);
            } else if (LegacyPlayerControlView.this.F == view) {
                yhcVar.setRepeatMode(sjd.getNextRepeatMode(yhcVar.getRepeatMode(), LegacyPlayerControlView.this.H1));
            } else if (LegacyPlayerControlView.this.H == view) {
                yhcVar.setShuffleModeEnabled(!yhcVar.getShuffleModeEnabled());
            }
        }

        @Override // yhc.g
        public void onEvents(yhc yhcVar, yhc.f fVar) {
            if (fVar.containsAny(4, 5)) {
                LegacyPlayerControlView.this.updatePlayPauseButton();
            }
            if (fVar.containsAny(4, 5, 7)) {
                LegacyPlayerControlView.this.updateProgress();
            }
            if (fVar.contains(8)) {
                LegacyPlayerControlView.this.updateRepeatModeButton();
            }
            if (fVar.contains(9)) {
                LegacyPlayerControlView.this.updateShuffleButton();
            }
            if (fVar.containsAny(8, 9, 11, 0, 13)) {
                LegacyPlayerControlView.this.updateNavigation();
            }
            if (fVar.containsAny(11, 0)) {
                LegacyPlayerControlView.this.updateTimeline();
            }
        }

        @Override // androidx.media3.ui.g.a
        public void onScrubMove(g gVar, long j) {
            if (LegacyPlayerControlView.this.N != null) {
                LegacyPlayerControlView.this.N.setText(x8h.getStringForTime(LegacyPlayerControlView.this.g1, LegacyPlayerControlView.this.h1, j));
            }
        }

        @Override // androidx.media3.ui.g.a
        public void onScrubStart(g gVar, long j) {
            LegacyPlayerControlView.this.E1 = true;
            if (LegacyPlayerControlView.this.N != null) {
                LegacyPlayerControlView.this.N.setText(x8h.getStringForTime(LegacyPlayerControlView.this.g1, LegacyPlayerControlView.this.h1, j));
            }
        }

        @Override // androidx.media3.ui.g.a
        public void onScrubStop(g gVar, long j, boolean z) {
            LegacyPlayerControlView.this.E1 = false;
            if (z || LegacyPlayerControlView.this.y1 == null) {
                return;
            }
            LegacyPlayerControlView legacyPlayerControlView = LegacyPlayerControlView.this;
            legacyPlayerControlView.seekToTimeBarPosition(legacyPlayerControlView.y1, j);
        }
    }

    public interface c {
        void onProgressUpdate(long j, long j2);
    }

    public interface d {
        void onVisibilityChange(int i);
    }

    static {
        o1a.registerModule("media3.ui");
    }

    public LegacyPlayerControlView(Context context) {
        this(context, null);
    }

    private static boolean canShowMultiWindowTimeBar(gcg gcgVar, gcg.d dVar) {
        if (gcgVar.getWindowCount() > 100) {
            return false;
        }
        int windowCount = gcgVar.getWindowCount();
        for (int i = 0; i < windowCount; i++) {
            if (gcgVar.getWindow(i, dVar).m == ij1.b) {
                return false;
            }
        }
        return true;
    }

    private void hideAfterTimeout() {
        removeCallbacks(this.l1);
        if (this.F1 <= 0) {
            this.N1 = ij1.b;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i = this.F1;
        this.N1 = jUptimeMillis + ((long) i);
        if (this.A1) {
            postDelayed(this.l1, i);
        }
    }

    @nrf({"InlinedApi"})
    private static boolean isHandledMediaKey(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    private void requestPlayPauseAccessibilityFocus() {
        View view;
        View view2;
        boolean zShouldShowPlayButton = x8h.shouldShowPlayButton(this.y1, this.C1);
        if (zShouldShowPlayButton && (view2 = this.e) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (zShouldShowPlayButton || (view = this.f) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    private void requestPlayPauseFocus() {
        View view;
        View view2;
        boolean zShouldShowPlayButton = x8h.shouldShowPlayButton(this.y1, this.C1);
        if (zShouldShowPlayButton && (view2 = this.e) != null) {
            view2.requestFocus();
        } else {
            if (zShouldShowPlayButton || (view = this.f) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    private void seekTo(yhc yhcVar, int i, long j) {
        yhcVar.seekTo(i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekToTimeBarPosition(yhc yhcVar, long j) {
        int currentMediaItemIndex;
        gcg currentTimeline = yhcVar.getCurrentTimeline();
        if (this.D1 && !currentTimeline.isEmpty()) {
            int windowCount = currentTimeline.getWindowCount();
            currentMediaItemIndex = 0;
            while (true) {
                long durationMs = currentTimeline.getWindow(currentMediaItemIndex, this.j1).getDurationMs();
                if (j < durationMs) {
                    break;
                }
                if (currentMediaItemIndex == windowCount - 1) {
                    j = durationMs;
                    break;
                } else {
                    j -= durationMs;
                    currentMediaItemIndex++;
                }
            }
        } else {
            currentMediaItemIndex = yhcVar.getCurrentMediaItemIndex();
        }
        seekTo(yhcVar, currentMediaItemIndex, j);
        updateProgress();
    }

    private void updateAll() {
        updatePlayPauseButton();
        updateNavigation();
        updateRepeatModeButton();
        updateShuffleButton();
        updateTimeline();
    }

    private void updateButton(boolean z, boolean z2, @l1b View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.u1 : this.v1);
        view.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNavigation() {
        boolean zIsCommandAvailable;
        boolean zIsCommandAvailable2;
        boolean zIsCommandAvailable3;
        boolean zIsCommandAvailable4;
        boolean zIsCommandAvailable5;
        if (isVisible() && this.A1) {
            yhc yhcVar = this.y1;
            if (yhcVar != null) {
                zIsCommandAvailable = yhcVar.isCommandAvailable(5);
                zIsCommandAvailable3 = yhcVar.isCommandAvailable(7);
                zIsCommandAvailable4 = yhcVar.isCommandAvailable(11);
                zIsCommandAvailable5 = yhcVar.isCommandAvailable(12);
                zIsCommandAvailable2 = yhcVar.isCommandAvailable(9);
            } else {
                zIsCommandAvailable = false;
                zIsCommandAvailable2 = false;
                zIsCommandAvailable3 = false;
                zIsCommandAvailable4 = false;
                zIsCommandAvailable5 = false;
            }
            updateButton(this.K1, zIsCommandAvailable3, this.c);
            updateButton(this.I1, zIsCommandAvailable4, this.C);
            updateButton(this.J1, zIsCommandAvailable5, this.m);
            updateButton(this.L1, zIsCommandAvailable2, this.d);
            g gVar = this.Q;
            if (gVar != null) {
                gVar.setEnabled(zIsCommandAvailable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayPauseButton() {
        boolean z;
        boolean z2;
        if (isVisible() && this.A1) {
            boolean zShouldShowPlayButton = x8h.shouldShowPlayButton(this.y1, this.C1);
            View view = this.e;
            if (view != null) {
                z = !zShouldShowPlayButton && view.isFocused();
                z2 = !zShouldShowPlayButton && this.e.isAccessibilityFocused();
                this.e.setVisibility(zShouldShowPlayButton ? 0 : 8);
            } else {
                z = false;
                z2 = false;
            }
            View view2 = this.f;
            if (view2 != null) {
                z |= zShouldShowPlayButton && view2.isFocused();
                z2 |= zShouldShowPlayButton && this.f.isAccessibilityFocused();
                this.f.setVisibility(zShouldShowPlayButton ? 8 : 0);
            }
            if (z) {
                requestPlayPauseFocus();
            }
            if (z2) {
                requestPlayPauseAccessibilityFocus();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProgress() {
        long contentPosition;
        long contentBufferedPosition;
        if (isVisible() && this.A1) {
            yhc yhcVar = this.y1;
            if (yhcVar != null) {
                contentPosition = this.S1 + yhcVar.getContentPosition();
                contentBufferedPosition = this.S1 + yhcVar.getContentBufferedPosition();
            } else {
                contentPosition = 0;
                contentBufferedPosition = 0;
            }
            boolean z = contentPosition != this.T1;
            boolean z2 = contentBufferedPosition != this.U1;
            this.T1 = contentPosition;
            this.U1 = contentBufferedPosition;
            TextView textView = this.N;
            if (textView != null && !this.E1 && z) {
                textView.setText(x8h.getStringForTime(this.g1, this.h1, contentPosition));
            }
            g gVar = this.Q;
            if (gVar != null) {
                gVar.setPosition(contentPosition);
                this.Q.setBufferedPosition(contentBufferedPosition);
            }
            c cVar = this.z1;
            if (cVar != null && (z || z2)) {
                cVar.onProgressUpdate(contentPosition, contentBufferedPosition);
            }
            removeCallbacks(this.k1);
            int playbackState = yhcVar == null ? 1 : yhcVar.getPlaybackState();
            if (yhcVar == null || !yhcVar.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.k1, 1000L);
                return;
            }
            g gVar2 = this.Q;
            long jMin = Math.min(gVar2 != null ? gVar2.getPreferredUpdateDelay() : 1000L, 1000 - (contentPosition % 1000));
            float f = yhcVar.getPlaybackParameters().a;
            postDelayed(this.k1, x8h.constrainValue(f > 0.0f ? (long) (jMin / f) : 1000L, this.G1, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRepeatModeButton() {
        ImageView imageView;
        if (isVisible() && this.A1 && (imageView = this.F) != null) {
            if (this.H1 == 0) {
                updateButton(false, false, imageView);
                return;
            }
            yhc yhcVar = this.y1;
            if (yhcVar == null) {
                updateButton(true, false, imageView);
                this.F.setImageDrawable(this.m1);
                this.F.setContentDescription(this.p1);
                return;
            }
            updateButton(true, true, imageView);
            int repeatMode = yhcVar.getRepeatMode();
            if (repeatMode == 0) {
                this.F.setImageDrawable(this.m1);
                this.F.setContentDescription(this.p1);
            } else if (repeatMode == 1) {
                this.F.setImageDrawable(this.n1);
                this.F.setContentDescription(this.q1);
            } else if (repeatMode == 2) {
                this.F.setImageDrawable(this.o1);
                this.F.setContentDescription(this.r1);
            }
            this.F.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateShuffleButton() {
        ImageView imageView;
        if (isVisible() && this.A1 && (imageView = this.H) != null) {
            yhc yhcVar = this.y1;
            if (!this.M1) {
                updateButton(false, false, imageView);
                return;
            }
            if (yhcVar == null) {
                updateButton(true, false, imageView);
                this.H.setImageDrawable(this.t1);
                this.H.setContentDescription(this.x1);
            } else {
                updateButton(true, true, imageView);
                this.H.setImageDrawable(yhcVar.getShuffleModeEnabled() ? this.s1 : this.t1);
                this.H.setContentDescription(yhcVar.getShuffleModeEnabled() ? this.w1 : this.x1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4 A[SYNTHETIC] */
    public void updateTimeline() {
        int i;
        gcg.d dVar;
        long positionInWindowUs;
        long[] jArr;
        int length;
        yhc yhcVar = this.y1;
        if (yhcVar == null) {
            return;
        }
        boolean z = true;
        this.D1 = this.B1 && canShowMultiWindowTimeBar(yhcVar.getCurrentTimeline(), this.j1);
        long j = 0;
        this.S1 = 0L;
        gcg currentTimeline = yhcVar.getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            i = 0;
        } else {
            int currentMediaItemIndex = yhcVar.getCurrentMediaItemIndex();
            boolean z2 = this.D1;
            int i2 = z2 ? 0 : currentMediaItemIndex;
            int windowCount = z2 ? currentTimeline.getWindowCount() - 1 : currentMediaItemIndex;
            long j2 = 0;
            i = 0;
            while (i2 <= windowCount) {
                if (i2 == currentMediaItemIndex) {
                    this.S1 = x8h.usToMs(j2);
                }
                currentTimeline.getWindow(i2, this.j1);
                gcg.d dVar2 = this.j1;
                if (dVar2.m == ij1.b) {
                    r80.checkState(this.D1 ^ z);
                    break;
                }
                int i3 = dVar2.n;
                while (true) {
                    dVar = this.j1;
                    if (i3 <= dVar.o) {
                        currentTimeline.getPeriod(i3, this.i1);
                        int adGroupCount = this.i1.getAdGroupCount();
                        for (int removedAdGroupCount = this.i1.getRemovedAdGroupCount(); removedAdGroupCount < adGroupCount; removedAdGroupCount++) {
                            long adGroupTimeUs = this.i1.getAdGroupTimeUs(removedAdGroupCount);
                            if (adGroupTimeUs == Long.MIN_VALUE) {
                                long j3 = this.i1.d;
                                if (j3 != ij1.b) {
                                    adGroupTimeUs = j3;
                                    positionInWindowUs = adGroupTimeUs + this.i1.getPositionInWindowUs();
                                    if (positionInWindowUs >= 0) {
                                        jArr = this.O1;
                                        if (i == jArr.length) {
                                            if (jArr.length == 0) {
                                                length = 1;
                                            } else {
                                                length = jArr.length * 2;
                                            }
                                            this.O1 = Arrays.copyOf(jArr, length);
                                            this.P1 = Arrays.copyOf(this.P1, length);
                                        }
                                        this.O1[i] = x8h.usToMs(j2 + positionInWindowUs);
                                        this.P1[i] = this.i1.hasPlayedAdGroup(removedAdGroupCount);
                                        i++;
                                    }
                                }
                            } else {
                                positionInWindowUs = adGroupTimeUs + this.i1.getPositionInWindowUs();
                                if (positionInWindowUs >= 0) {
                                    jArr = this.O1;
                                    if (i == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.O1 = Arrays.copyOf(jArr, length);
                                        this.P1 = Arrays.copyOf(this.P1, length);
                                    }
                                    this.O1[i] = x8h.usToMs(j2 + positionInWindowUs);
                                    this.P1[i] = this.i1.hasPlayedAdGroup(removedAdGroupCount);
                                    i++;
                                }
                            }
                        }
                        i3++;
                    }
                }
                j2 += dVar.m;
                i2++;
                z = true;
            }
            j = j2;
        }
        long jUsToMs = x8h.usToMs(j);
        TextView textView = this.M;
        if (textView != null) {
            textView.setText(x8h.getStringForTime(this.g1, this.h1, jUsToMs));
        }
        g gVar = this.Q;
        if (gVar != null) {
            gVar.setDuration(jUsToMs);
            int length2 = this.Q1.length;
            int i4 = i + length2;
            long[] jArr2 = this.O1;
            if (i4 > jArr2.length) {
                this.O1 = Arrays.copyOf(jArr2, i4);
                this.P1 = Arrays.copyOf(this.P1, i4);
            }
            System.arraycopy(this.Q1, 0, this.O1, i, length2);
            System.arraycopy(this.R1, 0, this.P1, i, length2);
            this.Q.setAdGroupTimesMs(this.O1, this.P1, i4);
        }
        updateProgress();
    }

    public void addVisibilityListener(d dVar) {
        r80.checkNotNull(dVar);
        this.b.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        yhc yhcVar = this.y1;
        if (yhcVar == null || !isHandledMediaKey(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (yhcVar.getPlaybackState() == 4) {
                return true;
            }
            yhcVar.seekForward();
            return true;
        }
        if (keyCode == 89) {
            yhcVar.seekBack();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            x8h.handlePlayPauseButtonAction(yhcVar, this.C1);
            return true;
        }
        if (keyCode == 87) {
            yhcVar.seekToNext();
            return true;
        }
        if (keyCode == 88) {
            yhcVar.seekToPrevious();
            return true;
        }
        if (keyCode == 126) {
            x8h.handlePlayButtonAction(yhcVar);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        x8h.handlePauseButtonAction(yhcVar);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.l1);
        } else if (motionEvent.getAction() == 1) {
            hideAfterTimeout();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @l1b
    public yhc getPlayer() {
        return this.y1;
    }

    public int getRepeatToggleModes() {
        return this.H1;
    }

    public boolean getShowShuffleButton() {
        return this.M1;
    }

    public int getShowTimeoutMs() {
        return this.F1;
    }

    public boolean getShowVrButton() {
        View view = this.L;
        return view != null && view.getVisibility() == 0;
    }

    public void hide() {
        if (isVisible()) {
            setVisibility(8);
            Iterator<d> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().onVisibilityChange(getVisibility());
            }
            removeCallbacks(this.k1);
            removeCallbacks(this.l1);
            this.N1 = ij1.b;
        }
    }

    public boolean isVisible() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A1 = true;
        long j = this.N1;
        if (j != ij1.b) {
            long jUptimeMillis = j - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                hide();
            } else {
                postDelayed(this.l1, jUptimeMillis);
            }
        } else if (isVisible()) {
            hideAfterTimeout();
        }
        updateAll();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A1 = false;
        removeCallbacks(this.k1);
        removeCallbacks(this.l1);
    }

    public void removeVisibilityListener(d dVar) {
        this.b.remove(dVar);
    }

    public void setExtraAdGroupMarkers(@l1b long[] jArr, @l1b boolean[] zArr) {
        if (jArr == null) {
            this.Q1 = new long[0];
            this.R1 = new boolean[0];
        } else {
            boolean[] zArr2 = (boolean[]) r80.checkNotNull(zArr);
            r80.checkArgument(jArr.length == zArr2.length);
            this.Q1 = jArr;
            this.R1 = zArr2;
        }
        updateTimeline();
    }

    public void setPlayer(@l1b yhc yhcVar) {
        r80.checkState(Looper.myLooper() == Looper.getMainLooper());
        r80.checkArgument(yhcVar == null || yhcVar.getApplicationLooper() == Looper.getMainLooper());
        yhc yhcVar2 = this.y1;
        if (yhcVar2 == yhcVar) {
            return;
        }
        if (yhcVar2 != null) {
            yhcVar2.removeListener(this.a);
        }
        this.y1 = yhcVar;
        if (yhcVar != null) {
            yhcVar.addListener(this.a);
        }
        updateAll();
    }

    public void setProgressUpdateListener(@l1b c cVar) {
        this.z1 = cVar;
    }

    public void setRepeatToggleModes(int i) {
        this.H1 = i;
        yhc yhcVar = this.y1;
        if (yhcVar != null) {
            int repeatMode = yhcVar.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.y1.setRepeatMode(0);
            } else if (i == 1 && repeatMode == 2) {
                this.y1.setRepeatMode(1);
            } else if (i == 2 && repeatMode == 1) {
                this.y1.setRepeatMode(2);
            }
        }
        updateRepeatModeButton();
    }

    public void setShowFastForwardButton(boolean z) {
        this.J1 = z;
        updateNavigation();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.B1 = z;
        updateTimeline();
    }

    public void setShowNextButton(boolean z) {
        this.L1 = z;
        updateNavigation();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.C1 = z;
        updatePlayPauseButton();
    }

    public void setShowPreviousButton(boolean z) {
        this.K1 = z;
        updateNavigation();
    }

    public void setShowRewindButton(boolean z) {
        this.I1 = z;
        updateNavigation();
    }

    public void setShowShuffleButton(boolean z) {
        this.M1 = z;
        updateShuffleButton();
    }

    public void setShowTimeoutMs(int i) {
        this.F1 = i;
        if (isVisible()) {
            hideAfterTimeout();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.L;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.G1 = x8h.constrainValue(i, 16, 1000);
    }

    public void setVrButtonListener(@l1b View.OnClickListener onClickListener) {
        View view = this.L;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            updateButton(getShowVrButton(), onClickListener != null, this.L);
        }
    }

    public void show() {
        if (!isVisible()) {
            setVisibility(0);
            Iterator<d> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().onVisibilityChange(getVisibility());
            }
            updateAll();
            requestPlayPauseFocus();
            requestPlayPauseAccessibilityFocus();
        }
        hideAfterTimeout();
    }

    public LegacyPlayerControlView(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static int getRepeatToggleModes(TypedArray typedArray, int i) {
        return typedArray.getInt(R.styleable.LegacyPlayerControlView_repeat_toggle_modes, i);
    }

    public LegacyPlayerControlView(Context context, @l1b AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public LegacyPlayerControlView(Context context, @l1b AttributeSet attributeSet, int i, @l1b AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        int resourceId = R.layout.exo_legacy_player_control_view;
        this.C1 = true;
        this.F1 = 5000;
        this.H1 = 0;
        this.G1 = 200;
        this.N1 = ij1.b;
        this.I1 = true;
        this.J1 = true;
        this.K1 = true;
        this.L1 = true;
        this.M1 = false;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R.styleable.LegacyPlayerControlView, i, 0);
            try {
                this.F1 = typedArrayObtainStyledAttributes.getInt(R.styleable.LegacyPlayerControlView_show_timeout, this.F1);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LegacyPlayerControlView_controller_layout_id, resourceId);
                this.H1 = getRepeatToggleModes(typedArrayObtainStyledAttributes, this.H1);
                this.I1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_rewind_button, this.I1);
                this.J1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_fastforward_button, this.J1);
                this.K1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_previous_button, this.K1);
                this.L1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_next_button, this.L1);
                this.M1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LegacyPlayerControlView_show_shuffle_button, this.M1);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R.styleable.LegacyPlayerControlView_time_bar_min_update_interval, this.G1));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.b = new CopyOnWriteArrayList<>();
        this.i1 = new gcg.b();
        this.j1 = new gcg.d();
        StringBuilder sb = new StringBuilder();
        this.g1 = sb;
        this.h1 = new Formatter(sb, Locale.getDefault());
        this.O1 = new long[0];
        this.P1 = new boolean[0];
        this.Q1 = new long[0];
        this.R1 = new boolean[0];
        b bVar = new b();
        this.a = bVar;
        this.k1 = new Runnable() { // from class: zq8
            @Override // java.lang.Runnable
            public final void run() {
                this.a.updateProgress();
            }
        };
        this.l1 = new Runnable() { // from class: ar8
            @Override // java.lang.Runnable
            public final void run() {
                this.a.hide();
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        g gVar = (g) findViewById(R.id.exo_progress);
        View viewFindViewById = findViewById(R.id.exo_progress_placeholder);
        if (gVar != null) {
            this.Q = gVar;
        } else if (viewFindViewById != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.Q = defaultTimeBar;
        } else {
            this.Q = null;
        }
        this.M = (TextView) findViewById(R.id.exo_duration);
        this.N = (TextView) findViewById(R.id.exo_position);
        g gVar2 = this.Q;
        if (gVar2 != null) {
            gVar2.addListener(bVar);
        }
        View viewFindViewById2 = findViewById(R.id.exo_play);
        this.e = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(bVar);
        }
        View viewFindViewById3 = findViewById(R.id.exo_pause);
        this.f = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(bVar);
        }
        View viewFindViewById4 = findViewById(R.id.exo_prev);
        this.c = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(bVar);
        }
        View viewFindViewById5 = findViewById(R.id.exo_next);
        this.d = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(bVar);
        }
        View viewFindViewById6 = findViewById(R.id.exo_rew);
        this.C = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(bVar);
        }
        View viewFindViewById7 = findViewById(R.id.exo_ffwd);
        this.m = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(bVar);
        }
        ImageView imageView = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.F = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(bVar);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_shuffle);
        this.H = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(bVar);
        }
        View viewFindViewById8 = findViewById(R.id.exo_vr);
        this.L = viewFindViewById8;
        setShowVrButton(false);
        updateButton(false, false, viewFindViewById8);
        Resources resources = context.getResources();
        this.u1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.v1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.m1 = x8h.getDrawable(context, resources, R.drawable.exo_legacy_controls_repeat_off);
        this.n1 = x8h.getDrawable(context, resources, R.drawable.exo_legacy_controls_repeat_one);
        this.o1 = x8h.getDrawable(context, resources, R.drawable.exo_legacy_controls_repeat_all);
        this.s1 = x8h.getDrawable(context, resources, R.drawable.exo_legacy_controls_shuffle_on);
        this.t1 = x8h.getDrawable(context, resources, R.drawable.exo_legacy_controls_shuffle_off);
        this.p1 = resources.getString(R.string.exo_controls_repeat_off_description);
        this.q1 = resources.getString(R.string.exo_controls_repeat_one_description);
        this.r1 = resources.getString(R.string.exo_controls_repeat_all_description);
        this.w1 = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.x1 = resources.getString(R.string.exo_controls_shuffle_off_description);
        this.T1 = ij1.b;
        this.U1 = ij1.b;
    }
}
