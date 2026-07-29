package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,94:1\n314#2,11:95\n*S KotlinDebug\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n*L\n81#1:95,11\n*E\n"})
public final class ex2 {

    @p9f({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt$withContextAvailable$2$1\n*L\n1#1,94:1\n*E\n"})
    public static final class a extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ cx2 a;
        public final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(cx2 cx2Var, b bVar) {
            super(1);
            this.a = cx2Var;
            this.b = bVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            this.a.removeOnContextAvailableListener(this.b);
        }
    }

    @p9f({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt$withContextAvailable$2$listener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
    public static final class b implements dlb {
        public final /* synthetic */ ko1<R> a;
        public final /* synthetic */ gm6<Context, R> b;

        public b(ko1<R> ko1Var, gm6<Context, R> gm6Var) {
            this.a = ko1Var;
            this.b = gm6Var;
        }

        @Override // defpackage.dlb
        public void onContextAvailable(@dza Context context) {
            Object objM3125constructorimpl;
            t08.checkNotNullParameter(context, "context");
            uy2 uy2Var = this.a;
            gm6<Context, R> gm6Var = this.b;
            try {
                lpd.a aVar = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(gm6Var.invoke(context));
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            uy2Var.resumeWith(objM3125constructorimpl);
        }
    }

    @k1b
    public static final <R> Object withContextAvailable(@dza cx2 cx2Var, @dza gm6<Context, R> gm6Var, @dza uy2<R> uy2Var) {
        Context contextPeekAvailableContext = cx2Var.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return gm6Var.invoke(contextPeekAvailableContext);
        }
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        b bVar = new b(mo1Var, gm6Var);
        cx2Var.addOnContextAvailableListener(bVar);
        mo1Var.invokeOnCancellation(new a(cx2Var, bVar));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    private static final <R> Object withContextAvailable$$forInline(cx2 cx2Var, gm6<Context, R> gm6Var, uy2<R> uy2Var) {
        Context contextPeekAvailableContext = cx2Var.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return gm6Var.invoke(contextPeekAvailableContext);
        }
        wp7.mark(0);
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        b bVar = new b(mo1Var, gm6Var);
        cx2Var.addOnContextAvailableListener(bVar);
        mo1Var.invokeOnCancellation(new a(cx2Var, bVar));
        u1h u1hVar = u1h.a;
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        wp7.mark(1);
        return result;
    }
}
