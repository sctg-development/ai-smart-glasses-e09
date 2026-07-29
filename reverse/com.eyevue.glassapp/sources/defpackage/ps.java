package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidFontLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontLoader.android.kt\nandroidx/compose/ui/text/font/AndroidFontLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
public final class ps implements wfc {
    public static final int c = 8;
    public final Context a;

    @k1b
    public final Object b;

    @si3(c = "androidx.compose.ui.text.font.AndroidFontLoader", f = "AndroidFontLoader.android.kt", i = {1, 1}, l = {57, 58}, m = "awaitLoad", n = {"this", w9a.q}, s = {"L$0", "L$1"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return ps.this.awaitLoad(null, this);
        }
    }

    public ps(@dza Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.wfc
    @k1b
    public Object awaitLoad(@dza fc6 fc6Var, @dza uy2<? super Typeface> uy2Var) {
        a aVar;
        ps psVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object objLoadAsync = aVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 != 0) {
            if (i2 == 1) {
                opd.throwOnFailure(objLoadAsync);
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fc6Var = (fc6) aVar.b;
            psVar = (ps) aVar.a;
            opd.throwOnFailure(objLoadAsync);
            return ehc.setFontVariationSettings((Typeface) objLoadAsync, ((ynd) fc6Var).getVariationSettings(), psVar.a);
        }
        opd.throwOnFailure(objLoadAsync);
        if (fc6Var instanceof ms) {
            ms msVar = (ms) fc6Var;
            ms.a typefaceLoader = msVar.getTypefaceLoader();
            Context context = this.a;
            aVar.e = 1;
            objLoadAsync = typefaceLoader.awaitLoad(context, msVar, aVar);
            return objLoadAsync == coroutine_suspended ? coroutine_suspended : objLoadAsync;
        }
        if (!(fc6Var instanceof ynd)) {
            throw new IllegalArgumentException("Unknown font type: " + fc6Var);
        }
        Context context2 = this.a;
        aVar.a = this;
        aVar.b = fc6Var;
        aVar.e = 2;
        objLoadAsync = qs.loadAsync((ynd) fc6Var, context2, aVar);
        if (objLoadAsync == coroutine_suspended) {
            return coroutine_suspended;
        }
        psVar = this;
        return ehc.setFontVariationSettings((Typeface) objLoadAsync, ((ynd) fc6Var).getVariationSettings(), psVar.a);
    }

    @Override // defpackage.wfc
    @k1b
    public Object getCacheKey() {
        return this.b;
    }

    @Override // defpackage.wfc
    @k1b
    public Typeface loadBlocking(@dza fc6 fc6Var) {
        Object objM3125constructorimpl;
        Typeface typefaceLoad;
        if (fc6Var instanceof ms) {
            ms msVar = (ms) fc6Var;
            return msVar.getTypefaceLoader().loadBlocking(this.a, msVar);
        }
        if (!(fc6Var instanceof ynd)) {
            return null;
        }
        int iMo1789getLoadingStrategyPKNRLFQ = fc6Var.mo1789getLoadingStrategyPKNRLFQ();
        wc6.a aVar = wc6.b;
        if (wc6.m5017equalsimpl0(iMo1789getLoadingStrategyPKNRLFQ, aVar.m5022getBlockingPKNRLFQ())) {
            typefaceLoad = qs.load((ynd) fc6Var, this.a);
        } else {
            if (!wc6.m5017equalsimpl0(iMo1789getLoadingStrategyPKNRLFQ, aVar.m5023getOptionalLocalPKNRLFQ())) {
                if (wc6.m5017equalsimpl0(iMo1789getLoadingStrategyPKNRLFQ, aVar.m5021getAsyncPKNRLFQ())) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) wc6.m5019toStringimpl(fc6Var.mo1789getLoadingStrategyPKNRLFQ())));
            }
            try {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(qs.load((ynd) fc6Var, this.a));
            } catch (Throwable th) {
                lpd.a aVar3 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            typefaceLoad = (Typeface) (lpd.m3131isFailureimpl(objM3125constructorimpl) ? null : objM3125constructorimpl);
        }
        return ehc.setFontVariationSettings(typefaceLoad, ((ynd) fc6Var).getVariationSettings(), this.a);
    }
}
