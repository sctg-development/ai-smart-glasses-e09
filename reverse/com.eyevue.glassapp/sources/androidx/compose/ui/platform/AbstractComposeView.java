package androidx.compose.ui.platform;

import android.content.Context;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ah8;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.ewh;
import defpackage.gb8;
import defpackage.gtb;
import defpackage.in2;
import defpackage.jm2;
import defpackage.jn2;
import defpackage.k1b;
import defpackage.ll2;
import defpackage.oo3;
import defpackage.oyh;
import defpackage.p9f;
import defpackage.px7;
import defpackage.qm2;
import defpackage.rad;
import defpackage.rk2;
import defpackage.rzg;
import defpackage.u1h;
import defpackage.wk2;
import defpackage.wm6;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeView.android.kt\nandroidx/compose/ui/platform/AbstractComposeView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,461:1\n1#2:462\n*E\n"})
public abstract class AbstractComposeView extends ViewGroup {
    public static final int F = 8;
    public boolean C;

    @k1b
    public WeakReference<jn2> a;

    @k1b
    public IBinder b;

    @k1b
    public in2 c;

    @k1b
    public jn2 d;

    @k1b
    public dm6<u1h> e;
    public boolean f;
    public boolean m;

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-656146368, i, -1, "androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated.<anonymous> (ComposeView.android.kt:258)");
            }
            AbstractComposeView.this.Content(jm2Var, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @gb8
    public AbstractComposeView(@dza Context context) {
        this(context, null, 0, 6, null);
    }

    private final jn2 cacheIfAlive(jn2 jn2Var) {
        jn2 jn2Var2 = isAlive(jn2Var) ? jn2Var : null;
        if (jn2Var2 != null) {
            this.a = new WeakReference<>(jn2Var2);
        }
        return jn2Var;
    }

    private final void checkAddView() {
        if (this.m) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    private final void ensureCompositionCreated() {
        if (this.c == null) {
            try {
                this.m = true;
                this.c = oyh.setContent(this, resolveParentCompositionContext(), wk2.composableLambdaInstance(-656146368, true, new a()));
            } finally {
                this.m = false;
            }
        }
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    @px7
    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final boolean isAlive(jn2 jn2Var) {
        return !(jn2Var instanceof rad) || ((rad) jn2Var).getCurrentState().getValue().compareTo(rad.e.ShuttingDown) > 0;
    }

    private final jn2 resolveParentCompositionContext() {
        jn2 jn2Var;
        jn2 jn2Var2 = this.d;
        if (jn2Var2 != null) {
            return jn2Var2;
        }
        jn2 jn2VarFindViewTreeCompositionContext = ewh.findViewTreeCompositionContext(this);
        jn2 jn2Var3 = null;
        jn2 jn2VarCacheIfAlive = jn2VarFindViewTreeCompositionContext != null ? cacheIfAlive(jn2VarFindViewTreeCompositionContext) : null;
        if (jn2VarCacheIfAlive != null) {
            return jn2VarCacheIfAlive;
        }
        WeakReference<jn2> weakReference = this.a;
        if (weakReference != null && (jn2Var = weakReference.get()) != null && isAlive(jn2Var)) {
            jn2Var3 = jn2Var;
        }
        jn2 jn2Var4 = jn2Var3;
        return jn2Var4 == null ? cacheIfAlive(ewh.getWindowRecomposer(this)) : jn2Var4;
    }

    private final void setParentContext(jn2 jn2Var) {
        if (this.d != jn2Var) {
            this.d = jn2Var;
            if (jn2Var != null) {
                this.a = null;
            }
            in2 in2Var = this.c;
            if (in2Var != null) {
                in2Var.dispose();
                this.c = null;
                if (isAttachedToWindow()) {
                    ensureCompositionCreated();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.b != iBinder) {
            this.b = iBinder;
            this.a = null;
        }
    }

    @rzg
    @rk2
    public abstract void Content(@k1b jm2 jm2Var, int i);

    @Override // android.view.ViewGroup
    public void addView(@k1b View view) {
        checkAddView();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(@k1b View view, int i, @k1b ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void createComposition() {
        if (this.d == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        ensureCompositionCreated();
    }

    public final void disposeComposition() {
        in2 in2Var = this.c;
        if (in2Var != null) {
            in2Var.dispose();
        }
        this.c = null;
        requestLayout();
    }

    public final boolean getHasComposition() {
        return this.c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f;
    }

    public void internalOnLayout$ui_release(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void internalOnMeasure$ui_release(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(childAt.getMeasuredWidth() + getPaddingLeft() + getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.ViewGroup
    public boolean isTransitionGroup() {
        return !this.C || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            ensureCompositionCreated();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        internalOnLayout$ui_release(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ensureCompositionCreated();
        internalOnMeasure$ui_release(i, i2);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i);
    }

    public final void setParentCompositionContext(@k1b jn2 jn2Var) {
        setParentContext(jn2Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.f = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((gtb) childAt).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.C = true;
    }

    public final void setViewCompositionStrategy(@dza d dVar) {
        dm6<u1h> dm6Var = this.e;
        if (dm6Var != null) {
            dm6Var.invoke();
        }
        this.e = dVar.installFor(this);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @gb8
    public AbstractComposeView(@dza Context context, @k1b AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ AbstractComposeView(Context context, AttributeSet attributeSet, int i, int i2, oo3 oo3Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.view.ViewGroup
    public void addView(@k1b View view, int i) {
        checkAddView();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(@k1b View view, int i, @k1b ViewGroup.LayoutParams layoutParams, boolean z) {
        checkAddView();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @gb8
    public AbstractComposeView(@dza Context context, @k1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        this.e = d.a.getDefault().installFor(this);
    }

    @Override // android.view.ViewGroup
    public void addView(@k1b View view, int i, int i2) {
        checkAddView();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(@k1b View view, @k1b ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(@k1b View view, int i, @k1b ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        super.addView(view, i, layoutParams);
    }
}
