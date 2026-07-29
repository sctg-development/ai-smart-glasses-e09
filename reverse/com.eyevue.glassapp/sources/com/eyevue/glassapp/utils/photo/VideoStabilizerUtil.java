package com.eyevue.glassapp.utils.photo;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import cn.watchfun.videostabilizer.WQVideoStabilizer;
import com.eyevue.glassapp.utils.photo.VideoStabilizerUtil;
import defpackage.ax4;
import defpackage.ddf;
import defpackage.dza;
import defpackage.g84;
import defpackage.gb8;
import defpackage.gdd;
import defpackage.gm6;
import defpackage.js8;
import defpackage.k1b;
import defpackage.ks8;
import defpackage.nj5;
import defpackage.of1;
import defpackage.oo3;
import defpackage.s68;
import defpackage.t08;
import defpackage.u1h;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public final class VideoStabilizerUtil implements n {
    public static final int CODE_FAILED = -1;
    public static final int CODE_SUCCESS = 0;

    @dza
    private final WeakReference<FragmentActivity> activityWeakRef;
    private boolean isDestroyed;

    @k1b
    private s68 mJob;

    @k1b
    private WQVideoStabilizer videoStabilizer;

    @dza
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @dza
        public final VideoStabilizerUtil init(@dza FragmentActivity fragmentActivity) {
            t08.checkNotNullParameter(fragmentActivity, "activity");
            VideoStabilizerUtil videoStabilizerUtil = new VideoStabilizerUtil(fragmentActivity, null);
            fragmentActivity.getLifecycle().addObserver(videoStabilizerUtil);
            return videoStabilizerUtil;
        }

        private Companion() {
        }
    }

    @ddf(parameters = 1)
    public static final class VideoStabilizerProgress {
        public static final int $stable = 0;
        private final int currentFrame;

        @dza
        private final String message;
        private final float progress;
        private final int stage;
        private final int totalFrame;

        public VideoStabilizerProgress(int i, int i2, int i3, float f, @dza String str) {
            t08.checkNotNullParameter(str, ax4.h);
            this.stage = i;
            this.currentFrame = i2;
            this.totalFrame = i3;
            this.progress = f;
            this.message = str;
        }

        public static /* synthetic */ VideoStabilizerProgress copy$default(VideoStabilizerProgress videoStabilizerProgress, int i, int i2, int i3, float f, String str, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = videoStabilizerProgress.stage;
            }
            if ((i4 & 2) != 0) {
                i2 = videoStabilizerProgress.currentFrame;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                i3 = videoStabilizerProgress.totalFrame;
            }
            int i6 = i3;
            if ((i4 & 8) != 0) {
                f = videoStabilizerProgress.progress;
            }
            float f2 = f;
            if ((i4 & 16) != 0) {
                str = videoStabilizerProgress.message;
            }
            return videoStabilizerProgress.copy(i, i5, i6, f2, str);
        }

        public final int component1() {
            return this.stage;
        }

        public final int component2() {
            return this.currentFrame;
        }

        public final int component3() {
            return this.totalFrame;
        }

        public final float component4() {
            return this.progress;
        }

        @dza
        public final String component5() {
            return this.message;
        }

        @dza
        public final VideoStabilizerProgress copy(int i, int i2, int i3, float f, @dza String str) {
            t08.checkNotNullParameter(str, ax4.h);
            return new VideoStabilizerProgress(i, i2, i3, f, str);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoStabilizerProgress)) {
                return false;
            }
            VideoStabilizerProgress videoStabilizerProgress = (VideoStabilizerProgress) obj;
            return this.stage == videoStabilizerProgress.stage && this.currentFrame == videoStabilizerProgress.currentFrame && this.totalFrame == videoStabilizerProgress.totalFrame && Float.compare(this.progress, videoStabilizerProgress.progress) == 0 && t08.areEqual(this.message, videoStabilizerProgress.message);
        }

        public final int getCurrentFrame() {
            return this.currentFrame;
        }

        @dza
        public final String getMessage() {
            return this.message;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final int getStage() {
            return this.stage;
        }

        public final int getTotalFrame() {
            return this.totalFrame;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.stage) * 31) + Integer.hashCode(this.currentFrame)) * 31) + Integer.hashCode(this.totalFrame)) * 31) + Float.hashCode(this.progress)) * 31) + this.message.hashCode();
        }

        @dza
        public String toString() {
            return "VideoStabilizerProgress(stage=" + this.stage + ", currentFrame=" + this.currentFrame + ", totalFrame=" + this.totalFrame + ", progress=" + this.progress + ", message=" + this.message + ')';
        }
    }

    public /* synthetic */ VideoStabilizerUtil(FragmentActivity fragmentActivity, oo3 oo3Var) {
        this(fragmentActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyVideoStabilizer$lambda$1$lambda$0(gm6 gm6Var, int i, int i2, int i3, float f, String str) {
        t08.checkNotNull(str);
        gm6Var.invoke(new VideoStabilizerProgress(i, i2, i3, f, str));
    }

    private final FragmentActivity getMActivity() {
        if (isActive()) {
            return this.activityWeakRef.get();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public final void applyVideoStabilizer(@dza File file, @dza final gm6<? super VideoStabilizerProgress, u1h> gm6Var, @dza gm6<? super VideoStabilizerResult, u1h> gm6Var2) {
        String absolutePath;
        t08.checkNotNullParameter(file, "originVideoFile");
        t08.checkNotNullParameter(gm6Var, "progressCallBack");
        t08.checkNotNullParameter(gm6Var2, "stabilizerResult");
        gdd.h hVar = new gdd.h();
        FragmentActivity mActivity = getMActivity();
        if (mActivity == null) {
            File file2 = (File) hVar.a;
            if (file2 != null) {
                file2.delete();
            }
            gm6Var2.invoke(new VideoStabilizerResult(-1, "The activity has been destroyed.", null, null, 0L, 28, null));
            return;
        }
        File file3 = new File(mActivity.getFilesDir(), "media/" + nj5.getNameWithoutExtension(file) + "_filter." + nj5.getExtension(file));
        try {
            if (this.videoStabilizer == null) {
                this.videoStabilizer = new WQVideoStabilizer(mActivity);
            }
            WQVideoStabilizer wQVideoStabilizer = this.videoStabilizer;
            if (wQVideoStabilizer != null) {
                wQVideoStabilizer.setProgressCallback(new WQVideoStabilizer.ProgressCallback() { // from class: jfh
                    @Override // cn.watchfun.videostabilizer.WQVideoStabilizer.ProgressCallback
                    public final void onProgress(int i, int i2, int i3, float f, String str) {
                        VideoStabilizerUtil.applyVideoStabilizer$lambda$1$lambda$0(gm6Var, i, i2, i3, f, str);
                    }
                });
            }
            this.mJob = of1.launch$default(ks8.getLifecycleScope(mActivity), g84.getIO(), null, new VideoStabilizerUtil$applyVideoStabilizer$1$2(mActivity, hVar, file, this, gm6Var2, file3, null), 2, null);
        } catch (Exception e) {
            e.printStackTrace();
            File file4 = (File) hVar.a;
            if (file4 != null) {
                file4.delete();
            }
            File file5 = (File) hVar.a;
            String str = (file5 == null || (absolutePath = file5.getAbsolutePath()) == null) ? "" : absolutePath;
            String message = e.getMessage();
            gm6Var2.invoke(new VideoStabilizerResult(-1, message == null ? "" : message, str, null, 0L, 24, null));
        }
    }

    public final void cancelRun() {
        WQVideoStabilizer wQVideoStabilizer = this.videoStabilizer;
        if (wQVideoStabilizer != null) {
            wQVideoStabilizer.destroy();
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
        WQVideoStabilizer wQVideoStabilizer = this.videoStabilizer;
        if (wQVideoStabilizer != null) {
            wQVideoStabilizer.destroy();
        }
        s68 s68Var = this.mJob;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        this.activityWeakRef.clear();
    }

    private VideoStabilizerUtil(FragmentActivity fragmentActivity) {
        this.activityWeakRef = new WeakReference<>(fragmentActivity);
    }

    @ddf(parameters = 1)
    public static final class VideoStabilizerResult {
        public static final int $stable = 0;

        @dza
        private final String comparisonFilePath;
        private final long duration;
        private final int errorCode;

        @dza
        private final String errorMsg;

        @dza
        private final String stabilizerVideoPath;

        public VideoStabilizerResult(int i, @dza String str, @dza String str2, @dza String str3, long j) {
            t08.checkNotNullParameter(str, "errorMsg");
            t08.checkNotNullParameter(str2, "stabilizerVideoPath");
            t08.checkNotNullParameter(str3, "comparisonFilePath");
            this.errorCode = i;
            this.errorMsg = str;
            this.stabilizerVideoPath = str2;
            this.comparisonFilePath = str3;
            this.duration = j;
        }

        public static /* synthetic */ VideoStabilizerResult copy$default(VideoStabilizerResult videoStabilizerResult, int i, String str, String str2, String str3, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = videoStabilizerResult.errorCode;
            }
            if ((i2 & 2) != 0) {
                str = videoStabilizerResult.errorMsg;
            }
            String str4 = str;
            if ((i2 & 4) != 0) {
                str2 = videoStabilizerResult.stabilizerVideoPath;
            }
            String str5 = str2;
            if ((i2 & 8) != 0) {
                str3 = videoStabilizerResult.comparisonFilePath;
            }
            String str6 = str3;
            if ((i2 & 16) != 0) {
                j = videoStabilizerResult.duration;
            }
            return videoStabilizerResult.copy(i, str4, str5, str6, j);
        }

        public final int component1() {
            return this.errorCode;
        }

        @dza
        public final String component2() {
            return this.errorMsg;
        }

        @dza
        public final String component3() {
            return this.stabilizerVideoPath;
        }

        @dza
        public final String component4() {
            return this.comparisonFilePath;
        }

        public final long component5() {
            return this.duration;
        }

        @dza
        public final VideoStabilizerResult copy(int i, @dza String str, @dza String str2, @dza String str3, long j) {
            t08.checkNotNullParameter(str, "errorMsg");
            t08.checkNotNullParameter(str2, "stabilizerVideoPath");
            t08.checkNotNullParameter(str3, "comparisonFilePath");
            return new VideoStabilizerResult(i, str, str2, str3, j);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoStabilizerResult)) {
                return false;
            }
            VideoStabilizerResult videoStabilizerResult = (VideoStabilizerResult) obj;
            return this.errorCode == videoStabilizerResult.errorCode && t08.areEqual(this.errorMsg, videoStabilizerResult.errorMsg) && t08.areEqual(this.stabilizerVideoPath, videoStabilizerResult.stabilizerVideoPath) && t08.areEqual(this.comparisonFilePath, videoStabilizerResult.comparisonFilePath) && this.duration == videoStabilizerResult.duration;
        }

        @dza
        public final String getComparisonFilePath() {
            return this.comparisonFilePath;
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
        public final String getStabilizerVideoPath() {
            return this.stabilizerVideoPath;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.errorCode) * 31) + this.errorMsg.hashCode()) * 31) + this.stabilizerVideoPath.hashCode()) * 31) + this.comparisonFilePath.hashCode()) * 31) + Long.hashCode(this.duration);
        }

        @dza
        public String toString() {
            return "VideoStabilizerResult(errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ", stabilizerVideoPath=" + this.stabilizerVideoPath + ", comparisonFilePath=" + this.comparisonFilePath + ", duration=" + this.duration + ')';
        }

        public /* synthetic */ VideoStabilizerResult(int i, String str, String str2, String str3, long j, int i2, oo3 oo3Var) {
            this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) == 0 ? str3 : "", (i2 & 16) != 0 ? 0L : j);
        }
    }
}
