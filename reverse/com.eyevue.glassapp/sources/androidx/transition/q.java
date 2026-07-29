package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import defpackage.bpg;
import defpackage.cpg;
import defpackage.fpd;
import defpackage.kjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;
import defpackage.nrf;
import defpackage.pvg;
import defpackage.q2c;
import defpackage.q89;
import defpackage.t60;
import defpackage.uog;
import defpackage.ush;
import defpackage.vfh;
import defpackage.wja;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q implements Cloneable {
    public static final int A1 = 2;
    public static final int B1 = 3;
    public static final int C1 = 4;
    public static final int D1 = 4;
    public static final String E1 = "instance";
    public static final String F1 = "name";
    public static final String G1 = "id";
    public static final String H1 = "itemId";
    public static final int[] I1 = {2, 1, 3, 4};
    public static final q2c J1 = new a();
    public static ThreadLocal<t60<Animator, d>> K1 = new ThreadLocal<>();
    public static final String w1 = "Transition";
    public static final boolean x1 = false;
    public static final int y1 = 1;
    public static final int z1 = 1;
    public ArrayList<bpg> i1;
    public ArrayList<bpg> j1;
    public uog s1;
    public f t1;
    public t60<String, String> u1;
    public String a = getClass().getName();
    public long b = -1;
    public long c = -1;
    public TimeInterpolator d = null;
    public ArrayList<Integer> e = new ArrayList<>();
    public ArrayList<View> f = new ArrayList<>();
    public ArrayList<String> m = null;
    public ArrayList<Class<?>> C = null;
    public ArrayList<Integer> F = null;
    public ArrayList<View> H = null;
    public ArrayList<Class<?>> L = null;
    public ArrayList<String> M = null;
    public ArrayList<Integer> N = null;
    public ArrayList<View> Q = null;
    public ArrayList<Class<?>> X = null;
    public cpg Y = new cpg();
    public cpg Z = new cpg();
    public v g1 = null;
    public int[] h1 = I1;
    public ViewGroup k1 = null;
    public boolean l1 = false;
    public ArrayList<Animator> m1 = new ArrayList<>();
    public int n1 = 0;
    public boolean o1 = false;
    public boolean p1 = false;
    public ArrayList<h> q1 = null;
    public ArrayList<Animator> r1 = new ArrayList<>();
    public q2c v1 = J1;

    public static class a extends q2c {
        @Override // defpackage.q2c
        public Path getPath(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ t60 a;

        public b(t60 t60Var) {
            this.a = t60Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.remove(animator);
            q.this.m1.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            q.this.m1.add(animator);
        }
    }

    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            q.this.f();
            animator.removeListener(this);
        }
    }

    public static class d {
        public View a;
        public String b;
        public bpg c;
        public ush d;
        public q e;

        public d(View view, String str, q qVar, ush ushVar, bpg bpgVar) {
            this.a = view;
            this.b = str;
            this.c = bpgVar;
            this.d = ushVar;
            this.e = qVar;
        }
    }

    public static class e {
        private e() {
        }

        public static <T> ArrayList<T> a(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        public static <T> ArrayList<T> b(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(t);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    public static abstract class f {
        public abstract Rect onGetEpicenter(@kya q qVar);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    public interface h {
        void onTransitionCancel(@kya q qVar);

        void onTransitionEnd(@kya q qVar);

        void onTransitionPause(@kya q qVar);

        void onTransitionResume(@kya q qVar);

        void onTransitionStart(@kya q qVar);
    }

    public q() {
    }

    private void addUnmatched(t60<View, bpg> t60Var, t60<View, bpg> t60Var2) {
        for (int i = 0; i < t60Var.size(); i++) {
            bpg bpgVarValueAt = t60Var.valueAt(i);
            if (i(bpgVarValueAt.b)) {
                this.i1.add(bpgVarValueAt);
                this.j1.add(null);
            }
        }
        for (int i2 = 0; i2 < t60Var2.size(); i2++) {
            bpg bpgVarValueAt2 = t60Var2.valueAt(i2);
            if (i(bpgVarValueAt2.b)) {
                this.j1.add(bpgVarValueAt2);
                this.i1.add(null);
            }
        }
    }

    private static void addViewValues(cpg cpgVar, View view, bpg bpgVar) {
        cpgVar.a.put(view, bpgVar);
        int id = view.getId();
        if (id >= 0) {
            if (cpgVar.b.indexOfKey(id) >= 0) {
                cpgVar.b.put(id, null);
            } else {
                cpgVar.b.put(id, view);
            }
        }
        String transitionName = vfh.getTransitionName(view);
        if (transitionName != null) {
            if (cpgVar.d.containsKey(transitionName)) {
                cpgVar.d.put(transitionName, null);
            } else {
                cpgVar.d.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (cpgVar.c.indexOfKey(itemIdAtPosition) < 0) {
                    vfh.setHasTransientState(view, true);
                    cpgVar.c.put(itemIdAtPosition, view);
                    return;
                }
                View view2 = cpgVar.c.get(itemIdAtPosition);
                if (view2 != null) {
                    vfh.setHasTransientState(view2, false);
                    cpgVar.c.put(itemIdAtPosition, null);
                }
            }
        }
    }

    private static boolean alreadyContains(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    private void captureHierarchy(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.F;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.H;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.L;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (this.L.get(i).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    bpg bpgVar = new bpg(view);
                    if (z) {
                        captureStartValues(bpgVar);
                    } else {
                        captureEndValues(bpgVar);
                    }
                    bpgVar.c.add(this);
                    b(bpgVar);
                    if (z) {
                        addViewValues(this.Y, view, bpgVar);
                    } else {
                        addViewValues(this.Z, view, bpgVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.N;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.Q;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.X;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (this.X.get(i2).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                captureHierarchy(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    private ArrayList<Integer> excludeId(ArrayList<Integer> arrayList, int i, boolean z) {
        if (i > 0) {
            return z ? e.a(arrayList, Integer.valueOf(i)) : e.b(arrayList, Integer.valueOf(i));
        }
        return arrayList;
    }

    private static <T> ArrayList<T> excludeObject(ArrayList<T> arrayList, T t, boolean z) {
        if (t != null) {
            return z ? e.a(arrayList, t) : e.b(arrayList, t);
        }
        return arrayList;
    }

    private ArrayList<Class<?>> excludeType(ArrayList<Class<?>> arrayList, Class<?> cls, boolean z) {
        if (cls != null) {
            return z ? e.a(arrayList, cls) : e.b(arrayList, cls);
        }
        return arrayList;
    }

    private ArrayList<View> excludeView(ArrayList<View> arrayList, View view, boolean z) {
        if (view != null) {
            return z ? e.a(arrayList, view) : e.b(arrayList, view);
        }
        return arrayList;
    }

    private static t60<Animator, d> getRunningAnimators() {
        t60<Animator, d> t60Var = K1.get();
        if (t60Var != null) {
            return t60Var;
        }
        t60<Animator, d> t60Var2 = new t60<>();
        K1.set(t60Var2);
        return t60Var2;
    }

    private static boolean isValidMatch(int i) {
        return i >= 1 && i <= 4;
    }

    private static boolean isValueChanged(bpg bpgVar, bpg bpgVar2, String str) {
        Object obj = bpgVar.a.get(str);
        Object obj2 = bpgVar2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void matchIds(t60<View, bpg> t60Var, t60<View, bpg> t60Var2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = sparseArray.valueAt(i);
            if (viewValueAt != null && i(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && i(view)) {
                bpg bpgVar = t60Var.get(viewValueAt);
                bpg bpgVar2 = t60Var2.get(view);
                if (bpgVar != null && bpgVar2 != null) {
                    this.i1.add(bpgVar);
                    this.j1.add(bpgVar2);
                    t60Var.remove(viewValueAt);
                    t60Var2.remove(view);
                }
            }
        }
    }

    private void matchInstances(t60<View, bpg> t60Var, t60<View, bpg> t60Var2) {
        bpg bpgVarRemove;
        for (int size = t60Var.size() - 1; size >= 0; size--) {
            View viewKeyAt = t60Var.keyAt(size);
            if (viewKeyAt != null && i(viewKeyAt) && (bpgVarRemove = t60Var2.remove(viewKeyAt)) != null && i(bpgVarRemove.b)) {
                this.i1.add(t60Var.removeAt(size));
                this.j1.add(bpgVarRemove);
            }
        }
    }

    private void matchItemIds(t60<View, bpg> t60Var, t60<View, bpg> t60Var2, q89<View> q89Var, q89<View> q89Var2) {
        View view;
        int size = q89Var.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = q89Var.valueAt(i);
            if (viewValueAt != null && i(viewValueAt) && (view = q89Var2.get(q89Var.keyAt(i))) != null && i(view)) {
                bpg bpgVar = t60Var.get(viewValueAt);
                bpg bpgVar2 = t60Var2.get(view);
                if (bpgVar != null && bpgVar2 != null) {
                    this.i1.add(bpgVar);
                    this.j1.add(bpgVar2);
                    t60Var.remove(viewValueAt);
                    t60Var2.remove(view);
                }
            }
        }
    }

    private void matchNames(t60<View, bpg> t60Var, t60<View, bpg> t60Var2, t60<String, View> t60Var3, t60<String, View> t60Var4) {
        View view;
        int size = t60Var3.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = t60Var3.valueAt(i);
            if (viewValueAt != null && i(viewValueAt) && (view = t60Var4.get(t60Var3.keyAt(i))) != null && i(view)) {
                bpg bpgVar = t60Var.get(viewValueAt);
                bpg bpgVar2 = t60Var2.get(view);
                if (bpgVar != null && bpgVar2 != null) {
                    this.i1.add(bpgVar);
                    this.j1.add(bpgVar2);
                    t60Var.remove(viewValueAt);
                    t60Var2.remove(view);
                }
            }
        }
    }

    private void matchStartAndEnd(cpg cpgVar, cpg cpgVar2) {
        t60<View, bpg> t60Var = new t60<>(cpgVar.a);
        t60<View, bpg> t60Var2 = new t60<>(cpgVar2.a);
        int i = 0;
        while (true) {
            int[] iArr = this.h1;
            if (i >= iArr.length) {
                addUnmatched(t60Var, t60Var2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                matchInstances(t60Var, t60Var2);
            } else if (i2 == 2) {
                matchNames(t60Var, t60Var2, cpgVar.d, cpgVar2.d);
            } else if (i2 == 3) {
                matchIds(t60Var, t60Var2, cpgVar.b, cpgVar2.b);
            } else if (i2 == 4) {
                matchItemIds(t60Var, t60Var2, cpgVar.c, cpgVar2.c);
            }
            i++;
        }
    }

    private static int[] parseMatchOrder(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(strTrim)) {
                iArr[i] = 3;
            } else if ("instance".equalsIgnoreCase(strTrim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(strTrim)) {
                iArr[i] = 2;
            } else if (H1.equalsIgnoreCase(strTrim)) {
                iArr[i] = 4;
            } else {
                if (!strTrim.isEmpty()) {
                    throw new InflateException("Unknown match type in matchOrder: '" + strTrim + "'");
                }
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                i--;
                iArr = iArr2;
            }
            i++;
        }
        return iArr;
    }

    private void runAnimator(Animator animator, t60<Animator, d> t60Var) {
        if (animator != null) {
            animator.addListener(new b(t60Var));
            a(animator);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void a(Animator animator) {
        if (animator == null) {
            f();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(getStartDelay() + animator.getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new c());
        animator.start();
    }

    @kya
    public q addListener(@kya h hVar) {
        if (this.q1 == null) {
            this.q1 = new ArrayList<>();
        }
        this.q1.add(hVar);
        return this;
    }

    @kya
    public q addTarget(@kya View view) {
        this.f.add(view);
        return this;
    }

    public void b(bpg bpgVar) {
        String[] propagationProperties;
        if (this.s1 == null || bpgVar.a.isEmpty() || (propagationProperties = this.s1.getPropagationProperties()) == null) {
            return;
        }
        for (String str : propagationProperties) {
            if (!bpgVar.a.containsKey(str)) {
                this.s1.captureValues(bpgVar);
                return;
            }
        }
    }

    public void c(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        t60<String, String> t60Var;
        d(z);
        if ((this.e.size() > 0 || this.f.size() > 0) && (((arrayList = this.m) == null || arrayList.isEmpty()) && ((arrayList2 = this.C) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.e.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(this.e.get(i).intValue());
                if (viewFindViewById != null) {
                    bpg bpgVar = new bpg(viewFindViewById);
                    if (z) {
                        captureStartValues(bpgVar);
                    } else {
                        captureEndValues(bpgVar);
                    }
                    bpgVar.c.add(this);
                    b(bpgVar);
                    if (z) {
                        addViewValues(this.Y, viewFindViewById, bpgVar);
                    } else {
                        addViewValues(this.Z, viewFindViewById, bpgVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                View view = this.f.get(i2);
                bpg bpgVar2 = new bpg(view);
                if (z) {
                    captureStartValues(bpgVar2);
                } else {
                    captureEndValues(bpgVar2);
                }
                bpgVar2.c.add(this);
                b(bpgVar2);
                if (z) {
                    addViewValues(this.Y, view, bpgVar2);
                } else {
                    addViewValues(this.Z, view, bpgVar2);
                }
            }
        } else {
            captureHierarchy(viewGroup, z);
        }
        if (z || (t60Var = this.u1) == null) {
            return;
        }
        int size = t60Var.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.Y.d.remove(this.u1.keyAt(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.Y.d.put(this.u1.valueAt(i4), view2);
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void cancel() {
        for (int size = this.m1.size() - 1; size >= 0; size--) {
            this.m1.get(size).cancel();
        }
        ArrayList<h> arrayList = this.q1;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.q1.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((h) arrayList2.get(i)).onTransitionCancel(this);
        }
    }

    public abstract void captureEndValues(@kya bpg bpgVar);

    public abstract void captureStartValues(@kya bpg bpgVar);

    @l1b
    public Animator createAnimator(@kya ViewGroup viewGroup, @l1b bpg bpgVar, @l1b bpg bpgVar2) {
        return null;
    }

    public void d(boolean z) {
        if (z) {
            this.Y.a.clear();
            this.Y.b.clear();
            this.Y.c.clear();
        } else {
            this.Z.a.clear();
            this.Z.b.clear();
            this.Z.c.clear();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void e(ViewGroup viewGroup, cpg cpgVar, cpg cpgVar2, ArrayList<bpg> arrayList, ArrayList<bpg> arrayList2) {
        Animator animatorCreateAnimator;
        int i;
        View view;
        Animator animator;
        bpg bpgVar;
        Animator animator2;
        bpg bpgVar2;
        t60<Animator, d> runningAnimators = getRunningAnimators();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long jMin = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            bpg bpgVar3 = arrayList.get(i2);
            bpg bpgVar4 = arrayList2.get(i2);
            if (bpgVar3 != null && !bpgVar3.c.contains(this)) {
                bpgVar3 = null;
            }
            if (bpgVar4 != null && !bpgVar4.c.contains(this)) {
                bpgVar4 = null;
            }
            if (!(bpgVar3 == null && bpgVar4 == null) && ((bpgVar3 == null || bpgVar4 == null || isTransitionRequired(bpgVar3, bpgVar4)) && (animatorCreateAnimator = createAnimator(viewGroup, bpgVar3, bpgVar4)) != null)) {
                if (bpgVar4 != null) {
                    view = bpgVar4.b;
                    String[] transitionProperties = getTransitionProperties();
                    if (transitionProperties != null && transitionProperties.length > 0) {
                        bpgVar2 = new bpg(view);
                        i = size;
                        bpg bpgVar5 = cpgVar2.a.get(view);
                        if (bpgVar5 != null) {
                            int i3 = 0;
                            while (i3 < transitionProperties.length) {
                                Map<String, Object> map = bpgVar2.a;
                                String str = transitionProperties[i3];
                                map.put(str, bpgVar5.a.get(str));
                                i3++;
                                transitionProperties = transitionProperties;
                            }
                        }
                        int size2 = runningAnimators.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                animator2 = animatorCreateAnimator;
                                break;
                            }
                            d dVar = runningAnimators.get(runningAnimators.keyAt(i4));
                            if (dVar.c != null && dVar.a == view && dVar.b.equals(getName()) && dVar.c.equals(bpgVar2)) {
                                animator2 = null;
                                break;
                            }
                            i4++;
                        }
                    } else {
                        i = size;
                        animator2 = animatorCreateAnimator;
                        bpgVar2 = null;
                    }
                    animator = animator2;
                    bpgVar = bpgVar2;
                } else {
                    i = size;
                    view = bpgVar3.b;
                    animator = animatorCreateAnimator;
                    bpgVar = null;
                }
                if (animator != null) {
                    uog uogVar = this.s1;
                    if (uogVar != null) {
                        long startDelay = uogVar.getStartDelay(viewGroup, this, bpgVar3, bpgVar4);
                        sparseIntArray.put(this.r1.size(), (int) startDelay);
                        jMin = Math.min(startDelay, jMin);
                    }
                    runningAnimators.put(animator, new d(view, getName(), this, kjh.d(viewGroup), bpgVar));
                    this.r1.add(animator);
                    jMin = jMin;
                }
            } else {
                i = size;
            }
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                Animator animator3 = this.r1.get(sparseIntArray.keyAt(i5));
                animator3.setStartDelay((((long) sparseIntArray.valueAt(i5)) - jMin) + animator3.getStartDelay());
            }
        }
    }

    @kya
    public q excludeChildren(@kya View view, boolean z) {
        this.Q = excludeView(this.Q, view, z);
        return this;
    }

    @kya
    public q excludeTarget(@kya View view, boolean z) {
        this.H = excludeView(this.H, view, z);
        return this;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void f() {
        int i = this.n1 - 1;
        this.n1 = i;
        if (i == 0) {
            ArrayList<h> arrayList = this.q1;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.q1.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((h) arrayList2.get(i2)).onTransitionEnd(this);
                }
            }
            for (int i3 = 0; i3 < this.Y.c.size(); i3++) {
                View viewValueAt = this.Y.c.valueAt(i3);
                if (viewValueAt != null) {
                    vfh.setHasTransientState(viewValueAt, false);
                }
            }
            for (int i4 = 0; i4 < this.Z.c.size(); i4++) {
                View viewValueAt2 = this.Z.c.valueAt(i4);
                if (viewValueAt2 != null) {
                    vfh.setHasTransientState(viewValueAt2, false);
                }
            }
            this.p1 = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void g(ViewGroup viewGroup) {
        t60<Animator, d> runningAnimators = getRunningAnimators();
        int size = runningAnimators.size();
        if (viewGroup == null || size == 0) {
            return;
        }
        ush ushVarD = kjh.d(viewGroup);
        t60 t60Var = new t60(runningAnimators);
        runningAnimators.clear();
        for (int i = size - 1; i >= 0; i--) {
            d dVar = (d) t60Var.valueAt(i);
            if (dVar.a != null && ushVarD != null && ushVarD.equals(dVar.d)) {
                ((Animator) t60Var.keyAt(i)).end();
            }
        }
    }

    public long getDuration() {
        return this.c;
    }

    @l1b
    public Rect getEpicenter() {
        f fVar = this.t1;
        if (fVar == null) {
            return null;
        }
        return fVar.onGetEpicenter(this);
    }

    @l1b
    public f getEpicenterCallback() {
        return this.t1;
    }

    @l1b
    public TimeInterpolator getInterpolator() {
        return this.d;
    }

    @kya
    public String getName() {
        return this.a;
    }

    @kya
    public q2c getPathMotion() {
        return this.v1;
    }

    @l1b
    public uog getPropagation() {
        return this.s1;
    }

    public long getStartDelay() {
        return this.b;
    }

    @kya
    public List<Integer> getTargetIds() {
        return this.e;
    }

    @l1b
    public List<String> getTargetNames() {
        return this.m;
    }

    @l1b
    public List<Class<?>> getTargetTypes() {
        return this.C;
    }

    @kya
    public List<View> getTargets() {
        return this.f;
    }

    @l1b
    public String[] getTransitionProperties() {
        return null;
    }

    @l1b
    public bpg getTransitionValues(@kya View view, boolean z) {
        v vVar = this.g1;
        if (vVar != null) {
            return vVar.getTransitionValues(view, z);
        }
        return (z ? this.Y : this.Z).a.get(view);
    }

    public bpg h(View view, boolean z) {
        v vVar = this.g1;
        if (vVar != null) {
            return vVar.h(view, z);
        }
        ArrayList<bpg> arrayList = z ? this.i1 : this.j1;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            bpg bpgVar = arrayList.get(i);
            if (bpgVar == null) {
                return null;
            }
            if (bpgVar.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (z ? this.j1 : this.i1).get(i);
        }
        return null;
    }

    public boolean i(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.F;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.H;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.L;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.L.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.M != null && vfh.getTransitionName(view) != null && this.M.contains(vfh.getTransitionName(view))) {
            return false;
        }
        if ((this.e.size() == 0 && this.f.size() == 0 && (((arrayList = this.C) == null || arrayList.isEmpty()) && ((arrayList2 = this.m) == null || arrayList2.isEmpty()))) || this.e.contains(Integer.valueOf(id)) || this.f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.m;
        if (arrayList6 != null && arrayList6.contains(vfh.getTransitionName(view))) {
            return true;
        }
        if (this.C != null) {
            for (int i2 = 0; i2 < this.C.size(); i2++) {
                if (this.C.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isTransitionRequired(@l1b bpg bpgVar, @l1b bpg bpgVar2) {
        if (bpgVar == null || bpgVar2 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties == null) {
            Iterator<String> it = bpgVar.a.keySet().iterator();
            while (it.hasNext()) {
                if (isValueChanged(bpgVar, bpgVar2, it.next())) {
                }
            }
            return false;
        }
        for (String str : transitionProperties) {
            if (!isValueChanged(bpgVar, bpgVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public void j(ViewGroup viewGroup) {
        d dVar;
        this.i1 = new ArrayList<>();
        this.j1 = new ArrayList<>();
        matchStartAndEnd(this.Y, this.Z);
        t60<Animator, d> runningAnimators = getRunningAnimators();
        int size = runningAnimators.size();
        ush ushVarD = kjh.d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animatorKeyAt = runningAnimators.keyAt(i);
            if (animatorKeyAt != null && (dVar = runningAnimators.get(animatorKeyAt)) != null && dVar.a != null && ushVarD.equals(dVar.d)) {
                bpg bpgVar = dVar.c;
                View view = dVar.a;
                bpg transitionValues = getTransitionValues(view, true);
                bpg bpgVarH = h(view, true);
                if (transitionValues == null && bpgVarH == null) {
                    bpgVarH = this.Z.a.get(view);
                }
                if ((transitionValues != null || bpgVarH != null) && dVar.e.isTransitionRequired(bpgVar, bpgVarH)) {
                    if (animatorKeyAt.isRunning() || animatorKeyAt.isStarted()) {
                        animatorKeyAt.cancel();
                    } else {
                        runningAnimators.remove(animatorKeyAt);
                    }
                }
            }
        }
        e(viewGroup, this.Y, this.Z, this.i1, this.j1);
        k();
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void k() {
        n();
        t60<Animator, d> runningAnimators = getRunningAnimators();
        for (Animator animator : this.r1) {
            if (runningAnimators.containsKey(animator)) {
                n();
                runAnimator(animator, runningAnimators);
            }
        }
        this.r1.clear();
        f();
    }

    public void l(boolean z) {
        this.l1 = z;
    }

    public q m(ViewGroup viewGroup) {
        this.k1 = viewGroup;
        return this;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void n() {
        if (this.n1 == 0) {
            ArrayList<h> arrayList = this.q1;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.q1.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((h) arrayList2.get(i)).onTransitionStart(this);
                }
            }
            this.p1 = false;
        }
        this.n1++;
    }

    public String o(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.c != -1) {
            str2 = str2 + "dur(" + this.c + ") ";
        }
        if (this.b != -1) {
            str2 = str2 + "dly(" + this.b + ") ";
        }
        if (this.d != null) {
            str2 = str2 + "interp(" + this.d + ") ";
        }
        if (this.e.size() <= 0 && this.f.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.e.size() > 0) {
            for (int i = 0; i < this.e.size(); i++) {
                if (i > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.e.get(i);
            }
        }
        if (this.f.size() > 0) {
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f.get(i2);
            }
        }
        return str3 + wja.d;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void pause(View view) {
        if (this.p1) {
            return;
        }
        t60<Animator, d> runningAnimators = getRunningAnimators();
        int size = runningAnimators.size();
        ush ushVarD = kjh.d(view);
        for (int i = size - 1; i >= 0; i--) {
            d dVarValueAt = runningAnimators.valueAt(i);
            if (dVarValueAt.a != null && ushVarD.equals(dVarValueAt.d)) {
                androidx.transition.a.b(runningAnimators.keyAt(i));
            }
        }
        ArrayList<h> arrayList = this.q1;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.q1.clone();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((h) arrayList2.get(i2)).onTransitionPause(this);
            }
        }
        this.o1 = true;
    }

    @kya
    public q removeListener(@kya h hVar) {
        ArrayList<h> arrayList = this.q1;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(hVar);
        if (this.q1.size() == 0) {
            this.q1 = null;
        }
        return this;
    }

    @kya
    public q removeTarget(@kya View view) {
        this.f.remove(view);
        return this;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void resume(View view) {
        if (this.o1) {
            if (!this.p1) {
                t60<Animator, d> runningAnimators = getRunningAnimators();
                int size = runningAnimators.size();
                ush ushVarD = kjh.d(view);
                for (int i = size - 1; i >= 0; i--) {
                    d dVarValueAt = runningAnimators.valueAt(i);
                    if (dVarValueAt.a != null && ushVarD.equals(dVarValueAt.d)) {
                        androidx.transition.a.c(runningAnimators.keyAt(i));
                    }
                }
                ArrayList<h> arrayList = this.q1;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.q1.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((h) arrayList2.get(i2)).onTransitionResume(this);
                    }
                }
            }
            this.o1 = false;
        }
    }

    @kya
    public q setDuration(long j) {
        this.c = j;
        return this;
    }

    public void setEpicenterCallback(@l1b f fVar) {
        this.t1 = fVar;
    }

    @kya
    public q setInterpolator(@l1b TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
        return this;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.h1 = I1;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!isValidMatch(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (alreadyContains(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.h1 = (int[]) iArr.clone();
    }

    public void setPathMotion(@l1b q2c q2cVar) {
        if (q2cVar == null) {
            this.v1 = J1;
        } else {
            this.v1 = q2cVar;
        }
    }

    public void setPropagation(@l1b uog uogVar) {
        this.s1 = uogVar;
    }

    @kya
    public q setStartDelay(long j) {
        this.b = j;
        return this;
    }

    public String toString() {
        return o("");
    }

    @kya
    public q addTarget(@me7 int i) {
        if (i != 0) {
            this.e.add(Integer.valueOf(i));
        }
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public q mo746clone() {
        try {
            q qVar = (q) super.clone();
            qVar.r1 = new ArrayList<>();
            qVar.Y = new cpg();
            qVar.Z = new cpg();
            qVar.i1 = null;
            qVar.j1 = null;
            return qVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @kya
    public q excludeChildren(@me7 int i, boolean z) {
        this.N = excludeId(this.N, i, z);
        return this;
    }

    @kya
    public q excludeTarget(@me7 int i, boolean z) {
        this.F = excludeId(this.F, i, z);
        return this;
    }

    @kya
    public q removeTarget(@me7 int i) {
        if (i != 0) {
            this.e.remove(Integer.valueOf(i));
        }
        return this;
    }

    @kya
    public q addTarget(@kya String str) {
        if (this.m == null) {
            this.m = new ArrayList<>();
        }
        this.m.add(str);
        return this;
    }

    @kya
    public q excludeChildren(@kya Class<?> cls, boolean z) {
        this.X = excludeType(this.X, cls, z);
        return this;
    }

    @kya
    public q excludeTarget(@kya String str, boolean z) {
        this.M = excludeObject(this.M, str, z);
        return this;
    }

    @kya
    public q removeTarget(@kya String str) {
        ArrayList<String> arrayList = this.m;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    @kya
    public q excludeTarget(@kya Class<?> cls, boolean z) {
        this.L = excludeType(this.L, cls, z);
        return this;
    }

    @kya
    public q removeTarget(@kya Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.C;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    @kya
    public q addTarget(@kya Class<?> cls) {
        if (this.C == null) {
            this.C = new ArrayList<>();
        }
        this.C.add(cls);
        return this;
    }

    @nrf({"RestrictedApi"})
    public q(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long namedInt = pvg.getNamedInt(typedArrayObtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (namedInt >= 0) {
            setDuration(namedInt);
        }
        long namedInt2 = pvg.getNamedInt(typedArrayObtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (namedInt2 > 0) {
            setStartDelay(namedInt2);
        }
        int namedResourceId = pvg.getNamedResourceId(typedArrayObtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (namedResourceId > 0) {
            setInterpolator(AnimationUtils.loadInterpolator(context, namedResourceId));
        }
        String namedString = pvg.getNamedString(typedArrayObtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (namedString != null) {
            setMatchOrder(parseMatchOrder(namedString));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
