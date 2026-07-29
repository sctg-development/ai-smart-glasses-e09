package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.d;
import defpackage.smd;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Carousel extends MotionHelper {
    public static final String A1 = "Carousel";
    public static final int B1 = 1;
    public static final int C1 = 2;
    public static final boolean z1 = false;
    public b Q;
    public final ArrayList<View> g1;
    public int h1;
    public int i1;
    public MotionLayout j1;
    public int k1;
    public boolean l1;
    public int m1;
    public int n1;
    public int o1;
    public int p1;
    public float q1;
    public int r1;
    public int s1;
    public int t1;
    public float u1;
    public int v1;
    public int w1;
    public int x1;
    public Runnable y1;

    public class a implements Runnable {

        /* JADX INFO: renamed from: androidx.constraintlayout.helper.widget.Carousel$a$a, reason: collision with other inner class name */
        public class RunnableC0118a implements Runnable {
            public final /* synthetic */ float a;

            public RunnableC0118a(final float val$v) {
                this.a = val$v;
            }

            @Override // java.lang.Runnable
            public void run() {
                Carousel.this.j1.touchAnimateTo(5, 1.0f, this.a);
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Carousel.this.j1.setProgress(0.0f);
            Carousel.this.updateItems();
            Carousel.this.Q.onNewItem(Carousel.this.i1);
            float velocity = Carousel.this.j1.getVelocity();
            if (Carousel.this.t1 != 2 || velocity <= Carousel.this.u1 || Carousel.this.i1 >= Carousel.this.Q.count() - 1) {
                return;
            }
            float f = velocity * Carousel.this.q1;
            if (Carousel.this.i1 != 0 || Carousel.this.h1 <= Carousel.this.i1) {
                if (Carousel.this.i1 != Carousel.this.Q.count() - 1 || Carousel.this.h1 >= Carousel.this.i1) {
                    Carousel.this.j1.post(new RunnableC0118a(f));
                }
            }
        }
    }

    public interface b {
        int count();

        void onNewItem(int index);

        void populate(View view, int index);
    }

    public Carousel(Context context) {
        super(context);
        this.Q = null;
        this.g1 = new ArrayList<>();
        this.h1 = 0;
        this.i1 = 0;
        this.k1 = -1;
        this.l1 = false;
        this.m1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = 0.9f;
        this.r1 = 0;
        this.s1 = 4;
        this.t1 = 1;
        this.u1 = 2.0f;
        this.v1 = -1;
        this.w1 = 200;
        this.x1 = -1;
        this.y1 = new a();
    }

    private void enableAllTransitions(boolean enable) {
        Iterator<androidx.constraintlayout.motion.widget.b.C0119b> it = this.j1.getDefinedTransitions().iterator();
        while (it.hasNext()) {
            it.next().setEnabled(enable);
        }
    }

    private boolean enableTransition(int transitionID, boolean enable) {
        MotionLayout motionLayout;
        androidx.constraintlayout.motion.widget.b.C0119b transition;
        if (transitionID == -1 || (motionLayout = this.j1) == null || (transition = motionLayout.getTransition(transitionID)) == null || enable == transition.isEnabled()) {
            return false;
        }
        transition.setEnabled(enable);
        return true;
    }

    private void init(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.Carousel);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.Carousel_carousel_firstView) {
                    this.k1 = typedArrayObtainStyledAttributes.getResourceId(index, this.k1);
                } else if (index == R.styleable.Carousel_carousel_backwardTransition) {
                    this.m1 = typedArrayObtainStyledAttributes.getResourceId(index, this.m1);
                } else if (index == R.styleable.Carousel_carousel_forwardTransition) {
                    this.n1 = typedArrayObtainStyledAttributes.getResourceId(index, this.n1);
                } else if (index == R.styleable.Carousel_carousel_emptyViewsBehavior) {
                    this.s1 = typedArrayObtainStyledAttributes.getInt(index, this.s1);
                } else if (index == R.styleable.Carousel_carousel_previousState) {
                    this.o1 = typedArrayObtainStyledAttributes.getResourceId(index, this.o1);
                } else if (index == R.styleable.Carousel_carousel_nextState) {
                    this.p1 = typedArrayObtainStyledAttributes.getResourceId(index, this.p1);
                } else if (index == R.styleable.Carousel_carousel_touchUp_dampeningFactor) {
                    this.q1 = typedArrayObtainStyledAttributes.getFloat(index, this.q1);
                } else if (index == R.styleable.Carousel_carousel_touchUpMode) {
                    this.t1 = typedArrayObtainStyledAttributes.getInt(index, this.t1);
                } else if (index == R.styleable.Carousel_carousel_touchUp_velocityThreshold) {
                    this.u1 = typedArrayObtainStyledAttributes.getFloat(index, this.u1);
                } else if (index == R.styleable.Carousel_carousel_infinite) {
                    this.l1 = typedArrayObtainStyledAttributes.getBoolean(index, this.l1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateItems$0() {
        this.j1.setTransitionDuration(this.w1);
        if (this.v1 < this.i1) {
            this.j1.transitionToState(this.o1, this.w1);
        } else {
            this.j1.transitionToState(this.p1, this.w1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateItems() {
        b bVar = this.Q;
        if (bVar == null || this.j1 == null || bVar.count() == 0) {
            return;
        }
        int size = this.g1.size();
        for (int i = 0; i < size; i++) {
            View view = this.g1.get(i);
            int iCount = (this.i1 + i) - this.r1;
            if (this.l1) {
                if (iCount < 0) {
                    int i2 = this.s1;
                    if (i2 != 4) {
                        updateViewVisibility(view, i2);
                    } else {
                        updateViewVisibility(view, 0);
                    }
                    if (iCount % this.Q.count() == 0) {
                        this.Q.populate(view, 0);
                    } else {
                        b bVar2 = this.Q;
                        bVar2.populate(view, bVar2.count() + (iCount % this.Q.count()));
                    }
                } else if (iCount >= this.Q.count()) {
                    if (iCount == this.Q.count()) {
                        iCount = 0;
                    } else if (iCount > this.Q.count()) {
                        iCount %= this.Q.count();
                    }
                    int i3 = this.s1;
                    if (i3 != 4) {
                        updateViewVisibility(view, i3);
                    } else {
                        updateViewVisibility(view, 0);
                    }
                    this.Q.populate(view, iCount);
                } else {
                    updateViewVisibility(view, 0);
                    this.Q.populate(view, iCount);
                }
            } else if (iCount < 0) {
                updateViewVisibility(view, this.s1);
            } else if (iCount >= this.Q.count()) {
                updateViewVisibility(view, this.s1);
            } else {
                updateViewVisibility(view, 0);
                this.Q.populate(view, iCount);
            }
        }
        int i4 = this.v1;
        if (i4 != -1 && i4 != this.i1) {
            this.j1.post(new Runnable() { // from class: qq1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$updateItems$0();
                }
            });
        } else if (i4 == this.i1) {
            this.v1 = -1;
        }
        if (this.m1 == -1 || this.n1 == -1) {
            Log.w(A1, "No backward or forward transitions defined for Carousel!");
            return;
        }
        if (this.l1) {
            return;
        }
        int iCount2 = this.Q.count();
        if (this.i1 == 0) {
            enableTransition(this.m1, false);
        } else {
            enableTransition(this.m1, true);
            this.j1.setTransition(this.m1);
        }
        if (this.i1 == iCount2 - 1) {
            enableTransition(this.n1, false);
        } else {
            enableTransition(this.n1, true);
            this.j1.setTransition(this.n1);
        }
    }

    private boolean updateViewVisibility(View view, int visibility) {
        MotionLayout motionLayout = this.j1;
        if (motionLayout == null) {
            return false;
        }
        boolean zUpdateViewVisibility = false;
        for (int i : motionLayout.getConstraintSetIds()) {
            zUpdateViewVisibility |= updateViewVisibility(i, view, visibility);
        }
        return zUpdateViewVisibility;
    }

    public int getCount() {
        b bVar = this.Q;
        if (bVar != null) {
            return bVar.count();
        }
        return 0;
    }

    public int getCurrentIndex() {
        return this.i1;
    }

    public void jumpToIndex(int index) {
        this.i1 = Math.max(0, Math.min(getCount() - 1, index));
        refresh();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @smd(api = 17)
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i = 0; i < this.b; i++) {
                int i2 = this.a[i];
                View viewById = motionLayout.getViewById(i2);
                if (this.k1 == i2) {
                    this.r1 = i;
                }
                this.g1.add(viewById);
            }
            this.j1 = motionLayout;
            if (this.t1 == 2) {
                androidx.constraintlayout.motion.widget.b.C0119b transition = motionLayout.getTransition(this.n1);
                if (transition != null) {
                    transition.setOnTouchUp(5);
                }
                androidx.constraintlayout.motion.widget.b.C0119b transition2 = this.j1.getTransition(this.m1);
                if (transition2 != null) {
                    transition2.setOnTouchUp(5);
                }
            }
            updateItems();
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.l
    public void onTransitionChange(MotionLayout motionLayout, int startId, int endId, float progress) {
        this.x1 = startId;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.l
    public void onTransitionCompleted(MotionLayout motionLayout, int currentId) {
        int i = this.i1;
        this.h1 = i;
        if (currentId == this.p1) {
            this.i1 = i + 1;
        } else if (currentId == this.o1) {
            this.i1 = i - 1;
        }
        if (this.l1) {
            if (this.i1 >= this.Q.count()) {
                this.i1 = 0;
            }
            if (this.i1 < 0) {
                this.i1 = this.Q.count() - 1;
            }
        } else {
            if (this.i1 >= this.Q.count()) {
                this.i1 = this.Q.count() - 1;
            }
            if (this.i1 < 0) {
                this.i1 = 0;
            }
        }
        if (this.h1 != this.i1) {
            this.j1.post(this.y1);
        }
    }

    public void refresh() {
        int size = this.g1.size();
        for (int i = 0; i < size; i++) {
            View view = this.g1.get(i);
            if (this.Q.count() == 0) {
                updateViewVisibility(view, this.s1);
            } else {
                updateViewVisibility(view, 0);
            }
        }
        this.j1.rebuildScene();
        updateItems();
    }

    public void setAdapter(b adapter) {
        this.Q = adapter;
    }

    public void transitionToIndex(int index, int delay) {
        this.v1 = Math.max(0, Math.min(getCount() - 1, index));
        int iMax = Math.max(0, delay);
        this.w1 = iMax;
        this.j1.setTransitionDuration(iMax);
        if (index < this.i1) {
            this.j1.transitionToState(this.o1, this.w1);
        } else {
            this.j1.transitionToState(this.p1, this.w1);
        }
    }

    private boolean updateViewVisibility(int constraintSetId, View view, int visibility) {
        d.a constraint;
        d constraintSet = this.j1.getConstraintSet(constraintSetId);
        if (constraintSet == null || (constraint = constraintSet.getConstraint(view.getId())) == null) {
            return false;
        }
        constraint.c.c = 1;
        view.setVisibility(visibility);
        return true;
    }

    public Carousel(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.Q = null;
        this.g1 = new ArrayList<>();
        this.h1 = 0;
        this.i1 = 0;
        this.k1 = -1;
        this.l1 = false;
        this.m1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = 0.9f;
        this.r1 = 0;
        this.s1 = 4;
        this.t1 = 1;
        this.u1 = 2.0f;
        this.v1 = -1;
        this.w1 = 200;
        this.x1 = -1;
        this.y1 = new a();
        init(context, attrs);
    }

    public Carousel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.Q = null;
        this.g1 = new ArrayList<>();
        this.h1 = 0;
        this.i1 = 0;
        this.k1 = -1;
        this.l1 = false;
        this.m1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = 0.9f;
        this.r1 = 0;
        this.s1 = 4;
        this.t1 = 1;
        this.u1 = 2.0f;
        this.v1 = -1;
        this.w1 = 200;
        this.x1 = -1;
        this.y1 = new a();
        init(context, attrs);
    }
}
