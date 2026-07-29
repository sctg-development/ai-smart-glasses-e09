package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.em1;
import defpackage.kya;
import defpackage.l1b;
import defpackage.s45;
import defpackage.vfh;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public int f;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ int b;
        public final /* synthetic */ s45 c;

        public a(View view, int i, s45 s45Var) {
            this.a = view;
            this.b = i;
            this.c = s45Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f == this.b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                s45 s45Var = this.c;
                expandableBehavior.c((View) s45Var, this.a, s45Var.isExpanded(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f = 0;
    }

    private boolean didStateChange(boolean z) {
        if (!z) {
            return this.f == 1;
        }
        int i2 = this.f;
        return i2 == 0 || i2 == 2;
    }

    @l1b
    public static <T extends ExpandableBehavior> T from(@kya View view, @kya Class<T> cls) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.g)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.c behavior = ((CoordinatorLayout.g) layoutParams).getBehavior();
        if (behavior instanceof ExpandableBehavior) {
            return cls.cast(behavior);
        }
        throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @l1b
    public s45 b(@kya CoordinatorLayout coordinatorLayout, @kya View view) {
        List<View> dependencies = coordinatorLayout.getDependencies(view);
        int size = dependencies.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view2 = dependencies.get(i2);
            if (layoutDependsOn(coordinatorLayout, view, view2)) {
                return (s45) view2;
            }
        }
        return null;
    }

    public abstract boolean c(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @em1
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        s45 s45Var = (s45) view2;
        if (!didStateChange(s45Var.isExpanded())) {
            return false;
        }
        this.f = s45Var.isExpanded() ? 1 : 2;
        return c((View) s45Var, view, s45Var.isExpanded(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @em1
    public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya View view, int i2) {
        s45 s45VarB;
        if (vfh.isLaidOut(view) || (s45VarB = b(coordinatorLayout, view)) == null || !didStateChange(s45VarB.isExpanded())) {
            return false;
        }
        int i3 = s45VarB.isExpanded() ? 1 : 2;
        this.f = i3;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i3, s45VarB));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = 0;
    }
}
