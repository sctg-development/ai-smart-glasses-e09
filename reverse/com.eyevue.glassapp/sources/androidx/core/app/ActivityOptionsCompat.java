package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import defpackage.awb;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.smd;

/* JADX INFO: loaded from: classes.dex */
public class ActivityOptionsCompat {
    public static final String EXTRA_USAGE_TIME_REPORT = "android.activity.usage_time";
    public static final String EXTRA_USAGE_TIME_REPORT_PACKAGES = "android.usage_time_packages";

    public static class ActivityOptionsCompatImpl extends ActivityOptionsCompat {
        private final ActivityOptions mActivityOptions;

        public ActivityOptionsCompatImpl(ActivityOptions activityOptions) {
            this.mActivityOptions = activityOptions;
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public Rect getLaunchBounds() {
            return Api24Impl.getLaunchBounds(this.mActivityOptions);
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public void requestUsageTimeReport(@kya PendingIntent pendingIntent) {
            Api23Impl.requestUsageTimeReport(this.mActivityOptions, pendingIntent);
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        @kya
        public ActivityOptionsCompat setLaunchBounds(@l1b Rect rect) {
            return new ActivityOptionsCompatImpl(Api24Impl.setLaunchBounds(this.mActivityOptions, rect));
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public ActivityOptionsCompat setShareIdentityEnabled(boolean z) {
            return Build.VERSION.SDK_INT < 34 ? this : new ActivityOptionsCompatImpl(Api34Impl.setShareIdentityEnabled(this.mActivityOptions, z));
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public Bundle toBundle() {
            return this.mActivityOptions.toBundle();
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public void update(@kya ActivityOptionsCompat activityOptionsCompat) {
            if (activityOptionsCompat instanceof ActivityOptionsCompatImpl) {
                this.mActivityOptions.update(((ActivityOptionsCompatImpl) activityOptionsCompat).mActivityOptions);
            }
        }
    }

    @smd(21)
    public static class Api21Impl {
        private Api21Impl() {
        }

        @la4
        public static ActivityOptions makeSceneTransitionAnimation(Activity activity, View view, String str) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, view, str);
        }

        @la4
        public static ActivityOptions makeTaskLaunchBehind() {
            return ActivityOptions.makeTaskLaunchBehind();
        }

        @SafeVarargs
        @la4
        public static ActivityOptions makeSceneTransitionAnimation(Activity activity, Pair<View, String>... pairArr) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, pairArr);
        }
    }

    @smd(23)
    public static class Api23Impl {
        private Api23Impl() {
        }

        @la4
        public static ActivityOptions makeBasic() {
            return ActivityOptions.makeBasic();
        }

        @la4
        public static ActivityOptions makeClipRevealAnimation(View view, int i, int i2, int i3, int i4) {
            return ActivityOptions.makeClipRevealAnimation(view, i, i2, i3, i4);
        }

        @la4
        public static void requestUsageTimeReport(ActivityOptions activityOptions, PendingIntent pendingIntent) {
            activityOptions.requestUsageTimeReport(pendingIntent);
        }
    }

    @smd(24)
    public static class Api24Impl {
        private Api24Impl() {
        }

        @la4
        public static Rect getLaunchBounds(ActivityOptions activityOptions) {
            return activityOptions.getLaunchBounds();
        }

        @la4
        public static ActivityOptions setLaunchBounds(ActivityOptions activityOptions, Rect rect) {
            return activityOptions.setLaunchBounds(rect);
        }
    }

    @smd(34)
    public static class Api34Impl {
        private Api34Impl() {
        }

        @la4
        public static ActivityOptions setShareIdentityEnabled(ActivityOptions activityOptions, boolean z) {
            return activityOptions.setShareIdentityEnabled(z);
        }
    }

    @kya
    public static ActivityOptionsCompat makeBasic() {
        return new ActivityOptionsCompatImpl(Api23Impl.makeBasic());
    }

    @kya
    public static ActivityOptionsCompat makeClipRevealAnimation(@kya View view, int i, int i2, int i3, int i4) {
        return new ActivityOptionsCompatImpl(Api23Impl.makeClipRevealAnimation(view, i, i2, i3, i4));
    }

    @kya
    public static ActivityOptionsCompat makeCustomAnimation(@kya Context context, int i, int i2) {
        return new ActivityOptionsCompatImpl(ActivityOptions.makeCustomAnimation(context, i, i2));
    }

    @kya
    public static ActivityOptionsCompat makeScaleUpAnimation(@kya View view, int i, int i2, int i3, int i4) {
        return new ActivityOptionsCompatImpl(ActivityOptions.makeScaleUpAnimation(view, i, i2, i3, i4));
    }

    @kya
    public static ActivityOptionsCompat makeSceneTransitionAnimation(@kya Activity activity, @kya View view, @kya String str) {
        return new ActivityOptionsCompatImpl(Api21Impl.makeSceneTransitionAnimation(activity, view, str));
    }

    @kya
    public static ActivityOptionsCompat makeTaskLaunchBehind() {
        return new ActivityOptionsCompatImpl(Api21Impl.makeTaskLaunchBehind());
    }

    @kya
    public static ActivityOptionsCompat makeThumbnailScaleUpAnimation(@kya View view, @kya Bitmap bitmap, int i, int i2) {
        return new ActivityOptionsCompatImpl(ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i, i2));
    }

    @l1b
    public Rect getLaunchBounds() {
        return null;
    }

    public void requestUsageTimeReport(@kya PendingIntent pendingIntent) {
    }

    @kya
    public ActivityOptionsCompat setLaunchBounds(@l1b Rect rect) {
        return this;
    }

    @kya
    public ActivityOptionsCompat setShareIdentityEnabled(boolean z) {
        return this;
    }

    @l1b
    public Bundle toBundle() {
        return null;
    }

    public void update(@kya ActivityOptionsCompat activityOptionsCompat) {
    }

    @kya
    public static ActivityOptionsCompat makeSceneTransitionAnimation(@kya Activity activity, @l1b awb<View, String>... awbVarArr) {
        Pair[] pairArr;
        if (awbVarArr != null) {
            pairArr = new Pair[awbVarArr.length];
            for (int i = 0; i < awbVarArr.length; i++) {
                awb<View, String> awbVar = awbVarArr[i];
                pairArr[i] = Pair.create(awbVar.a, awbVar.b);
            }
        } else {
            pairArr = null;
        }
        return new ActivityOptionsCompatImpl(Api21Impl.makeSceneTransitionAnimation(activity, pairArr));
    }
}
