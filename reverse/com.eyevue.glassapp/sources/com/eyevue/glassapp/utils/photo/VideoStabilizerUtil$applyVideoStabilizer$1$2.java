package com.eyevue.glassapp.utils.photo;

import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import cn.watchfun.videostabilizer.WQVideoStabilizer;
import defpackage.dn4;
import defpackage.gdd;
import defpackage.gm6;
import defpackage.nj5;
import defpackage.opd;
import defpackage.r13;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@si3(c = "com.eyevue.glassapp.utils.photo.VideoStabilizerUtil$applyVideoStabilizer$1$2", f = "VideoStabilizerUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class VideoStabilizerUtil$applyVideoStabilizer$1$2 extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ File $finalOutputFile;
    final /* synthetic */ File $originVideoFile;
    final /* synthetic */ gdd.h<File> $outputFile;
    final /* synthetic */ gm6<VideoStabilizerUtil.VideoStabilizerResult, u1h> $stabilizerResult;
    int label;
    final /* synthetic */ VideoStabilizerUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoStabilizerUtil$applyVideoStabilizer$1$2(FragmentActivity fragmentActivity, gdd.h<File> hVar, File file, VideoStabilizerUtil videoStabilizerUtil, gm6<? super VideoStabilizerUtil.VideoStabilizerResult, u1h> gm6Var, File file2, uy2<? super VideoStabilizerUtil$applyVideoStabilizer$1$2> uy2Var) {
        super(2, uy2Var);
        this.$activity = fragmentActivity;
        this.$outputFile = hVar;
        this.$originVideoFile = file;
        this.this$0 = videoStabilizerUtil;
        this.$stabilizerResult = gm6Var;
        this.$finalOutputFile = file2;
    }

    @Override // defpackage.wo0
    public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
        return new VideoStabilizerUtil$applyVideoStabilizer$1$2(this.$activity, this.$outputFile, this.$originVideoFile, this.this$0, this.$stabilizerResult, this.$finalOutputFile, uy2Var);
    }

    @Override // defpackage.wm6
    public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
        return ((VideoStabilizerUtil$applyVideoStabilizer$1$2) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.io.File] */
    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) throws IOException {
        w08.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        opd.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        File file = new File(this.$activity.getFilesDir(), "stabilized_videos");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.$outputFile.a = new File(file, nj5.getNameWithoutExtension(this.$originVideoFile) + "_stabilized_" + str + ".mp4");
        new File(file, nj5.getNameWithoutExtension(this.$originVideoFile) + "_vs_stabilized_" + str + ".mkv");
        Log.e("xtest", "本次视频防抖的原始视频：" + this.$originVideoFile.getAbsolutePath() + ",输出视频路径：" + this.$outputFile.a.getAbsolutePath());
        WQVideoStabilizer wQVideoStabilizer = this.this$0.videoStabilizer;
        t08.checkNotNull(wQVideoStabilizer);
        if (wQVideoStabilizer.stabilizeVideoWithParams(this.$originVideoFile.getAbsolutePath(), this.$outputFile.a.getAbsolutePath(), 10, 15, 10, 32, 2, 0.3f, 0.1f, 0.0f, dn4.l, "keep", 1080, 8)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            Files.copy(this.$outputFile.a.toPath(), this.$finalOutputFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            this.$outputFile.a.delete();
            gm6<VideoStabilizerUtil.VideoStabilizerResult, u1h> gm6Var = this.$stabilizerResult;
            String absolutePath = this.$finalOutputFile.getAbsolutePath();
            t08.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            gm6Var.invoke(new VideoStabilizerUtil.VideoStabilizerResult(0, null, absolutePath, null, jCurrentTimeMillis2, 10, null));
        } else {
            this.$outputFile.a.delete();
            gm6<VideoStabilizerUtil.VideoStabilizerResult, u1h> gm6Var2 = this.$stabilizerResult;
            String absolutePath2 = this.$outputFile.a.getAbsolutePath();
            t08.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            WQVideoStabilizer wQVideoStabilizer2 = this.this$0.videoStabilizer;
            t08.checkNotNull(wQVideoStabilizer2);
            String lastError = wQVideoStabilizer2.getLastError();
            t08.checkNotNullExpressionValue(lastError, "getLastError(...)");
            gm6Var2.invoke(new VideoStabilizerUtil.VideoStabilizerResult(-1, lastError, absolutePath2, null, 0L, 24, null));
        }
        return u1h.a;
    }
}
