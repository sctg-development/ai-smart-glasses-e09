package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.widget.R;

/* JADX INFO: loaded from: classes.dex */
public class MotionEffect extends MotionHelper {
    public static final String n1 = "FadeMove";
    public static final int o1 = -1;
    public static final int p1 = 0;
    public static final int q1 = 1;
    public static final int r1 = 2;
    public static final int s1 = 3;
    public static final int t1 = -1;
    public float Q;
    public int g1;
    public int h1;
    public int i1;
    public int j1;
    public boolean k1;
    public int l1;
    public int m1;

    public MotionEffect(Context context) {
        super(context);
        this.Q = 0.1f;
        this.g1 = 49;
        this.h1 = 50;
        this.i1 = 0;
        this.j1 = 0;
        this.k1 = true;
        this.l1 = -1;
        this.m1 = -1;
    }

    private void init(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.MotionEffect);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.MotionEffect_motionEffect_start) {
                    int i2 = typedArrayObtainStyledAttributes.getInt(index, this.g1);
                    this.g1 = i2;
                    this.g1 = Math.max(Math.min(i2, 99), 0);
                } else if (index == R.styleable.MotionEffect_motionEffect_end) {
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, this.h1);
                    this.h1 = i3;
                    this.h1 = Math.max(Math.min(i3, 99), 0);
                } else if (index == R.styleable.MotionEffect_motionEffect_translationX) {
                    this.i1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.i1);
                } else if (index == R.styleable.MotionEffect_motionEffect_translationY) {
                    this.j1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.j1);
                } else if (index == R.styleable.MotionEffect_motionEffect_alpha) {
                    this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                } else if (index == R.styleable.MotionEffect_motionEffect_move) {
                    this.m1 = typedArrayObtainStyledAttributes.getInt(index, this.m1);
                } else if (index == R.styleable.MotionEffect_motionEffect_strict) {
                    this.k1 = typedArrayObtainStyledAttributes.getBoolean(index, this.k1);
                } else if (index == R.styleable.MotionEffect_motionEffect_viewTransition) {
                    this.l1 = typedArrayObtainStyledAttributes.getResourceId(index, this.l1);
                }
            }
            int i4 = this.g1;
            int i5 = this.h1;
            if (i4 == i5) {
                if (i4 > 0) {
                    this.g1 = i4 - 1;
                } else {
                    this.h1 = i5 + 1;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.a
    public boolean isDecorator() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0158  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01db  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x017c, code lost:
    
        if (r14 == 0.0f) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0190, code lost:
    
        if (r14 == 0.0f) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a0, code lost:
    
        if (r15 == 0.0f) goto L58;
     */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPreSetup(androidx.constraintlayout.motion.widget.MotionLayout r23, java.util.HashMap<android.view.View, defpackage.zia> r24) {
        /*
            Method dump skipped, instruction units count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.onPreSetup(androidx.constraintlayout.motion.widget.MotionLayout, java.util.HashMap):void");
    }

    public MotionEffect(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.Q = 0.1f;
        this.g1 = 49;
        this.h1 = 50;
        this.i1 = 0;
        this.j1 = 0;
        this.k1 = true;
        this.l1 = -1;
        this.m1 = -1;
        init(context, attrs);
    }

    public MotionEffect(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.Q = 0.1f;
        this.g1 = 49;
        this.h1 = 50;
        this.i1 = 0;
        this.j1 = 0;
        this.k1 = true;
        this.l1 = -1;
        this.m1 = -1;
        init(context, attrs);
    }
}
