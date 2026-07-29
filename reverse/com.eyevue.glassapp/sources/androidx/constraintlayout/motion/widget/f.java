package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import defpackage.de8;
import defpackage.dn4;
import defpackage.ld8;
import defpackage.li3;
import defpackage.od8;
import defpackage.rc4;
import defpackage.wja;
import defpackage.zia;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static final String A = "ConstraintOverride";
    public static final String B = "CustomAttribute";
    public static final String C = "CustomMethod";
    public static final int D = -1;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    public static final int I = 5;
    public static final int J = 0;
    public static final int K = 1;
    public static final int L = 2;
    public static final int M = -1;
    public static final int N = -2;
    public static final int O = 0;
    public static final int P = 1;
    public static final int Q = 2;
    public static final int R = 3;
    public static final int S = 4;
    public static final int T = 5;
    public static final int U = 6;
    public static String x = "ViewTransition";
    public static final String y = "ViewTransition";
    public static final String z = "KeyFrameSet";
    public androidx.constraintlayout.widget.d a;
    public int b;
    public int f;
    public de8 g;
    public androidx.constraintlayout.widget.d.a h;
    public int k;
    public String l;
    public Context p;
    public int c = -1;
    public boolean d = false;
    public int e = 0;
    public int i = -1;
    public int j = -1;
    public int m = 0;
    public String n = null;
    public int o = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;
    public int v = -1;
    public int w = -1;

    public class a implements Interpolator {
        public final /* synthetic */ dn4 a;

        public a(final f this$0, final dn4 val$easing) {
            this.a = val$easing;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float v) {
            return (float) this.a.get(v);
        }
    }

    public static class b {
        public final int a;
        public final int b;
        public long c;
        public zia d;
        public int e;
        public int f;
        public g h;
        public Interpolator i;
        public float k;
        public float l;
        public long m;
        public boolean o;
        public od8 g = new od8();
        public boolean j = false;
        public Rect n = new Rect();

        public b(g controller, zia motionController, int duration, int upDuration, int mode, Interpolator interpolator, int setTag, int clearTag) {
            this.o = false;
            this.h = controller;
            this.d = motionController;
            this.e = duration;
            this.f = upDuration;
            long jNanoTime = System.nanoTime();
            this.c = jNanoTime;
            this.m = jNanoTime;
            this.h.b(this);
            this.i = interpolator;
            this.a = setTag;
            this.b = clearTag;
            if (mode == 3) {
                this.o = true;
            }
            this.l = duration == 0 ? Float.MAX_VALUE : 1.0f / duration;
            a();
        }

        public void a() {
            if (this.j) {
                c();
            } else {
                b();
            }
        }

        public void b() {
            long jNanoTime = System.nanoTime();
            long j = jNanoTime - this.m;
            this.m = jNanoTime;
            float f = this.k + (((float) (j * 1.0E-6d)) * this.l);
            this.k = f;
            if (f >= 1.0f) {
                this.k = 1.0f;
            }
            Interpolator interpolator = this.i;
            float interpolation = interpolator == null ? this.k : interpolator.getInterpolation(this.k);
            zia ziaVar = this.d;
            boolean zP = ziaVar.p(ziaVar.b, interpolation, jNanoTime, this.g);
            if (this.k >= 1.0f) {
                if (this.a != -1) {
                    this.d.getView().setTag(this.a, Long.valueOf(System.nanoTime()));
                }
                if (this.b != -1) {
                    this.d.getView().setTag(this.b, null);
                }
                if (!this.o) {
                    this.h.i(this);
                }
            }
            if (this.k < 1.0f || zP) {
                this.h.f();
            }
        }

        public void c() {
            long jNanoTime = System.nanoTime();
            long j = jNanoTime - this.m;
            this.m = jNanoTime;
            float f = this.k - (((float) (j * 1.0E-6d)) * this.l);
            this.k = f;
            if (f < 0.0f) {
                this.k = 0.0f;
            }
            Interpolator interpolator = this.i;
            float interpolation = interpolator == null ? this.k : interpolator.getInterpolation(this.k);
            zia ziaVar = this.d;
            boolean zP = ziaVar.p(ziaVar.b, interpolation, jNanoTime, this.g);
            if (this.k <= 0.0f) {
                if (this.a != -1) {
                    this.d.getView().setTag(this.a, Long.valueOf(System.nanoTime()));
                }
                if (this.b != -1) {
                    this.d.getView().setTag(this.b, null);
                }
                this.h.i(this);
            }
            if (this.k > 0.0f || zP) {
                this.h.f();
            }
        }

        public void d(boolean dir) {
            int i;
            this.j = dir;
            if (dir && (i = this.f) != -1) {
                this.l = i == 0 ? Float.MAX_VALUE : 1.0f / i;
            }
            this.h.f();
            this.m = System.nanoTime();
        }

        public void reactTo(int action, float x, float y) {
            if (action == 1) {
                if (this.j) {
                    return;
                }
                d(true);
            } else {
                if (action != 2) {
                    return;
                }
                this.d.getView().getHitRect(this.n);
                if (this.n.contains((int) x, (int) y) || this.j) {
                    return;
                }
                d(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public f(Context context, XmlPullParser parser) {
        byte b2;
        this.p = context;
        try {
            int eventType = parser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = parser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals(A)) {
                                b2 = -1;
                            } else {
                                b2 = 2;
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                b2 = -1;
                            } else {
                                b2 = 1;
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                b2 = -1;
                            } else {
                                b2 = 0;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                b2 = -1;
                            } else {
                                b2 = 4;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                b2 = -1;
                            } else {
                                b2 = 3;
                            }
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    if (b2 == 0) {
                        parseViewTransitionTags(context, parser);
                    } else if (b2 == 1) {
                        this.g = new de8(context, parser);
                    } else if (b2 == 2) {
                        this.h = androidx.constraintlayout.widget.d.buildDelta(context, parser);
                    } else if (b2 == 3 || b2 == 4) {
                        androidx.constraintlayout.widget.a.parse(context, parser, this.h.g);
                    } else {
                        Log.e(x, li3.getLoc() + " unknown tag " + name);
                        Log.e(x, ".xml:" + parser.getLineNumber());
                    }
                } else if (eventType == 3 && "ViewTransition".equals(parser.getName())) {
                    return;
                }
                eventType = parser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyTransition$0(View[] viewArr) {
        if (this.q != -1) {
            for (View view : viewArr) {
                view.setTag(this.q, Long.valueOf(System.nanoTime()));
            }
        }
        if (this.r != -1) {
            for (View view2 : viewArr) {
                view2.setTag(this.r, null);
            }
        }
    }

    private void parseViewTransitionTags(Context context, XmlPullParser parser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.ViewTransition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.ViewTransition_android_id) {
                this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
            } else if (index == R.styleable.ViewTransition_motionTarget) {
                if (MotionLayout.l3) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.k);
                    this.k = resourceId;
                    if (resourceId == -1) {
                        this.l = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.l = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.k = typedArrayObtainStyledAttributes.getResourceId(index, this.k);
                }
            } else if (index == R.styleable.ViewTransition_onStateTransition) {
                this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
            } else if (index == R.styleable.ViewTransition_transitionDisable) {
                this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
            } else if (index == R.styleable.ViewTransition_pathMotionArc) {
                this.e = typedArrayObtainStyledAttributes.getInt(index, this.e);
            } else if (index == R.styleable.ViewTransition_duration) {
                this.i = typedArrayObtainStyledAttributes.getInt(index, this.i);
            } else if (index == R.styleable.ViewTransition_upDuration) {
                this.j = typedArrayObtainStyledAttributes.getInt(index, this.j);
            } else if (index == R.styleable.ViewTransition_viewTransitionMode) {
                this.f = typedArrayObtainStyledAttributes.getInt(index, this.f);
            } else if (index == R.styleable.ViewTransition_motionInterpolator) {
                int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i2 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.o = resourceId2;
                    if (resourceId2 != -1) {
                        this.m = -2;
                    }
                } else if (i2 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.n = string;
                    if (string == null || string.indexOf(rc4.b) <= 0) {
                        this.m = -1;
                    } else {
                        this.o = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.m = -2;
                    }
                } else {
                    this.m = typedArrayObtainStyledAttributes.getInteger(index, this.m);
                }
            } else if (index == R.styleable.ViewTransition_setsTag) {
                this.q = typedArrayObtainStyledAttributes.getResourceId(index, this.q);
            } else if (index == R.styleable.ViewTransition_clearsTag) {
                this.r = typedArrayObtainStyledAttributes.getResourceId(index, this.r);
            } else if (index == R.styleable.ViewTransition_ifTagSet) {
                this.s = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
            } else if (index == R.styleable.ViewTransition_ifTagNotSet) {
                this.t = typedArrayObtainStyledAttributes.getResourceId(index, this.t);
            } else if (index == R.styleable.ViewTransition_SharedValueId) {
                this.v = typedArrayObtainStyledAttributes.getResourceId(index, this.v);
            } else if (index == R.styleable.ViewTransition_SharedValue) {
                this.u = typedArrayObtainStyledAttributes.getInteger(index, this.u);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void updateTransition(androidx.constraintlayout.motion.widget.b.C0119b transition, View view) {
        int i = this.i;
        if (i != -1) {
            transition.setDuration(i);
        }
        transition.setPathMotionArc(this.e);
        transition.setInterpolatorInfo(this.m, this.n, this.o);
        int id = view.getId();
        de8 de8Var = this.g;
        if (de8Var != null) {
            ArrayList<ld8> keyFramesForView = de8Var.getKeyFramesForView(-1);
            de8 de8Var2 = new de8();
            Iterator<ld8> it = keyFramesForView.iterator();
            while (it.hasNext()) {
                de8Var2.addKey(it.next().clone().setViewId(id));
            }
            transition.addKeyFrame(de8Var2);
        }
    }

    public void b(g controller, MotionLayout motionLayout, View view) {
        zia ziaVar = new zia(view);
        ziaVar.t(view);
        this.g.addAllFrames(ziaVar);
        ziaVar.setup(motionLayout.getWidth(), motionLayout.getHeight(), this.i, System.nanoTime());
        new b(controller, ziaVar, this.i, this.j, this.c, f(motionLayout.getContext()), this.q, this.r);
    }

    public void c(g controller, MotionLayout layout, int fromId, androidx.constraintlayout.widget.d current, final View... views) {
        if (this.d) {
            return;
        }
        int i = this.f;
        if (i == 2) {
            b(controller, layout, views[0]);
            return;
        }
        if (i == 1) {
            for (int i2 : layout.getConstraintSetIds()) {
                if (i2 != fromId) {
                    androidx.constraintlayout.widget.d constraintSet = layout.getConstraintSet(i2);
                    for (View view : views) {
                        androidx.constraintlayout.widget.d.a constraint = constraintSet.getConstraint(view.getId());
                        androidx.constraintlayout.widget.d.a aVar = this.h;
                        if (aVar != null) {
                            aVar.applyDelta(constraint);
                            constraint.g.putAll(this.h.g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.clone(current);
        for (View view2 : views) {
            androidx.constraintlayout.widget.d.a constraint2 = dVar.getConstraint(view2.getId());
            androidx.constraintlayout.widget.d.a aVar2 = this.h;
            if (aVar2 != null) {
                aVar2.applyDelta(constraint2);
                constraint2.g.putAll(this.h.g);
            }
        }
        layout.updateState(fromId, dVar);
        layout.updateState(R.id.view_transition, current);
        layout.setState(R.id.view_transition, -1, -1);
        androidx.constraintlayout.motion.widget.b.C0119b c0119b = new androidx.constraintlayout.motion.widget.b.C0119b(-1, layout.A1, R.id.view_transition, fromId);
        for (View view3 : views) {
            updateTransition(c0119b, view3);
        }
        layout.setTransition(c0119b);
        layout.transitionToEnd(new Runnable() { // from class: ejh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$applyTransition$0(views);
            }
        });
    }

    public boolean d(View view) {
        int i = this.s;
        boolean z2 = i == -1 || view.getTag(i) != null;
        int i2 = this.t;
        return z2 && (i2 == -1 || view.getTag(i2) == null);
    }

    public int e() {
        return this.b;
    }

    public Interpolator f(Context context) {
        int i = this.m;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(context, this.o);
        }
        if (i == -1) {
            return new a(this, dn4.getInterpolator(this.n));
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i == 5) {
            return new OvershootInterpolator();
        }
        if (i != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public boolean g() {
        return !this.d;
    }

    public int getSharedValue() {
        return this.u;
    }

    public int getSharedValueCurrent() {
        return this.w;
    }

    public int getSharedValueID() {
        return this.v;
    }

    public int getStateTransition() {
        return this.c;
    }

    public boolean h(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.k == -1 && this.l == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.k) {
            return true;
        }
        return this.l != null && (view.getLayoutParams() instanceof ConstraintLayout.b) && (str = ((ConstraintLayout.b) view.getLayoutParams()).c0) != null && str.matches(this.l);
    }

    public void i(boolean enable) {
        this.d = !enable;
    }

    public void j(int id) {
        this.b = id;
    }

    public boolean k(int action) {
        int i = this.c;
        if (i == 1) {
            return action == 0;
        }
        if (i == 2) {
            return action == 1;
        }
        return i == 3 && action == 0;
    }

    public void setSharedValue(int sharedValue) {
        this.u = sharedValue;
    }

    public void setSharedValueCurrent(int sharedValueCurrent) {
        this.w = sharedValueCurrent;
    }

    public void setSharedValueID(int sharedValueID) {
        this.v = sharedValueID;
    }

    public void setStateTransition(int stateTransition) {
        this.c = stateTransition;
    }

    public String toString() {
        return "ViewTransition(" + li3.getName(this.p, this.b) + wja.d;
    }
}
