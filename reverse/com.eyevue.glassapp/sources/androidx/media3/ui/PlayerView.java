package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.AttachedSurfaceControl;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.SurfaceSyncGroup;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import defpackage.eh;
import defpackage.ejc;
import defpackage.f4h;
import defpackage.fjc;
import defpackage.gcg;
import defpackage.gx2;
import defpackage.hhc;
import defpackage.ifh;
import defpackage.ihg;
import defpackage.k93;
import defpackage.l1b;
import defpackage.lf;
import defpackage.m92;
import defpackage.nrf;
import defpackage.qk7;
import defpackage.r80;
import defpackage.smd;
import defpackage.tu4;
import defpackage.x8h;
import defpackage.xw4;
import defpackage.yhc;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PlayerView extends FrameLayout implements eh {

    @f4h
    public static final int B1 = 0;

    @f4h
    public static final int C1 = 1;

    @f4h
    public static final int D1 = 2;

    @f4h
    public static final int E1 = 0;

    @f4h
    public static final int F1 = 1;

    @f4h
    public static final int G1 = 0;

    @f4h
    public static final int H1 = 1;

    @f4h
    public static final int I1 = 2;
    public static final int J1 = 0;
    public static final int K1 = 1;
    public static final int L1 = 2;
    public static final int M1 = 3;
    public static final int N1 = 4;
    public boolean A1;

    @l1b
    public final ImageView C;

    @l1b
    public final SubtitleView F;

    @l1b
    public final View H;

    @l1b
    public final TextView L;

    @l1b
    public final PlayerControlView M;

    @l1b
    public final FrameLayout N;

    @l1b
    public final FrameLayout Q;
    public final d a;

    @l1b
    public final AspectRatioFrameLayout b;

    @l1b
    public final View c;

    @l1b
    public final View d;
    public final boolean e;

    @l1b
    public final i f;
    public final Handler g1;

    @l1b
    public final Class<?> h1;

    @l1b
    public final Method i1;

    @l1b
    public final Object j1;

    @l1b
    public yhc k1;
    public boolean l1;

    @l1b
    public final ImageView m;

    @l1b
    public e m1;

    @l1b
    public PlayerControlView.m n1;

    @l1b
    public f o1;
    public int p1;
    public int q1;

    @l1b
    public Drawable r1;
    public int s1;
    public boolean t1;

    @l1b
    public xw4<? super hhc> u1;

    @l1b
    public CharSequence v1;
    public int w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    @smd(34)
    public static class b {
        private b() {
        }

        public static void setSurfaceLifecycleToFollowsAttachment(SurfaceView surfaceView) {
            surfaceView.setSurfaceLifecycle(2);
        }
    }

    @Target({ElementType.TYPE_USE})
    @f4h
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public final class d implements yhc.g, View.OnClickListener, PlayerControlView.m, PlayerControlView.d {
        public final gcg.b a = new gcg.b();

        @l1b
        public Object b;

        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.toggleControllerVisibility();
        }

        @Override // yhc.g
        public void onCues(k93 k93Var) {
            if (PlayerView.this.F != null) {
                PlayerView.this.F.setCues(k93Var.a);
            }
        }

        @Override // androidx.media3.ui.PlayerControlView.d
        public void onFullScreenModeChanged(boolean z) {
            if (PlayerView.this.o1 != null) {
                PlayerView.this.o1.onFullscreenButtonClick(z);
            }
        }

        @Override // yhc.g
        public void onPlayWhenReadyChanged(boolean z, int i) {
            PlayerView.this.updateBuffering();
            PlayerView.this.updateControllerVisibility();
        }

        @Override // yhc.g
        public void onPlaybackStateChanged(int i) {
            PlayerView.this.updateBuffering();
            PlayerView.this.updateErrorMessage();
            PlayerView.this.updateControllerVisibility();
        }

        @Override // yhc.g
        public void onPositionDiscontinuity(yhc.k kVar, yhc.k kVar2, int i) {
            if (PlayerView.this.isPlayingAd() && PlayerView.this.y1) {
                PlayerView.this.hideController();
            }
        }

        @Override // yhc.g
        public void onRenderedFirstFrame() {
            if (PlayerView.this.c != null) {
                PlayerView.this.c.setVisibility(4);
                if (PlayerView.this.hasSelectedImageTrack()) {
                    PlayerView.this.hideImage();
                } else {
                    PlayerView.this.hideAndClearImage();
                }
            }
        }

        @Override // yhc.g
        public void onSurfaceSizeChanged(int i, int i2) {
            if (Build.VERSION.SDK_INT == 34 && (PlayerView.this.d instanceof SurfaceView) && PlayerView.this.A1) {
                i iVar = (i) r80.checkNotNull(PlayerView.this.f);
                Handler handler = PlayerView.this.g1;
                SurfaceView surfaceView = (SurfaceView) PlayerView.this.d;
                final PlayerView playerView = PlayerView.this;
                iVar.postRegister(handler, surfaceView, new Runnable() { // from class: zic
                    @Override // java.lang.Runnable
                    public final void run() {
                        playerView.invalidate();
                    }
                });
            }
        }

        @Override // yhc.g
        public void onTracksChanged(ihg ihgVar) {
            yhc yhcVar = (yhc) r80.checkNotNull(PlayerView.this.k1);
            gcg currentTimeline = yhcVar.isCommandAvailable(17) ? yhcVar.getCurrentTimeline() : gcg.a;
            if (currentTimeline.isEmpty()) {
                this.b = null;
            } else if (!yhcVar.isCommandAvailable(30) || yhcVar.getCurrentTracks().isEmpty()) {
                Object obj = this.b;
                if (obj != null) {
                    int indexOfPeriod = currentTimeline.getIndexOfPeriod(obj);
                    if (indexOfPeriod != -1) {
                        if (yhcVar.getCurrentMediaItemIndex() == currentTimeline.getPeriod(indexOfPeriod, this.a).c) {
                            return;
                        }
                    }
                    this.b = null;
                }
            } else {
                this.b = currentTimeline.getPeriod(yhcVar.getCurrentPeriodIndex(), this.a, true).b;
            }
            PlayerView.this.updateForCurrentTrackSelections(false);
        }

        @Override // yhc.g
        public void onVideoSizeChanged(ifh ifhVar) {
            if (ifhVar.equals(ifh.h) || PlayerView.this.k1 == null || PlayerView.this.k1.getPlaybackState() == 1) {
                return;
            }
            PlayerView.this.updateAspectRatio();
        }

        @Override // androidx.media3.ui.PlayerControlView.m
        public void onVisibilityChange(int i) {
            PlayerView.this.updateContentDescription();
            if (PlayerView.this.m1 != null) {
                PlayerView.this.m1.onVisibilityChanged(i);
            }
        }
    }

    public interface e {
        void onVisibilityChanged(int i);
    }

    public interface f {
        void onFullscreenButtonClick(boolean z);
    }

    @Target({ElementType.TYPE_USE})
    @f4h
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    @Target({ElementType.TYPE_USE})
    @f4h
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    @smd(34)
    public static final class i {

        @l1b
        public SurfaceSyncGroup a;

        private i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$postRegister$0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$postRegister$1(SurfaceView surfaceView, Runnable runnable) {
            AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
            if (rootSurfaceControl == null) {
                return;
            }
            SurfaceSyncGroup surfaceSyncGroupA = ejc.a("exo-sync-b-334901521");
            this.a = surfaceSyncGroupA;
            r80.checkState(surfaceSyncGroupA.add(rootSurfaceControl, new Runnable() { // from class: hjc
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.i.lambda$postRegister$0();
                }
            }));
            runnable.run();
            rootSurfaceControl.applyTransactionOnDraw(fjc.a());
        }

        public void maybeMarkSyncReadyAndClear() {
            SurfaceSyncGroup surfaceSyncGroup = this.a;
            if (surfaceSyncGroup != null) {
                surfaceSyncGroup.markSyncReady();
                this.a = null;
            }
        }

        public void postRegister(Handler handler, final SurfaceView surfaceView, final Runnable runnable) {
            handler.post(new Runnable() { // from class: gjc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$postRegister$1(surfaceView, runnable);
                }
            });
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    private void clearImageOutput(yhc yhcVar) {
        Class<?> cls = this.h1;
        if (cls == null || !cls.isAssignableFrom(yhcVar.getClass())) {
            return;
        }
        try {
            ((Method) r80.checkNotNull(this.i1)).invoke(yhcVar, null);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    private void closeShutter() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void configureEditModeLogo(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(x8h.getDrawable(context, resources, R.drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color));
    }

    @smd(23)
    private static void configureEditModeLogoV23(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(x8h.getDrawable(context, resources, R.drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasSelectedImageTrack() {
        yhc yhcVar = this.k1;
        return yhcVar != null && this.j1 != null && yhcVar.isCommandAvailable(30) && yhcVar.getCurrentTracks().isTypeSelected(4);
    }

    private boolean hasSelectedVideoTrack() {
        yhc yhcVar = this.k1;
        return yhcVar != null && yhcVar.isCommandAvailable(30) && yhcVar.getCurrentTracks().isTypeSelected(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideAndClearImage() {
        hideImage();
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
        }
    }

    private void hideArtwork() {
        ImageView imageView = this.C;
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
            this.C.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideImage() {
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    @nrf({"InlinedApi"})
    private boolean isDpadKey(int i2) {
        return i2 == 19 || i2 == 270 || i2 == 22 || i2 == 271 || i2 == 20 || i2 == 269 || i2 == 21 || i2 == 268 || i2 == 23;
    }

    private boolean isImageSet() {
        Drawable drawable;
        ImageView imageView = this.m;
        return (imageView == null || (drawable = imageView.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPlayingAd() {
        yhc yhcVar = this.k1;
        return yhcVar != null && yhcVar.isCommandAvailable(16) && this.k1.isPlayingAd() && this.k1.getPlayWhenReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$new$0(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!method.getName().equals("onImageAvailable")) {
            return null;
        }
        onImageAvailable((Bitmap) objArr[1]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onImageAvailable$1(Bitmap bitmap) {
        setImage(new BitmapDrawable(getResources(), bitmap));
        if (hasSelectedVideoTrack()) {
            return;
        }
        showImage();
        closeShutter();
    }

    private void maybeShowController(boolean z) {
        if (!(isPlayingAd() && this.y1) && useController()) {
            boolean z2 = this.M.isFullyVisible() && this.M.getShowTimeoutMs() <= 0;
            boolean zShouldShowControllerIndefinitely = shouldShowControllerIndefinitely();
            if (z || z2 || zShouldShowControllerIndefinitely) {
                showController(zShouldShowControllerIndefinitely);
            }
        }
    }

    private void onImageAvailable(final Bitmap bitmap) {
        this.g1.post(new Runnable() { // from class: xic
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onImageAvailable$1(bitmap);
            }
        });
    }

    private boolean setArtworkFromMediaMetadata(@l1b yhc yhcVar) {
        byte[] bArr;
        if (yhcVar == null || !yhcVar.isCommandAvailable(18) || (bArr = yhcVar.getMediaMetadata().k) == null) {
            return false;
        }
        return setDrawableArtwork(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    private boolean setDrawableArtwork(@l1b Drawable drawable) {
        if (this.C != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.p1 == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                x(this.b, width);
                this.C.setScaleType(scaleType);
                this.C.setImageDrawable(drawable);
                this.C.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.m;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        updateImageViewAspectRatio();
    }

    private void setImageOutput(yhc yhcVar) {
        Class<?> cls = this.h1;
        if (cls == null || !cls.isAssignableFrom(yhcVar.getClass())) {
            return;
        }
        try {
            ((Method) r80.checkNotNull(this.i1)).invoke(yhcVar, r80.checkNotNull(this.j1));
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    private static void setResizeModeRaw(AspectRatioFrameLayout aspectRatioFrameLayout, int i2) {
        aspectRatioFrameLayout.setResizeMode(i2);
    }

    private boolean shouldShowControllerIndefinitely() {
        yhc yhcVar = this.k1;
        if (yhcVar == null) {
            return true;
        }
        int playbackState = yhcVar.getPlaybackState();
        return this.x1 && !(this.k1.isCommandAvailable(17) && this.k1.getCurrentTimeline().isEmpty()) && (playbackState == 1 || playbackState == 4 || !((yhc) r80.checkNotNull(this.k1)).getPlayWhenReady());
    }

    private void showImage() {
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setVisibility(0);
            updateImageViewAspectRatio();
        }
    }

    @f4h
    public static void switchTargetView(yhc yhcVar, @l1b PlayerView playerView, @l1b PlayerView playerView2) {
        if (playerView == playerView2) {
            return;
        }
        if (playerView2 != null) {
            playerView2.setPlayer(yhcVar);
        }
        if (playerView != null) {
            playerView.setPlayer(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleControllerVisibility() {
        if (!useController() || this.k1 == null) {
            return;
        }
        if (!this.M.isFullyVisible()) {
            maybeShowController(true);
        } else if (this.z1) {
            this.M.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAspectRatio() {
        yhc yhcVar = this.k1;
        ifh videoSize = yhcVar != null ? yhcVar.getVideoSize() : ifh.h;
        int i2 = videoSize.a;
        int i3 = videoSize.b;
        x(this.b, this.e ? 0.0f : (i3 == 0 || i2 == 0) ? 0.0f : (i2 * videoSize.d) / i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public void updateBuffering() {
        boolean z;
        if (this.H != null) {
            yhc yhcVar = this.k1;
            if (yhcVar == null || yhcVar.getPlaybackState() != 2) {
                z = false;
            } else {
                int i2 = this.s1;
                z = true;
                if (i2 != 2 && (i2 != 1 || !this.k1.getPlayWhenReady())) {
                    z = false;
                }
            }
            this.H.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateContentDescription() {
        PlayerControlView playerControlView = this.M;
        if (playerControlView == null || !this.l1) {
            setContentDescription(null);
        } else if (playerControlView.isFullyVisible()) {
            setContentDescription(this.z1 ? getResources().getString(R.string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateControllerVisibility() {
        if (isPlayingAd() && this.y1) {
            hideController();
        } else {
            maybeShowController(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateErrorMessage() {
        xw4<? super hhc> xw4Var;
        TextView textView = this.L;
        if (textView != null) {
            CharSequence charSequence = this.v1;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.L.setVisibility(0);
                return;
            }
            yhc yhcVar = this.k1;
            hhc playerError = yhcVar != null ? yhcVar.getPlayerError() : null;
            if (playerError == null || (xw4Var = this.u1) == null) {
                this.L.setVisibility(8);
            } else {
                this.L.setText((CharSequence) xw4Var.getErrorMessage(playerError).second);
                this.L.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateForCurrentTrackSelections(boolean z) {
        yhc yhcVar = this.k1;
        boolean z2 = false;
        boolean z3 = (yhcVar == null || !yhcVar.isCommandAvailable(30) || yhcVar.getCurrentTracks().isEmpty()) ? false : true;
        if (!this.t1 && (!z3 || z)) {
            hideArtwork();
            closeShutter();
            hideAndClearImage();
        }
        if (z3) {
            boolean zHasSelectedVideoTrack = hasSelectedVideoTrack();
            boolean zHasSelectedImageTrack = hasSelectedImageTrack();
            if (!zHasSelectedVideoTrack && !zHasSelectedImageTrack) {
                closeShutter();
                hideAndClearImage();
            }
            View view = this.c;
            if (view != null && view.getVisibility() == 4 && isImageSet()) {
                z2 = true;
            }
            if (zHasSelectedImageTrack && !zHasSelectedVideoTrack && z2) {
                closeShutter();
                showImage();
            } else if (zHasSelectedVideoTrack && !zHasSelectedImageTrack && z2) {
                hideAndClearImage();
            }
            if (zHasSelectedVideoTrack || zHasSelectedImageTrack || !useArtwork() || !(setArtworkFromMediaMetadata(yhcVar) || setDrawableArtwork(this.r1))) {
                hideArtwork();
            }
        }
    }

    private void updateImageViewAspectRatio() {
        Drawable drawable;
        ImageView imageView = this.m;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.q1 == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (this.m.getVisibility() == 0) {
            x(this.b, width);
        }
        this.m.setScaleType(scaleType);
    }

    private boolean useArtwork() {
        if (this.p1 == 0) {
            return false;
        }
        r80.checkStateNotNull(this.C);
        return true;
    }

    @tu4(expression = {"controller"}, result = true)
    private boolean useController() {
        if (!this.l1) {
            return false;
        }
        r80.checkStateNotNull(this.M);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        i iVar;
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT == 34 && (iVar = this.f) != null && this.A1) {
            iVar.maybeMarkSyncReadyAndClear();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        yhc yhcVar = this.k1;
        if (yhcVar != null && yhcVar.isCommandAvailable(16) && this.k1.isPlayingAd()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zIsDpadKey = isDpadKey(keyEvent.getKeyCode());
        if (zIsDpadKey && useController() && !this.M.isFullyVisible()) {
            maybeShowController(true);
            return true;
        }
        if (dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            maybeShowController(true);
            return true;
        }
        if (zIsDpadKey && useController()) {
            maybeShowController(true);
        }
        return false;
    }

    @f4h
    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        return useController() && this.M.dispatchMediaKeyEvent(keyEvent);
    }

    @Override // defpackage.eh
    public List<lf> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            arrayList.add(new lf.a(frameLayout, 4).setDetailedReason("Transparent overlay does not impact viewability").build());
        }
        PlayerControlView playerControlView = this.M;
        if (playerControlView != null) {
            arrayList.add(new lf.a(playerControlView, 1).build());
        }
        return qk7.copyOf((Collection) arrayList);
    }

    @Override // defpackage.eh
    public ViewGroup getAdViewGroup() {
        return (ViewGroup) r80.checkStateNotNull(this.N, "exo_ad_overlay must be present for ad playback");
    }

    @f4h
    public int getArtworkDisplayMode() {
        return this.p1;
    }

    @f4h
    public boolean getControllerAutoShow() {
        return this.x1;
    }

    @f4h
    public boolean getControllerHideOnTouch() {
        return this.z1;
    }

    @f4h
    public int getControllerShowTimeoutMs() {
        return this.w1;
    }

    @l1b
    @f4h
    public Drawable getDefaultArtwork() {
        return this.r1;
    }

    @f4h
    public int getImageDisplayMode() {
        return this.q1;
    }

    @l1b
    @f4h
    public FrameLayout getOverlayFrameLayout() {
        return this.Q;
    }

    @l1b
    public yhc getPlayer() {
        return this.k1;
    }

    @f4h
    public int getResizeMode() {
        r80.checkStateNotNull(this.b);
        return this.b.getResizeMode();
    }

    @l1b
    @f4h
    public SubtitleView getSubtitleView() {
        return this.F;
    }

    @f4h
    @Deprecated
    public boolean getUseArtwork() {
        return this.p1 != 0;
    }

    public boolean getUseController() {
        return this.l1;
    }

    @l1b
    @f4h
    public View getVideoSurfaceView() {
        return this.d;
    }

    @f4h
    public void hideController() {
        PlayerControlView playerControlView = this.M;
        if (playerControlView != null) {
            playerControlView.hide();
        }
    }

    @f4h
    public boolean isControllerFullyVisible() {
        PlayerControlView playerControlView = this.M;
        return playerControlView != null && playerControlView.isFullyVisible();
    }

    public void onPause() {
        View view = this.d;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onPause();
        }
    }

    public void onResume() {
        View view = this.d;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onResume();
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!useController() || this.k1 == null) {
            return false;
        }
        maybeShowController(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        toggleControllerVisibility();
        return super.performClick();
    }

    @f4h
    public void setArtworkDisplayMode(int i2) {
        r80.checkState(i2 == 0 || this.C != null);
        if (this.p1 != i2) {
            this.p1 = i2;
            updateForCurrentTrackSelections(false);
        }
    }

    @f4h
    public void setAspectRatioListener(@l1b AspectRatioFrameLayout.b bVar) {
        r80.checkStateNotNull(this.b);
        this.b.setAspectRatioListener(bVar);
    }

    @f4h
    public void setControllerAnimationEnabled(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setAnimationEnabled(z);
    }

    @f4h
    public void setControllerAutoShow(boolean z) {
        this.x1 = z;
    }

    @f4h
    public void setControllerHideDuringAds(boolean z) {
        this.y1 = z;
    }

    @f4h
    public void setControllerHideOnTouch(boolean z) {
        r80.checkStateNotNull(this.M);
        this.z1 = z;
        updateContentDescription();
    }

    @f4h
    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(@l1b PlayerControlView.d dVar) {
        r80.checkStateNotNull(this.M);
        this.o1 = null;
        this.M.setOnFullScreenModeChangedListener(dVar);
    }

    @f4h
    public void setControllerShowTimeoutMs(int i2) {
        r80.checkStateNotNull(this.M);
        this.w1 = i2;
        if (this.M.isFullyVisible()) {
            showController();
        }
    }

    public void setControllerVisibilityListener(@l1b e eVar) {
        this.m1 = eVar;
        if (eVar != null) {
            setControllerVisibilityListener((PlayerControlView.m) null);
        }
    }

    @f4h
    public void setCustomErrorMessage(@l1b CharSequence charSequence) {
        r80.checkState(this.L != null);
        this.v1 = charSequence;
        updateErrorMessage();
    }

    @f4h
    public void setDefaultArtwork(@l1b Drawable drawable) {
        if (this.r1 != drawable) {
            this.r1 = drawable;
            updateForCurrentTrackSelections(false);
        }
    }

    @f4h
    public void setEnableComposeSurfaceSyncWorkaround(boolean z) {
        this.A1 = z;
    }

    public void setErrorMessageProvider(@l1b xw4<? super hhc> xw4Var) {
        if (this.u1 != xw4Var) {
            this.u1 = xw4Var;
            updateErrorMessage();
        }
    }

    @f4h
    public void setExtraAdGroupMarkers(@l1b long[] jArr, @l1b boolean[] zArr) {
        r80.checkStateNotNull(this.M);
        this.M.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setFullscreenButtonClickListener(@l1b f fVar) {
        r80.checkStateNotNull(this.M);
        this.o1 = fVar;
        this.M.setOnFullScreenModeChangedListener(this.a);
    }

    @f4h
    public void setFullscreenButtonState(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.updateIsFullscreen(z);
    }

    @f4h
    public void setImageDisplayMode(int i2) {
        r80.checkState(this.m != null);
        if (this.q1 != i2) {
            this.q1 = i2;
            updateImageViewAspectRatio();
        }
    }

    @f4h
    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.t1 != z) {
            this.t1 = z;
            updateForCurrentTrackSelections(false);
        }
    }

    public void setPlayer(@l1b yhc yhcVar) {
        r80.checkState(Looper.myLooper() == Looper.getMainLooper());
        r80.checkArgument(yhcVar == null || yhcVar.getApplicationLooper() == Looper.getMainLooper());
        yhc yhcVar2 = this.k1;
        if (yhcVar2 == yhcVar) {
            return;
        }
        if (yhcVar2 != null) {
            yhcVar2.removeListener(this.a);
            if (yhcVar2.isCommandAvailable(27)) {
                View view = this.d;
                if (view instanceof TextureView) {
                    yhcVar2.clearVideoTextureView((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    yhcVar2.clearVideoSurfaceView((SurfaceView) view);
                }
            }
            clearImageOutput(yhcVar2);
        }
        SubtitleView subtitleView = this.F;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.k1 = yhcVar;
        if (useController()) {
            this.M.setPlayer(yhcVar);
        }
        updateBuffering();
        updateErrorMessage();
        updateForCurrentTrackSelections(true);
        if (yhcVar == null) {
            hideController();
            return;
        }
        if (yhcVar.isCommandAvailable(27)) {
            View view2 = this.d;
            if (view2 instanceof TextureView) {
                yhcVar.setVideoTextureView((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                yhcVar.setVideoSurfaceView((SurfaceView) view2);
            }
            if (!yhcVar.isCommandAvailable(30) || yhcVar.getCurrentTracks().isTypeSupported(2)) {
                updateAspectRatio();
            }
        }
        if (this.F != null && yhcVar.isCommandAvailable(28)) {
            this.F.setCues(yhcVar.getCurrentCues().a);
        }
        yhcVar.addListener(this.a);
        setImageOutput(yhcVar);
        maybeShowController(false);
    }

    @f4h
    public void setRepeatToggleModes(int i2) {
        r80.checkStateNotNull(this.M);
        this.M.setRepeatToggleModes(i2);
    }

    @f4h
    public void setResizeMode(int i2) {
        r80.checkStateNotNull(this.b);
        this.b.setResizeMode(i2);
    }

    @f4h
    public void setShowBuffering(int i2) {
        if (this.s1 != i2) {
            this.s1 = i2;
            updateBuffering();
        }
    }

    @f4h
    public void setShowFastForwardButton(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setShowFastForwardButton(z);
    }

    @f4h
    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setShowMultiWindowTimeBar(z);
    }

    @f4h
    public void setShowNextButton(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setShowNextButton(z);
    }

    @f4h
    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setShowPlayButtonIfPlaybackIsSuppressed(z);
    }

    @f4h
    public void setShowPreviousButton(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setShowPreviousButton(z);
    }

    @f4h
    public void setShowRewindButton(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setShowRewindButton(z);
    }

    @f4h
    public void setShowShuffleButton(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setShowShuffleButton(z);
    }

    @f4h
    public void setShowSubtitleButton(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setShowSubtitleButton(z);
    }

    @f4h
    public void setShowVrButton(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setShowVrButton(z);
    }

    @f4h
    public void setShutterBackgroundColor(@m92 int i2) {
        View view = this.c;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
    }

    @f4h
    public void setTimeBarScrubbingEnabled(boolean z) {
        r80.checkStateNotNull(this.M);
        this.M.setTimeBarScrubbingEnabled(z);
    }

    @f4h
    @Deprecated
    public void setUseArtwork(boolean z) {
        setArtworkDisplayMode(!z ? 1 : 0);
    }

    public void setUseController(boolean z) {
        boolean z2 = true;
        r80.checkState((z && this.M == null) ? false : true);
        if (!z && !hasOnClickListeners()) {
            z2 = false;
        }
        setClickable(z2);
        if (this.l1 == z) {
            return;
        }
        this.l1 = z;
        if (useController()) {
            this.M.setPlayer(this.k1);
        } else {
            PlayerControlView playerControlView = this.M;
            if (playerControlView != null) {
                playerControlView.hide();
                this.M.setPlayer(null);
            }
        }
        updateContentDescription();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i2);
        }
    }

    @f4h
    public void showController() {
        showController(shouldShowControllerIndefinitely());
    }

    @f4h
    public void x(@l1b AspectRatioFrameLayout aspectRatioFrameLayout, float f2) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f2);
        }
    }

    public PlayerView(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void showController(boolean z) {
        if (useController()) {
            this.M.setShowTimeoutMs(z ? 0 : this.w1);
            this.M.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, @l1b AttributeSet attributeSet, int i2) {
        int i3;
        int i4;
        boolean z;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        int i10;
        boolean z4;
        int i11;
        boolean z5;
        boolean z6;
        a aVar;
        boolean z7;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i12;
        super(context, attributeSet, i2);
        d dVar = new d();
        this.a = dVar;
        this.g1 = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = false;
            this.f = null;
            this.m = null;
            this.C = null;
            this.F = null;
            this.H = null;
            this.L = null;
            this.M = null;
            this.N = null;
            this.Q = null;
            this.h1 = null;
            this.i1 = null;
            this.j1 = null;
            ImageView imageView = new ImageView(context);
            configureEditModeLogoV23(context, getResources(), imageView);
            addView(imageView);
            return;
        }
        int i13 = R.layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.PlayerView, i2, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.PlayerView_shutter_background_color);
                int color = typedArrayObtainStyledAttributes.getColor(R.styleable.PlayerView_shutter_background_color, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerView_player_layout_id, i13);
                boolean z8 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_use_artwork, true);
                int i14 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerView_artwork_display_mode, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerView_default_artwork, 0);
                int i15 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerView_image_display_mode, 0);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_use_controller, true);
                int i16 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerView_surface_type, 1);
                int i17 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerView_resize_mode, 0);
                i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerView_show_timeout, 5000);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_hide_on_touch, true);
                z6 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_auto_show, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.PlayerView_show_buffering, 0);
                this.t1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_keep_content_on_player_reset, this.t1);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                i7 = resourceId2;
                z2 = z10;
                z5 = z11;
                z4 = z8;
                i4 = resourceId;
                z = z9;
                z3 = zHasValue;
                i8 = i17;
                i5 = i15;
                i11 = i14;
                i10 = color;
                i9 = i16;
                i6 = integer;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i3 = 5000;
            i4 = i13;
            z = true;
            z2 = true;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 1;
            z3 = false;
            i10 = 0;
            z4 = true;
            i11 = 1;
            z5 = true;
            z6 = true;
        }
        LayoutInflater.from(context).inflate(i4, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            setResizeModeRaw(aspectRatioFrameLayout, i8);
        }
        View viewFindViewById = findViewById(R.id.exo_shutter);
        this.c = viewFindViewById;
        if (viewFindViewById != null && z3) {
            viewFindViewById.setBackgroundColor(i10);
        }
        if (aspectRatioFrameLayout != null && i9 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i9 == 2) {
                this.d = new TextureView(context);
            } else {
                if (i9 == 3) {
                    try {
                        this.d = (View) Class.forName("androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView").getConstructor(Context.class).newInstance(context);
                        z7 = true;
                    } catch (Exception e2) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e2);
                    }
                } else if (i9 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (Build.VERSION.SDK_INT >= 34) {
                        b.setSurfaceLifecycleToFollowsAttachment(surfaceView);
                    }
                    this.d = surfaceView;
                } else {
                    try {
                        this.d = (View) Class.forName("androidx.media3.exoplayer.video.VideoDecoderGLSurfaceView").getConstructor(Context.class).newInstance(context);
                    } catch (Exception e3) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e3);
                    }
                }
                this.d.setLayoutParams(layoutParams);
                this.d.setOnClickListener(dVar);
                this.d.setClickable(false);
                aspectRatioFrameLayout.addView(this.d, 0);
                aVar = null;
            }
            z7 = false;
            this.d.setLayoutParams(layoutParams);
            this.d.setOnClickListener(dVar);
            this.d.setClickable(false);
            aspectRatioFrameLayout.addView(this.d, 0);
            aVar = null;
        } else {
            aVar = null;
            this.d = null;
            z7 = false;
        }
        this.e = z7;
        this.f = Build.VERSION.SDK_INT == 34 ? new i() : null;
        this.N = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.Q = (FrameLayout) findViewById(R.id.exo_overlay);
        this.m = (ImageView) findViewById(R.id.exo_image);
        this.q1 = i5;
        try {
            cls = ExoPlayer.class;
            Class<?> cls2 = Class.forName("androidx.media3.exoplayer.image.ImageOutput");
            method = cls.getMethod("setImageOutput", cls2);
            objNewProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: wic
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return this.a.lambda$new$0(obj, method2, objArr);
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.h1 = cls;
        this.i1 = method;
        this.j1 = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.C = imageView2;
        this.p1 = (!z4 || i11 == 0 || imageView2 == null) ? 0 : i11;
        if (i7 != 0) {
            this.r1 = gx2.getDrawable(getContext(), i7);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.F = subtitleView;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            subtitleView.setUserDefaultTextSize();
        }
        View viewFindViewById2 = findViewById(R.id.exo_buffering);
        this.H = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.s1 = i6;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.L = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(R.id.exo_controller);
        View viewFindViewById3 = findViewById(R.id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.M = playerControlView;
            i12 = 0;
        } else if (viewFindViewById3 != null) {
            i12 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.M = playerControlView2;
            playerControlView2.setId(R.id.exo_controller);
            playerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i12 = 0;
            this.M = null;
        }
        PlayerControlView playerControlView3 = this.M;
        this.w1 = playerControlView3 != null ? i3 : i12;
        this.z1 = z2;
        this.x1 = z6;
        this.y1 = z5;
        this.l1 = (!z || playerControlView3 == null) ? i12 : 1;
        if (playerControlView3 != null) {
            playerControlView3.hideImmediately();
            this.M.addVisibilityListener(this.a);
        }
        if (z) {
            setClickable(true);
        }
        updateContentDescription();
    }

    @f4h
    @Deprecated
    public void setControllerVisibilityListener(@l1b PlayerControlView.m mVar) {
        r80.checkStateNotNull(this.M);
        PlayerControlView.m mVar2 = this.n1;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            this.M.removeVisibilityListener(mVar2);
        }
        this.n1 = mVar;
        if (mVar != null) {
            this.M.addVisibilityListener(mVar);
            setControllerVisibilityListener((e) null);
        }
    }
}
