package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qh0;
import defpackage.t60;
import defpackage.vfh;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class u {
    public static final String c = "TransitionManager";
    public static q d = new qh0();
    public static ThreadLocal<WeakReference<t60<ViewGroup, ArrayList<q>>>> e = new ThreadLocal<>();
    public static ArrayList<ViewGroup> f = new ArrayList<>();
    public t60<n, q> a = new t60<>();
    public t60<n, t60<n, q>> b = new t60<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public q a;
        public ViewGroup b;

        /* JADX INFO: renamed from: androidx.transition.u$a$a, reason: collision with other inner class name */
        public class C0185a extends t {
            public final /* synthetic */ t60 a;

            public C0185a(t60 t60Var) {
                this.a = t60Var;
            }

            @Override // androidx.transition.t, androidx.transition.q.h
            public void onTransitionEnd(@kya q qVar) {
                ((ArrayList) this.a.get(a.this.b)).remove(qVar);
                qVar.removeListener(this);
            }
        }

        public a(q qVar, ViewGroup viewGroup) {
            this.a = qVar;
            this.b = viewGroup;
        }

        private void removeListeners() {
            this.b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            removeListeners();
            if (!u.f.remove(this.b)) {
                return true;
            }
            t60<ViewGroup, ArrayList<q>> t60VarA = u.a();
            ArrayList<q> arrayList = t60VarA.get(this.b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                t60VarA.put(this.b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.a);
            this.a.addListener(new C0185a(t60VarA));
            this.a.c(this.b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((q) it.next()).resume(this.b);
                }
            }
            this.a.j(this.b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            removeListeners();
            u.f.remove(this.b);
            ArrayList<q> arrayList = u.a().get(this.b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<q> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().resume(this.b);
                }
            }
            this.a.d(true);
        }
    }

    public static t60<ViewGroup, ArrayList<q>> a() {
        t60<ViewGroup, ArrayList<q>> t60Var;
        WeakReference<t60<ViewGroup, ArrayList<q>>> weakReference = e.get();
        if (weakReference != null && (t60Var = weakReference.get()) != null) {
            return t60Var;
        }
        t60<ViewGroup, ArrayList<q>> t60Var2 = new t60<>();
        e.set(new WeakReference<>(t60Var2));
        return t60Var2;
    }

    public static void beginDelayedTransition(@kya ViewGroup viewGroup) {
        beginDelayedTransition(viewGroup, null);
    }

    private static void changeScene(n nVar, q qVar) {
        ViewGroup sceneRoot = nVar.getSceneRoot();
        if (f.contains(sceneRoot)) {
            return;
        }
        n currentScene = n.getCurrentScene(sceneRoot);
        if (qVar == null) {
            if (currentScene != null) {
                currentScene.exit();
            }
            nVar.enter();
            return;
        }
        f.add(sceneRoot);
        q qVarMo746clone = qVar.mo746clone();
        qVarMo746clone.m(sceneRoot);
        if (currentScene != null && currentScene.a()) {
            qVarMo746clone.l(true);
        }
        sceneChangeSetup(sceneRoot, qVarMo746clone);
        nVar.enter();
        sceneChangeRunTransition(sceneRoot, qVarMo746clone);
    }

    public static void endTransitions(ViewGroup viewGroup) {
        f.remove(viewGroup);
        ArrayList<q> arrayList = a().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((q) arrayList2.get(size)).g(viewGroup);
        }
    }

    private q getTransition(n nVar) {
        n currentScene;
        t60<n, q> t60Var;
        q qVar;
        ViewGroup sceneRoot = nVar.getSceneRoot();
        if (sceneRoot != null && (currentScene = n.getCurrentScene(sceneRoot)) != null && (t60Var = this.b.get(nVar)) != null && (qVar = t60Var.get(currentScene)) != null) {
            return qVar;
        }
        q qVar2 = this.a.get(nVar);
        return qVar2 != null ? qVar2 : d;
    }

    public static void go(@kya n nVar) {
        changeScene(nVar, d);
    }

    private static void sceneChangeRunTransition(ViewGroup viewGroup, q qVar) {
        if (qVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(qVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void sceneChangeSetup(ViewGroup viewGroup, q qVar) {
        ArrayList<q> arrayList = a().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<q> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().pause(viewGroup);
            }
        }
        if (qVar != null) {
            qVar.c(viewGroup, true);
        }
        n currentScene = n.getCurrentScene(viewGroup);
        if (currentScene != null) {
            currentScene.exit();
        }
    }

    public void setTransition(@kya n nVar, @l1b q qVar) {
        this.a.put(nVar, qVar);
    }

    public void transitionTo(@kya n nVar) {
        changeScene(nVar, getTransition(nVar));
    }

    public static void beginDelayedTransition(@kya ViewGroup viewGroup, @l1b q qVar) {
        if (f.contains(viewGroup) || !vfh.isLaidOut(viewGroup)) {
            return;
        }
        f.add(viewGroup);
        if (qVar == null) {
            qVar = d;
        }
        q qVarMo746clone = qVar.mo746clone();
        sceneChangeSetup(viewGroup, qVarMo746clone);
        n.b(viewGroup, null);
        sceneChangeRunTransition(viewGroup, qVarMo746clone);
    }

    public static void go(@kya n nVar, @l1b q qVar) {
        changeScene(nVar, qVar);
    }

    public void setTransition(@kya n nVar, @kya n nVar2, @l1b q qVar) {
        t60<n, q> t60Var = this.b.get(nVar2);
        if (t60Var == null) {
            t60Var = new t60<>();
            this.b.put(nVar2, t60Var);
        }
        t60Var.put(nVar, qVar);
    }
}
