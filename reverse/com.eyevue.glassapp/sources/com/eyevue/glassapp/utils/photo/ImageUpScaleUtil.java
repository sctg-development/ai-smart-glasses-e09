package com.eyevue.glassapp.utils.photo;

import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gb8;
import defpackage.gm6;
import defpackage.hj7;
import defpackage.js8;
import defpackage.k1b;
import defpackage.ks8;
import defpackage.of1;
import defpackage.oo3;
import defpackage.s68;
import defpackage.t08;
import defpackage.u1h;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public class ImageUpScaleUtil implements n {
    public static final int CODE_FAILED = -1;
    public static final int CODE_SUCCESS = 0;

    @dza
    private final WeakReference<FragmentActivity> activityWeakRef;

    @k1b
    private hj7 imageUpscaler;

    @k1b
    private hj7.b initializedDelegate;
    private boolean isDestroyed;

    @k1b
    private s68 mJob;

    @dza
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @dza
        public final ImageUpScaleUtil init(@dza FragmentActivity fragmentActivity) {
            t08.checkNotNullParameter(fragmentActivity, "activity");
            ImageUpScaleUtil imageUpScaleUtil = new ImageUpScaleUtil(fragmentActivity, null);
            fragmentActivity.getLifecycle().addObserver(imageUpScaleUtil);
            return imageUpScaleUtil;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ImageUpScaleUtil(FragmentActivity fragmentActivity, oo3 oo3Var) {
        this(fragmentActivity);
    }

    public static /* synthetic */ void applyImageUpScale$default(ImageUpScaleUtil imageUpScaleUtil, Bitmap bitmap, boolean z, float f, boolean z2, hj7.b bVar, gm6 gm6Var, gm6 gm6Var2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyImageUpScale");
        }
        imageUpScaleUtil.applyImageUpScale(bitmap, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 0.75f : f, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? hj7.b.QNN : bVar, gm6Var, gm6Var2);
    }

    private final FragmentActivity getMActivity() {
        if (isActive()) {
            return this.activityWeakRef.get();
        }
        return null;
    }

    @gb8
    public final void applyImageUpScale(@dza Bitmap bitmap, @dza gm6<? super Float, u1h> gm6Var, @dza gm6<? super ImageUpScaleResult, u1h> gm6Var2) {
        t08.checkNotNullParameter(bitmap, "originBitmap");
        t08.checkNotNullParameter(gm6Var, "progressCallback");
        t08.checkNotNullParameter(gm6Var2, "block");
        applyImageUpScale$default(this, bitmap, false, 0.0f, false, null, gm6Var, gm6Var2, 30, null);
    }

    public final void cancelRun() {
        s68 s68Var = this.mJob;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
    }

    public final boolean isActive() {
        FragmentActivity fragmentActivity;
        return !this.isDestroyed && ((fragmentActivity = this.activityWeakRef.get()) == null || !fragmentActivity.isFinishing());
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
        t08.checkNotNullParameter(js8Var, "source");
        t08.checkNotNullParameter(aVar, "event");
        if (aVar == j.a.ON_DESTROY) {
            release();
            js8Var.getLifecycle().removeObserver(this);
        }
    }

    public final void release() {
        this.isDestroyed = true;
        hj7 hj7Var = this.imageUpscaler;
        if (hj7Var != null) {
            hj7Var.cleanup();
        }
        this.imageUpscaler = null;
        this.initializedDelegate = null;
        s68 s68Var = this.mJob;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        this.activityWeakRef.clear();
    }

    private ImageUpScaleUtil(FragmentActivity fragmentActivity) {
        this.activityWeakRef = new WeakReference<>(fragmentActivity);
    }

    @gb8
    public final void applyImageUpScale(@dza Bitmap bitmap, boolean z, float f, @dza gm6<? super Float, u1h> gm6Var, @dza gm6<? super ImageUpScaleResult, u1h> gm6Var2) {
        t08.checkNotNullParameter(bitmap, "originBitmap");
        t08.checkNotNullParameter(gm6Var, "progressCallback");
        t08.checkNotNullParameter(gm6Var2, "block");
        applyImageUpScale$default(this, bitmap, z, f, false, null, gm6Var, gm6Var2, 24, null);
    }

    @gb8
    public final void applyImageUpScale(@dza Bitmap bitmap, boolean z, float f, boolean z2, @dza gm6<? super Float, u1h> gm6Var, @dza gm6<? super ImageUpScaleResult, u1h> gm6Var2) {
        t08.checkNotNullParameter(bitmap, "originBitmap");
        t08.checkNotNullParameter(gm6Var, "progressCallback");
        t08.checkNotNullParameter(gm6Var2, "block");
        applyImageUpScale$default(this, bitmap, z, f, z2, null, gm6Var, gm6Var2, 16, null);
    }

    @gb8
    public final void applyImageUpScale(@dza Bitmap bitmap, boolean z, @dza gm6<? super Float, u1h> gm6Var, @dza gm6<? super ImageUpScaleResult, u1h> gm6Var2) {
        t08.checkNotNullParameter(bitmap, "originBitmap");
        t08.checkNotNullParameter(gm6Var, "progressCallback");
        t08.checkNotNullParameter(gm6Var2, "block");
        applyImageUpScale$default(this, bitmap, z, 0.0f, false, null, gm6Var, gm6Var2, 28, null);
    }

    @ddf(parameters = 0)
    public static final class ImageUpScaleResult {
        public static final int $stable = 8;

        @k1b
        private final Bitmap bitmap;
        private final long duration;
        private final int errorCode;

        @dza
        private final String errorMsg;

        public ImageUpScaleResult(int i, @dza String str, @k1b Bitmap bitmap, long j) {
            t08.checkNotNullParameter(str, "errorMsg");
            this.errorCode = i;
            this.errorMsg = str;
            this.bitmap = bitmap;
            this.duration = j;
        }

        public static /* synthetic */ ImageUpScaleResult copy$default(ImageUpScaleResult imageUpScaleResult, int i, String str, Bitmap bitmap, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = imageUpScaleResult.errorCode;
            }
            if ((i2 & 2) != 0) {
                str = imageUpScaleResult.errorMsg;
            }
            String str2 = str;
            if ((i2 & 4) != 0) {
                bitmap = imageUpScaleResult.bitmap;
            }
            Bitmap bitmap2 = bitmap;
            if ((i2 & 8) != 0) {
                j = imageUpScaleResult.duration;
            }
            return imageUpScaleResult.copy(i, str2, bitmap2, j);
        }

        public final int component1() {
            return this.errorCode;
        }

        @dza
        public final String component2() {
            return this.errorMsg;
        }

        @k1b
        public final Bitmap component3() {
            return this.bitmap;
        }

        public final long component4() {
            return this.duration;
        }

        @dza
        public final ImageUpScaleResult copy(int i, @dza String str, @k1b Bitmap bitmap, long j) {
            t08.checkNotNullParameter(str, "errorMsg");
            return new ImageUpScaleResult(i, str, bitmap, j);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImageUpScaleResult)) {
                return false;
            }
            ImageUpScaleResult imageUpScaleResult = (ImageUpScaleResult) obj;
            return this.errorCode == imageUpScaleResult.errorCode && t08.areEqual(this.errorMsg, imageUpScaleResult.errorMsg) && t08.areEqual(this.bitmap, imageUpScaleResult.bitmap) && this.duration == imageUpScaleResult.duration;
        }

        @k1b
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        @dza
        public final String getErrorMsg() {
            return this.errorMsg;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.errorCode) * 31) + this.errorMsg.hashCode()) * 31;
            Bitmap bitmap = this.bitmap;
            return ((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Long.hashCode(this.duration);
        }

        @dza
        public String toString() {
            return "ImageUpScaleResult(errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ", bitmap=" + this.bitmap + ", duration=" + this.duration + ')';
        }

        public /* synthetic */ ImageUpScaleResult(int i, String str, Bitmap bitmap, long j, int i2, oo3 oo3Var) {
            this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : bitmap, (i2 & 8) != 0 ? 0L : j);
        }
    }

    @gb8
    public void applyImageUpScale(@dza Bitmap bitmap, boolean z, float f, boolean z2, @dza hj7.b bVar, @dza gm6<? super Float, u1h> gm6Var, @dza gm6<? super ImageUpScaleResult, u1h> gm6Var2) {
        t08.checkNotNullParameter(bitmap, "originBitmap");
        t08.checkNotNullParameter(bVar, "delegate");
        t08.checkNotNullParameter(gm6Var, "progressCallback");
        t08.checkNotNullParameter(gm6Var2, "block");
        FragmentActivity mActivity = getMActivity();
        if (mActivity != null) {
            if (this.imageUpscaler == null) {
                this.imageUpscaler = new hj7(mActivity);
            }
            try {
                this.mJob = of1.launch$default(ks8.getLifecycleScope(mActivity), null, null, new ImageUpScaleUtil$applyImageUpScale$1$1(this, bVar, mActivity, bitmap, z, f, z2, gm6Var, gm6Var2, null), 3, null);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                gm6Var2.invoke(new ImageUpScaleResult(-1, message, null, 0L, 12, null));
                return;
            }
        }
        gm6Var2.invoke(new ImageUpScaleResult(-1, "The activity has been destroyed.", null, 0L, 12, null));
    }
}
