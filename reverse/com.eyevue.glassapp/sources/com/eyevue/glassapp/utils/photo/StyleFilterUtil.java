package com.eyevue.glassapp.utils.photo;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import cn.watchfun.stylefilter.WQStyleFilter;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gm6;
import defpackage.js8;
import defpackage.k1b;
import defpackage.ks8;
import defpackage.nrf;
import defpackage.of1;
import defpackage.oo3;
import defpackage.t08;
import defpackage.u1h;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public class StyleFilterUtil implements n {
    public static final int CODE_STYLE_FILTER_FAILED = -1;
    public static final int CODE_SUCCESS = 0;

    @k1b
    @nrf({"StaticFieldLeak"})
    private static WQStyleFilter styleFilter;

    @dza
    private final WeakReference<FragmentActivity> activityWeakRef;
    private boolean isDestroyed;

    @dza
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @k1b
        public final WQStyleFilter getStyleFilter() {
            return StyleFilterUtil.styleFilter;
        }

        @dza
        public final StyleFilterUtil init(@dza FragmentActivity fragmentActivity) {
            t08.checkNotNullParameter(fragmentActivity, "activity");
            StyleFilterUtil styleFilterUtil = new StyleFilterUtil(fragmentActivity, null);
            fragmentActivity.getLifecycle().addObserver(styleFilterUtil);
            return styleFilterUtil;
        }

        public final void setStyleFilter(@k1b WQStyleFilter wQStyleFilter) {
            StyleFilterUtil.styleFilter = wQStyleFilter;
        }

        private Companion() {
        }
    }

    public /* synthetic */ StyleFilterUtil(FragmentActivity fragmentActivity, oo3 oo3Var) {
        this(fragmentActivity);
    }

    public static /* synthetic */ void applyWaterMask$default(StyleFilterUtil styleFilterUtil, String str, String str2, WQStyleFilter.WatermarkPosition watermarkPosition, int i, float f, gm6 gm6Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyWaterMask");
        }
        if ((i2 & 4) != 0) {
            watermarkPosition = WQStyleFilter.WatermarkPosition.BOTTOM_CENTER;
        }
        WQStyleFilter.WatermarkPosition watermarkPosition2 = watermarkPosition;
        if ((i2 & 16) != 0) {
            f = 1.0f;
        }
        styleFilterUtil.applyWaterMask(str, str2, watermarkPosition2, i, f, gm6Var);
    }

    private final FragmentActivity getMActivity() {
        if (isActive()) {
            return this.activityWeakRef.get();
        }
        return null;
    }

    public void applyStyleFilter(@dza String str, @dza Bitmap bitmap, @dza gm6<? super StyleFilterResult, u1h> gm6Var) {
        t08.checkNotNullParameter(str, "cubePath");
        t08.checkNotNullParameter(bitmap, "originBitmap");
        t08.checkNotNullParameter(gm6Var, "block");
        FragmentActivity mActivity = getMActivity();
        if (mActivity == null) {
            gm6Var.invoke(new StyleFilterResult(-1, "The activity has been destroyed.", null, 0L, null, 28, null));
            return;
        }
        if (styleFilter == null) {
            Log.e("xtest", "调用applyStyleFilter初始化");
            styleFilter = new WQStyleFilter(mActivity, "lut", false);
        }
        try {
            of1.launch$default(ks8.getLifecycleScope(mActivity), null, null, new StyleFilterUtil$applyStyleFilter$1$1(bitmap, str, gm6Var, null), 3, null);
        } catch (Exception e) {
            e.printStackTrace();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            gm6Var.invoke(new StyleFilterResult(-1, message, null, 0L, null, 28, null));
        }
    }

    public void applyWaterMask(@dza String str, @dza String str2, @dza WQStyleFilter.WatermarkPosition watermarkPosition, int i, float f, @dza gm6<? super StyleFilterResult, u1h> gm6Var) {
        t08.checkNotNullParameter(str, "inputImagePath");
        t08.checkNotNullParameter(str2, "watermarkImagePath");
        t08.checkNotNullParameter(watermarkPosition, com.eyevue.glassapp.view.photo.a.r);
        t08.checkNotNullParameter(gm6Var, "block");
        FragmentActivity mActivity = getMActivity();
        if (mActivity == null) {
            gm6Var.invoke(new StyleFilterResult(-1, "The activity has been destroyed.", null, 0L, null, 28, null));
            return;
        }
        if (styleFilter == null) {
            Log.e("xtest", "调用applyStyleFilter初始化");
            styleFilter = new WQStyleFilter(mActivity, "lut", false);
        }
        try {
            of1.launch$default(ks8.getLifecycleScope(mActivity), null, null, new StyleFilterUtil$applyWaterMask$1$1(str, mActivity, str2, watermarkPosition, i, f, gm6Var, null), 3, null);
        } catch (Exception e) {
            e.printStackTrace();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            gm6Var.invoke(new StyleFilterResult(-1, message, null, 0L, null, 28, null));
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

    public void preloadAllLutFiles() {
        FragmentActivity mActivity = getMActivity();
        if (mActivity == null || styleFilter != null) {
            return;
        }
        Log.e("xtest", "调用preloadAllLutFiles初始化");
        styleFilter = new WQStyleFilter(mActivity, "lut", true);
    }

    public final void release() {
        this.isDestroyed = true;
        this.activityWeakRef.clear();
    }

    private StyleFilterUtil(FragmentActivity fragmentActivity) {
        this.activityWeakRef = new WeakReference<>(fragmentActivity);
    }

    @ddf(parameters = 0)
    public static final class StyleFilterResult {
        public static final int $stable = 8;

        @k1b
        private final Bitmap bitmap;
        private final long duration;
        private final int errorCode;

        @dza
        private final String errorMsg;

        @dza
        private final String outputPath;

        public StyleFilterResult(int i, @dza String str, @k1b Bitmap bitmap, long j, @dza String str2) {
            t08.checkNotNullParameter(str, "errorMsg");
            t08.checkNotNullParameter(str2, "outputPath");
            this.errorCode = i;
            this.errorMsg = str;
            this.bitmap = bitmap;
            this.duration = j;
            this.outputPath = str2;
        }

        public static /* synthetic */ StyleFilterResult copy$default(StyleFilterResult styleFilterResult, int i, String str, Bitmap bitmap, long j, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = styleFilterResult.errorCode;
            }
            if ((i2 & 2) != 0) {
                str = styleFilterResult.errorMsg;
            }
            String str3 = str;
            if ((i2 & 4) != 0) {
                bitmap = styleFilterResult.bitmap;
            }
            Bitmap bitmap2 = bitmap;
            if ((i2 & 8) != 0) {
                j = styleFilterResult.duration;
            }
            long j2 = j;
            if ((i2 & 16) != 0) {
                str2 = styleFilterResult.outputPath;
            }
            return styleFilterResult.copy(i, str3, bitmap2, j2, str2);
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
        public final String component5() {
            return this.outputPath;
        }

        @dza
        public final StyleFilterResult copy(int i, @dza String str, @k1b Bitmap bitmap, long j, @dza String str2) {
            t08.checkNotNullParameter(str, "errorMsg");
            t08.checkNotNullParameter(str2, "outputPath");
            return new StyleFilterResult(i, str, bitmap, j, str2);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StyleFilterResult)) {
                return false;
            }
            StyleFilterResult styleFilterResult = (StyleFilterResult) obj;
            return this.errorCode == styleFilterResult.errorCode && t08.areEqual(this.errorMsg, styleFilterResult.errorMsg) && t08.areEqual(this.bitmap, styleFilterResult.bitmap) && this.duration == styleFilterResult.duration && t08.areEqual(this.outputPath, styleFilterResult.outputPath);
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

        @dza
        public final String getOutputPath() {
            return this.outputPath;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.errorCode) * 31) + this.errorMsg.hashCode()) * 31;
            Bitmap bitmap = this.bitmap;
            return ((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Long.hashCode(this.duration)) * 31) + this.outputPath.hashCode();
        }

        @dza
        public String toString() {
            return "StyleFilterResult(errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ", bitmap=" + this.bitmap + ", duration=" + this.duration + ", outputPath=" + this.outputPath + ')';
        }

        public /* synthetic */ StyleFilterResult(int i, String str, Bitmap bitmap, long j, String str2, int i2, oo3 oo3Var) {
            this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : bitmap, (i2 & 8) != 0 ? 0L : j, (i2 & 16) == 0 ? str2 : "");
        }
    }
}
