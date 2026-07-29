package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.a17;
import defpackage.cu2;
import defpackage.hkh;
import defpackage.iu2;
import defpackage.ju2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mu2;
import defpackage.nrf;
import defpackage.pxf;
import defpackage.rc4;
import defpackage.wpb;
import defpackage.wt0;
import defpackage.zea;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static final String r1 = "ConstraintLayout-2.1.4";
    public static final String s1 = "ConstraintLayout";
    public static final boolean t1 = true;
    public static final boolean u1 = false;
    public static final boolean v1 = false;
    public static final boolean w1 = false;
    public static final boolean x1 = false;
    public static final int y1 = 0;
    public static e z1;
    public boolean C;
    public int F;
    public d H;
    public androidx.constraintlayout.widget.b L;
    public int M;
    public HashMap<String, Integer> N;
    public int Q;
    public SparseArray<View> a;
    public ArrayList<ConstraintHelper> b;
    public ju2 c;
    public int d;
    public int e;
    public int f;
    public int g1;
    public int h1;
    public int i1;
    public int j1;
    public int k1;
    public SparseArray<iu2> l1;
    public int m;
    public mu2 m1;
    public zea n1;
    public c o1;
    public int p1;
    public int q1;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[iu2.b.values().length];
            a = iArr;
            try {
                iArr[iu2.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[iu2.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[iu2.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[iu2.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class c implements wt0.b {
        public ConstraintLayout a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public c(ConstraintLayout l) {
            this.a = l;
        }

        private boolean isSimilarSpec(int lastMeasureSpec, int spec, int widgetSize) {
            if (lastMeasureSpec == spec) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(lastMeasureSpec);
            View.MeasureSpec.getSize(lastMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(spec);
            int size = View.MeasureSpec.getSize(spec);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && widgetSize == size;
            }
            return false;
        }

        public void captureLayoutInfo(int widthSpec, int heightSpec, int top, int bottom, int width, int height) {
            this.b = top;
            this.c = bottom;
            this.d = width;
            this.e = height;
            this.f = widthSpec;
            this.g = heightSpec;
        }

        @Override // wt0.b
        public final void didMeasures() {
            int childCount = this.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.a.getChildAt(i);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).updatePostMeasure(this.a);
                }
            }
            int size = this.a.b.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ((ConstraintHelper) this.a.b.get(i2)).updatePostMeasure(this.a);
                }
            }
        }

        @Override // wt0.b
        @nrf({"WrongCall"})
        public final void measure(iu2 widget, wt0.a measure) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int iMakeMeasureSpec3;
            int i;
            if (widget == null) {
                return;
            }
            if (widget.getVisibility() == 8 && !widget.isInPlaceholder()) {
                measure.e = 0;
                measure.f = 0;
                measure.g = 0;
                return;
            }
            if (widget.getParent() == null) {
                return;
            }
            iu2.b bVar = measure.a;
            iu2.b bVar2 = measure.b;
            int i2 = measure.c;
            int i3 = measure.d;
            int i4 = this.b + this.c;
            int i5 = this.d;
            View view = (View) widget.getCompanionWidget();
            int[] iArr = a.a;
            int i6 = iArr[bVar.ordinal()];
            if (i6 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
            } else if (i6 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i5, -2);
            } else if (i6 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i5 + widget.getHorizontalMargin(), -1);
            } else if (i6 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i5, -2);
                boolean z = widget.w == 1;
                int i7 = measure.j;
                if (i7 == wt0.a.l || i7 == wt0.a.m) {
                    boolean z2 = view.getMeasuredHeight() == widget.getHeight();
                    if (measure.j == wt0.a.m || !z || ((z && z2) || (view instanceof Placeholder) || widget.isResolvedHorizontally())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(widget.getWidth(), 1073741824);
                    }
                }
            }
            int i8 = iArr[bVar2.ordinal()];
            if (i8 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            } else if (i8 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4, -2);
            } else if (i8 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4 + widget.getVerticalMargin(), -1);
            } else if (i8 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4, -2);
                boolean z3 = widget.x == 1;
                int i9 = measure.j;
                if (i9 == wt0.a.l || i9 == wt0.a.m) {
                    boolean z4 = view.getMeasuredWidth() == widget.getWidth();
                    if (measure.j == wt0.a.m || !z3 || ((z3 && z4) || (view instanceof Placeholder) || widget.isResolvedVertically())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(widget.getHeight(), 1073741824);
                    }
                }
            }
            ju2 ju2Var = (ju2) widget.getParent();
            if (ju2Var != null && wpb.enabled(ConstraintLayout.this.F, 256) && view.getMeasuredWidth() == widget.getWidth() && view.getMeasuredWidth() < ju2Var.getWidth() && view.getMeasuredHeight() == widget.getHeight() && view.getMeasuredHeight() < ju2Var.getHeight() && view.getBaseline() == widget.getBaselineDistance() && !widget.isMeasureRequested() && isSimilarSpec(widget.getLastHorizontalMeasureSpec(), iMakeMeasureSpec, widget.getWidth()) && isSimilarSpec(widget.getLastVerticalMeasureSpec(), iMakeMeasureSpec2, widget.getHeight())) {
                measure.e = widget.getWidth();
                measure.f = widget.getHeight();
                measure.g = widget.getBaselineDistance();
                return;
            }
            iu2.b bVar3 = iu2.b.MATCH_CONSTRAINT;
            boolean z5 = bVar == bVar3;
            boolean z6 = bVar2 == bVar3;
            iu2.b bVar4 = iu2.b.MATCH_PARENT;
            boolean z7 = bVar2 == bVar4 || bVar2 == iu2.b.FIXED;
            boolean z8 = bVar == bVar4 || bVar == iu2.b.FIXED;
            boolean z9 = z5 && widget.f0 > 0.0f;
            boolean z10 = z6 && widget.f0 > 0.0f;
            if (view == null) {
                return;
            }
            b bVar5 = (b) view.getLayoutParams();
            int i10 = measure.j;
            if (i10 != wt0.a.l && i10 != wt0.a.m && z5 && widget.w == 0 && z6 && widget.x == 0) {
                i = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof VirtualLayout) && (widget instanceof hkh)) {
                    ((VirtualLayout) view).onMeasure((hkh) widget, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                widget.setLastMeasureSpec(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i11 = widget.z;
                iMax = i11 > 0 ? Math.max(i11, measuredWidth) : measuredWidth;
                int i12 = widget.A;
                if (i12 > 0) {
                    iMax = Math.min(i12, iMax);
                }
                int i13 = widget.C;
                iMax2 = i13 > 0 ? Math.max(i13, measuredHeight) : measuredHeight;
                int i14 = widget.D;
                if (i14 > 0) {
                    iMax2 = Math.min(i14, iMax2);
                }
                if (!wpb.enabled(ConstraintLayout.this.F, 1)) {
                    if (z9 && z7) {
                        iMax = (int) ((iMax2 * widget.f0) + 0.5f);
                    } else if (z10 && z8) {
                        iMax2 = (int) ((iMax / widget.f0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec3 = iMakeMeasureSpec;
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    iMakeMeasureSpec3 = iMakeMeasureSpec;
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    widget.setLastMeasureSpec(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i = -1;
            }
            boolean z11 = baseline != i;
            measure.i = (iMax == measure.c && iMax2 == measure.d) ? false : true;
            if (bVar5.g0) {
                z11 = true;
            }
            if (z11 && baseline != -1 && widget.getBaselineDistance() != baseline) {
                measure.i = true;
            }
            measure.e = iMax;
            measure.f = iMax2;
            measure.h = z11;
            measure.g = baseline;
        }
    }

    public ConstraintLayout(@kya Context context) {
        super(context);
        this.a = new SparseArray<>();
        this.b = new ArrayList<>(4);
        this.c = new ju2();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.m = Integer.MAX_VALUE;
        this.C = true;
        this.F = 257;
        this.H = null;
        this.L = null;
        this.M = -1;
        this.N = new HashMap<>();
        this.Q = -1;
        this.g1 = -1;
        this.h1 = -1;
        this.i1 = -1;
        this.j1 = 0;
        this.k1 = 0;
        this.l1 = new SparseArray<>();
        this.o1 = new c(this);
        this.p1 = 0;
        this.q1 = 0;
        init(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static e getSharedValues() {
        if (z1 == null) {
            z1 = new e();
        }
        return z1;
    }

    private final iu2 getTargetWidget(int id) {
        if (id == 0) {
            return this.c;
        }
        View viewFindViewById = this.a.get(id);
        if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.c;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).v0;
    }

    private void init(AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        this.c.setCompanionWidget(this);
        this.c.setMeasurer(this.o1);
        this.a.put(getId(), this);
        this.H = null;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ConstraintLayout_Layout, defStyleAttr, defStyleRes);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.d);
                } else if (index == R.styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.e);
                } else if (index == R.styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == R.styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.m = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.m);
                } else if (index == R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.F = typedArrayObtainStyledAttributes.getInt(index, this.F);
                } else if (index == R.styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            f(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.L = null;
                        }
                    }
                } else if (index == R.styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.H = dVar;
                        dVar.load(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.H = null;
                    }
                    this.M = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.c.setOptimizationLevel(this.F);
    }

    private void markHierarchyDirty() {
        this.C = true;
        this.Q = -1;
        this.g1 = -1;
        this.h1 = -1;
        this.i1 = -1;
        this.j1 = 0;
        this.k1 = 0;
    }

    private void setChildrenConstraints() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            iu2 viewWidget = getViewWidget(getChildAt(i));
            if (viewWidget != null) {
                viewWidget.reset();
            }
        }
        if (zIsInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    getTargetWidget(childAt.getId()).setDebugName(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.M != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.M && (childAt2 instanceof Constraints)) {
                    this.H = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        d dVar = this.H;
        if (dVar != null) {
            dVar.h(this, true);
        }
        this.c.removeAllChildren();
        int size = this.b.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                this.b.get(i4).updatePreLayout(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt3 = getChildAt(i5);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).updatePreLayout(this);
            }
        }
        this.l1.clear();
        this.l1.put(0, this.c);
        this.l1.put(getId(), this.c);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            this.l1.put(childAt4.getId(), getViewWidget(childAt4));
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            iu2 viewWidget2 = getViewWidget(childAt5);
            if (viewWidget2 != null) {
                b bVar = (b) childAt5.getLayoutParams();
                this.c.add(viewWidget2);
                c(zIsInEditMode, childAt5, viewWidget2, bVar, this.l1);
            }
        }
    }

    private void setWidgetBaseline(iu2 widget, b layoutParams, SparseArray<iu2> idToWidget, int baselineTarget, cu2.b type) {
        View view = this.a.get(baselineTarget);
        iu2 iu2Var = idToWidget.get(baselineTarget);
        if (iu2Var == null || view == null || !(view.getLayoutParams() instanceof b)) {
            return;
        }
        layoutParams.g0 = true;
        cu2.b bVar = cu2.b.BASELINE;
        if (type == bVar) {
            b bVar2 = (b) view.getLayoutParams();
            bVar2.g0 = true;
            bVar2.v0.setHasBaseline(true);
        }
        widget.getAnchor(bVar).connect(iu2Var.getAnchor(type), layoutParams.D, layoutParams.C, true);
        widget.setHasBaseline(true);
        widget.getAnchor(cu2.b.TOP).reset();
        widget.getAnchor(cu2.b.BOTTOM).reset();
    }

    private boolean updateHierarchy() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
        }
        if (z) {
            setChildrenConstraints();
        }
        return z;
    }

    public void c(boolean isInEditMode, View child, iu2 widget, b layoutParams, SparseArray<iu2> idToWidget) {
        iu2 iu2Var;
        iu2 iu2Var2;
        iu2 iu2Var3;
        iu2 iu2Var4;
        int i;
        layoutParams.validate();
        layoutParams.w0 = false;
        widget.setVisibility(child.getVisibility());
        if (layoutParams.j0) {
            widget.setInPlaceholder(true);
            widget.setVisibility(8);
        }
        widget.setCompanionWidget(child);
        if (child instanceof ConstraintHelper) {
            ((ConstraintHelper) child).resolveRtl(widget, this.c.isRtl());
        }
        if (layoutParams.h0) {
            a17 a17Var = (a17) widget;
            int i2 = layoutParams.s0;
            int i3 = layoutParams.t0;
            float f = layoutParams.u0;
            if (f != -1.0f) {
                a17Var.setGuidePercent(f);
                return;
            } else if (i2 != -1) {
                a17Var.setGuideBegin(i2);
                return;
            } else {
                if (i3 != -1) {
                    a17Var.setGuideEnd(i3);
                    return;
                }
                return;
            }
        }
        int i4 = layoutParams.l0;
        int i5 = layoutParams.m0;
        int i6 = layoutParams.n0;
        int i7 = layoutParams.o0;
        int i8 = layoutParams.p0;
        int i9 = layoutParams.q0;
        float f2 = layoutParams.r0;
        int i10 = layoutParams.p;
        if (i10 != -1) {
            iu2 iu2Var5 = idToWidget.get(i10);
            if (iu2Var5 != null) {
                widget.connectCircularConstraint(iu2Var5, layoutParams.r, layoutParams.q);
            }
        } else {
            if (i4 != -1) {
                iu2 iu2Var6 = idToWidget.get(i4);
                if (iu2Var6 != null) {
                    cu2.b bVar = cu2.b.LEFT;
                    widget.immediateConnect(bVar, iu2Var6, bVar, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i8);
                }
            } else if (i5 != -1 && (iu2Var = idToWidget.get(i5)) != null) {
                widget.immediateConnect(cu2.b.LEFT, iu2Var, cu2.b.RIGHT, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i8);
            }
            if (i6 != -1) {
                iu2 iu2Var7 = idToWidget.get(i6);
                if (iu2Var7 != null) {
                    widget.immediateConnect(cu2.b.RIGHT, iu2Var7, cu2.b.LEFT, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i9);
                }
            } else if (i7 != -1 && (iu2Var2 = idToWidget.get(i7)) != null) {
                cu2.b bVar2 = cu2.b.RIGHT;
                widget.immediateConnect(bVar2, iu2Var2, bVar2, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i9);
            }
            int i11 = layoutParams.i;
            if (i11 != -1) {
                iu2 iu2Var8 = idToWidget.get(i11);
                if (iu2Var8 != null) {
                    cu2.b bVar3 = cu2.b.TOP;
                    widget.immediateConnect(bVar3, iu2Var8, bVar3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.x);
                }
            } else {
                int i12 = layoutParams.j;
                if (i12 != -1 && (iu2Var3 = idToWidget.get(i12)) != null) {
                    widget.immediateConnect(cu2.b.TOP, iu2Var3, cu2.b.BOTTOM, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.x);
                }
            }
            int i13 = layoutParams.k;
            if (i13 != -1) {
                iu2 iu2Var9 = idToWidget.get(i13);
                if (iu2Var9 != null) {
                    widget.immediateConnect(cu2.b.BOTTOM, iu2Var9, cu2.b.TOP, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.z);
                }
            } else {
                int i14 = layoutParams.l;
                if (i14 != -1 && (iu2Var4 = idToWidget.get(i14)) != null) {
                    cu2.b bVar4 = cu2.b.BOTTOM;
                    widget.immediateConnect(bVar4, iu2Var4, bVar4, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.z);
                }
            }
            int i15 = layoutParams.m;
            if (i15 != -1) {
                setWidgetBaseline(widget, layoutParams, idToWidget, i15, cu2.b.BASELINE);
            } else {
                int i16 = layoutParams.n;
                if (i16 != -1) {
                    setWidgetBaseline(widget, layoutParams, idToWidget, i16, cu2.b.TOP);
                } else {
                    int i17 = layoutParams.o;
                    if (i17 != -1) {
                        setWidgetBaseline(widget, layoutParams, idToWidget, i17, cu2.b.BOTTOM);
                    }
                }
            }
            if (f2 >= 0.0f) {
                widget.setHorizontalBiasPercent(f2);
            }
            float f3 = layoutParams.H;
            if (f3 >= 0.0f) {
                widget.setVerticalBiasPercent(f3);
            }
        }
        if (isInEditMode && ((i = layoutParams.X) != -1 || layoutParams.Y != -1)) {
            widget.setOrigin(i, layoutParams.Y);
        }
        if (layoutParams.e0) {
            widget.setHorizontalDimensionBehaviour(iu2.b.FIXED);
            widget.setWidth(((ViewGroup.MarginLayoutParams) layoutParams).width);
            if (((ViewGroup.MarginLayoutParams) layoutParams).width == -2) {
                widget.setHorizontalDimensionBehaviour(iu2.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1) {
            if (layoutParams.a0) {
                widget.setHorizontalDimensionBehaviour(iu2.b.MATCH_CONSTRAINT);
            } else {
                widget.setHorizontalDimensionBehaviour(iu2.b.MATCH_PARENT);
            }
            widget.getAnchor(cu2.b.LEFT).g = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            widget.getAnchor(cu2.b.RIGHT).g = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            widget.setHorizontalDimensionBehaviour(iu2.b.MATCH_CONSTRAINT);
            widget.setWidth(0);
        }
        if (layoutParams.f0) {
            widget.setVerticalDimensionBehaviour(iu2.b.FIXED);
            widget.setHeight(((ViewGroup.MarginLayoutParams) layoutParams).height);
            if (((ViewGroup.MarginLayoutParams) layoutParams).height == -2) {
                widget.setVerticalDimensionBehaviour(iu2.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
            if (layoutParams.b0) {
                widget.setVerticalDimensionBehaviour(iu2.b.MATCH_CONSTRAINT);
            } else {
                widget.setVerticalDimensionBehaviour(iu2.b.MATCH_PARENT);
            }
            widget.getAnchor(cu2.b.TOP).g = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            widget.getAnchor(cu2.b.BOTTOM).g = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        } else {
            widget.setVerticalDimensionBehaviour(iu2.b.MATCH_CONSTRAINT);
            widget.setHeight(0);
        }
        widget.setDimensionRatio(layoutParams.I);
        widget.setHorizontalWeight(layoutParams.L);
        widget.setVerticalWeight(layoutParams.M);
        widget.setHorizontalChainStyle(layoutParams.N);
        widget.setVerticalChainStyle(layoutParams.O);
        widget.setWrapBehaviorInParent(layoutParams.d0);
        widget.setHorizontalMatchStyle(layoutParams.P, layoutParams.R, layoutParams.T, layoutParams.V);
        widget.setVerticalMatchStyle(layoutParams.Q, layoutParams.S, layoutParams.U, layoutParams.W);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return p instanceof b;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.b.get(i).updatePreDraw(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public boolean e() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void f(int id) {
        this.L = new androidx.constraintlayout.widget.b(getContext(), this, id);
    }

    public void fillMetrics(zea metrics) {
        this.n1 = metrics;
        this.c.fillMetrics(metrics);
    }

    @Override // android.view.View
    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    public void g(int widthMeasureSpec, int heightMeasureSpec, int measuredWidth, int measuredHeight, boolean isWidthMeasuredTooSmall, boolean isHeightMeasuredTooSmall) {
        c cVar = this.o1;
        int i = cVar.e;
        int iResolveSizeAndState = View.resolveSizeAndState(measuredWidth + cVar.d, widthMeasureSpec, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(measuredHeight + i, heightMeasureSpec, 0) & 16777215;
        int iMin = Math.min(this.f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.m, iResolveSizeAndState2);
        if (isWidthMeasuredTooSmall) {
            iMin |= 16777216;
        }
        if (isHeightMeasuredTooSmall) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.Q = iMin;
        this.g1 = iMin2;
    }

    public Object getDesignInformation(int type, Object value) {
        if (type != 0 || !(value instanceof String)) {
            return null;
        }
        String str = (String) value;
        HashMap<String, Integer> map = this.N;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.N.get(str);
    }

    public int getMaxHeight() {
        return this.m;
    }

    public int getMaxWidth() {
        return this.f;
    }

    public int getMinHeight() {
        return this.e;
    }

    public int getMinWidth() {
        return this.d;
    }

    public int getOptimizationLevel() {
        return this.c.getOptimizationLevel();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.c.o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.c.o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.c.o = d.V1;
            }
        }
        if (this.c.getDebugName() == null) {
            ju2 ju2Var = this.c;
            ju2Var.setDebugName(ju2Var.o);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" setDebugName ");
            sb2.append(this.c.getDebugName());
        }
        for (iu2 iu2Var : this.c.getChildren()) {
            View view = (View) iu2Var.getCompanionWidget();
            if (view != null) {
                if (iu2Var.o == null && (id = view.getId()) != -1) {
                    iu2Var.o = getContext().getResources().getResourceEntryName(id);
                }
                if (iu2Var.getDebugName() == null) {
                    iu2Var.setDebugName(iu2Var.o);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(" setDebugName ");
                    sb3.append(iu2Var.getDebugName());
                }
            }
        }
        this.c.getSceneString(sb);
        return sb.toString();
    }

    public View getViewById(int id) {
        return this.a.get(id);
    }

    public final iu2 getViewWidget(View view) {
        if (view == this) {
            return this.c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).v0;
        }
        return null;
    }

    public void h(ju2 layout, int optimizationLevel, int widthMeasureSpec, int heightMeasureSpec) {
        int iMax;
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int iMax2 = Math.max(0, getPaddingTop());
        int iMax3 = Math.max(0, getPaddingBottom());
        int i = iMax2 + iMax3;
        int paddingWidth = getPaddingWidth();
        this.o1.captureLayoutInfo(widthMeasureSpec, heightMeasureSpec, iMax2, iMax3, paddingWidth, i);
        int iMax4 = Math.max(0, getPaddingStart());
        int iMax5 = Math.max(0, getPaddingEnd());
        if (iMax4 > 0 || iMax5 > 0) {
            iMax = e() ? iMax5 : iMax4;
        } else {
            iMax = Math.max(0, getPaddingLeft());
        }
        int i2 = size - paddingWidth;
        int i3 = size2 - i;
        i(layout, mode, i2, mode2, i3);
        layout.measure(optimizationLevel, mode, i2, mode2, i3, this.Q, this.g1, iMax, iMax2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 iu2$b) = (r2v3 iu2$b), (r2v0 iu2$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    public void i(ju2 layout, int widthMode, int widthSize, int heightMode, int heightSize) {
        iu2.b bVar;
        c cVar = this.o1;
        int i = cVar.e;
        int i2 = cVar.d;
        iu2.b bVar2 = iu2.b.FIXED;
        int childCount = getChildCount();
        if (widthMode == Integer.MIN_VALUE) {
            bVar = iu2.b.WRAP_CONTENT;
            if (childCount == 0) {
                widthSize = Math.max(0, this.d);
            }
        } else if (widthMode == 0) {
            bVar = iu2.b.WRAP_CONTENT;
            widthSize = childCount == 0 ? Math.max(0, this.d) : 0;
        } else if (widthMode != 1073741824) {
            bVar = bVar2;
        } else {
            widthSize = Math.min(this.f - i2, widthSize);
            bVar = bVar2;
        }
        if (heightMode == Integer.MIN_VALUE) {
            bVar2 = iu2.b.WRAP_CONTENT;
            if (childCount == 0) {
                heightSize = Math.max(0, this.e);
            }
        } else if (heightMode == 0) {
            bVar2 = iu2.b.WRAP_CONTENT;
            if (childCount == 0) {
                heightSize = Math.max(0, this.e);
            } else {
                heightSize = 0;
            }
        } else if (heightMode != 1073741824) {
            heightSize = 0;
        } else {
            heightSize = Math.min(this.m - i, heightSize);
        }
        if (widthSize != layout.getWidth() || heightSize != layout.getHeight()) {
            layout.invalidateMeasures();
        }
        layout.setX(0);
        layout.setY(0);
        layout.setMaxWidth(this.f - i2);
        layout.setMaxHeight(this.m - i);
        layout.setMinWidth(0);
        layout.setMinHeight(0);
        layout.setHorizontalDimensionBehaviour(bVar);
        layout.setWidth(widthSize);
        layout.setVerticalDimensionBehaviour(bVar2);
        layout.setHeight(heightSize);
        layout.setMinWidth(this.d - i2);
        layout.setMinHeight(this.e - i);
    }

    public void loadLayoutDescription(int layoutDescription) {
        if (layoutDescription == 0) {
            this.L = null;
            return;
        }
        try {
            this.L = new androidx.constraintlayout.widget.b(getContext(), this, layoutDescription);
        } catch (Resources.NotFoundException unused) {
            this.L = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            b bVar = (b) childAt.getLayoutParams();
            iu2 iu2Var = bVar.v0;
            if ((childAt.getVisibility() != 8 || bVar.h0 || bVar.i0 || bVar.k0 || zIsInEditMode) && !bVar.j0) {
                int x = iu2Var.getX();
                int y = iu2Var.getY();
                int width = iu2Var.getWidth() + x;
                int height = iu2Var.getHeight() + y;
                childAt.layout(x, y, width, height);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(x, y, width, height);
                }
            }
        }
        int size = this.b.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.b.get(i2).updatePostLayout(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.p1 == widthMeasureSpec) {
            int i = this.q1;
        }
        if (!this.C) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (getChildAt(i2).isLayoutRequested()) {
                    this.C = true;
                    break;
                }
            }
        }
        this.p1 = widthMeasureSpec;
        this.q1 = heightMeasureSpec;
        this.c.setRtl(e());
        if (this.C) {
            this.C = false;
            if (updateHierarchy()) {
                this.c.updateHierarchy();
            }
        }
        h(this.c, this.F, widthMeasureSpec, heightMeasureSpec);
        g(widthMeasureSpec, heightMeasureSpec, this.c.getWidth(), this.c.getHeight(), this.c.isWidthMeasuredTooSmall(), this.c.isHeightMeasuredTooSmall());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        iu2 viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof a17)) {
            b bVar = (b) view.getLayoutParams();
            a17 a17Var = new a17();
            bVar.v0 = a17Var;
            bVar.h0 = true;
            a17Var.setOrientation(bVar.Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.validateParams();
            ((b) view.getLayoutParams()).i0 = true;
            if (!this.b.contains(constraintHelper)) {
                this.b.add(constraintHelper);
            }
        }
        this.a.put(view.getId(), view);
        this.C = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.a.remove(view.getId());
        this.c.remove(getViewWidget(view));
        this.b.remove(view);
        this.C = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    public void setConstraintSet(d set) {
        this.H = set;
    }

    public void setDesignInformation(int type, Object value1, Object value2) {
        if (type == 0 && (value1 instanceof String) && (value2 instanceof Integer)) {
            if (this.N == null) {
                this.N = new HashMap<>();
            }
            String strSubstring = (String) value1;
            int iIndexOf = strSubstring.indexOf(rc4.b);
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) value2;
            num.intValue();
            this.N.put(strSubstring, num);
        }
    }

    @Override // android.view.View
    public void setId(int id) {
        this.a.remove(getId());
        super.setId(id);
        this.a.put(getId(), this);
    }

    public void setMaxHeight(int value) {
        if (value == this.m) {
            return;
        }
        this.m = value;
        requestLayout();
    }

    public void setMaxWidth(int value) {
        if (value == this.f) {
            return;
        }
        this.f = value;
        requestLayout();
    }

    public void setMinHeight(int value) {
        if (value == this.e) {
            return;
        }
        this.e = value;
        requestLayout();
    }

    public void setMinWidth(int value) {
        if (value == this.d) {
            return;
        }
        this.d = value;
        requestLayout();
    }

    public void setOnConstraintsChanged(mu2 constraintsChangedListener) {
        this.m1 = constraintsChangedListener;
        androidx.constraintlayout.widget.b bVar = this.L;
        if (bVar != null) {
            bVar.setOnConstraintsChanged(constraintsChangedListener);
        }
    }

    public void setOptimizationLevel(int level) {
        this.F = level;
        this.c.setOptimizationLevel(level);
    }

    public void setState(int id, int screenWidth, int screenHeight) {
        androidx.constraintlayout.widget.b bVar = this.L;
        if (bVar != null) {
            bVar.updateConstraints(id, screenWidth, screenHeight);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public b generateLayoutParams(AttributeSet attrs) {
        return new b(getContext(), attrs);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        return new b(p);
    }

    public ConstraintLayout(@kya Context context, @l1b AttributeSet attrs) {
        super(context, attrs);
        this.a = new SparseArray<>();
        this.b = new ArrayList<>(4);
        this.c = new ju2();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.m = Integer.MAX_VALUE;
        this.C = true;
        this.F = 257;
        this.H = null;
        this.L = null;
        this.M = -1;
        this.N = new HashMap<>();
        this.Q = -1;
        this.g1 = -1;
        this.h1 = -1;
        this.i1 = -1;
        this.j1 = 0;
        this.k1 = 0;
        this.l1 = new SparseArray<>();
        this.o1 = new c(this);
        this.p1 = 0;
        this.q1 = 0;
        init(attrs, 0, 0);
    }

    public ConstraintLayout(@kya Context context, @l1b AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.a = new SparseArray<>();
        this.b = new ArrayList<>(4);
        this.c = new ju2();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.m = Integer.MAX_VALUE;
        this.C = true;
        this.F = 257;
        this.H = null;
        this.L = null;
        this.M = -1;
        this.N = new HashMap<>();
        this.Q = -1;
        this.g1 = -1;
        this.h1 = -1;
        this.i1 = -1;
        this.j1 = 0;
        this.k1 = 0;
        this.l1 = new SparseArray<>();
        this.o1 = new c(this);
        this.p1 = 0;
        this.q1 = 0;
        init(attrs, defStyleAttr, 0);
    }

    @pxf(21)
    public ConstraintLayout(@kya Context context, @l1b AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.a = new SparseArray<>();
        this.b = new ArrayList<>(4);
        this.c = new ju2();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.m = Integer.MAX_VALUE;
        this.C = true;
        this.F = 257;
        this.H = null;
        this.L = null;
        this.M = -1;
        this.N = new HashMap<>();
        this.Q = -1;
        this.g1 = -1;
        this.h1 = -1;
        this.i1 = -1;
        this.j1 = 0;
        this.k1 = 0;
        this.l1 = new SparseArray<>();
        this.o1 = new c(this);
        this.p1 = 0;
        this.q1 = 0;
        init(attrs, defStyleAttr, defStyleRes);
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public static final int A0 = Integer.MIN_VALUE;
        public static final int B0 = 0;
        public static final int C0 = 1;
        public static final int D0 = 1;
        public static final int E0 = 2;
        public static final int F0 = 3;
        public static final int G0 = 4;
        public static final int H0 = 5;
        public static final int I0 = 6;
        public static final int J0 = 7;
        public static final int K0 = 8;
        public static final int L0 = 1;
        public static final int M0 = 0;
        public static final int N0 = 2;
        public static final int O0 = 0;
        public static final int P0 = 1;
        public static final int Q0 = 2;
        public static final int R0 = 0;
        public static final int S0 = 1;
        public static final int T0 = 2;
        public static final int U0 = 3;
        public static final int x0 = 0;
        public static final int y0 = 0;
        public static final int z0 = -1;
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean E;
        public boolean F;
        public float G;
        public float H;
        public String I;
        public float J;
        public int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;
        public int a;
        public boolean a0;
        public int b;
        public boolean b0;
        public float c;
        public String c0;
        public boolean d;
        public int d0;
        public int e;
        public boolean e0;
        public int f;
        public boolean f0;
        public int g;
        public boolean g0;
        public int h;
        public boolean h0;
        public int i;
        public boolean i0;
        public int j;
        public boolean j0;
        public int k;
        public boolean k0;
        public int l;
        public int l0;
        public int m;
        public int m0;
        public int n;
        public int n0;
        public int o;
        public int o0;
        public int p;
        public int p0;
        public int q;
        public int q0;
        public float r;
        public float r0;
        public int s;
        public int s0;
        public int t;
        public int t0;
        public int u;
        public float u0;
        public int v;
        public iu2 v0;
        public int w;
        public boolean w0;
        public int x;
        public int y;
        public int z;

        public static class a {
            public static final int A = 26;
            public static final int B = 27;
            public static final int C = 28;
            public static final int D = 29;
            public static final int E = 30;
            public static final int F = 31;
            public static final int G = 32;
            public static final int H = 33;
            public static final int I = 34;
            public static final int J = 35;
            public static final int K = 36;
            public static final int L = 37;
            public static final int M = 38;
            public static final int N = 39;
            public static final int O = 40;
            public static final int P = 41;
            public static final int Q = 42;
            public static final int R = 43;
            public static final int S = 44;
            public static final int T = 45;
            public static final int U = 46;
            public static final int V = 47;
            public static final int W = 48;
            public static final int X = 49;
            public static final int Y = 50;
            public static final int Z = 51;
            public static final int a = 0;
            public static final int a0 = 52;
            public static final int b = 1;
            public static final int b0 = 53;
            public static final int c = 2;
            public static final int c0 = 54;
            public static final int d = 3;
            public static final int d0 = 55;
            public static final int e = 4;
            public static final int e0 = 64;
            public static final int f = 5;
            public static final int f0 = 65;
            public static final int g = 6;
            public static final int g0 = 66;
            public static final int h = 7;
            public static final int h0 = 67;
            public static final int i = 8;
            public static final SparseIntArray i0;
            public static final int j = 9;
            public static final int k = 10;
            public static final int l = 11;
            public static final int m = 12;
            public static final int n = 13;
            public static final int o = 14;
            public static final int p = 15;
            public static final int q = 16;
            public static final int r = 17;
            public static final int s = 18;
            public static final int t = 19;
            public static final int u = 20;
            public static final int v = 21;
            public static final int w = 22;
            public static final int x = 23;
            public static final int y = 24;
            public static final int z = 25;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                i0 = sparseIntArray;
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_guidelineUseRtl, 67);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }

            private a() {
            }
        }

        public b(b source) {
            super((ViewGroup.MarginLayoutParams) source);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = true;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            this.q = 0;
            this.r = 0.0f;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = Integer.MIN_VALUE;
            this.x = Integer.MIN_VALUE;
            this.y = Integer.MIN_VALUE;
            this.z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.a0 = false;
            this.b0 = false;
            this.c0 = null;
            this.d0 = 0;
            this.e0 = true;
            this.f0 = true;
            this.g0 = false;
            this.h0 = false;
            this.i0 = false;
            this.j0 = false;
            this.k0 = false;
            this.l0 = -1;
            this.m0 = -1;
            this.n0 = -1;
            this.o0 = -1;
            this.p0 = Integer.MIN_VALUE;
            this.q0 = Integer.MIN_VALUE;
            this.r0 = 0.5f;
            this.v0 = new iu2();
            this.w0 = false;
            this.a = source.a;
            this.b = source.b;
            this.c = source.c;
            this.d = source.d;
            this.e = source.e;
            this.f = source.f;
            this.g = source.g;
            this.h = source.h;
            this.i = source.i;
            this.j = source.j;
            this.k = source.k;
            this.l = source.l;
            this.m = source.m;
            this.n = source.n;
            this.o = source.o;
            this.p = source.p;
            this.q = source.q;
            this.r = source.r;
            this.s = source.s;
            this.t = source.t;
            this.u = source.u;
            this.v = source.v;
            this.w = source.w;
            this.x = source.x;
            this.y = source.y;
            this.z = source.z;
            this.A = source.A;
            this.B = source.B;
            this.C = source.C;
            this.D = source.D;
            this.G = source.G;
            this.H = source.H;
            this.I = source.I;
            this.J = source.J;
            this.K = source.K;
            this.L = source.L;
            this.M = source.M;
            this.N = source.N;
            this.O = source.O;
            this.a0 = source.a0;
            this.b0 = source.b0;
            this.P = source.P;
            this.Q = source.Q;
            this.R = source.R;
            this.T = source.T;
            this.S = source.S;
            this.U = source.U;
            this.V = source.V;
            this.W = source.W;
            this.X = source.X;
            this.Y = source.Y;
            this.Z = source.Z;
            this.e0 = source.e0;
            this.f0 = source.f0;
            this.g0 = source.g0;
            this.h0 = source.h0;
            this.l0 = source.l0;
            this.m0 = source.m0;
            this.n0 = source.n0;
            this.o0 = source.o0;
            this.p0 = source.p0;
            this.q0 = source.q0;
            this.r0 = source.r0;
            this.c0 = source.c0;
            this.d0 = source.d0;
            this.v0 = source.v0;
            this.E = source.E;
            this.F = source.F;
        }

        public String getConstraintTag() {
            return this.c0;
        }

        public iu2 getConstraintWidget() {
            return this.v0;
        }

        public void reset() {
            iu2 iu2Var = this.v0;
            if (iu2Var != null) {
                iu2Var.reset();
            }
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @pxf(17)
        public void resolveLayoutDirection(int layoutDirection) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i6 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(layoutDirection);
            boolean z = false;
            boolean z2 = 1 == getLayoutDirection();
            this.n0 = -1;
            this.o0 = -1;
            this.l0 = -1;
            this.m0 = -1;
            this.p0 = this.w;
            this.q0 = this.y;
            float f = this.G;
            this.r0 = f;
            int i7 = this.a;
            this.s0 = i7;
            int i8 = this.b;
            this.t0 = i8;
            float f2 = this.c;
            this.u0 = f2;
            if (z2) {
                int i9 = this.s;
                if (i9 != -1) {
                    this.n0 = i9;
                } else {
                    int i10 = this.t;
                    if (i10 != -1) {
                        this.o0 = i10;
                    } else {
                        i = this.u;
                        if (i != -1) {
                            this.m0 = i;
                            z = true;
                        }
                        i2 = this.v;
                        if (i2 != -1) {
                            this.l0 = i2;
                            z = true;
                        }
                        i3 = this.A;
                        if (i3 != Integer.MIN_VALUE) {
                            this.q0 = i3;
                        }
                        i4 = this.B;
                        if (i4 != Integer.MIN_VALUE) {
                            this.p0 = i4;
                        }
                        if (z) {
                            this.r0 = 1.0f - f;
                        }
                        if (this.h0 && this.Z == 1 && this.d) {
                            if (f2 != -1.0f) {
                                this.u0 = 1.0f - f2;
                                this.s0 = -1;
                                this.t0 = -1;
                            } else if (i7 != -1) {
                                this.t0 = i7;
                                this.s0 = -1;
                                this.u0 = -1.0f;
                            } else if (i8 != -1) {
                                this.s0 = i8;
                                this.t0 = -1;
                                this.u0 = -1.0f;
                            }
                        }
                    }
                }
                z = true;
                i = this.u;
                if (i != -1) {
                    this.m0 = i;
                    z = true;
                }
                i2 = this.v;
                if (i2 != -1) {
                    this.l0 = i2;
                    z = true;
                }
                i3 = this.A;
                if (i3 != Integer.MIN_VALUE) {
                    this.q0 = i3;
                }
                i4 = this.B;
                if (i4 != Integer.MIN_VALUE) {
                    this.p0 = i4;
                }
                if (z) {
                    this.r0 = 1.0f - f;
                }
                if (this.h0) {
                    if (f2 != -1.0f) {
                        this.u0 = 1.0f - f2;
                        this.s0 = -1;
                        this.t0 = -1;
                    } else if (i7 != -1) {
                        this.t0 = i7;
                        this.s0 = -1;
                        this.u0 = -1.0f;
                    } else if (i8 != -1) {
                        this.s0 = i8;
                        this.t0 = -1;
                        this.u0 = -1.0f;
                    }
                }
            } else {
                int i11 = this.s;
                if (i11 != -1) {
                    this.m0 = i11;
                }
                int i12 = this.t;
                if (i12 != -1) {
                    this.l0 = i12;
                }
                int i13 = this.u;
                if (i13 != -1) {
                    this.n0 = i13;
                }
                int i14 = this.v;
                if (i14 != -1) {
                    this.o0 = i14;
                }
                int i15 = this.A;
                if (i15 != Integer.MIN_VALUE) {
                    this.p0 = i15;
                }
                int i16 = this.B;
                if (i16 != Integer.MIN_VALUE) {
                    this.q0 = i16;
                }
            }
            if (this.u == -1 && this.v == -1 && this.t == -1 && this.s == -1) {
                int i17 = this.g;
                if (i17 != -1) {
                    this.n0 = i17;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i6 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i6;
                    }
                } else {
                    int i18 = this.h;
                    if (i18 != -1) {
                        this.o0 = i18;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i6 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i6;
                        }
                    }
                }
                int i19 = this.e;
                if (i19 != -1) {
                    this.l0 = i19;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i5 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i5;
                    return;
                }
                int i20 = this.f;
                if (i20 != -1) {
                    this.m0 = i20;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i5 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i5;
                }
            }
        }

        public void setWidgetDebugName(String text) {
            this.v0.setDebugName(text);
        }

        public void validate() {
            this.h0 = false;
            this.e0 = true;
            this.f0 = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.a0) {
                this.e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.b0) {
                this.f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.e0 = false;
                if (i == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.a0 = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.f0 = false;
                if (i2 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.b0 = true;
                }
            }
            if (this.c == -1.0f && this.a == -1 && this.b == -1) {
                return;
            }
            this.h0 = true;
            this.e0 = true;
            this.f0 = true;
            if (!(this.v0 instanceof a17)) {
                this.v0 = new a17();
            }
            ((a17) this.v0).setOrientation(this.Z);
        }

        public b(Context c, AttributeSet attrs) {
            super(c, attrs);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = true;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            this.q = 0;
            this.r = 0.0f;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = Integer.MIN_VALUE;
            this.x = Integer.MIN_VALUE;
            this.y = Integer.MIN_VALUE;
            this.z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.a0 = false;
            this.b0 = false;
            this.c0 = null;
            this.d0 = 0;
            this.e0 = true;
            this.f0 = true;
            this.g0 = false;
            this.h0 = false;
            this.i0 = false;
            this.j0 = false;
            this.k0 = false;
            this.l0 = -1;
            this.m0 = -1;
            this.n0 = -1;
            this.o0 = -1;
            this.p0 = Integer.MIN_VALUE;
            this.q0 = Integer.MIN_VALUE;
            this.r0 = 0.5f;
            this.v0 = new iu2();
            this.w0 = false;
            TypedArray typedArrayObtainStyledAttributes = c.obtainStyledAttributes(attrs, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = a.i0.get(index);
                switch (i2) {
                    case 1:
                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.p);
                        this.p = resourceId;
                        if (resourceId == -1) {
                            this.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.q);
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.r) % 360.0f;
                        this.r = f;
                        if (f < 0.0f) {
                            this.r = (360.0f - f) % 360.0f;
                        }
                        break;
                    case 5:
                        this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.a);
                        break;
                    case 6:
                        this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.b);
                        break;
                    case 7:
                        this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.e);
                        this.e = resourceId2;
                        if (resourceId2 == -1) {
                            this.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f);
                        this.f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.g);
                        this.g = resourceId4;
                        if (resourceId4 == -1) {
                            this.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.h);
                        this.h = resourceId5;
                        if (resourceId5 == -1) {
                            this.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.i);
                        this.i = resourceId6;
                        if (resourceId6 == -1) {
                            this.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.j);
                        this.j = resourceId7;
                        if (resourceId7 == -1) {
                            this.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.k);
                        this.k = resourceId8;
                        if (resourceId8 == -1) {
                            this.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.l);
                        this.l = resourceId9;
                        if (resourceId9 == -1) {
                            this.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.m);
                        this.m = resourceId10;
                        if (resourceId10 == -1) {
                            this.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
                        this.s = resourceId11;
                        if (resourceId11 == -1) {
                            this.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.t);
                        this.t = resourceId12;
                        if (resourceId12 == -1) {
                            this.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.u);
                        this.u = resourceId13;
                        if (resourceId13 == -1) {
                            this.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.v);
                        this.v = resourceId14;
                        if (resourceId14 == -1) {
                            this.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.w);
                        break;
                    case 22:
                        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.x);
                        break;
                    case 23:
                        this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.y);
                        break;
                    case 24:
                        this.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.z);
                        break;
                    case 25:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.a0);
                        break;
                    case 28:
                        this.b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.b0);
                        break;
                    case 29:
                        this.G = typedArrayObtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30:
                        this.H = typedArrayObtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.P = i3;
                        if (i3 == 1) {
                            Log.e(ConstraintLayout.s1, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.Q = i4;
                        if (i4 == 1) {
                            Log.e(ConstraintLayout.s1, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i2) {
                            case 44:
                                d.m(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.L = typedArrayObtainStyledAttributes.getFloat(index, this.L);
                                break;
                            case 46:
                                this.M = typedArrayObtainStyledAttributes.getFloat(index, this.M);
                                break;
                            case 47:
                                this.N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                break;
                            case 50:
                                this.Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                break;
                            case 51:
                                this.c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.n);
                                this.n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.o);
                                this.o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i2) {
                                    case 64:
                                        d.k(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.E = true;
                                        break;
                                    case 65:
                                        d.k(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.F = true;
                                        break;
                                    case 66:
                                        this.d0 = typedArrayObtainStyledAttributes.getInt(index, this.d0);
                                        break;
                                    case 67:
                                        this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            validate();
        }

        public b(int width, int height) {
            super(width, height);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = true;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            this.q = 0;
            this.r = 0.0f;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = Integer.MIN_VALUE;
            this.x = Integer.MIN_VALUE;
            this.y = Integer.MIN_VALUE;
            this.z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.a0 = false;
            this.b0 = false;
            this.c0 = null;
            this.d0 = 0;
            this.e0 = true;
            this.f0 = true;
            this.g0 = false;
            this.h0 = false;
            this.i0 = false;
            this.j0 = false;
            this.k0 = false;
            this.l0 = -1;
            this.m0 = -1;
            this.n0 = -1;
            this.o0 = -1;
            this.p0 = Integer.MIN_VALUE;
            this.q0 = Integer.MIN_VALUE;
            this.r0 = 0.5f;
            this.v0 = new iu2();
            this.w0 = false;
        }

        public b(ViewGroup.LayoutParams source) {
            super(source);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = true;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            this.q = 0;
            this.r = 0.0f;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = Integer.MIN_VALUE;
            this.x = Integer.MIN_VALUE;
            this.y = Integer.MIN_VALUE;
            this.z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.a0 = false;
            this.b0 = false;
            this.c0 = null;
            this.d0 = 0;
            this.e0 = true;
            this.f0 = true;
            this.g0 = false;
            this.h0 = false;
            this.i0 = false;
            this.j0 = false;
            this.k0 = false;
            this.l0 = -1;
            this.m0 = -1;
            this.n0 = -1;
            this.o0 = -1;
            this.p0 = Integer.MIN_VALUE;
            this.q0 = Integer.MIN_VALUE;
            this.r0 = 0.5f;
            this.v0 = new iu2();
            this.w0 = false;
        }
    }
}
