package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.d;
import defpackage.g77;
import defpackage.hkh;
import defpackage.hu5;
import defpackage.iu2;
import defpackage.nrf;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {
    public static final String N = "Flow";
    public static final int Q = 0;
    public static final int g1 = 1;
    public static final int h1 = 0;
    public static final int i1 = 1;
    public static final int j1 = 2;
    public static final int k1 = 0;
    public static final int l1 = 1;
    public static final int m1 = 2;
    public static final int n1 = 0;
    public static final int o1 = 1;
    public static final int p1 = 2;
    public static final int q1 = 0;
    public static final int r1 = 1;
    public static final int s1 = 2;
    public static final int t1 = 3;
    public hu5 M;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void e(AttributeSet attrs) {
        super.e(attrs);
        this.M = new hu5();
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_android_orientation) {
                    this.M.setOrientation(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_padding) {
                    this.M.setPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingStart) {
                    this.M.setPaddingStart(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.M.setPaddingEnd(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.M.setPaddingLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.M.setPaddingTop(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.M.setPaddingRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.M.setPaddingBottom(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.M.setWrapMode(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.M.setHorizontalStyle(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.M.setVerticalStyle(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.M.setFirstHorizontalStyle(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.M.setLastHorizontalStyle(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.M.setFirstVerticalStyle(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.M.setLastVerticalStyle(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.M.setHorizontalBias(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.M.setFirstHorizontalBias(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.M.setLastHorizontalBias(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.M.setFirstVerticalBias(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.M.setLastVerticalBias(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.M.setVerticalBias(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.M.setHorizontalAlign(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.M.setVerticalAlign(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.M.setHorizontalGap(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.M.setVerticalGap(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.M.setMaxElementsWrap(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.d = this.M;
        validateParams();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void loadParameters(d.a constraint, g77 child, ConstraintLayout.b layoutParams, SparseArray<iu2> mapIdToWidget) {
        super.loadParameters(constraint, child, layoutParams, mapIdToWidget);
        if (child instanceof hu5) {
            hu5 hu5Var = (hu5) child;
            int i = layoutParams.Z;
            if (i != -1) {
                hu5Var.setOrientation(i);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @nrf({"WrongCall"})
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        onMeasure(this.M, widthMeasureSpec, heightMeasureSpec);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void resolveRtl(iu2 widget, boolean isRtl) {
        this.M.applyRtl(isRtl);
    }

    public void setFirstHorizontalBias(float bias) {
        this.M.setFirstHorizontalBias(bias);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int style) {
        this.M.setFirstHorizontalStyle(style);
        requestLayout();
    }

    public void setFirstVerticalBias(float bias) {
        this.M.setFirstVerticalBias(bias);
        requestLayout();
    }

    public void setFirstVerticalStyle(int style) {
        this.M.setFirstVerticalStyle(style);
        requestLayout();
    }

    public void setHorizontalAlign(int align) {
        this.M.setHorizontalAlign(align);
        requestLayout();
    }

    public void setHorizontalBias(float bias) {
        this.M.setHorizontalBias(bias);
        requestLayout();
    }

    public void setHorizontalGap(int gap) {
        this.M.setHorizontalGap(gap);
        requestLayout();
    }

    public void setHorizontalStyle(int style) {
        this.M.setHorizontalStyle(style);
        requestLayout();
    }

    public void setLastHorizontalBias(float bias) {
        this.M.setLastHorizontalBias(bias);
        requestLayout();
    }

    public void setLastHorizontalStyle(int style) {
        this.M.setLastHorizontalStyle(style);
        requestLayout();
    }

    public void setLastVerticalBias(float bias) {
        this.M.setLastVerticalBias(bias);
        requestLayout();
    }

    public void setLastVerticalStyle(int style) {
        this.M.setLastVerticalStyle(style);
        requestLayout();
    }

    public void setMaxElementsWrap(int max) {
        this.M.setMaxElementsWrap(max);
        requestLayout();
    }

    public void setOrientation(int orientation) {
        this.M.setOrientation(orientation);
        requestLayout();
    }

    public void setPadding(int padding) {
        this.M.setPadding(padding);
        requestLayout();
    }

    public void setPaddingBottom(int paddingBottom) {
        this.M.setPaddingBottom(paddingBottom);
        requestLayout();
    }

    public void setPaddingLeft(int paddingLeft) {
        this.M.setPaddingLeft(paddingLeft);
        requestLayout();
    }

    public void setPaddingRight(int paddingRight) {
        this.M.setPaddingRight(paddingRight);
        requestLayout();
    }

    public void setPaddingTop(int paddingTop) {
        this.M.setPaddingTop(paddingTop);
        requestLayout();
    }

    public void setVerticalAlign(int align) {
        this.M.setVerticalAlign(align);
        requestLayout();
    }

    public void setVerticalBias(float bias) {
        this.M.setVerticalBias(bias);
        requestLayout();
    }

    public void setVerticalGap(int gap) {
        this.M.setVerticalGap(gap);
        requestLayout();
    }

    public void setVerticalStyle(int style) {
        this.M.setVerticalStyle(style);
        requestLayout();
    }

    public void setWrapMode(int mode) {
        this.M.setWrapMode(mode);
        requestLayout();
    }

    public Flow(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void onMeasure(hkh layout, int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (layout == null) {
            setMeasuredDimension(0, 0);
        } else {
            layout.measure(mode, size, mode2, size2);
            setMeasuredDimension(layout.getMeasuredWidth(), layout.getMeasuredHeight());
        }
    }

    public Flow(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
