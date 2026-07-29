package defpackage;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,123:1\n91#1,14:124\n91#1,14:138\n91#1,14:152\n91#1,14:166\n*S KotlinDebug\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n30#1:124,14\n41#1:138,14\n52#1:152,14\n62#1:166,14\n*E\n"})
public final class bz {

    @p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n*L\n1#1,123:1\n*E\n"})
    public static final class a extends ah8 implements gm6<Animator, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Animator animator) {
            invoke2(animator);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Animator animator) {
        }
    }

    @p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,123:1\n*E\n"})
    public static final class b extends ah8 implements gm6<Animator, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Animator animator) {
            invoke2(animator);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Animator animator) {
        }
    }

    @p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n*L\n1#1,123:1\n*E\n"})
    public static final class c extends ah8 implements gm6<Animator, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Animator animator) {
            invoke2(animator);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Animator animator) {
        }
    }

    @p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n*L\n1#1,123:1\n*E\n"})
    public static final class d extends ah8 implements gm6<Animator, u1h> {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Animator animator) {
            invoke2(animator);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Animator animator) {
        }
    }

    @p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n*L\n1#1,123:1\n*E\n"})
    public static final class e implements Animator.AnimatorListener {
        public final /* synthetic */ gm6<Animator, u1h> a;
        public final /* synthetic */ gm6<Animator, u1h> b;
        public final /* synthetic */ gm6<Animator, u1h> c;
        public final /* synthetic */ gm6<Animator, u1h> d;

        /* JADX WARN: Multi-variable type inference failed */
        public e(gm6<? super Animator, u1h> gm6Var, gm6<? super Animator, u1h> gm6Var2, gm6<? super Animator, u1h> gm6Var3, gm6<? super Animator, u1h> gm6Var4) {
            this.a = gm6Var;
            this.b = gm6Var2;
            this.c = gm6Var3;
            this.d = gm6Var4;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@dza Animator animator) {
            this.c.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@dza Animator animator) {
            this.b.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@dza Animator animator) {
            this.a.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@dza Animator animator) {
            this.d.invoke(animator);
        }
    }

    public static final class f extends ah8 implements gm6<Animator, u1h> {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Animator animator) {
            invoke2(animator);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Animator animator) {
        }
    }

    public static final class g extends ah8 implements gm6<Animator, u1h> {
        public static final g a = new g();

        public g() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Animator animator) {
            invoke2(animator);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Animator animator) {
        }
    }

    public static final class h implements Animator.AnimatorPauseListener {
        public final /* synthetic */ gm6<Animator, u1h> a;
        public final /* synthetic */ gm6<Animator, u1h> b;

        /* JADX WARN: Multi-variable type inference failed */
        public h(gm6<? super Animator, u1h> gm6Var, gm6<? super Animator, u1h> gm6Var2) {
            this.a = gm6Var;
            this.b = gm6Var2;
        }

        @Override // android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(@dza Animator animator) {
            this.a.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(@dza Animator animator) {
            this.b.invoke(animator);
        }
    }

    @p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,123:1\n95#2:124\n92#3:125\n93#4:126\n*E\n"})
    public static final class i implements Animator.AnimatorListener {
        public final /* synthetic */ gm6 a;

        public i(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@dza Animator animator) {
            this.a.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@dza Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@dza Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@dza Animator animator) {
        }
    }

    @p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,123:1\n95#2:124\n94#3:125\n93#4:126\n*E\n"})
    public static final class j implements Animator.AnimatorListener {
        public final /* synthetic */ gm6 a;

        public j(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@dza Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@dza Animator animator) {
            this.a.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@dza Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@dza Animator animator) {
        }
    }

    @p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,123:1\n92#2:124\n94#3:125\n93#4:126\n*E\n"})
    public static final class k implements Animator.AnimatorListener {
        public final /* synthetic */ gm6 a;

        public k(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@dza Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@dza Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@dza Animator animator) {
            this.a.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@dza Animator animator) {
        }
    }

    @p9f({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n*L\n1#1,123:1\n95#2:124\n92#3:125\n94#4:126\n*E\n"})
    public static final class l implements Animator.AnimatorListener {
        public final /* synthetic */ gm6 a;

        public l(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@dza Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@dza Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@dza Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@dza Animator animator) {
            this.a.invoke(animator);
        }
    }

    @dza
    public static final Animator.AnimatorListener addListener(@dza Animator animator, @dza gm6<? super Animator, u1h> gm6Var, @dza gm6<? super Animator, u1h> gm6Var2, @dza gm6<? super Animator, u1h> gm6Var3, @dza gm6<? super Animator, u1h> gm6Var4) {
        e eVar = new e(gm6Var4, gm6Var, gm6Var3, gm6Var2);
        animator.addListener(eVar);
        return eVar;
    }

    public static /* synthetic */ Animator.AnimatorListener addListener$default(Animator animator, gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, gm6 gm6Var4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gm6Var = a.a;
        }
        if ((i2 & 2) != 0) {
            gm6Var2 = b.a;
        }
        if ((i2 & 4) != 0) {
            gm6Var3 = c.a;
        }
        if ((i2 & 8) != 0) {
            gm6Var4 = d.a;
        }
        e eVar = new e(gm6Var4, gm6Var, gm6Var3, gm6Var2);
        animator.addListener(eVar);
        return eVar;
    }

    @dza
    public static final Animator.AnimatorPauseListener addPauseListener(@dza Animator animator, @dza gm6<? super Animator, u1h> gm6Var, @dza gm6<? super Animator, u1h> gm6Var2) {
        h hVar = new h(gm6Var2, gm6Var);
        animator.addPauseListener(hVar);
        return hVar;
    }

    public static /* synthetic */ Animator.AnimatorPauseListener addPauseListener$default(Animator animator, gm6 gm6Var, gm6 gm6Var2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gm6Var = f.a;
        }
        if ((i2 & 2) != 0) {
            gm6Var2 = g.a;
        }
        return addPauseListener(animator, gm6Var, gm6Var2);
    }

    @dza
    public static final Animator.AnimatorListener doOnCancel(@dza Animator animator, @dza gm6<? super Animator, u1h> gm6Var) {
        i iVar = new i(gm6Var);
        animator.addListener(iVar);
        return iVar;
    }

    @dza
    public static final Animator.AnimatorListener doOnEnd(@dza Animator animator, @dza gm6<? super Animator, u1h> gm6Var) {
        j jVar = new j(gm6Var);
        animator.addListener(jVar);
        return jVar;
    }

    @dza
    public static final Animator.AnimatorPauseListener doOnPause(@dza Animator animator, @dza gm6<? super Animator, u1h> gm6Var) {
        return addPauseListener$default(animator, null, gm6Var, 1, null);
    }

    @dza
    public static final Animator.AnimatorListener doOnRepeat(@dza Animator animator, @dza gm6<? super Animator, u1h> gm6Var) {
        k kVar = new k(gm6Var);
        animator.addListener(kVar);
        return kVar;
    }

    @dza
    public static final Animator.AnimatorPauseListener doOnResume(@dza Animator animator, @dza gm6<? super Animator, u1h> gm6Var) {
        return addPauseListener$default(animator, gm6Var, null, 2, null);
    }

    @dza
    public static final Animator.AnimatorListener doOnStart(@dza Animator animator, @dza gm6<? super Animator, u1h> gm6Var) {
        l lVar = new l(gm6Var);
        animator.addListener(lVar);
        return lVar;
    }
}
