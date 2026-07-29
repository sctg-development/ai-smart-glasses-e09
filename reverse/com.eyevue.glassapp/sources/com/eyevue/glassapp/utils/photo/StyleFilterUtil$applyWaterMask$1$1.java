package com.eyevue.glassapp.utils.photo;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import cn.watchfun.stylefilter.WQStyleFilter;
import defpackage.g13;
import defpackage.g84;
import defpackage.gm6;
import defpackage.jo7;
import defpackage.mf1;
import defpackage.nj5;
import defpackage.opd;
import defpackage.r13;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.ulf;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
@si3(c = "com.eyevue.glassapp.utils.photo.StyleFilterUtil$applyWaterMask$1$1", f = "StyleFilterUtil.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
public final class StyleFilterUtil$applyWaterMask$1$1 extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ gm6<StyleFilterUtil.StyleFilterResult, u1h> $block;
    final /* synthetic */ String $inputImagePath;
    final /* synthetic */ int $margin;
    final /* synthetic */ WQStyleFilter.WatermarkPosition $position;
    final /* synthetic */ String $watermarkImagePath;
    final /* synthetic */ float $watermarkScale;
    int label;

    /* JADX INFO: renamed from: com.eyevue.glassapp.utils.photo.StyleFilterUtil$applyWaterMask$1$1$1, reason: invalid class name */
    @si3(c = "com.eyevue.glassapp.utils.photo.StyleFilterUtil$applyWaterMask$1$1$1", f = "StyleFilterUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ gm6<StyleFilterUtil.StyleFilterResult, u1h> $block;
        final /* synthetic */ String $inputImagePath;
        final /* synthetic */ int $margin;
        final /* synthetic */ WQStyleFilter.WatermarkPosition $position;
        final /* synthetic */ long $startTime;
        final /* synthetic */ String $watermarkImagePath;
        final /* synthetic */ float $watermarkScale;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, FragmentActivity fragmentActivity, String str2, WQStyleFilter.WatermarkPosition watermarkPosition, int i, float f, long j, gm6<? super StyleFilterUtil.StyleFilterResult, u1h> gm6Var, uy2<? super AnonymousClass1> uy2Var) {
            super(2, uy2Var);
            this.$inputImagePath = str;
            this.$activity = fragmentActivity;
            this.$watermarkImagePath = str2;
            this.$position = watermarkPosition;
            this.$margin = i;
            this.$watermarkScale = f;
            this.$startTime = j;
            this.$block = gm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new AnonymousClass1(this.$inputImagePath, this.$activity, this.$watermarkImagePath, this.$position, this.$margin, this.$watermarkScale, this.$startTime, this.$block, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((AnonymousClass1) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            String path;
            w08.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            File file = new File(this.$inputImagePath);
            if (ulf.endsWith$default(nj5.getNameWithoutExtension(file), "_filter", false, 2, null)) {
                File cacheDir = this.$activity.getCacheDir();
                StringBuilder sb = new StringBuilder();
                String name = file.getName();
                t08.checkNotNullExpressionValue(name, "getName(...)");
                sb.append(ulf.replace$default(ulf.replace$default(name, jo7.c + nj5.getExtension(file), "", false, 4, (Object) null), "_filter", "", false, 4, (Object) null));
                sb.append("_watermask_filter.");
                sb.append(nj5.getExtension(file));
                path = new File(cacheDir, sb.toString()).getPath();
            } else {
                File cacheDir2 = this.$activity.getCacheDir();
                StringBuilder sb2 = new StringBuilder();
                String name2 = file.getName();
                t08.checkNotNullExpressionValue(name2, "getName(...)");
                sb2.append(ulf.replace$default(name2, jo7.c + nj5.getExtension(file), "", false, 4, (Object) null));
                sb2.append("_watermask.");
                sb2.append(nj5.getExtension(file));
                path = new File(cacheDir2, sb2.toString()).getPath();
            }
            Log.e("xtest", "水印输出路径：" + path);
            WQStyleFilter styleFilter = StyleFilterUtil.Companion.getStyleFilter();
            t08.checkNotNull(styleFilter);
            WQStyleFilter.WatermarkResult watermarkResultAddWatermarkFromFileWithScale = styleFilter.addWatermarkFromFileWithScale(this.$inputImagePath, this.$watermarkImagePath, path, this.$position, this.$margin, this.$watermarkScale, true);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
            if (!watermarkResultAddWatermarkFromFileWithScale.getSuccess()) {
                gm6<StyleFilterUtil.StyleFilterResult, u1h> gm6Var = this.$block;
                String errorMessage = watermarkResultAddWatermarkFromFileWithScale.getErrorMessage();
                if (errorMessage == null) {
                    errorMessage = "";
                }
                gm6Var.invoke(new StyleFilterUtil.StyleFilterResult(-1, errorMessage, null, jCurrentTimeMillis, null, 20, null));
            } else if (watermarkResultAddWatermarkFromFileWithScale.getOutputBitmap() != null) {
                gm6<StyleFilterUtil.StyleFilterResult, u1h> gm6Var2 = this.$block;
                Bitmap outputBitmap = watermarkResultAddWatermarkFromFileWithScale.getOutputBitmap();
                t08.checkNotNull(path);
                gm6Var2.invoke(new StyleFilterUtil.StyleFilterResult(0, null, outputBitmap, jCurrentTimeMillis, path, 2, null));
            } else {
                this.$block.invoke(new StyleFilterUtil.StyleFilterResult(-1, "unknown error", null, jCurrentTimeMillis, null, 20, null));
            }
            return u1h.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StyleFilterUtil$applyWaterMask$1$1(String str, FragmentActivity fragmentActivity, String str2, WQStyleFilter.WatermarkPosition watermarkPosition, int i, float f, gm6<? super StyleFilterUtil.StyleFilterResult, u1h> gm6Var, uy2<? super StyleFilterUtil$applyWaterMask$1$1> uy2Var) {
        super(2, uy2Var);
        this.$inputImagePath = str;
        this.$activity = fragmentActivity;
        this.$watermarkImagePath = str2;
        this.$position = watermarkPosition;
        this.$margin = i;
        this.$watermarkScale = f;
        this.$block = gm6Var;
    }

    @Override // defpackage.wo0
    public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
        return new StyleFilterUtil$applyWaterMask$1$1(this.$inputImagePath, this.$activity, this.$watermarkImagePath, this.$position, this.$margin, this.$watermarkScale, this.$block, uy2Var);
    }

    @Override // defpackage.wm6
    public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
        return ((StyleFilterUtil$applyWaterMask$1$1) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            opd.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            g13 io2 = g84.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$inputImagePath, this.$activity, this.$watermarkImagePath, this.$position, this.$margin, this.$watermarkScale, jCurrentTimeMillis, this.$block, null);
            this.label = 1;
            if (mf1.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        return u1h.a;
    }
}
