package androidx.lifecycle;

import defpackage.be9;
import defpackage.dza;
import defpackage.eff;
import defpackage.g2e;
import defpackage.gff;
import defpackage.is8;
import defpackage.js8;
import defpackage.k1b;
import defpackage.kqa;
import defpackage.lb8;
import defpackage.mkh;
import defpackage.mv5;
import defpackage.ns8;
import defpackage.oo3;
import defpackage.qe5;
import defpackage.qz3;
import defpackage.ss8;
import defpackage.t08;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class p extends j {

    @dza
    public static final a k = new a(null);
    public final boolean b;

    @dza
    public qe5<is8, b> c;

    @dza
    public j.b d;

    @dza
    public final WeakReference<js8> e;
    public int f;
    public boolean g;
    public boolean h;

    @dza
    public ArrayList<j.b> i;

    @dza
    public final kqa<j.b> j;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        @mkh
        public final p createUnsafe(@dza js8 js8Var) {
            t08.checkNotNullParameter(js8Var, "owner");
            return new p(js8Var, false, null);
        }

        @lb8
        @dza
        public final j.b min$lifecycle_runtime_release(@dza j.b bVar, @k1b j.b bVar2) {
            t08.checkNotNullParameter(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        private a() {
        }
    }

    public static final class b {

        @dza
        public j.b a;

        @dza
        public n b;

        public b(@k1b is8 is8Var, @dza j.b bVar) {
            t08.checkNotNullParameter(bVar, "initialState");
            t08.checkNotNull(is8Var);
            this.b = ss8.lifecycleEventObserver(is8Var);
            this.a = bVar;
        }

        public final void dispatchEvent(@k1b js8 js8Var, @dza j.a aVar) {
            t08.checkNotNullParameter(aVar, "event");
            j.b targetState = aVar.getTargetState();
            this.a = p.k.min$lifecycle_runtime_release(this.a, targetState);
            n nVar = this.b;
            t08.checkNotNull(js8Var);
            nVar.onStateChanged(js8Var, aVar);
            this.a = targetState;
        }

        @dza
        public final n getLifecycleObserver() {
            return this.b;
        }

        @dza
        public final j.b getState() {
            return this.a;
        }

        public final void setLifecycleObserver(@dza n nVar) {
            t08.checkNotNullParameter(nVar, "<set-?>");
            this.b = nVar;
        }

        public final void setState(@dza j.b bVar) {
            t08.checkNotNullParameter(bVar, "<set-?>");
            this.a = bVar;
        }
    }

    public /* synthetic */ p(js8 js8Var, boolean z, oo3 oo3Var) {
        this(js8Var, z);
    }

    private final void backwardPass(js8 js8Var) {
        Iterator<Map.Entry<is8, b>> itDescendingIterator = this.c.descendingIterator();
        t08.checkNotNullExpressionValue(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.h) {
            Map.Entry<is8, b> next = itDescendingIterator.next();
            t08.checkNotNullExpressionValue(next, "next()");
            is8 key = next.getKey();
            b value = next.getValue();
            while (value.getState().compareTo(this.d) > 0 && !this.h && this.c.contains(key)) {
                j.a aVarDownFrom = j.a.Companion.downFrom(value.getState());
                if (aVarDownFrom == null) {
                    throw new IllegalStateException("no event down from " + value.getState());
                }
                pushParentState(aVarDownFrom.getTargetState());
                value.dispatchEvent(js8Var, aVarDownFrom);
                popParentState();
            }
        }
    }

    private final j.b calculateTargetState(is8 is8Var) {
        b value;
        Map.Entry<is8, b> entryCeil = this.c.ceil(is8Var);
        j.b bVar = null;
        j.b state = (entryCeil == null || (value = entryCeil.getValue()) == null) ? null : value.getState();
        if (!this.i.isEmpty()) {
            ArrayList<j.b> arrayList = this.i;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        a aVar = k;
        return aVar.min$lifecycle_runtime_release(aVar.min$lifecycle_runtime_release(this.d, state), bVar);
    }

    @lb8
    @dza
    @mkh
    public static final p createUnsafe(@dza js8 js8Var) {
        return k.createUnsafe(js8Var);
    }

    private final void enforceMainThreadIfNeeded(String str) {
        if (!this.b || ns8.isMainThread()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void forwardPass(js8 js8Var) {
        g2e<is8, b>.d dVarIteratorWithAdditions = this.c.iteratorWithAdditions();
        t08.checkNotNullExpressionValue(dVarIteratorWithAdditions, "observerMap.iteratorWithAdditions()");
        while (dVarIteratorWithAdditions.hasNext() && !this.h) {
            Map.Entry next = dVarIteratorWithAdditions.next();
            is8 is8Var = (is8) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.getState().compareTo(this.d) < 0 && !this.h && this.c.contains(is8Var)) {
                pushParentState(bVar.getState());
                j.a aVarUpFrom = j.a.Companion.upFrom(bVar.getState());
                if (aVarUpFrom == null) {
                    throw new IllegalStateException("no event up from " + bVar.getState());
                }
                bVar.dispatchEvent(js8Var, aVarUpFrom);
                popParentState();
            }
        }
    }

    private final boolean isSynced() {
        if (this.c.size() == 0) {
            return true;
        }
        Map.Entry<is8, b> entryEldest = this.c.eldest();
        t08.checkNotNull(entryEldest);
        j.b state = entryEldest.getValue().getState();
        Map.Entry<is8, b> entryNewest = this.c.newest();
        t08.checkNotNull(entryNewest);
        j.b state2 = entryNewest.getValue().getState();
        return state == state2 && this.d == state2;
    }

    private final void moveToState(j.b bVar) {
        j.b bVar2 = this.d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == j.b.INITIALIZED && bVar == j.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + bVar + ", but was " + this.d + " in component " + this.e.get()).toString());
        }
        this.d = bVar;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        sync();
        this.g = false;
        if (this.d == j.b.DESTROYED) {
            this.c = new qe5<>();
        }
    }

    private final void popParentState() {
        ArrayList<j.b> arrayList = this.i;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void pushParentState(j.b bVar) {
        this.i.add(bVar);
    }

    private final void sync() {
        js8 js8Var = this.e.get();
        if (js8Var == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!isSynced()) {
            this.h = false;
            j.b bVar = this.d;
            Map.Entry<is8, b> entryEldest = this.c.eldest();
            t08.checkNotNull(entryEldest);
            if (bVar.compareTo(entryEldest.getValue().getState()) < 0) {
                backwardPass(js8Var);
            }
            Map.Entry<is8, b> entryNewest = this.c.newest();
            if (!this.h && entryNewest != null && this.d.compareTo(entryNewest.getValue().getState()) > 0) {
                forwardPass(js8Var);
            }
        }
        this.h = false;
        this.j.setValue(getCurrentState());
    }

    @Override // androidx.lifecycle.j
    public void addObserver(@dza is8 is8Var) {
        js8 js8Var;
        t08.checkNotNullParameter(is8Var, "observer");
        enforceMainThreadIfNeeded("addObserver");
        j.b bVar = this.d;
        j.b bVar2 = j.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = j.b.INITIALIZED;
        }
        b bVar3 = new b(is8Var, bVar2);
        if (this.c.putIfAbsent(is8Var, bVar3) == null && (js8Var = this.e.get()) != null) {
            boolean z = this.f != 0 || this.g;
            j.b bVarCalculateTargetState = calculateTargetState(is8Var);
            this.f++;
            while (bVar3.getState().compareTo(bVarCalculateTargetState) < 0 && this.c.contains(is8Var)) {
                pushParentState(bVar3.getState());
                j.a aVarUpFrom = j.a.Companion.upFrom(bVar3.getState());
                if (aVarUpFrom == null) {
                    throw new IllegalStateException("no event up from " + bVar3.getState());
                }
                bVar3.dispatchEvent(js8Var, aVarUpFrom);
                popParentState();
                bVarCalculateTargetState = calculateTargetState(is8Var);
            }
            if (!z) {
                sync();
            }
            this.f--;
        }
    }

    @Override // androidx.lifecycle.j
    @dza
    public j.b getCurrentState() {
        return this.d;
    }

    @Override // androidx.lifecycle.j
    @dza
    public eff<j.b> getCurrentStateFlow() {
        return mv5.asStateFlow(this.j);
    }

    public int getObserverCount() {
        enforceMainThreadIfNeeded("getObserverCount");
        return this.c.size();
    }

    public void handleLifecycleEvent(@dza j.a aVar) {
        t08.checkNotNullParameter(aVar, "event");
        enforceMainThreadIfNeeded("handleLifecycleEvent");
        moveToState(aVar.getTargetState());
    }

    @be9
    @qz3(message = "Override [currentState].")
    public void markState(@dza j.b bVar) {
        t08.checkNotNullParameter(bVar, androidx.media3.exoplayer.offline.a.n);
        enforceMainThreadIfNeeded("markState");
        setCurrentState(bVar);
    }

    @Override // androidx.lifecycle.j
    public void removeObserver(@dza is8 is8Var) {
        t08.checkNotNullParameter(is8Var, "observer");
        enforceMainThreadIfNeeded("removeObserver");
        this.c.remove(is8Var);
    }

    public void setCurrentState(@dza j.b bVar) {
        t08.checkNotNullParameter(bVar, androidx.media3.exoplayer.offline.a.n);
        enforceMainThreadIfNeeded("setCurrentState");
        moveToState(bVar);
    }

    private p(js8 js8Var, boolean z) {
        this.b = z;
        this.c = new qe5<>();
        j.b bVar = j.b.INITIALIZED;
        this.d = bVar;
        this.i = new ArrayList<>();
        this.e = new WeakReference<>(js8Var);
        this.j = gff.MutableStateFlow(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(@dza js8 js8Var) {
        this(js8Var, true);
        t08.checkNotNullParameter(js8Var, "provider");
    }
}
