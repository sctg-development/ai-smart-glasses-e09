package com.eyevue.glassapp.utils.photo;

import android.graphics.Bitmap;
import cn.watchfun.stylefilter.WQStyleFilter;
import defpackage.g13;
import defpackage.g84;
import defpackage.gm6;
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
@si3(c = "com.eyevue.glassapp.utils.photo.StyleFilterUtil$applyStyleFilter$1$1", f = "StyleFilterUtil.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
public final class StyleFilterUtil$applyStyleFilter$1$1 extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
    final /* synthetic */ gm6<StyleFilterUtil.StyleFilterResult, u1h> $block;
    final /* synthetic */ String $cubePath;
    final /* synthetic */ Bitmap $originBitmap;
    int label;

    /* JADX INFO: renamed from: com.eyevue.glassapp.utils.photo.StyleFilterUtil$applyStyleFilter$1$1$1, reason: invalid class name */
    @si3(c = "com.eyevue.glassapp.utils.photo.StyleFilterUtil$applyStyleFilter$1$1$1", f = "StyleFilterUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        final /* synthetic */ gm6<StyleFilterUtil.StyleFilterResult, u1h> $block;
        final /* synthetic */ String $cubePath;
        final /* synthetic */ Bitmap $originBitmap;
        final /* synthetic */ long $startTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Bitmap bitmap, String str, long j, gm6<? super StyleFilterUtil.StyleFilterResult, u1h> gm6Var, uy2<? super AnonymousClass1> uy2Var) {
            super(2, uy2Var);
            this.$originBitmap = bitmap;
            this.$cubePath = str;
            this.$startTime = j;
            this.$block = gm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new AnonymousClass1(this.$originBitmap, this.$cubePath, this.$startTime, this.$block, uy2Var);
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
            WQStyleFilter styleFilter = StyleFilterUtil.Companion.getStyleFilter();
            t08.checkNotNull(styleFilter);
            WQStyleFilter.FilterResult filterResultApplyStyleFilterFromBitmap = styleFilter.applyStyleFilterFromBitmap(this.$originBitmap, this.$cubePath, null, true);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
            if (!filterResultApplyStyleFilterFromBitmap.getSuccess()) {
                gm6<StyleFilterUtil.StyleFilterResult, u1h> gm6Var = this.$block;
                String errorMessage = filterResultApplyStyleFilterFromBitmap.getErrorMessage();
                if (errorMessage == null) {
                    errorMessage = "";
                }
                gm6Var.invoke(new StyleFilterUtil.StyleFilterResult(-1, errorMessage, null, jCurrentTimeMillis, null, 20, null));
            } else if (filterResultApplyStyleFilterFromBitmap.getOutputBitmap() != null) {
                this.$block.invoke(new StyleFilterUtil.StyleFilterResult(0, null, filterResultApplyStyleFilterFromBitmap.getOutputBitmap(), jCurrentTimeMillis, null, 18, null));
            } else {
                this.$block.invoke(new StyleFilterUtil.StyleFilterResult(-1, "unknown error", null, jCurrentTimeMillis, null, 20, null));
            }
            return u1h.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StyleFilterUtil$applyStyleFilter$1$1(Bitmap bitmap, String str, gm6<? super StyleFilterUtil.StyleFilterResult, u1h> gm6Var, uy2<? super StyleFilterUtil$applyStyleFilter$1$1> uy2Var) {
        super(2, uy2Var);
        this.$originBitmap = bitmap;
        this.$cubePath = str;
        this.$block = gm6Var;
    }

    @Override // defpackage.wo0
    public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
        return new StyleFilterUtil$applyStyleFilter$1$1(this.$originBitmap, this.$cubePath, this.$block, uy2Var);
    }

    @Override // defpackage.wm6
    public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
        return ((StyleFilterUtil$applyStyleFilter$1$1) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            opd.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            g13 io2 = g84.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$originBitmap, this.$cubePath, jCurrentTimeMillis, this.$block, null);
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
