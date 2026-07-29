package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import defpackage.ao0;
import defpackage.g77;
import defpackage.iu2;
import defpackage.ju2;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {
    public static final int N = 0;
    public static final int Q = 2;
    public static final int g1 = 1;
    public static final int h1 = 3;
    public static final int i1 = 5;
    public static final int j1 = 6;
    public int H;
    public int L;
    public ao0 M;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void updateType(iu2 widget, int type, boolean isRtl) {
        this.L = type;
        if (isRtl) {
            int i = this.H;
            if (i == 5) {
                this.L = 1;
            } else if (i == 6) {
                this.L = 0;
            }
        } else {
            int i2 = this.H;
            if (i2 == 5) {
                this.L = 0;
            } else if (i2 == 6) {
                this.L = 1;
            }
        }
        if (widget instanceof ao0) {
            ((ao0) widget).setBarrierType(this.L);
        }
    }

    @Deprecated
    public boolean allowsGoneWidget() {
        return this.M.getAllowsGoneWidget();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void e(AttributeSet attrs) {
        super.e(attrs);
        this.M = new ao0();
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.M.setAllowsGoneWidget(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == R.styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.M.setMargin(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.d = this.M;
        validateParams();
    }

    public boolean getAllowsGoneWidget() {
        return this.M.getAllowsGoneWidget();
    }

    public int getMargin() {
        return this.M.getMargin();
    }

    public int getType() {
        return this.H;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void loadParameters(d.a constraint, g77 child, ConstraintLayout.b layoutParams, SparseArray<iu2> mapIdToWidget) {
        super.loadParameters(constraint, child, layoutParams, mapIdToWidget);
        if (child instanceof ao0) {
            ao0 ao0Var = (ao0) child;
            updateType(ao0Var, constraint.e.h0, ((ju2) child.getParent()).isRtl());
            ao0Var.setAllowsGoneWidget(constraint.e.p0);
            ao0Var.setMargin(constraint.e.i0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void resolveRtl(iu2 widget, boolean isRtl) {
        updateType(widget, this.H, isRtl);
    }

    public void setAllowsGoneWidget(boolean supportGone) {
        this.M.setAllowsGoneWidget(supportGone);
    }

    public void setDpMargin(int margin) {
        this.M.setMargin((int) ((margin * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int margin) {
        this.M.setMargin(margin);
    }

    public void setType(int type) {
        this.H = type;
    }

    public Barrier(Context context, AttributeSet attrs) {
        super(context, attrs);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        super.setVisibility(8);
    }
}
