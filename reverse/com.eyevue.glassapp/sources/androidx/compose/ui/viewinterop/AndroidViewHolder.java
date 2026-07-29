package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.layout.t;
import androidx.compose.ui.platform.AndroidComposeView;
import defpackage.ah8;
import defpackage.bq;
import defpackage.bua;
import defpackage.clc;
import defpackage.cp1;
import defpackage.cz3;
import defpackage.ddf;
import defpackage.dfe;
import defpackage.dm6;
import defpackage.dua;
import defpackage.dza;
import defpackage.ewh;
import defpackage.ez3;
import defpackage.fy9;
import defpackage.gjh;
import defpackage.gm6;
import defpackage.gtb;
import defpackage.htb;
import defpackage.itb;
import defpackage.iy9;
import defpackage.jn2;
import defpackage.js8;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.kch;
import defpackage.kib;
import defpackage.ku2;
import defpackage.l08;
import defpackage.lch;
import defpackage.m3e;
import defpackage.n08;
import defpackage.of1;
import defpackage.oib;
import defpackage.oo3;
import defpackage.op7;
import defpackage.opd;
import defpackage.p9f;
import defpackage.pee;
import defpackage.pta;
import defpackage.qj8;
import defpackage.r13;
import defpackage.ri8;
import defpackage.rta;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wh4;
import defpackage.wm6;
import defpackage.y6d;
import defpackage.yrf;
import defpackage.zl2;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,622:1\n42#2,7:623\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder\n*L\n173#1:623,7\n*E\n"})
public class AndroidViewHolder extends ViewGroup implements bua, zl2, htb {

    @dza
    public static final b p1 = new b(null);
    public static final int q1 = 8;

    @dza
    public static final gm6<AndroidViewHolder, u1h> r1 = a.a;

    @dza
    public dm6<u1h> C;

    @dza
    public androidx.compose.ui.e F;

    @k1b
    public gm6<? super androidx.compose.ui.e, u1h> H;

    @dza
    public cz3 L;

    @k1b
    public gm6<? super cz3, u1h> M;

    @k1b
    public js8 N;

    @k1b
    public m3e Q;
    public final int a;

    @dza
    public final pta b;

    @dza
    public final View c;

    @dza
    public final gtb d;

    @dza
    public dm6<u1h> e;
    public boolean f;

    @dza
    public final dm6<u1h> g1;

    @dza
    public final dm6<u1h> h1;

    @k1b
    public gm6<? super Boolean, u1h> i1;

    @dza
    public final int[] j1;
    public int k1;
    public int l1;

    @dza
    public dm6<u1h> m;

    @dza
    public final dua m1;
    public boolean n1;

    @dza
    public final qj8 o1;

