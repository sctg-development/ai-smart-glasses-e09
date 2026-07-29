package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransitionImpl;
import defpackage.fpd;
import defpackage.kya;
import defpackage.nrf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
@nrf({"RestrictedApi"})
public class j extends FragmentTransitionImpl {

    public class a extends q.f {
        public final /* synthetic */ Rect a;

        public a(Rect rect) {
            this.a = rect;
        }

        @Override // androidx.transition.q.f
        public Rect onGetEpicenter(@kya q qVar) {
            return this.a;
        }
    }

    public class b implements q.h {
        public final /* synthetic */ View a;
        public final /* synthetic */ ArrayList b;

        public b(View view, ArrayList arrayList) {
            this.a = view;
            this.b = arrayList;
        }

        @Override // androidx.transition.q.h
        public void onTransitionCancel(@kya q qVar) {
        }

        @Override // androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            qVar.removeListener(this);
            this.a.setVisibility(8);
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.b.get(i)).setVisibility(0);
            }
        }

        @Override // androidx.transition.q.h
        public void onTransitionPause(@kya q qVar) {
        }

        @Override // androidx.transition.q.h
        public void onTransitionResume(@kya q qVar) {
        }

        @Override // androidx.transition.q.h
        public void onTransitionStart(@kya q qVar) {
        }
    }

    public class c extends t {
        public final /* synthetic */ Object a;
        public final /* synthetic */ ArrayList b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ ArrayList d;
        public final /* synthetic */ Object e;
        public final /* synthetic */ ArrayList f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.a = obj;
            this.b = arrayList;
            this.c = obj2;
            this.d = arrayList2;
            this.e = obj3;
            this.f = arrayList3;
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            qVar.removeListener(this);
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionStart(@kya q qVar) {
            Object obj = this.a;
            if (obj != null) {
                j.this.replaceTargets(obj, this.b, null);
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                j.this.replaceTargets(obj2, this.d, null);
            }
            Object obj3 = this.e;
            if (obj3 != null) {
                j.this.replaceTargets(obj3, this.f, null);
            }
        }
    }

    public class d extends q.f {
        public final /* synthetic */ Rect a;

        public d(Rect rect) {
            this.a = rect;
        }

        @Override // androidx.transition.q.f
        public Rect onGetEpicenter(@kya q qVar) {
            Rect rect = this.a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.a;
        }
    }

    private static boolean hasSimpleTarget(q qVar) {
        return (FragmentTransitionImpl.isNullOrEmpty(qVar.getTargetIds()) && FragmentTransitionImpl.isNullOrEmpty(qVar.getTargetNames()) && FragmentTransitionImpl.isNullOrEmpty(qVar.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void addTarget(Object obj, View view) {
        if (obj != null) {
            ((q) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void addTargets(Object obj, ArrayList<View> arrayList) {
        q qVar = (q) obj;
        if (qVar == null) {
            return;
        }
        int i = 0;
        if (qVar instanceof v) {
            v vVar = (v) qVar;
            int transitionCount = vVar.getTransitionCount();
            while (i < transitionCount) {
                addTargets(vVar.getTransitionAt(i), arrayList);
                i++;
            }
            return;
        }
        if (hasSimpleTarget(qVar) || !FragmentTransitionImpl.isNullOrEmpty(qVar.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            qVar.addTarget(arrayList.get(i));
            i++;
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void beginDelayedTransition(ViewGroup viewGroup, Object obj) {
        u.beginDelayedTransition(viewGroup, (q) obj);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public boolean canHandle(Object obj) {
        return obj instanceof q;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object cloneTransition(Object obj) {
        if (obj != null) {
            return ((q) obj).mo746clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object mergeTransitionsInSequence(Object obj, Object obj2, Object obj3) {
        q ordering = (q) obj;
        q qVar = (q) obj2;
        q qVar2 = (q) obj3;
        if (ordering != null && qVar != null) {
            ordering = new v().addTransition(ordering).addTransition(qVar).setOrdering(1);
        } else if (ordering == null) {
            ordering = qVar != null ? qVar : null;
        }
        if (qVar2 == null) {
            return ordering;
        }
        v vVar = new v();
        if (ordering != null) {
            vVar.addTransition(ordering);
        }
        vVar.addTransition(qVar2);
        return vVar;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object mergeTransitionsTogether(Object obj, Object obj2, Object obj3) {
        v vVar = new v();
        if (obj != null) {
            vVar.addTransition((q) obj);
        }
        if (obj2 != null) {
            vVar.addTransition((q) obj2);
        }
        if (obj3 != null) {
            vVar.addTransition((q) obj3);
        }
        return vVar;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void removeTarget(Object obj, View view) {
        if (obj != null) {
            ((q) obj).removeTarget(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void replaceTargets(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        q qVar = (q) obj;
        int i = 0;
        if (qVar instanceof v) {
            v vVar = (v) qVar;
            int transitionCount = vVar.getTransitionCount();
            while (i < transitionCount) {
                replaceTargets(vVar.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (hasSimpleTarget(qVar)) {
            return;
        }
        List<View> targets = qVar.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                qVar.addTarget(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                qVar.removeTarget(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void scheduleHideFragmentView(Object obj, View view, ArrayList<View> arrayList) {
        ((q) obj).addListener(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void scheduleRemoveTargets(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((q) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void setEpicenter(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            getBoundsOnScreen(view, rect);
            ((q) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void setSharedElementTargets(Object obj, View view, ArrayList<View> arrayList) {
        v vVar = (v) obj;
        List<View> targets = vVar.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            FragmentTransitionImpl.bfsAddViewChildren(targets, arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        addTargets(vVar, arrayList);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void swapSharedElementTargets(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        v vVar = (v) obj;
        if (vVar != null) {
            vVar.getTargets().clear();
            vVar.getTargets().addAll(arrayList2);
            replaceTargets(vVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object wrapTransitionInSet(Object obj) {
        if (obj == null) {
            return null;
        }
        v vVar = new v();
        vVar.addTransition((q) obj);
        return vVar;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void setEpicenter(Object obj, Rect rect) {
        if (obj != null) {
            ((q) obj).setEpicenterCallback(new d(rect));
        }
    }
}
