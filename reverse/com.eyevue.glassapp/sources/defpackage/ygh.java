package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,414:1\n37#1:415\n53#1:416\n326#1,4:420\n43#2,3:417\n*S KotlinDebug\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt\n*L\n68#1:415\n68#1:416\n310#1:420,4\n232#1:417,3\n*E\n"})
public final class ygh {

    @si3(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", i = {0}, l = {409, 411}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
    public static final class a extends jpd implements wm6<age<? super View>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ View c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = view;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza age<? super View> ageVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            age ageVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    ageVar = (age) this.b;
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            ageVar = (age) this.b;
            View view = this.c;
            this.b = ageVar;
            this.a = 1;
            if (ageVar.yield(view, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            View view2 = this.c;
            if (view2 instanceof ViewGroup) {
                yfe<View> descendants = kgh.getDescendants((ViewGroup) view2);
                this.b = null;
                this.a = 2;
                if (ageVar.yieldAll(descendants, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    public /* synthetic */ class b extends eo6 implements gm6<ViewParent, ViewParent> {
        public static final b a = new b();

        public b() {
            super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
        }

        @Override // defpackage.gm6
        public final ViewParent invoke(@dza ViewParent viewParent) {
            return viewParent.getParent();
        }
    }

    @p9f({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnAttach$1\n*L\n1#1,414:1\n*E\n"})
    public static final class c implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ gm6<View, u1h> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(View view, gm6<? super View, u1h> gm6Var) {
            this.a = view;
            this.b = gm6Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@dza View view) {
            this.a.removeOnAttachStateChangeListener(this);
            this.b.invoke(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@dza View view) {
        }
    }

    @p9f({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnDetach$1\n*L\n1#1,414:1\n*E\n"})
    public static final class d implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ gm6<View, u1h> b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(View view, gm6<? super View, u1h> gm6Var) {
            this.a = view;
            this.b = gm6Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@dza View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@dza View view) {
            this.a.removeOnAttachStateChangeListener(this);
            this.b.invoke(view);
        }
    }

    @p9f({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,414:1\n69#2,2:415\n*E\n"})
    public static final class e implements View.OnLayoutChangeListener {
        public final /* synthetic */ gm6 a;

        public e(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(@dza View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            this.a.invoke(view);
        }
    }

    @p9f({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n*L\n1#1,414:1\n*E\n"})
    public static final class f implements View.OnLayoutChangeListener {
        public final /* synthetic */ gm6<View, u1h> a;

        /* JADX WARN: Multi-variable type inference failed */
        public f(gm6<? super View, u1h> gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(@dza View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            this.a.invoke(view);
        }
    }

    @p9f({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n*L\n1#1,414:1\n*E\n"})
    public static final class g implements Runnable {
        public final /* synthetic */ gm6<View, u1h> a;
        public final /* synthetic */ View b;

        /* JADX WARN: Multi-variable type inference failed */
        public g(gm6<? super View, u1h> gm6Var, View view) {
            this.a = gm6Var;
            this.b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    @p9f({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$postDelayed$runnable$1\n*L\n1#1,414:1\n*E\n"})
    public static final class h implements Runnable {
        public final /* synthetic */ dm6<u1h> a;

        public h(dm6<u1h> dm6Var) {
            this.a = dm6Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    public static final void doOnAttach(@dza View view, @dza gm6<? super View, u1h> gm6Var) {
        if (view.isAttachedToWindow()) {
            gm6Var.invoke(view);
        } else {
            view.addOnAttachStateChangeListener(new c(view, gm6Var));
        }
    }

    public static final void doOnDetach(@dza View view, @dza gm6<? super View, u1h> gm6Var) {
        if (view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new d(view, gm6Var));
        } else {
            gm6Var.invoke(view);
        }
    }

    public static final void doOnLayout(@dza View view, @dza gm6<? super View, u1h> gm6Var) {
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new e(gm6Var));
        } else {
            gm6Var.invoke(view);
        }
    }

    public static final void doOnNextLayout(@dza View view, @dza gm6<? super View, u1h> gm6Var) {
        view.addOnLayoutChangeListener(new f(gm6Var));
    }

    @dza
    public static final fob doOnPreDraw(@dza View view, @dza gm6<? super View, u1h> gm6Var) {
        return fob.add(view, new g(gm6Var, view));
    }

    @dza
    public static final Bitmap drawToBitmap(@dza View view, @dza Bitmap.Config config) {
        if (!view.isLaidOut()) {
            throw new IllegalStateException("View needs to be laid out before calling drawToBitmap()");
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-view.getScrollX(), -view.getScrollY());
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap drawToBitmap$default(View view, Bitmap.Config config, int i, Object obj) {
        if ((i & 1) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        return drawToBitmap(view, config);
    }

    @dza
    public static final yfe<View> getAllViews(@dza View view) {
        return dge.sequence(new a(view, null));
    }

    @dza
    public static final yfe<ViewParent> getAncestors(@dza View view) {
        return kge.generateSequence(view.getParent(), b.a);
    }

    public static final int getMarginBottom(@dza View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.bottomMargin;
        }
        return 0;
    }

    public static final int getMarginEnd(@dza View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
        }
        return 0;
    }

    public static final int getMarginLeft(@dza View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.leftMargin;
        }
        return 0;
    }

    public static final int getMarginRight(@dza View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.rightMargin;
        }
        return 0;
    }

    public static final int getMarginStart(@dza View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
        }
        return 0;
    }

    public static final int getMarginTop(@dza View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    public static final boolean isGone(@dza View view) {
        return view.getVisibility() == 8;
    }

    public static final boolean isInvisible(@dza View view) {
        return view.getVisibility() == 4;
    }

    public static final boolean isVisible(@dza View view) {
        return view.getVisibility() == 0;
    }

    @dza
    public static final Runnable postDelayed(@dza View view, long j, @dza dm6<u1h> dm6Var) {
        h hVar = new h(dm6Var);
        view.postDelayed(hVar, j);
        return hVar;
    }

    @dza
    public static final Runnable postOnAnimationDelayed(@dza View view, long j, @dza final dm6<u1h> dm6Var) {
        Runnable runnable = new Runnable() { // from class: xgh
            @Override // java.lang.Runnable
            public final void run() {
                dm6Var.invoke();
            }
        };
        view.postOnAnimationDelayed(runnable, j);
        return runnable;
    }

    public static final void setGone(@dza View view, boolean z) {
        view.setVisibility(z ? 8 : 0);
    }

    public static final void setInvisible(@dza View view, boolean z) {
        view.setVisibility(z ? 4 : 0);
    }

    public static final void setPadding(@dza View view, @v1d int i) {
        view.setPadding(i, i, i, i);
    }

    public static final void setVisible(@dza View view, boolean z) {
        view.setVisibility(z ? 0 : 8);
    }

    public static final void updateLayoutParams(@dza View view, @dza gm6<? super ViewGroup.LayoutParams, u1h> gm6Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        gm6Var.invoke(layoutParams);
        view.setLayoutParams(layoutParams);
    }

    @fb8(name = "updateLayoutParamsTyped")
    public static final /* synthetic */ <T extends ViewGroup.LayoutParams> void updateLayoutParamsTyped(View view, gm6<? super T, u1h> gm6Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        t08.reifiedOperationMarker(1, "T");
        gm6Var.invoke(layoutParams);
        view.setLayoutParams(layoutParams);
    }

    public static final void updatePadding(@dza View view, @v1d int i, @v1d int i2, @v1d int i3, @v1d int i4) {
        view.setPadding(i, i2, i3, i4);
    }

    public static /* synthetic */ void updatePadding$default(View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = view.getPaddingLeft();
        }
        if ((i5 & 2) != 0) {
            i2 = view.getPaddingTop();
        }
        if ((i5 & 4) != 0) {
            i3 = view.getPaddingRight();
        }
        if ((i5 & 8) != 0) {
            i4 = view.getPaddingBottom();
        }
        view.setPadding(i, i2, i3, i4);
    }

    public static final void updatePaddingRelative(@dza View view, @v1d int i, @v1d int i2, @v1d int i3, @v1d int i4) {
        view.setPaddingRelative(i, i2, i3, i4);
    }

    public static /* synthetic */ void updatePaddingRelative$default(View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = view.getPaddingStart();
        }
        if ((i5 & 2) != 0) {
            i2 = view.getPaddingTop();
        }
        if ((i5 & 4) != 0) {
            i3 = view.getPaddingEnd();
        }
        if ((i5 & 8) != 0) {
            i4 = view.getPaddingBottom();
        }
        view.setPaddingRelative(i, i2, i3, i4);
    }
}