    public static final class a extends ah8 implements gm6<AndroidViewHolder, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(AndroidViewHolder androidViewHolder) {
            invoke2(androidViewHolder);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza AndroidViewHolder androidViewHolder) {
            Handler handler = androidViewHolder.getHandler();
            final dm6 dm6Var = androidViewHolder.g1;
            handler.post(new Runnable() { // from class: iw
                @Override // java.lang.Runnable
                public final void run() {
                    dm6Var.invoke();
                }
            });
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    public static final class c extends ah8 implements gm6<androidx.compose.ui.e, u1h> {
        public final /* synthetic */ qj8 a;
        public final /* synthetic */ androidx.compose.ui.e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(qj8 qj8Var, androidx.compose.ui.e eVar) {
            super(1);
            this.a = qj8Var;
            this.b = eVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.e eVar) {
            invoke2(eVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.e eVar) {
            this.a.setModifier(eVar.then(this.b));
        }
    }

    public static final class d extends ah8 implements gm6<cz3, u1h> {
        public final /* synthetic */ qj8 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(qj8 qj8Var) {
            super(1);
            this.a = qj8Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(cz3 cz3Var) {
            invoke2(cz3Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza cz3 cz3Var) {
            this.a.setDensity(cz3Var);
        }
    }

    public static final class e extends ah8 implements gm6<gtb, u1h> {
        public final /* synthetic */ qj8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(qj8 qj8Var) {
            super(1);
            this.b = qj8Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(gtb gtbVar) {
            invoke2(gtbVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza gtb gtbVar) {
            AndroidComposeView androidComposeView = gtbVar instanceof AndroidComposeView ? (AndroidComposeView) gtbVar : null;
            if (androidComposeView != null) {
                androidComposeView.addAndroidView(AndroidViewHolder.this, this.b);
            }
            ViewParent parent = AndroidViewHolder.this.getView().getParent();
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            if (parent != androidViewHolder) {
                androidViewHolder.addView(androidViewHolder.getView());
            }
        }
    }

    public static final class f extends ah8 implements gm6<gtb, u1h> {
        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(gtb gtbVar) {
            invoke2(gtbVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza gtb gtbVar) {
            AndroidComposeView androidComposeView = gtbVar instanceof AndroidComposeView ? (AndroidComposeView) gtbVar : null;
            if (androidComposeView != null) {
                androidComposeView.removeAndroidView(AndroidViewHolder.this);
            }
            AndroidViewHolder.this.removeAllViewsInLayout();
        }
    }

    public static final class g implements iy9 {
        public final /* synthetic */ qj8 b;

        public static final class a extends ah8 implements gm6<t.a, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }
        }

        public static final class b extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ AndroidViewHolder a;
            public final /* synthetic */ qj8 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AndroidViewHolder androidViewHolder, qj8 qj8Var) {
                super(1);
                this.a = androidViewHolder;
                this.b = qj8Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
                androidx.compose.ui.viewinterop.a.layoutAccordingTo(this.a, this.b);
            }
        }

        public g(qj8 qj8Var) {
            this.b = qj8Var;
        }

        private final int intrinsicHeight(int i) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
            t08.checkNotNull(layoutParams);
            androidViewHolder.measure(androidViewHolder.obtainMeasureSpec(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return AndroidViewHolder.this.getMeasuredHeight();
        }

        private final int intrinsicWidth(int i) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            AndroidViewHolder androidViewHolder2 = AndroidViewHolder.this;
            ViewGroup.LayoutParams layoutParams = androidViewHolder2.getLayoutParams();
            t08.checkNotNull(layoutParams);
            androidViewHolder.measure(iMakeMeasureSpec, androidViewHolder2.obtainMeasureSpec(0, i, layoutParams.height));
            return AndroidViewHolder.this.getMeasuredWidth();
        }

        @Override // defpackage.iy9
        public int maxIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
            return intrinsicHeight(i);
        }

        @Override // defpackage.iy9
        public int maxIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
            return intrinsicWidth(i);
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public jy9 mo188measure3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza List<? extends fy9> list, long j) {
            if (AndroidViewHolder.this.getChildCount() == 0) {
                return androidx.compose.ui.layout.n.layout$default(nVar, ku2.m2964getMinWidthimpl(j), ku2.m2963getMinHeightimpl(j), null, a.a, 4, null);
            }
            if (ku2.m2964getMinWidthimpl(j) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumWidth(ku2.m2964getMinWidthimpl(j));
            }
            if (ku2.m2963getMinHeightimpl(j) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumHeight(ku2.m2963getMinHeightimpl(j));
            }
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            int iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(j);
            int iM2962getMaxWidthimpl = ku2.m2962getMaxWidthimpl(j);
            ViewGroup.LayoutParams layoutParams = AndroidViewHolder.this.getLayoutParams();
            t08.checkNotNull(layoutParams);
            int iObtainMeasureSpec = androidViewHolder.obtainMeasureSpec(iM2964getMinWidthimpl, iM2962getMaxWidthimpl, layoutParams.width);
            AndroidViewHolder androidViewHolder2 = AndroidViewHolder.this;
            int iM2963getMinHeightimpl = ku2.m2963getMinHeightimpl(j);
            int iM2961getMaxHeightimpl = ku2.m2961getMaxHeightimpl(j);
            ViewGroup.LayoutParams layoutParams2 = AndroidViewHolder.this.getLayoutParams();
            t08.checkNotNull(layoutParams2);
            androidViewHolder.measure(iObtainMeasureSpec, androidViewHolder2.obtainMeasureSpec(iM2963getMinHeightimpl, iM2961getMaxHeightimpl, layoutParams2.height));
            return androidx.compose.ui.layout.n.layout$default(nVar, AndroidViewHolder.this.getMeasuredWidth(), AndroidViewHolder.this.getMeasuredHeight(), null, new b(AndroidViewHolder.this, this.b), 4, null);
        }

        @Override // defpackage.iy9
        public int minIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
            return intrinsicHeight(i);
        }

        @Override // defpackage.iy9
        public int minIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
            return intrinsicWidth(i);
        }
    }

    public static final class h extends ah8 implements gm6<dfe, u1h> {
        public static final h a = new h();

        public h() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
        }
    }

    @p9f({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$layoutNode$1$coreModifier$2\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,622:1\n256#2:623\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$layoutNode$1$coreModifier$2\n*L\n354#1:623\n*E\n"})
    public static final class i extends ah8 implements gm6<wh4, u1h> {
        public final /* synthetic */ qj8 b;
        public final /* synthetic */ AndroidViewHolder c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(qj8 qj8Var, AndroidViewHolder androidViewHolder) {
            super(1);
            this.b = qj8Var;
            this.c = androidViewHolder;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(wh4 wh4Var) {
            invoke2(wh4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza wh4 wh4Var) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            qj8 qj8Var = this.b;
            AndroidViewHolder androidViewHolder2 = this.c;
            cp1 canvas = wh4Var.getDrawContext().getCanvas();
            if (androidViewHolder.getView().getVisibility() != 8) {
                androidViewHolder.n1 = true;
                gtb owner$ui_release = qj8Var.getOwner$ui_release();
                AndroidComposeView androidComposeView = owner$ui_release instanceof AndroidComposeView ? (AndroidComposeView) owner$ui_release : null;
                if (androidComposeView != null) {
                    androidComposeView.drawAndroidView(androidViewHolder2, bq.getNativeCanvas(canvas));
                }
                androidViewHolder.n1 = false;
            }
        }
    }

    public static final class j extends ah8 implements gm6<ri8, u1h> {
        public final /* synthetic */ qj8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(qj8 qj8Var) {
            super(1);
            this.b = qj8Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ri8 ri8Var) {
            invoke2(ri8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ri8 ri8Var) {
            androidx.compose.ui.viewinterop.a.layoutAccordingTo(AndroidViewHolder.this, this.b);
            AndroidViewHolder.this.d.onInteropViewLayoutChange(AndroidViewHolder.this);
        }
    }

    @si3(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {565, 570}, m = "invokeSuspend", n = {}, s = {})
    public static final class k extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ AndroidViewHolder c;
        public final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z, AndroidViewHolder androidViewHolder, long j, uy2<? super k> uy2Var) {
            super(2, uy2Var);
            this.b = z;
            this.c = androidViewHolder;
            this.d = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new k(this.b, this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((k) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                if (this.b) {
                    pta ptaVar = this.c.b;
                    long j = this.d;
                    long jM2591getZero9UxMQ8M = kch.b.m2591getZero9UxMQ8M();
                    this.a = 2;
                    if (ptaVar.m3875dispatchPostFlingRZ2iAVY(j, jM2591getZero9UxMQ8M, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    pta ptaVar2 = this.c.b;
                    long jM2591getZero9UxMQ8M2 = kch.b.m2591getZero9UxMQ8M();
                    long j2 = this.d;
                    this.a = 1;
                    if (ptaVar2.m3875dispatchPostFlingRZ2iAVY(jM2591getZero9UxMQ8M2, j2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {583}, m = "invokeSuspend", n = {}, s = {})
    public static final class l extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(long j, uy2<? super l> uy2Var) {
            super(2, uy2Var);
            this.c = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return AndroidViewHolder.this.new l(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((l) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                pta ptaVar = AndroidViewHolder.this.b;
                long j = this.c;
                this.a = 1;
                if (ptaVar.m3877dispatchPreFlingQWom1Mo(j, this) == coroutine_suspended) {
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

    public static final class m extends ah8 implements dm6<u1h> {
        public static final m a = new m();

        public m() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }
    }

    public static final class n extends ah8 implements dm6<u1h> {
        public static final n a = new n();

        public n() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }
    }

    public static final class o extends ah8 implements dm6<u1h> {
        public o() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AndroidViewHolder.this.getLayoutNode().invalidateLayer$ui_release();
        }
    }

    public static final class p extends ah8 implements dm6<u1h> {
        public p() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (AndroidViewHolder.this.f && AndroidViewHolder.this.isAttachedToWindow()) {
                ViewParent parent = AndroidViewHolder.this.getView().getParent();
                AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
                if (parent == androidViewHolder) {
                    androidViewHolder.getSnapshotObserver().observeReads$ui_release(AndroidViewHolder.this, AndroidViewHolder.r1, AndroidViewHolder.this.getUpdate());
                }
            }
        }
    }

    public static final class q extends ah8 implements dm6<u1h> {
        public static final q a = new q();

        public q() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }
    }

    public AndroidViewHolder(@dza Context context, @k1b jn2 jn2Var, int i2, @dza pta ptaVar, @dza View view, @dza gtb gtbVar) {
        super(context);
        this.a = i2;
        this.b = ptaVar;
        this.c = view;
        this.d = gtbVar;
        if (jn2Var != null) {
            ewh.setCompositionContext(this, jn2Var);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.e = q.a;
        this.m = n.a;
        this.C = m.a;
        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.m0;
        this.F = aVar;
        this.L = ez3.Density$default(1.0f, 0.0f, 2, null);
        this.g1 = new p();
        this.h1 = new o();
        this.j1 = new int[2];
        this.k1 = Integer.MIN_VALUE;
        this.l1 = Integer.MIN_VALUE;
        this.m1 = new dua(this);
        qj8 qj8Var = new qj8(false, 0, 3, null);
        qj8Var.setInteropViewFactoryHolder$ui_release(this);
        androidx.compose.ui.e eVarOnGloballyPositioned = androidx.compose.ui.layout.p.onGloballyPositioned(androidx.compose.ui.draw.a.drawBehind(clc.pointerInteropFilter(pee.semantics(androidx.compose.ui.input.nestedscroll.a.nestedScroll(aVar, androidx.compose.ui.viewinterop.a.b, ptaVar), true, h.a), this), new i(qj8Var, this)), new j(qj8Var));
        qj8Var.setCompositeKeyHash(i2);
        qj8Var.setModifier(this.F.then(eVarOnGloballyPositioned));
        this.H = new c(qj8Var, eVarOnGloballyPositioned);
        qj8Var.setDensity(this.L);
        this.M = new d(qj8Var);
        qj8Var.setOnAttach$ui_release(new e(qj8Var));
        qj8Var.setOnDetach$ui_release(new f());
        qj8Var.setMeasurePolicy(new g(qj8Var));
        this.o1 = qj8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final itb getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            op7.throwIllegalStateException("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.d.getSnapshotObserver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int obtainMeasureSpec(int i2, int i3, int i4) {
        if (i4 >= 0 || i2 == i3) {
            return View.MeasureSpec.makeMeasureSpec(y6d.coerceIn(i4, i2, i3), 1073741824);
        }
        if (i4 != -2 || i3 == Integer.MAX_VALUE) {
            return (i4 != -1 || i3 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(@k1b Region region) {
        if (region == null) {
            return true;
        }
        getLocationInWindow(this.j1);
        int[] iArr = this.j1;
        int i2 = iArr[0];
        region.op(i2, iArr[1], i2 + getWidth(), this.j1[1] + getHeight(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    @dza
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    @dza
    public final cz3 getDensity() {
        return this.L;
    }

    @k1b
    public final View getInteropView() {
        return this.c;
    }

    @dza
    public final qj8 getLayoutNode() {
        return this.o1;
    }

    @Override // android.view.View
    @k1b
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    @k1b
    public final js8 getLifecycleOwner() {
        return this.N;
    }

    @dza
    public final androidx.compose.ui.e getModifier() {
        return this.F;
    }

    @Override // android.view.ViewGroup, defpackage.cua
    public int getNestedScrollAxes() {
        return this.m1.getNestedScrollAxes();
    }

    @k1b
    public final gm6<cz3, u1h> getOnDensityChanged$ui_release() {
        return this.M;
    }

    @k1b
    public final gm6<androidx.compose.ui.e, u1h> getOnModifierChanged$ui_release() {
        return this.H;
    }

    @k1b
    public final gm6<Boolean, u1h> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.i1;
    }

    @dza
    public final dm6<u1h> getRelease() {
        return this.C;
    }

    @dza
    public final dm6<u1h> getReset() {
        return this.m;
    }

    @k1b
    public final m3e getSavedStateRegistryOwner() {
        return this.Q;
    }

    @dza
    public final dm6<u1h> getUpdate() {
        return this.e;
    }

    @dza
    public final View getView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    @k1b
    public ViewParent invalidateChildInParent(@k1b int[] iArr, @k1b Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        invalidateOrDefer();
        return null;
    }

    public final void invalidateOrDefer() {
        if (!this.n1) {
            this.o1.invalidateLayer$ui_release();
            return;
        }
        View view = this.c;
        final dm6<u1h> dm6Var = this.h1;
        view.postOnAnimation(new Runnable() { // from class: hw
            @Override // java.lang.Runnable
            public final void run() {
                dm6Var.invoke();
            }
        });
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.c.isNestedScrollingEnabled();
    }

    @Override // defpackage.htb
    public boolean isValidOwnerScope() {
        return isAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g1.invoke();
    }

    @Override // defpackage.zl2
    public void onDeactivate() {
        this.m.invoke();
        removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(@dza View view, @dza View view2) {
        super.onDescendantInvalidated(view, view2);
        invalidateOrDefer();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().clear$ui_release(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.c.layout(0, 0, i4 - i2, i5 - i3);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.c.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
            return;
        }
        if (this.c.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        this.c.measure(i2, i3);
        setMeasuredDimension(this.c.getMeasuredWidth(), this.c.getMeasuredHeight());
        this.k1 = i2;
        this.l1 = i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedFling(@dza View view, float f2, float f3, boolean z) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        of1.launch$default(this.b.getCoroutineScope(), null, null, new k(z, this, lch.Velocity(androidx.compose.ui.viewinterop.a.toComposeVelocity(f2), androidx.compose.ui.viewinterop.a.toComposeVelocity(f3)), null), 3, null);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedPreFling(@dza View view, float f2, float f3) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        of1.launch$default(this.b.getCoroutineScope(), null, null, new l(lch.Velocity(androidx.compose.ui.viewinterop.a.toComposeVelocity(f2), androidx.compose.ui.viewinterop.a.toComposeVelocity(f3)), null), 3, null);
        return false;
    }

    @Override // defpackage.aua
    public void onNestedPreScroll(@dza View view, int i2, int i3, @dza int[] iArr, int i4) {
        if (isNestedScrollingEnabled()) {
            long jM3878dispatchPreScrollOzD1aCk = this.b.m3878dispatchPreScrollOzD1aCk(oib.Offset(androidx.compose.ui.viewinterop.a.toComposeOffset(i2), androidx.compose.ui.viewinterop.a.toComposeOffset(i3)), androidx.compose.ui.viewinterop.a.toNestedScrollSource(i4));
            iArr[0] = rta.composeToViewOffset(kib.m2899getXimpl(jM3878dispatchPreScrollOzD1aCk));
            iArr[1] = rta.composeToViewOffset(kib.m2900getYimpl(jM3878dispatchPreScrollOzD1aCk));
        }
    }

    @Override // defpackage.bua
    public void onNestedScroll(@dza View view, int i2, int i3, int i4, int i5, int i6, @dza int[] iArr) {
        if (isNestedScrollingEnabled()) {
            long jM3876dispatchPostScrollDzOQY0M = this.b.m3876dispatchPostScrollDzOQY0M(oib.Offset(androidx.compose.ui.viewinterop.a.toComposeOffset(i2), androidx.compose.ui.viewinterop.a.toComposeOffset(i3)), oib.Offset(androidx.compose.ui.viewinterop.a.toComposeOffset(i4), androidx.compose.ui.viewinterop.a.toComposeOffset(i5)), androidx.compose.ui.viewinterop.a.toNestedScrollSource(i6));
            iArr[0] = rta.composeToViewOffset(kib.m2899getXimpl(jM3876dispatchPostScrollDzOQY0M));
            iArr[1] = rta.composeToViewOffset(kib.m2900getYimpl(jM3876dispatchPostScrollDzOQY0M));
        }
    }

    @Override // defpackage.aua
    public void onNestedScrollAccepted(@dza View view, @dza View view2, int i2, int i3) {
        this.m1.onNestedScrollAccepted(view, view2, i2, i3);
    }

    @Override // defpackage.zl2
    public void onRelease() {
        this.C.invoke();
    }

    @Override // defpackage.zl2
    public void onReuse() {
        if (this.c.getParent() != this) {
            addView(this.c);
        } else {
            this.m.invoke();
        }
    }

    @Override // defpackage.aua
    public boolean onStartNestedScroll(@dza View view, @dza View view2, int i2, int i3) {
        return ((i2 & 2) == 0 && (i2 & 1) == 0) ? false : true;
    }

    @Override // defpackage.aua
    public void onStopNestedScroll(@dza View view, int i2) {
        this.m1.onStopNestedScroll(view, i2);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
    }

    public final void remeasure() {
        int i2;
        int i3 = this.k1;
        if (i3 == Integer.MIN_VALUE || (i2 = this.l1) == Integer.MIN_VALUE) {
            return;
        }
        measure(i3, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        gm6<? super Boolean, u1h> gm6Var = this.i1;
        if (gm6Var != null) {
            gm6Var.invoke(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(@dza cz3 cz3Var) {
        if (cz3Var != this.L) {
            this.L = cz3Var;
            gm6<? super cz3, u1h> gm6Var = this.M;
            if (gm6Var != null) {
                gm6Var.invoke(cz3Var);
            }
        }
    }

    public final void setLifecycleOwner(@k1b js8 js8Var) {
        if (js8Var != this.N) {
            this.N = js8Var;
            gjh.set(this, js8Var);
        }
    }

    public final void setModifier(@dza androidx.compose.ui.e eVar) {
        if (eVar != this.F) {
            this.F = eVar;
            gm6<? super androidx.compose.ui.e, u1h> gm6Var = this.H;
            if (gm6Var != null) {
                gm6Var.invoke(eVar);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(@k1b gm6<? super cz3, u1h> gm6Var) {
        this.M = gm6Var;
    }

    public final void setOnModifierChanged$ui_release(@k1b gm6<? super androidx.compose.ui.e, u1h> gm6Var) {
        this.H = gm6Var;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(@k1b gm6<? super Boolean, u1h> gm6Var) {
        this.i1 = gm6Var;
    }

    public final void setRelease(@dza dm6<u1h> dm6Var) {
        this.C = dm6Var;
    }

    public final void setReset(@dza dm6<u1h> dm6Var) {
        this.m = dm6Var;
    }

    public final void setSavedStateRegistryOwner(@k1b m3e m3eVar) {
        if (m3eVar != this.Q) {
            this.Q = m3eVar;
            androidx.savedstate.a.set(this, m3eVar);
        }
    }

    public final void setUpdate(@dza dm6<u1h> dm6Var) {
        this.e = dm6Var;
        this.f = true;
        this.g1.invoke();
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // defpackage.aua
    public void onNestedScroll(@dza View view, int i2, int i3, int i4, int i5, int i6) {
        if (isNestedScrollingEnabled()) {
            this.b.m3876dispatchPostScrollDzOQY0M(oib.Offset(androidx.compose.ui.viewinterop.a.toComposeOffset(i2), androidx.compose.ui.viewinterop.a.toComposeOffset(i3)), oib.Offset(androidx.compose.ui.viewinterop.a.toComposeOffset(i4), androidx.compose.ui.viewinterop.a.toComposeOffset(i5)), androidx.compose.ui.viewinterop.a.toNestedScrollSource(i6));
        }
    }
}
