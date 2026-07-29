package com.eyevue.glassapp.utils.photo;

import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import defpackage.g13;
import defpackage.g84;
import defpackage.gm6;
import defpackage.hj7;
import defpackage.mf1;
import defpackage.opd;
import defpackage.r13;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
@si3(c = "com.eyevue.glassapp.utils.photo.ImageUpScaleUtil$applyImageUpScale$1$1", f = "ImageUpScaleUtil.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
public final class ImageUpScaleUtil$applyImageUpScale$1$1 extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ gm6<ImageUpScaleUtil.ImageUpScaleResult, u1h> $block;
    final /* synthetic */ hj7.b $delegate;
    final /* synthetic */ Bitmap $originBitmap;
    final /* synthetic */ gm6<Float, u1h> $progressCallback;
    final /* synthetic */ boolean $resizeAfterUpscale;
    final /* synthetic */ float $resizePercent;
    final /* synthetic */ boolean $saveAfterUpscaled;
    int label;
    final /* synthetic */ ImageUpScaleUtil this$0;

    /* JADX INFO: renamed from: com.eyevue.glassapp.utils.photo.ImageUpScaleUtil$applyImageUpScale$1$1$1, reason: invalid class name */
    @si3(c = "com.eyevue.glassapp.utils.photo.ImageUpScaleUtil$applyImageUpScale$1$1$1", f = "ImageUpScaleUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ gm6<ImageUpScaleUtil.ImageUpScaleResult, u1h> $block;
        final /* synthetic */ hj7.b $delegate;
        final /* synthetic */ Bitmap $originBitmap;
        final /* synthetic */ gm6<Float, u1h> $progressCallback;
        final /* synthetic */ boolean $resizeAfterUpscale;
        final /* synthetic */ float $resizePercent;
        final /* synthetic */ boolean $saveAfterUpscaled;
        final /* synthetic */ long $startTime;
        int label;
        final /* synthetic */ ImageUpScaleUtil this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(ImageUpScaleUtil imageUpScaleUtil, hj7.b bVar, FragmentActivity fragmentActivity, Bitmap bitmap, boolean z, float f, boolean z2, gm6<? super Float, u1h> gm6Var, long j, gm6<? super ImageUpScaleUtil.ImageUpScaleResult, u1h> gm6Var2, uy2<? super AnonymousClass1> uy2Var) {
            super(2, uy2Var);
            this.this$0 = imageUpScaleUtil;
            this.$delegate = bVar;
            this.$activity = fragmentActivity;
            this.$originBitmap = bitmap;
            this.$saveAfterUpscaled = z;
            this.$resizePercent = f;
            this.$resizeAfterUpscale = z2;
            this.$progressCallback = gm6Var;
            this.$startTime = j;
            this.$block = gm6Var2;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new AnonymousClass1(this.this$0, this.$delegate, this.$activity, this.$originBitmap, this.$saveAfterUpscaled, this.$resizePercent, this.$resizeAfterUpscale, this.$progressCallback, this.$startTime, this.$block, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((AnonymousClass1) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            System.currentTimeMillis();
            if (this.this$0.initializedDelegate != null && this.this$0.initializedDelegate != this.$delegate) {
                hj7 hj7Var = this.this$0.imageUpscaler;
                if (hj7Var != null) {
                    hj7Var.cleanup();
                }
                this.this$0.imageUpscaler = new hj7(this.$activity);
                this.this$0.initializedDelegate = null;
            }
            hj7.b bVar = this.$delegate;
            hj7 hj7Var2 = this.this$0.imageUpscaler;
            boolean zInitializeBlocking = hj7Var2 != null ? hj7Var2.initializeBlocking(null, bVar) : false;
            if (!zInitializeBlocking && this.$delegate == hj7.b.QNN) {
                hj7 hj7Var3 = this.this$0.imageUpscaler;
                if (hj7Var3 != null) {
                    hj7Var3.cleanup();
                }
                this.this$0.imageUpscaler = new hj7(this.$activity);
                bVar = hj7.b.AUTO;
                hj7 hj7Var4 = this.this$0.imageUpscaler;
                zInitializeBlocking = hj7Var4 != null ? hj7Var4.initializeBlocking(null, bVar) : false;
            }
            if (zInitializeBlocking) {
                this.this$0.initializedDelegate = bVar;
            }
            System.currentTimeMillis();
            if (zInitializeBlocking) {
                System.currentTimeMillis();
                hj7 hj7Var5 = this.this$0.imageUpscaler;
                t08.checkNotNull(hj7Var5);
                hj7.c cVarUpscaleBitmapBlocking = hj7Var5.upscaleBitmapBlocking(this.$originBitmap, this.$saveAfterUpscaled, this.$resizePercent, this.$resizeAfterUpscale, this.$progressCallback);
                System.currentTimeMillis();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
                if (!cVarUpscaleBitmapBlocking.getSuccess()) {
                    gm6<ImageUpScaleUtil.ImageUpScaleResult, u1h> gm6Var = this.$block;
                    String errorMessage = cVarUpscaleBitmapBlocking.getErrorMessage();
                    if (errorMessage == null) {
                        errorMessage = "";
                    }
                    gm6Var.invoke(new ImageUpScaleUtil.ImageUpScaleResult(-1, errorMessage, null, jCurrentTimeMillis, 4, null));
                } else if (cVarUpscaleBitmapBlocking.getOutputBitmap() != null) {
                    this.$block.invoke(new ImageUpScaleUtil.ImageUpScaleResult(0, null, cVarUpscaleBitmapBlocking.getOutputBitmap(), jCurrentTimeMillis, 2, null));
                } else {
                    this.$block.invoke(new ImageUpScaleUtil.ImageUpScaleResult(-1, "unknown error", null, jCurrentTimeMillis, 4, null));
                }
            } else {
                this.$block.invoke(new ImageUpScaleUtil.ImageUpScaleResult(-1, "image upscale sdk init fail", null, 0L, 12, null));
            }
            return u1h.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImageUpScaleUtil$applyImageUpScale$1$1(ImageUpScaleUtil imageUpScaleUtil, hj7.b bVar, FragmentActivity fragmentActivity, Bitmap bitmap, boolean z, float f, boolean z2, gm6<? super Float, u1h> gm6Var, gm6<? super ImageUpScaleUtil.ImageUpScaleResult, u1h> gm6Var2, uy2<? super ImageUpScaleUtil$applyImageUpScale$1$1> uy2Var) {
        super(2, uy2Var);
        this.this$0 = imageUpScaleUtil;
        this.$delegate = bVar;
        this.$activity = fragmentActivity;
        this.$originBitmap = bitmap;
        this.$saveAfterUpscaled = z;
        this.$resizePercent = f;
        this.$resizeAfterUpscale = z2;
        this.$progressCallback = gm6Var;
        this.$block = gm6Var2;
    }

    @Override // defpackage.wo0
    public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
        return new ImageUpScaleUtil$applyImageUpScale$1$1(this.this$0, this.$delegate, this.$activity, this.$originBitmap, this.$saveAfterUpscaled, this.$resizePercent, this.$resizeAfterUpscale, this.$progressCallback, this.$block, uy2Var);
    }

    @Override // defpackage.wm6
    public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
        return ((ImageUpScaleUtil$applyImageUpScale$1$1) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            opd.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            g13 io2 = g84.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$delegate, this.$activity, this.$originBitmap, this.$saveAfterUpscaled, this.$resizePercent, this.$resizeAfterUpscale, this.$progressCallback, jCurrentTimeMillis, this.$block, null);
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
