package androidx.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bpg;
import defpackage.cpg;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;
import defpackage.nrf;
import defpackage.ou6;
import defpackage.pvg;
import defpackage.q2c;
import defpackage.uog;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class v extends q {
    public static final int Q1 = 1;
    public static final int R1 = 2;
    public static final int S1 = 4;
    public static final int T1 = 8;
    public static final int U1 = 0;
    public static final int V1 = 1;
    public ArrayList<q> L1;
    public boolean M1;
    public int N1;
    public boolean O1;
    public int P1;

    public class a extends t {
        public final /* synthetic */ q a;

        public a(q qVar) {
            this.a = qVar;
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            this.a.k();
            qVar.removeListener(this);
        }
    }

    public static class b extends t {
        public v a;

        public b(v vVar) {
            this.a = vVar;
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            v vVar = this.a;
            int i = vVar.N1 - 1;
            vVar.N1 = i;
            if (i == 0) {
                vVar.O1 = false;
                vVar.f();
            }
            qVar.removeListener(this);
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionStart(@kya q qVar) {
            v vVar = this.a;
            if (vVar.O1) {
                return;
            }
            vVar.n();
            this.a.O1 = true;
        }
    }

    public v() {
        this.L1 = new ArrayList<>();
        this.M1 = true;
        this.O1 = false;
        this.P1 = 0;
    }

    private void addTransitionInternal(@kya q qVar) {
        this.L1.add(qVar);
        qVar.g1 = this;
    }

    private void setupStartEndListeners() {
        b bVar = new b(this);
        Iterator<q> it = this.L1.iterator();
        while (it.hasNext()) {
            it.next().addListener(bVar);
        }
        this.N1 = this.L1.size();
    }

    @kya
    public v addTransition(@kya q qVar) {
        addTransitionInternal(qVar);
        long j = this.c;
        if (j >= 0) {
            qVar.setDuration(j);
        }
        if ((this.P1 & 1) != 0) {
            qVar.setInterpolator(getInterpolator());
        }
        if ((this.P1 & 2) != 0) {
            qVar.setPropagation(getPropagation());
        }
        if ((this.P1 & 4) != 0) {
            qVar.setPathMotion(getPathMotion());
        }
        if ((this.P1 & 8) != 0) {
            qVar.setEpicenterCallback(getEpicenterCallback());
        }
        return this;
    }

    @Override // androidx.transition.q
    public void b(bpg bpgVar) {
        super.b(bpgVar);
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            this.L1.get(i).b(bpgVar);
        }
    }

    @Override // androidx.transition.q
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void cancel() {
        super.cancel();
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            this.L1.get(i).cancel();
        }
    }

    @Override // androidx.transition.q
    public void captureEndValues(@kya bpg bpgVar) {
        if (i(bpgVar.b)) {
            for (q qVar : this.L1) {
                if (qVar.i(bpgVar.b)) {
                    qVar.captureEndValues(bpgVar);
                    bpgVar.c.add(qVar);
                }
            }
        }
    }

    @Override // androidx.transition.q
    public void captureStartValues(@kya bpg bpgVar) {
        if (i(bpgVar.b)) {
            for (q qVar : this.L1) {
                if (qVar.i(bpgVar.b)) {
                    qVar.captureStartValues(bpgVar);
                    bpgVar.c.add(qVar);
                }
            }
        }
    }

    @Override // androidx.transition.q
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void e(ViewGroup viewGroup, cpg cpgVar, cpg cpgVar2, ArrayList<bpg> arrayList, ArrayList<bpg> arrayList2) {
        long startDelay = getStartDelay();
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            q qVar = this.L1.get(i);
            if (startDelay > 0 && (this.M1 || i == 0)) {
                long startDelay2 = qVar.getStartDelay();
                if (startDelay2 > 0) {
                    qVar.setStartDelay(startDelay2 + startDelay);
                } else {
                    qVar.setStartDelay(startDelay);
                }
            }
            qVar.e(viewGroup, cpgVar, cpgVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.q
    @kya
    public q excludeTarget(@kya View view, boolean z) {
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).excludeTarget(view, z);
        }
        return super.excludeTarget(view, z);
    }

    @Override // androidx.transition.q
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void g(ViewGroup viewGroup) {
        super.g(viewGroup);
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            this.L1.get(i).g(viewGroup);
        }
    }

    public int getOrdering() {
        return !this.M1 ? 1 : 0;
    }

    @l1b
    public q getTransitionAt(int i) {
        if (i < 0 || i >= this.L1.size()) {
            return null;
        }
        return this.L1.get(i);
    }

    public int getTransitionCount() {
        return this.L1.size();
    }

    @Override // androidx.transition.q
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void k() {
        if (this.L1.isEmpty()) {
            n();
            f();
            return;
        }
        setupStartEndListeners();
        if (this.M1) {
            Iterator<q> it = this.L1.iterator();
            while (it.hasNext()) {
                it.next().k();
            }
            return;
        }
        for (int i = 1; i < this.L1.size(); i++) {
            this.L1.get(i - 1).addListener(new a(this.L1.get(i)));
        }
        q qVar = this.L1.get(0);
        if (qVar != null) {
            qVar.k();
        }
    }

    @Override // androidx.transition.q
    public void l(boolean z) {
        super.l(z);
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            this.L1.get(i).l(z);
        }
    }

    @Override // androidx.transition.q
    public String o(String str) {
        String strO = super.o(str);
        for (int i = 0; i < this.L1.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strO);
            sb.append("\n");
            sb.append(this.L1.get(i).o(str + ou6.a.d));
            strO = sb.toString();
        }
        return strO;
    }

    @Override // androidx.transition.q
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public v m(ViewGroup viewGroup) {
        super.m(viewGroup);
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            this.L1.get(i).m(viewGroup);
        }
        return this;
    }

    @Override // androidx.transition.q
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void pause(View view) {
        super.pause(view);
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            this.L1.get(i).pause(view);
        }
    }

    @kya
    public v removeTransition(@kya q qVar) {
        this.L1.remove(qVar);
        qVar.g1 = null;
        return this;
    }

    @Override // androidx.transition.q
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void resume(View view) {
        super.resume(view);
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            this.L1.get(i).resume(view);
        }
    }

    @Override // androidx.transition.q
    public void setEpicenterCallback(q.f fVar) {
        super.setEpicenterCallback(fVar);
        this.P1 |= 8;
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            this.L1.get(i).setEpicenterCallback(fVar);
        }
    }

    @kya
    public v setOrdering(int i) {
        if (i == 0) {
            this.M1 = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
            }
            this.M1 = false;
        }
        return this;
    }

    @Override // androidx.transition.q
    public void setPathMotion(q2c q2cVar) {
        super.setPathMotion(q2cVar);
        this.P1 |= 4;
        if (this.L1 != null) {
            for (int i = 0; i < this.L1.size(); i++) {
                this.L1.get(i).setPathMotion(q2cVar);
            }
        }
    }

    @Override // androidx.transition.q
    public void setPropagation(uog uogVar) {
        super.setPropagation(uogVar);
        this.P1 |= 2;
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            this.L1.get(i).setPropagation(uogVar);
        }
    }

    @Override // androidx.transition.q
    @kya
    public v addListener(@kya q.h hVar) {
        return (v) super.addListener(hVar);
    }

    @Override // androidx.transition.q
    /* JADX INFO: renamed from: clone */
    public q mo746clone() {
        v vVar = (v) super.mo746clone();
        vVar.L1 = new ArrayList<>();
        int size = this.L1.size();
        for (int i = 0; i < size; i++) {
            vVar.addTransitionInternal(this.L1.get(i).mo746clone());
        }
        return vVar;
    }

    @Override // androidx.transition.q
    @kya
    public v removeListener(@kya q.h hVar) {
        return (v) super.removeListener(hVar);
    }

    @Override // androidx.transition.q
    @kya
    public v setDuration(long j) {
        ArrayList<q> arrayList;
        super.setDuration(j);
        if (this.c >= 0 && (arrayList = this.L1) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.L1.get(i).setDuration(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.q
    @kya
    public v setInterpolator(@l1b TimeInterpolator timeInterpolator) {
        this.P1 |= 1;
        ArrayList<q> arrayList = this.L1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.L1.get(i).setInterpolator(timeInterpolator);
            }
        }
        return (v) super.setInterpolator(timeInterpolator);
    }

    @Override // androidx.transition.q
    @kya
    public v setStartDelay(long j) {
        return (v) super.setStartDelay(j);
    }

    @Override // androidx.transition.q
    @kya
    public /* bridge */ /* synthetic */ q addTarget(@kya Class cls) {
        return addTarget((Class<?>) cls);
    }

    @Override // androidx.transition.q
    @kya
    public /* bridge */ /* synthetic */ q removeTarget(@kya Class cls) {
        return removeTarget((Class<?>) cls);
    }

    @Override // androidx.transition.q
    @kya
    public q excludeTarget(@kya String str, boolean z) {
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).excludeTarget(str, z);
        }
        return super.excludeTarget(str, z);
    }

    @Override // androidx.transition.q
    @kya
    public v addTarget(@kya View view) {
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).addTarget(view);
        }
        return (v) super.addTarget(view);
    }

    @Override // androidx.transition.q
    @kya
    public v removeTarget(@me7 int i) {
        for (int i2 = 0; i2 < this.L1.size(); i2++) {
            this.L1.get(i2).removeTarget(i);
        }
        return (v) super.removeTarget(i);
    }

    @nrf({"RestrictedApi"})
    public v(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L1 = new ArrayList<>();
        this.M1 = true;
        this.O1 = false;
        this.P1 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.i);
        setOrdering(pvg.getNamedInt(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.q
    @kya
    public q excludeTarget(int i, boolean z) {
        for (int i2 = 0; i2 < this.L1.size(); i2++) {
            this.L1.get(i2).excludeTarget(i, z);
        }
        return super.excludeTarget(i, z);
    }

    @Override // androidx.transition.q
    @kya
    public v addTarget(@me7 int i) {
        for (int i2 = 0; i2 < this.L1.size(); i2++) {
            this.L1.get(i2).addTarget(i);
        }
        return (v) super.addTarget(i);
    }

    @Override // androidx.transition.q
    @kya
    public v removeTarget(@kya View view) {
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).removeTarget(view);
        }
        return (v) super.removeTarget(view);
    }

    @Override // androidx.transition.q
    @kya
    public q excludeTarget(@kya Class<?> cls, boolean z) {
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).excludeTarget(cls, z);
        }
        return super.excludeTarget(cls, z);
    }

    @Override // androidx.transition.q
    @kya
    public v addTarget(@kya String str) {
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).addTarget(str);
        }
        return (v) super.addTarget(str);
    }

    @Override // androidx.transition.q
    @kya
    public v removeTarget(@kya Class<?> cls) {
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).removeTarget(cls);
        }
        return (v) super.removeTarget(cls);
    }

    @Override // androidx.transition.q
    @kya
    public v addTarget(@kya Class<?> cls) {
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).addTarget(cls);
        }
        return (v) super.addTarget(cls);
    }

    @Override // androidx.transition.q
    @kya
    public v removeTarget(@kya String str) {
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).removeTarget(str);
        }
        return (v) super.removeTarget(str);
    }
}
