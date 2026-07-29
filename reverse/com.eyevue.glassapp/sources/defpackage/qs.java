package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidFontLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontLoader.android.kt\nandroidx/compose/ui/text/font/AndroidFontLoader_androidKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,86:1\n314#2,11:87\n*S KotlinDebug\n*F\n+ 1 AndroidFontLoader.android.kt\nandroidx/compose/ui/text/font/AndroidFontLoader_androidKt\n*L\n72#1:87,11\n*E\n"})
public final class qs {

    public static final class a extends vod.f {
        public final /* synthetic */ ko1<Typeface> a;
        public final /* synthetic */ ynd b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ko1<? super Typeface> ko1Var, ynd yndVar) {
            this.a = ko1Var;
            this.b = yndVar;
        }

        @Override // vod.f
        /* JADX INFO: renamed from: onFontRetrievalFailed */
        public void lambda$callbackFailAsync$1(int i) {
            this.a.cancel(new IllegalStateException("Unable to load font " + this.b + " (reason=" + i + ')'));
        }

        @Override // vod.f
        /* JADX INFO: renamed from: onFontRetrieved */
        public void lambda$callbackSuccessAsync$0(@dza Typeface typeface) {
            ko1<Typeface> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(typeface));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface load(ynd yndVar, Context context) {
        Typeface font = vod.getFont(context, yndVar.getResId());
        t08.checkNotNull(font);
        return font;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object loadAsync(ynd yndVar, Context context, uy2<? super Typeface> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        vod.getFont(context, yndVar.getResId(), new a(mo1Var, yndVar), null);
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }
}
