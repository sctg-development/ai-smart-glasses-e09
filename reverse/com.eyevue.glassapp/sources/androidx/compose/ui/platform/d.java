package androidx.compose.ui.platform;

import android.view.View;
import androidx.lifecycle.j;
import defpackage.agh;
import defpackage.ah8;
import defpackage.bg8;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gdd;
import defpackage.gjh;
import defpackage.js8;
import defpackage.op7;
import defpackage.p9f;
import defpackage.smc;
import defpackage.tmc;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        @dza
        public final d getDefault() {
            return c.b;
        }
    }

    @ddf(parameters = 1)
    public static final class b implements d {

        @dza
        public static final b b = new b();
        public static final int c = 0;

        public static final class a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ AbstractComposeView a;
            public final /* synthetic */ ViewOnAttachStateChangeListenerC0113b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractComposeView abstractComposeView, ViewOnAttachStateChangeListenerC0113b viewOnAttachStateChangeListenerC0113b) {
                super(0);
                this.a = abstractComposeView;
                this.b = viewOnAttachStateChangeListenerC0113b;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.a.removeOnAttachStateChangeListener(this.b);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.d$b$b, reason: collision with other inner class name */
        public static final class ViewOnAttachStateChangeListenerC0113b implements View.OnAttachStateChangeListener {
            public final /* synthetic */ AbstractComposeView a;

            public ViewOnAttachStateChangeListenerC0113b(AbstractComposeView abstractComposeView) {
                this.a = abstractComposeView;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@dza View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@dza View view) {
                this.a.disposeComposition();
            }
        }

        private b() {
        }

        @Override // androidx.compose.ui.platform.d
        @dza
        public dm6<u1h> installFor(@dza AbstractComposeView abstractComposeView) {
            ViewOnAttachStateChangeListenerC0113b viewOnAttachStateChangeListenerC0113b = new ViewOnAttachStateChangeListenerC0113b(abstractComposeView);
            abstractComposeView.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0113b);
            return new a(abstractComposeView, viewOnAttachStateChangeListenerC0113b);
        }
    }

    @ddf(parameters = 1)
    public static final class c implements d {

        @dza
        public static final c b = new c();
        public static final int c = 0;

        public static final class a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ AbstractComposeView a;
            public final /* synthetic */ b b;
            public final /* synthetic */ tmc c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractComposeView abstractComposeView, b bVar, tmc tmcVar) {
                super(0);
                this.a = abstractComposeView;
                this.b = bVar;
                this.c = tmcVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.a.removeOnAttachStateChangeListener(this.b);
                smc.removePoolingContainerListener(this.a, this.c);
            }
        }

        public static final class b implements View.OnAttachStateChangeListener {
            public final /* synthetic */ AbstractComposeView a;

            public b(AbstractComposeView abstractComposeView) {
                this.a = abstractComposeView;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@dza View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@dza View view) {
                if (smc.isWithinPoolingContainer(this.a)) {
                    return;
                }
                this.a.disposeComposition();
            }
        }

        private c() {
        }

        @Override // androidx.compose.ui.platform.d
        @dza
        public dm6<u1h> installFor(@dza final AbstractComposeView abstractComposeView) {
            b bVar = new b(abstractComposeView);
            abstractComposeView.addOnAttachStateChangeListener(bVar);
            tmc tmcVar = new tmc() { // from class: yfh
                @Override // defpackage.tmc
                public final void onRelease() {
                    abstractComposeView.disposeComposition();
                }
            };
            smc.addPoolingContainerListener(abstractComposeView, tmcVar);
            return new a(abstractComposeView, bVar, tmcVar);
        }
    }

    @p9f({"SMAP\nViewCompositionStrategy.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewCompositionStrategy.android.kt\nandroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,196:1\n66#2,9:197\n*S KotlinDebug\n*F\n+ 1 ViewCompositionStrategy.android.kt\nandroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed\n*L\n155#1:197,9\n*E\n"})
    @ddf(parameters = 1)
    public static final class e implements d {

        @dza
        public static final e b = new e();
        public static final int c = 0;

        public static final class a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ AbstractComposeView a;
            public final /* synthetic */ c b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractComposeView abstractComposeView, c cVar) {
                super(0);
                this.a = abstractComposeView;
                this.b = cVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.a.removeOnAttachStateChangeListener(this.b);
            }
        }

        public static final class b extends ah8 implements dm6<u1h> {
            public final /* synthetic */ gdd.h<dm6<u1h>> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(gdd.h<dm6<u1h>> hVar) {
                super(0);
                this.a = hVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.a.a.invoke();
            }
        }

        @p9f({"SMAP\nViewCompositionStrategy.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewCompositionStrategy.android.kt\nandroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,196:1\n66#2,9:197\n*S KotlinDebug\n*F\n+ 1 ViewCompositionStrategy.android.kt\nandroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1\n*L\n164#1:197,9\n*E\n"})
        public static final class c implements View.OnAttachStateChangeListener {
            public final /* synthetic */ AbstractComposeView a;
            public final /* synthetic */ gdd.h<dm6<u1h>> b;

            public c(AbstractComposeView abstractComposeView, gdd.h<dm6<u1h>> hVar) {
                this.a = abstractComposeView;
                this.b = hVar;
            }

            /* JADX WARN: Type inference failed for: r3v7, types: [T, dm6] */
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@dza View view) {
                js8 js8Var = gjh.get(this.a);
                AbstractComposeView abstractComposeView = this.a;
                if (js8Var != null) {
                    this.b.a = agh.installForLifecycle(abstractComposeView, js8Var.getLifecycle());
                    this.a.removeOnAttachStateChangeListener(this);
                } else {
                    op7.throwIllegalStateExceptionForNullCheck("View tree for " + abstractComposeView + " has no ViewTreeLifecycleOwner");
                    throw new bg8();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@dza View view) {
            }
        }

        private e() {
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.compose.ui.platform.d$e$a] */
        @Override // androidx.compose.ui.platform.d
        @dza
        public dm6<u1h> installFor(@dza AbstractComposeView abstractComposeView) {
            if (!abstractComposeView.isAttachedToWindow()) {
                gdd.h hVar = new gdd.h();
                c cVar = new c(abstractComposeView, hVar);
                abstractComposeView.addOnAttachStateChangeListener(cVar);
                hVar.a = new a(abstractComposeView, cVar);
                return new b(hVar);
            }
            js8 js8Var = gjh.get(abstractComposeView);
            if (js8Var != null) {
                return agh.installForLifecycle(abstractComposeView, js8Var.getLifecycle());
            }
            op7.throwIllegalStateExceptionForNullCheck("View tree for " + abstractComposeView + " has no ViewTreeLifecycleOwner");
            throw new bg8();
        }
    }

    @dza
    dm6<u1h> installFor(@dza AbstractComposeView abstractComposeView);

    /* JADX INFO: renamed from: androidx.compose.ui.platform.d$d, reason: collision with other inner class name */
    @ddf(parameters = 0)
    public static final class C0114d implements d {
        public static final int c = 8;

        @dza
        public final j b;

        public C0114d(@dza j jVar) {
            this.b = jVar;
        }

        @Override // androidx.compose.ui.platform.d
        @dza
        public dm6<u1h> installFor(@dza AbstractComposeView abstractComposeView) {
            return agh.installForLifecycle(abstractComposeView, this.b);
        }

        public C0114d(@dza js8 js8Var) {
            this(js8Var.getLifecycle());
        }
    }
}
