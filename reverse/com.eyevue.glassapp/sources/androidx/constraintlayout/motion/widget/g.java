package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.zia;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public final MotionLayout a;
    public HashSet<View> c;
    public ArrayList<f.b> e;
    public ArrayList<f> b = new ArrayList<>();
    public String d = "ViewTransitionController";
    public ArrayList<f.b> f = new ArrayList<>();

    public class a implements androidx.constraintlayout.widget.e.a {
        public final /* synthetic */ f a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ int d;

        public a(final f val$viewTransition, final int val$listen_for_id, final boolean val$isSet, final int val$listen_for_value) {
            this.a = val$viewTransition;
            this.b = val$listen_for_id;
            this.c = val$isSet;
            this.d = val$listen_for_value;
        }

        @Override // androidx.constraintlayout.widget.e.a
        public void onNewValue(int id, int value, int oldValue) {
            int sharedValueCurrent = this.a.getSharedValueCurrent();
            this.a.setSharedValueCurrent(value);
            if (this.b != id || sharedValueCurrent == value) {
                return;
            }
            int i = 0;
            if (this.c) {
                if (this.d == value) {
                    int childCount = g.this.a.getChildCount();
                    while (i < childCount) {
                        View childAt = g.this.a.getChildAt(i);
                        if (this.a.h(childAt)) {
                            int currentState = g.this.a.getCurrentState();
                            androidx.constraintlayout.widget.d constraintSet = g.this.a.getConstraintSet(currentState);
                            f fVar = this.a;
                            g gVar = g.this;
                            fVar.c(gVar, gVar.a, currentState, constraintSet, childAt);
                        }
                        i++;
                    }
                    return;
                }
                return;
            }
            if (this.d != value) {
                int childCount2 = g.this.a.getChildCount();
                while (i < childCount2) {
                    View childAt2 = g.this.a.getChildAt(i);
                    if (this.a.h(childAt2)) {
                        int currentState2 = g.this.a.getCurrentState();
                        androidx.constraintlayout.widget.d constraintSet2 = g.this.a.getConstraintSet(currentState2);
                        f fVar2 = this.a;
                        g gVar2 = g.this;
                        fVar2.c(gVar2, gVar2.a, currentState2, constraintSet2, childAt2);
                    }
                    i++;
                }
            }
        }
    }

    public g(MotionLayout layout) {
        this.a = layout;
    }

    private void listenForSharedVariable(f viewTransition, boolean isSet) {
        ConstraintLayout.getSharedValues().addListener(viewTransition.getSharedValueID(), new a(viewTransition, viewTransition.getSharedValueID(), isSet, viewTransition.getSharedValue()));
    }

    private void viewTransition(f vt, View... view) {
        int currentState = this.a.getCurrentState();
        if (vt.f == 2) {
            vt.c(this, this.a, currentState, null, view);
            return;
        }
        if (currentState != -1) {
            androidx.constraintlayout.widget.d constraintSet = this.a.getConstraintSet(currentState);
            if (constraintSet == null) {
                return;
            }
            vt.c(this, this.a, currentState, constraintSet, view);
            return;
        }
        Log.w(this.d, "No support for ViewTransition within transition yet. Currently: " + this.a.toString());
    }

    public void add(f viewTransition) {
        this.b.add(viewTransition);
        this.c = null;
        if (viewTransition.getStateTransition() == 4) {
            listenForSharedVariable(viewTransition, true);
        } else if (viewTransition.getStateTransition() == 5) {
            listenForSharedVariable(viewTransition, false);
        }
    }

    public void b(f.b animation) {
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        this.e.add(animation);
    }

    public void c() {
        ArrayList<f.b> arrayList = this.e;
        if (arrayList == null) {
            return;
        }
        Iterator<f.b> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.e.removeAll(this.f);
        this.f.clear();
        if (this.e.isEmpty()) {
            this.e = null;
        }
    }

    public boolean d(int viewTransitionId, zia motionController) {
        for (f fVar : this.b) {
            if (fVar.e() == viewTransitionId) {
                fVar.g.addAllFrames(motionController);
                return true;
            }
        }
        return false;
    }

    public void e(int id, boolean enable) {
        for (f fVar : this.b) {
            if (fVar.e() == id) {
                fVar.i(enable);
                return;
            }
        }
    }

    public void f() {
        this.a.invalidate();
    }

    public boolean g(int id) {
        for (f fVar : this.b) {
            if (fVar.e() == id) {
                return fVar.g();
            }
        }
        return false;
    }

    public void h(int id) {
        f next;
        Iterator<f> it = this.b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.e() != id);
        if (next != null) {
            this.c = null;
            this.b.remove(next);
        }
    }

    public void i(f.b animation) {
        this.f.add(animation);
    }

    public void j(MotionEvent event) {
        int currentState = this.a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.c == null) {
            this.c = new HashSet<>();
            for (f fVar : this.b) {
                int childCount = this.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.a.getChildAt(i);
                    if (fVar.h(childAt)) {
                        childAt.getId();
                        this.c.add(childAt);
                    }
                }
            }
        }
        float x = event.getX();
        float y = event.getY();
        Rect rect = new Rect();
        int action = event.getAction();
        ArrayList<f.b> arrayList = this.e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<f.b> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().reactTo(action, x, y);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.d constraintSet = this.a.getConstraintSet(currentState);
            for (f fVar2 : this.b) {
                if (fVar2.k(action)) {
                    for (View view : this.c) {
                        if (fVar2.h(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x, (int) y)) {
                                fVar2.c(this, this.a, currentState, constraintSet, view);
                            }
                        }
                    }
                }
            }
        }
    }

    public void k(int id, View... views) {
        ArrayList arrayList = new ArrayList();
        f fVar = null;
        for (f fVar2 : this.b) {
            if (fVar2.e() == id) {
                for (View view : views) {
                    if (fVar2.d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    viewTransition(fVar2, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                fVar = fVar2;
            }
        }
        if (fVar == null) {
            Log.e(this.d, " Could not find ViewTransition");
        }
    }
}
