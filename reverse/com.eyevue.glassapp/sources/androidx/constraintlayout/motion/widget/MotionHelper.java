package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import defpackage.zia;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements a {
    public boolean H;
    public boolean L;
    public float M;
    public View[] N;

    public MotionHelper(Context context) {
        super(context);
        this.H = false;
        this.L = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void e(AttributeSet attrs) {
        super.e(attrs);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.MotionHelper);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.MotionHelper_onShow) {
                    this.H = typedArrayObtainStyledAttributes.getBoolean(index, this.H);
                } else if (index == R.styleable.MotionHelper_onHide) {
                    this.L = typedArrayObtainStyledAttributes.getBoolean(index, this.L);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // defpackage.rw
    public float getProgress() {
        return this.M;
    }

    public boolean isDecorator() {
        return false;
    }

    @Override // androidx.constraintlayout.motion.widget.a
    public boolean isUseOnHide() {
        return this.L;
    }

    @Override // androidx.constraintlayout.motion.widget.a
    public boolean isUsedOnShow() {
        return this.H;
    }

    @Override // androidx.constraintlayout.motion.widget.a
    public void onFinishedMotionScene(MotionLayout motionLayout) {
    }

    @Override // androidx.constraintlayout.motion.widget.a
    public void onPostDraw(Canvas canvas) {
    }

    @Override // androidx.constraintlayout.motion.widget.a
    public void onPreDraw(Canvas canvas) {
    }

    public void onPreSetup(MotionLayout motionLayout, HashMap<View, zia> controllerMap) {
    }

    public void onTransitionChange(MotionLayout motionLayout, int startId, int endId, float progress) {
    }

    public void onTransitionCompleted(MotionLayout motionLayout, int currentId) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.l
    public void onTransitionStarted(MotionLayout motionLayout, int startId, int endId) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.l
    public void onTransitionTrigger(MotionLayout motionLayout, int triggerId, boolean positive, float progress) {
    }

    public void setProgress(View view, float progress) {
    }

    @Override // defpackage.rw
    public void setProgress(float progress) {
        this.M = progress;
        int i = 0;
        if (this.b > 0) {
            this.N = d((ConstraintLayout) getParent());
            while (i < this.b) {
                setProgress(this.N[i], progress);
                i++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i < childCount) {
            View childAt = viewGroup.getChildAt(i);
            if (!(childAt instanceof MotionHelper)) {
                setProgress(childAt, progress);
            }
            i++;
        }
    }

    public MotionHelper(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.H = false;
        this.L = false;
        e(attrs);
    }

    public MotionHelper(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.H = false;
        this.L = false;
        e(attrs);
    }
}
