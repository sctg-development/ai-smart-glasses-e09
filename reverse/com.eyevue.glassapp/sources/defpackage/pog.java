package defpackage;

import android.transition.Transition;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt\n*L\n1#1,76:1\n59#1,16:77\n59#1,16:93\n59#1,16:109\n59#1,16:125\n59#1,16:141\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt\n*L\n26#1:77,16\n33#1:93,16\n40#1:109,16\n47#1:125,16\n54#1:141,16\n*E\n"})
public final class pog {

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n*L\n1#1,76:1\n*E\n"})
    public static final class a extends ah8 implements gm6<Transition, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Transition transition) {
            invoke2(transition);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Transition transition) {
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,76:1\n*E\n"})
    public static final class b extends ah8 implements gm6<Transition, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Transition transition) {
            invoke2(transition);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Transition transition) {
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n*L\n1#1,76:1\n*E\n"})
    public static final class c extends ah8 implements gm6<Transition, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Transition transition) {
            invoke2(transition);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Transition transition) {
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n*L\n1#1,76:1\n*E\n"})
    public static final class d extends ah8 implements gm6<Transition, u1h> {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Transition transition) {
            invoke2(transition);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Transition transition) {
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n*L\n1#1,76:1\n*E\n"})
    public static final class e extends ah8 implements gm6<Transition, u1h> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Transition transition) {
            invoke2(transition);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Transition transition) {
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n*L\n1#1,76:1\n*E\n"})
    public static final class f implements Transition.TransitionListener {
        public final /* synthetic */ gm6<Transition, u1h> a;
        public final /* synthetic */ gm6<Transition, u1h> b;
        public final /* synthetic */ gm6<Transition, u1h> c;
        public final /* synthetic */ gm6<Transition, u1h> d;
        public final /* synthetic */ gm6<Transition, u1h> e;

        /* JADX WARN: Multi-variable type inference failed */
        public f(gm6<? super Transition, u1h> gm6Var, gm6<? super Transition, u1h> gm6Var2, gm6<? super Transition, u1h> gm6Var3, gm6<? super Transition, u1h> gm6Var4, gm6<? super Transition, u1h> gm6Var5) {
            this.a = gm6Var;
            this.b = gm6Var2;
            this.c = gm6Var3;
            this.d = gm6Var4;
            this.e = gm6Var5;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(@dza Transition transition) {
            this.d.invoke(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(@dza Transition transition) {
            this.a.invoke(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(@dza Transition transition) {
            this.c.invoke(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(@dza Transition transition) {
            this.b.invoke(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(@dza Transition transition) {
            this.e.invoke(transition);
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,76:1\n60#2:77\n63#3:78\n64#4:79\n61#5:80\n*E\n"})
    public static final class g implements Transition.TransitionListener {
        public final /* synthetic */ gm6 a;

        public g(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(@dza Transition transition) {
            this.a.invoke(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(@dza Transition transition) {
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,76:1\n63#2:77\n64#3:78\n62#4:79\n61#5:80\n*E\n"})
    public static final class h implements Transition.TransitionListener {
        public final /* synthetic */ gm6 a;

        public h(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(@dza Transition transition) {
            this.a.invoke(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(@dza Transition transition) {
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,76:1\n60#2:77\n63#3:78\n62#4:79\n61#5:80\n*E\n"})
    public static final class i implements Transition.TransitionListener {
        public final /* synthetic */ gm6 a;

        public i(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(@dza Transition transition) {
            this.a.invoke(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(@dza Transition transition) {
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,76:1\n60#2:77\n64#3:78\n62#4:79\n61#5:80\n*E\n"})
    public static final class j implements Transition.TransitionListener {
        public final /* synthetic */ gm6 a;

        public j(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(@dza Transition transition) {
            this.a.invoke(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(@dza Transition transition) {
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n*L\n1#1,76:1\n60#2:77\n63#3:78\n64#4:79\n62#5:80\n*E\n"})
    public static final class k implements Transition.TransitionListener {
        public final /* synthetic */ gm6 a;

        public k(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(@dza Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(@dza Transition transition) {
            this.a.invoke(transition);
        }
    }

    @dza
    public static final Transition.TransitionListener addListener(@dza Transition transition, @dza gm6<? super Transition, u1h> gm6Var, @dza gm6<? super Transition, u1h> gm6Var2, @dza gm6<? super Transition, u1h> gm6Var3, @dza gm6<? super Transition, u1h> gm6Var4, @dza gm6<? super Transition, u1h> gm6Var5) {
        f fVar = new f(gm6Var, gm6Var4, gm6Var5, gm6Var3, gm6Var2);
        transition.addListener(fVar);
        return fVar;
    }

    public static /* synthetic */ Transition.TransitionListener addListener$default(Transition transition, gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, gm6 gm6Var4, gm6 gm6Var5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gm6Var = a.a;
        }
        if ((i2 & 2) != 0) {
            gm6Var2 = b.a;
        }
        gm6 gm6Var6 = gm6Var2;
        if ((i2 & 4) != 0) {
            gm6Var3 = c.a;
        }
        gm6 gm6Var7 = gm6Var3;
        if ((i2 & 8) != 0) {
            gm6Var4 = d.a;
        }
        if ((i2 & 16) != 0) {
            gm6Var5 = e.a;
        }
        f fVar = new f(gm6Var, gm6Var4, gm6Var5, gm6Var7, gm6Var6);
        transition.addListener(fVar);
        return fVar;
    }

    @dza
    public static final Transition.TransitionListener doOnCancel(@dza Transition transition, @dza gm6<? super Transition, u1h> gm6Var) {
        g gVar = new g(gm6Var);
        transition.addListener(gVar);
        return gVar;
    }

    @dza
    public static final Transition.TransitionListener doOnEnd(@dza Transition transition, @dza gm6<? super Transition, u1h> gm6Var) {
        h hVar = new h(gm6Var);
        transition.addListener(hVar);
        return hVar;
    }

    @dza
    public static final Transition.TransitionListener doOnPause(@dza Transition transition, @dza gm6<? super Transition, u1h> gm6Var) {
        i iVar = new i(gm6Var);
        transition.addListener(iVar);
        return iVar;
    }

    @dza
    public static final Transition.TransitionListener doOnResume(@dza Transition transition, @dza gm6<? super Transition, u1h> gm6Var) {
        j jVar = new j(gm6Var);
        transition.addListener(jVar);
        return jVar;
    }

    @dza
    public static final Transition.TransitionListener doOnStart(@dza Transition transition, @dza gm6<? super Transition, u1h> gm6Var) {
        k kVar = new k(gm6Var);
        transition.addListener(kVar);
        return kVar;
    }
}
