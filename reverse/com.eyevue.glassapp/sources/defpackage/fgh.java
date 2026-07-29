package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.library.R;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.q;
import androidx.lifecycle.r;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class fgh extends tq0 implements qfh {
    public static final int h1 = 1;
    public static final int i1 = 2;
    public static final int j1 = 3;
    public static final String k1 = "binding_";
    public static final int l1 = 8;
    public boolean C;
    public Choreographer F;
    public final Choreographer.FrameCallback H;
    public Handler L;
    public final DataBindingComponent M;
    public fgh N;
    public js8 Q;
    public k X;
    public boolean Y;

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean Z;
    public final Runnable b;
    public boolean c;
    public boolean d;
    public bph[] e;
    public final View f;
    public tm1<knb, fgh, Void> m;
    public static int g1 = Build.VERSION.SDK_INT;
    public static final boolean m1 = true;
    public static final z53 n1 = new a();
    public static final z53 o1 = new b();
    public static final z53 p1 = new c();
    public static final z53 q1 = new d();
    public static final tm1.a<knb, fgh, Void> r1 = new e();
    public static final ReferenceQueue<fgh> s1 = new ReferenceQueue<>();
    public static final View.OnAttachStateChangeListener t1 = new f();

    public class a implements z53 {
        @Override // defpackage.z53
        public bph create(fgh fghVar, int i, ReferenceQueue<fgh> referenceQueue) {
            return new o(fghVar, i, referenceQueue).getListener();
        }
    }

    public class b implements z53 {
        @Override // defpackage.z53
        public bph create(fgh fghVar, int i, ReferenceQueue<fgh> referenceQueue) {
            return new m(fghVar, i, referenceQueue).getListener();
        }
    }

    public class c implements z53 {
        @Override // defpackage.z53
        public bph create(fgh fghVar, int i, ReferenceQueue<fgh> referenceQueue) {
            return new n(fghVar, i, referenceQueue).getListener();
        }
    }

    public class d implements z53 {
        @Override // defpackage.z53
        public bph create(fgh fghVar, int i, ReferenceQueue<fgh> referenceQueue) {
            return new j(fghVar, i, referenceQueue).getListener();
        }
    }

    public class e extends tm1.a<knb, fgh, Void> {
        @Override // tm1.a
        public void onNotifyCallback(knb knbVar, fgh fghVar, int i, Void r4) {
            if (i == 1) {
                if (knbVar.onPreBind(fghVar)) {
                    return;
                }
                fghVar.d = true;
            } else if (i == 2) {
                knbVar.onCanceled(fghVar);
            } else {
                if (i != 3) {
                    return;
                }
                knbVar.onBound(fghVar);
            }
        }
    }

    public class f implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        @pxf(19)
        public void onViewAttachedToWindow(View view) {
            fgh.m(view).b.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                fgh.this.c = false;
            }
            fgh.processReferenceQueue();
            if (fgh.this.f.isAttachedToWindow()) {
                fgh.this.executePendingBindings();
            } else {
                fgh.this.f.removeOnAttachStateChangeListener(fgh.t1);
                fgh.this.f.addOnAttachStateChangeListener(fgh.t1);
            }
        }
    }

    public class h implements Choreographer.FrameCallback {
        public h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            fgh.this.b.run();
        }
    }

    public static class i {
        public final String[][] a;
        public final int[][] b;
        public final int[][] c;

        public i(int i) {
            this.a = new String[i][];
            this.b = new int[i][];
            this.c = new int[i][];
        }

        public void setIncludes(int i, String[] strArr, int[] iArr, int[] iArr2) {
            this.a[i] = strArr;
            this.b[i] = iArr;
            this.c[i] = iArr2;
        }
    }

    public static class j implements xgb, icb<q<?>> {
        public final bph<q<?>> a;

        @l1b
        public WeakReference<js8> b = null;

        public j(fgh fghVar, int i, ReferenceQueue<fgh> referenceQueue) {
            this.a = new bph<>(fghVar, i, this, referenceQueue);
        }

        @l1b
        private js8 getLifecycleOwner() {
            WeakReference<js8> weakReference = this.b;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }

        @Override // defpackage.icb
        public bph<q<?>> getListener() {
            return this.a;
        }

        @Override // defpackage.xgb
        public void onChanged(@l1b Object obj) {
            fgh fghVarA = this.a.a();
            if (fghVarA != null) {
                bph<q<?>> bphVar = this.a;
                fghVarA.I(bphVar.b, bphVar.getTarget(), 0);
            }
        }

        @Override // defpackage.icb
        public void setLifecycleOwner(@l1b js8 js8Var) {
            js8 lifecycleOwner = getLifecycleOwner();
            q<?> target = this.a.getTarget();
            if (target != null) {
                if (lifecycleOwner != null) {
                    target.removeObserver(this);
                }
                if (js8Var != null) {
                    target.observe(js8Var, this);
                }
            }
            if (js8Var != null) {
                this.b = new WeakReference<>(js8Var);
            }
        }

        @Override // defpackage.icb
        public void addListener(q<?> qVar) {
            js8 lifecycleOwner = getLifecycleOwner();
            if (lifecycleOwner != null) {
                qVar.observe(lifecycleOwner, this);
            }
        }

        @Override // defpackage.icb
        public void removeListener(q<?> qVar) {
            qVar.removeObserver(this);
        }
    }

    public static class k implements is8 {
        public final WeakReference<fgh> a;

        public /* synthetic */ k(fgh fghVar, a aVar) {
            this(fghVar);
        }

        @r(androidx.lifecycle.j.a.ON_START)
        public void onStart() {
            fgh fghVar = this.a.get();
            if (fghVar != null) {
                fghVar.executePendingBindings();
            }
        }

        private k(fgh fghVar) {
            this.a = new WeakReference<>(fghVar);
        }
    }

    public static abstract class l extends a4b.a implements u18 {
        public final int a;

        public l(int i) {
            this.a = i;
        }

        @Override // a4b.a
        public void onPropertyChanged(a4b a4bVar, int i) {
            if (i == this.a || i == 0) {
                onChange();
            }
        }
    }

    public static class m extends kab.a implements icb<kab> {
        public final bph<kab> a;

        public m(fgh fghVar, int i, ReferenceQueue<fgh> referenceQueue) {
            this.a = new bph<>(fghVar, i, this, referenceQueue);
        }

        @Override // defpackage.icb
        public bph<kab> getListener() {
            return this.a;
        }

        @Override // kab.a
        public void onChanged(kab kabVar) {
            kab target;
            fgh fghVarA = this.a.a();
            if (fghVarA != null && (target = this.a.getTarget()) == kabVar) {
                fghVarA.I(this.a.b, target, 0);
            }
        }

        @Override // kab.a
        public void onItemRangeChanged(kab kabVar, int i, int i2) {
            onChanged(kabVar);
        }

        @Override // kab.a
        public void onItemRangeInserted(kab kabVar, int i, int i2) {
            onChanged(kabVar);
        }

        @Override // kab.a
        public void onItemRangeMoved(kab kabVar, int i, int i2, int i3) {
            onChanged(kabVar);
        }

        @Override // kab.a
        public void onItemRangeRemoved(kab kabVar, int i, int i2) {
            onChanged(kabVar);
        }

        @Override // defpackage.icb
        public void setLifecycleOwner(js8 js8Var) {
        }

        @Override // defpackage.icb
        public void addListener(kab kabVar) {
            kabVar.addOnListChangedCallback(this);
        }

        @Override // defpackage.icb
        public void removeListener(kab kabVar) {
            kabVar.removeOnListChangedCallback(this);
        }
    }

    public static class n extends mab.a implements icb<mab> {
        public final bph<mab> a;

        public n(fgh fghVar, int i, ReferenceQueue<fgh> referenceQueue) {
            this.a = new bph<>(fghVar, i, this, referenceQueue);
        }

        @Override // defpackage.icb
        public bph<mab> getListener() {
            return this.a;
        }

        @Override // mab.a
        public void onMapChanged(mab mabVar, Object obj) {
            fgh fghVarA = this.a.a();
            if (fghVarA == null || mabVar != this.a.getTarget()) {
                return;
            }
            fghVarA.I(this.a.b, mabVar, 0);
        }

        @Override // defpackage.icb
        public void setLifecycleOwner(js8 js8Var) {
        }

        @Override // defpackage.icb
        public void addListener(mab mabVar) {
            mabVar.addOnMapChangedCallback(this);
        }

        @Override // defpackage.icb
        public void removeListener(mab mabVar) {
            mabVar.removeOnMapChangedCallback(this);
        }
    }

    public static class o extends a4b.a implements icb<a4b> {
        public final bph<a4b> a;

        public o(fgh fghVar, int i, ReferenceQueue<fgh> referenceQueue) {
            this.a = new bph<>(fghVar, i, this, referenceQueue);
        }

        @Override // defpackage.icb
        public bph<a4b> getListener() {
            return this.a;
        }

        @Override // a4b.a
        public void onPropertyChanged(a4b a4bVar, int i) {
            fgh fghVarA = this.a.a();
            if (fghVarA != null && this.a.getTarget() == a4bVar) {
                fghVarA.I(this.a.b, a4bVar, i);
            }
        }

        @Override // defpackage.icb
        public void setLifecycleOwner(js8 js8Var) {
        }

        @Override // defpackage.icb
        public void addListener(a4b a4bVar) {
            a4bVar.addOnPropertyChangedCallback(this);
        }

        @Override // defpackage.icb
        public void removeListener(a4b a4bVar) {
            a4bVar.removeOnPropertyChangedCallback(this);
        }
    }

    public fgh(DataBindingComponent dataBindingComponent, View view, int i2) {
        this.b = new g();
        this.c = false;
        this.d = false;
        this.M = dataBindingComponent;
        this.e = new bph[i2];
        this.f = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (m1) {
            this.F = Choreographer.getInstance();
            this.H = new h();
        } else {
            this.H = null;
            this.L = new Handler(Looper.myLooper());
        }
    }

    public static int A(SparseIntArray sparseIntArray, int i2) {
        if (sparseIntArray == null || i2 < 0) {
            return 0;
        }
        return sparseIntArray.get(i2);
    }

    @pxf(18)
    public static long B(SparseLongArray sparseLongArray, int i2) {
        if (sparseLongArray == null || i2 < 0) {
            return 0L;
        }
        return sparseLongArray.get(i2);
    }

    public static <T> T C(q89<T> q89Var, int i2) {
        if (q89Var == null || i2 < 0) {
            return null;
        }
        return q89Var.get(i2);
    }

    @pxf(16)
    public static <T> T D(LongSparseArray<T> longSparseArray, int i2) {
        if (longSparseArray == null || i2 < 0) {
            return null;
        }
        return longSparseArray.get(i2);
    }

    public static <T> T E(SparseArray<T> sparseArray, int i2) {
        if (sparseArray == null || i2 < 0) {
            return null;
        }
        return sparseArray.get(i2);
    }

    public static <T> T F(List<T> list, int i2) {
        if (list == null || i2 < 0 || i2 >= list.size()) {
            return null;
        }
        return list.get(i2);
    }

    public static boolean G(SparseBooleanArray sparseBooleanArray, int i2) {
        if (sparseBooleanArray == null || i2 < 0) {
            return false;
        }
        return sparseBooleanArray.get(i2);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static <T extends fgh> T J(@kya LayoutInflater layoutInflater, int i2, @l1b ViewGroup viewGroup, boolean z, @l1b Object obj) {
        return (T) ve3.inflate(layoutInflater, i2, viewGroup, z, checkAndCastToBindingComponent(obj));
    }

    public static Object[] K(DataBindingComponent dataBindingComponent, View view, int i2, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        mapBindings(dataBindingComponent, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    public static Object[] L(DataBindingComponent dataBindingComponent, View[] viewArr, int i2, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        for (View view : viewArr) {
            mapBindings(dataBindingComponent, view, objArr, iVar, sparseIntArray, true);
        }
        return objArr;
    }

    public static byte N(String str, byte b2) {
        try {
            return Byte.parseByte(str);
        } catch (NumberFormatException unused) {
            return b2;
        }
    }

    public static char O(String str, char c2) {
        return (str == null || str.isEmpty()) ? c2 : str.charAt(0);
    }

    public static double P(String str, double d2) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            return d2;
        }
    }

    public static float Q(String str, float f2) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f2;
        }
    }

    public static int R(String str, int i2) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    public static long S(String str, long j2) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j2;
        }
    }

    public static short T(String str, short s) {
        try {
            return Short.parseShort(str);
        } catch (NumberFormatException unused) {
            return s;
        }
    }

    public static boolean U(String str, boolean z) {
        return str == null ? z : Boolean.parseBoolean(str);
    }

    public static byte X(Byte b2) {
        if (b2 == null) {
            return (byte) 0;
        }
        return b2.byteValue();
    }

    public static char Y(Character ch) {
        if (ch == null) {
            return (char) 0;
        }
        return ch.charValue();
    }

    public static double Z(Double d2) {
        if (d2 == null) {
            return 0.0d;
        }
        return d2.doubleValue();
    }

    public static float a0(Float f2) {
        if (f2 == null) {
            return 0.0f;
        }
        return f2.floatValue();
    }

    public static int b0(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static long c0(Long l2) {
        if (l2 == null) {
            return 0L;
        }
        return l2.longValue();
    }

    private static DataBindingComponent checkAndCastToBindingComponent(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof DataBindingComponent) {
            return (DataBindingComponent) obj;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    public static short d0(Short sh) {
        if (sh == null) {
            return (short) 0;
        }
        return sh.shortValue();
    }

    public static boolean e0(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private void executeBindingsInternal() {
        if (this.C) {
            W();
            return;
        }
        if (hasPendingBindings()) {
            this.C = true;
            this.d = false;
            tm1<knb, fgh, Void> tm1Var = this.m;
            if (tm1Var != null) {
                tm1Var.notifyCallbacks(this, 1, null);
                if (this.d) {
                    this.m.notifyCallbacks(this, 2, null);
                }
            }
            if (!this.d) {
                j();
                tm1<knb, fgh, Void> tm1Var2 = this.m;
                if (tm1Var2 != null) {
                    tm1Var2.notifyCallbacks(this, 3, null);
                }
            }
            this.C = false;
        }
    }

    public static void f0(fgh fghVar, u18 u18Var, l lVar) {
        if (u18Var != lVar) {
            if (u18Var != null) {
                fghVar.removeOnPropertyChangedCallback((l) u18Var);
            }
            if (lVar != null) {
                fghVar.addOnPropertyChangedCallback(lVar);
            }
        }
    }

    private static int findIncludeIndex(String str, int i2, i iVar, int i3) {
        CharSequence charSequenceSubSequence = str.subSequence(str.indexOf(47) + 1, str.length() - 2);
        String[] strArr = iVar.a[i3];
        int length = strArr.length;
        while (i2 < length) {
            if (TextUtils.equals(charSequenceSubSequence, strArr[i2])) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    private static int findLastMatching(ViewGroup viewGroup, int i2) {
        String str = (String) viewGroup.getChildAt(i2).getTag();
        String strSubstring = str.substring(0, str.length() - 1);
        int length = strSubstring.length();
        int childCount = viewGroup.getChildCount();
        for (int i3 = i2 + 1; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            String str2 = childAt.getTag() instanceof String ? (String) childAt.getTag() : null;
            if (str2 != null && str2.startsWith(strSubstring)) {
                if (str2.length() == str.length() && str2.charAt(str2.length() - 1) == '0') {
                    return i2;
                }
                if (isNumeric(str2, length)) {
                    i2 = i3;
                }
            }
        }
        return i2;
    }

    public static int getBuildSdkInt() {
        return g1;
    }

    public static fgh h(Object obj, View view, int i2) {
        return ve3.a(checkAndCastToBindingComponent(obj), view, i2);
    }

    private static boolean isNumeric(String str, int i2) {
        int length = str.length();
        if (length == i2) {
            return false;
        }
        while (i2 < length) {
            if (!Character.isDigit(str.charAt(i2))) {
                return false;
            }
            i2++;
        }
        return true;
    }

    public static <T> void j0(q89<T> q89Var, int i2, T t) {
        if (q89Var == null || i2 < 0 || i2 >= q89Var.size()) {
            return;
        }
        q89Var.put(i2, t);
    }

    public static void k(fgh fghVar) {
        fghVar.executeBindingsInternal();
    }

    @pxf(16)
    public static <T> void k0(LongSparseArray<T> longSparseArray, int i2, T t) {
        if (longSparseArray == null || i2 < 0 || i2 >= longSparseArray.size()) {
            return;
        }
        longSparseArray.put(i2, t);
    }

    public static <T> void l0(SparseArray<T> sparseArray, int i2, T t) {
        if (sparseArray == null || i2 < 0 || i2 >= sparseArray.size()) {
            return;
        }
        sparseArray.put(i2, t);
    }

    public static fgh m(View view) {
        if (view != null) {
            return (fgh) view.getTag(R.id.dataBinding);
        }
        return null;
    }

    public static void m0(SparseBooleanArray sparseBooleanArray, int i2, boolean z) {
        if (sparseBooleanArray == null || i2 < 0 || i2 >= sparseBooleanArray.size()) {
            return;
        }
        sparseBooleanArray.put(i2, z);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:68:0x0101  */
    private static void mapBindings(DataBindingComponent dataBindingComponent, View view, Object[] objArr, i iVar, SparseIntArray sparseIntArray, boolean z) {
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        int iFindIncludeIndex;
        int id;
        int i5;
        int tagInt;
        if (m(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        boolean z4 = true;
        if (z && str != null && str.startsWith(itg.w)) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0) {
                int i6 = iLastIndexOf + 1;
                if (isNumeric(str, i6)) {
                    tagInt = parseTagInt(str, i6);
                    if (objArr[tagInt] == null) {
                        objArr[tagInt] = view;
                    }
                    if (iVar == null) {
                        tagInt = -1;
                    }
                    z2 = true;
                } else {
                    tagInt = -1;
                    z2 = false;
                }
            } else {
                tagInt = -1;
                z2 = false;
            }
            i2 = tagInt;
        } else if (str == null || !str.startsWith(k1)) {
            i2 = -1;
            z2 = false;
        } else {
            int tagInt2 = parseTagInt(str, l1);
            if (objArr[tagInt2] == null) {
                objArr[tagInt2] = view;
            }
            if (iVar == null) {
                tagInt2 = -1;
            }
            i2 = tagInt2;
            z2 = true;
        }
        if (!z2 && (id = view.getId()) > 0 && sparseIntArray != null && (i5 = sparseIntArray.get(id, -1)) >= 0 && objArr[i5] == null) {
            objArr[i5] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i7 = 0;
            int i8 = 0;
            while (i7 < childCount) {
                View childAt = viewGroup.getChildAt(i7);
                if (i2 < 0 || !(childAt.getTag() instanceof String)) {
                    i3 = i7;
                    i4 = i8;
                    z3 = false;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (!str2.endsWith("_0") || !str2.startsWith(itg.w) || str2.indexOf(47) <= 0 || (iFindIncludeIndex = findIncludeIndex(str2, i8, iVar, i2)) < 0) {
                        i3 = i7;
                        i4 = i8;
                        z3 = false;
                    } else {
                        int i9 = iFindIncludeIndex + 1;
                        int i10 = iVar.b[i2][iFindIncludeIndex];
                        int i11 = iVar.c[i2][iFindIncludeIndex];
                        int iFindLastMatching = findLastMatching(viewGroup, i7);
                        if (iFindLastMatching == i7) {
                            objArr[i10] = ve3.a(dataBindingComponent, childAt, i11);
                            i3 = i7;
                            z3 = z4;
                            i4 = i9;
                        } else {
                            int i12 = iFindLastMatching - i7;
                            int i13 = i12 + 1;
                            View[] viewArr = new View[i13];
                            int i14 = 0;
                            while (i14 < i13) {
                                viewArr[i14] = viewGroup.getChildAt(i7 + i14);
                                i14++;
                                i9 = i9;
                            }
                            objArr[i10] = ve3.b(dataBindingComponent, viewArr, i11);
                            i4 = i9;
                            i3 = i7 + i12;
                            z3 = true;
                        }
                    }
                }
                if (!z3) {
                    mapBindings(dataBindingComponent, childAt, objArr, iVar, sparseIntArray, false);
                }
                int i15 = i4;
                z4 = true;
                i7 = i3 + 1;
                i8 = i15;
            }
        }
    }

    public static int n(View view, int i2) {
        return view.getContext().getColor(i2);
    }

    public static void n0(SparseIntArray sparseIntArray, int i2, int i3) {
        if (sparseIntArray == null || i2 < 0 || i2 >= sparseIntArray.size()) {
            return;
        }
        sparseIntArray.put(i2, i3);
    }

    public static ColorStateList o(View view, int i2) {
        return view.getContext().getColorStateList(i2);
    }

    @pxf(18)
    public static void o0(SparseLongArray sparseLongArray, int i2, long j2) {
        if (sparseLongArray == null || i2 < 0 || i2 >= sparseLongArray.size()) {
            return;
        }
        sparseLongArray.put(i2, j2);
    }

    public static Drawable p(View view, int i2) {
        return view.getContext().getDrawable(i2);
    }

    public static <T> void p0(List<T> list, int i2, T t) {
        if (list == null || i2 < 0 || i2 >= list.size()) {
            return;
        }
        list.set(i2, t);
    }

    private static int parseTagInt(String str, int i2) {
        int length = str.length();
        int iCharAt = 0;
        while (i2 < length) {
            iCharAt = (iCharAt * 10) + (str.charAt(i2) - '0');
            i2++;
        }
        return iCharAt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void processReferenceQueue() {
        while (true) {
            Reference<? extends fgh> referencePoll = s1.poll();
            if (referencePoll == null) {
                return;
            }
            if (referencePoll instanceof bph) {
                ((bph) referencePoll).unregister();
            }
        }
    }

    public static <K, T> T q(Map<K, T> map, K k2) {
        if (map == null) {
            return null;
        }
        return map.get(k2);
    }

    public static <K, T> void q0(Map<K, T> map, K k2, T t) {
        if (map == null) {
            return;
        }
        map.put(k2, t);
    }

    public static byte r(byte[] bArr, int i2) {
        if (bArr == null || i2 < 0 || i2 >= bArr.length) {
            return (byte) 0;
        }
        return bArr[i2];
    }

    public static void r0(byte[] bArr, int i2, byte b2) {
        if (bArr == null || i2 < 0 || i2 >= bArr.length) {
            return;
        }
        bArr[i2] = b2;
    }

    public static char s(char[] cArr, int i2) {
        if (cArr == null || i2 < 0 || i2 >= cArr.length) {
            return (char) 0;
        }
        return cArr[i2];
    }

    public static void s0(char[] cArr, int i2, char c2) {
        if (cArr == null || i2 < 0 || i2 >= cArr.length) {
            return;
        }
        cArr[i2] = c2;
    }

    public static double t(double[] dArr, int i2) {
        if (dArr == null || i2 < 0 || i2 >= dArr.length) {
            return 0.0d;
        }
        return dArr[i2];
    }

    public static void t0(double[] dArr, int i2, double d2) {
        if (dArr == null || i2 < 0 || i2 >= dArr.length) {
            return;
        }
        dArr[i2] = d2;
    }

    public static float u(float[] fArr, int i2) {
        if (fArr == null || i2 < 0 || i2 >= fArr.length) {
            return 0.0f;
        }
        return fArr[i2];
    }

    public static void u0(float[] fArr, int i2, float f2) {
        if (fArr == null || i2 < 0 || i2 >= fArr.length) {
            return;
        }
        fArr[i2] = f2;
    }

    public static int v(int[] iArr, int i2) {
        if (iArr == null || i2 < 0 || i2 >= iArr.length) {
            return 0;
        }
        return iArr[i2];
    }

    public static void v0(int[] iArr, int i2, int i3) {
        if (iArr == null || i2 < 0 || i2 >= iArr.length) {
            return;
        }
        iArr[i2] = i3;
    }

    public static long w(long[] jArr, int i2) {
        if (jArr == null || i2 < 0 || i2 >= jArr.length) {
            return 0L;
        }
        return jArr[i2];
    }

    public static void w0(long[] jArr, int i2, long j2) {
        if (jArr == null || i2 < 0 || i2 >= jArr.length) {
            return;
        }
        jArr[i2] = j2;
    }

    public static <T> T x(T[] tArr, int i2) {
        if (tArr == null || i2 < 0 || i2 >= tArr.length) {
            return null;
        }
        return tArr[i2];
    }

    public static <T> void x0(T[] tArr, int i2, T t) {
        if (tArr == null || i2 < 0 || i2 >= tArr.length) {
            return;
        }
        tArr[i2] = t;
    }

    public static short y(short[] sArr, int i2) {
        if (sArr == null || i2 < 0 || i2 >= sArr.length) {
            return (short) 0;
        }
        return sArr[i2];
    }

    public static void y0(short[] sArr, int i2, short s) {
        if (sArr == null || i2 < 0 || i2 >= sArr.length) {
            return;
        }
        sArr[i2] = s;
    }

    public static boolean z(boolean[] zArr, int i2) {
        if (zArr == null || i2 < 0 || i2 >= zArr.length) {
            return false;
        }
        return zArr[i2];
    }

    public static void z0(boolean[] zArr, int i2, boolean z) {
        if (zArr == null || i2 < 0 || i2 >= zArr.length) {
            return;
        }
        zArr[i2] = z;
    }

    public boolean A0(int i2) {
        bph bphVar = this.e[i2];
        if (bphVar != null) {
            return bphVar.unregister();
        }
        return false;
    }

    public boolean B0(int i2, q<?> qVar) {
        this.Y = true;
        try {
            return F0(i2, qVar, q1);
        } finally {
            this.Y = false;
        }
    }

    public boolean C0(int i2, a4b a4bVar) {
        return F0(i2, a4bVar, n1);
    }

    public boolean D0(int i2, kab kabVar) {
        return F0(i2, kabVar, o1);
    }

    public boolean E0(int i2, mab mabVar) {
        return F0(i2, mabVar, p1);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean F0(int i2, Object obj, z53 z53Var) {
        if (obj == null) {
            return A0(i2);
        }
        bph bphVar = this.e[i2];
        if (bphVar == null) {
            V(i2, obj, z53Var);
            return true;
        }
        if (bphVar.getTarget() == obj) {
            return false;
        }
        A0(i2);
        V(i2, obj, z53Var);
        return true;
    }

    public Object H(int i2) {
        bph bphVar = this.e[i2];
        if (bphVar == null) {
            return null;
        }
        return bphVar.getTarget();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void I(int i2, Object obj, int i3) {
        if (this.Y || this.Z || !M(i2, obj, i3)) {
            return;
        }
        W();
    }

    public abstract boolean M(int i2, Object obj, int i3);

    public void V(int i2, Object obj, z53 z53Var) {
        if (obj == null) {
            return;
        }
        bph bphVarCreate = this.e[i2];
        if (bphVarCreate == null) {
            bphVarCreate = z53Var.create(this, i2, s1);
            this.e[i2] = bphVarCreate;
            js8 js8Var = this.Q;
            if (js8Var != null) {
                bphVarCreate.setLifecycleOwner(js8Var);
            }
        }
        bphVarCreate.setTarget(obj);
    }

    public void W() {
        fgh fghVar = this.N;
        if (fghVar != null) {
            fghVar.W();
            return;
        }
        js8 js8Var = this.Q;
        if (js8Var == null || js8Var.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.j.b.STARTED)) {
            synchronized (this) {
                try {
                    if (this.c) {
                        return;
                    }
                    this.c = true;
                    if (m1) {
                        this.F.postFrameCallback(this.H);
                    } else {
                        this.L.post(this.b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void addOnRebindCallback(@kya knb knbVar) {
        if (this.m == null) {
            this.m = new tm1<>(r1);
        }
        this.m.add(knbVar);
    }

    public void executePendingBindings() {
        fgh fghVar = this.N;
        if (fghVar == null) {
            executeBindingsInternal();
        } else {
            fghVar.executePendingBindings();
        }
    }

    public void g0(fgh fghVar) {
        if (fghVar != null) {
            fghVar.N = this;
        }
    }

    @l1b
    public js8 getLifecycleOwner() {
        return this.Q;
    }

    @Override // defpackage.qfh
    @kya
    public View getRoot() {
        return this.f;
    }

    public void h0(View view) {
        view.setTag(R.id.dataBinding, this);
    }

    public abstract boolean hasPendingBindings();

    public void i(Class<?> cls) {
        if (this.M != null) {
            return;
        }
        throw new IllegalStateException("Required DataBindingComponent is null in class " + getClass().getSimpleName() + ". A BindingAdapter in " + cls.getCanonicalName() + " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
    }

    public void i0(View[] viewArr) {
        for (View view : viewArr) {
            view.setTag(R.id.dataBinding, this);
        }
    }

    public abstract void invalidateAll();

    public abstract void j();

    public void l() {
        j();
    }

    public void removeOnRebindCallback(@kya knb knbVar) {
        tm1<knb, fgh, Void> tm1Var = this.m;
        if (tm1Var != null) {
            tm1Var.remove(knbVar);
        }
    }

    @be9
    public void setLifecycleOwner(@l1b js8 js8Var) {
        if (js8Var instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        js8 js8Var2 = this.Q;
        if (js8Var2 == js8Var) {
            return;
        }
        if (js8Var2 != null) {
            js8Var2.getLifecycle().removeObserver(this.X);
        }
        this.Q = js8Var;
        if (js8Var != null) {
            if (this.X == null) {
                this.X = new k(this, null);
            }
            js8Var.getLifecycle().addObserver(this.X);
        }
        for (bph bphVar : this.e) {
            if (bphVar != null) {
                bphVar.setLifecycleOwner(js8Var);
            }
        }
    }

    public abstract boolean setVariable(int i2, @l1b Object obj);

    public void unbind() {
        for (bph bphVar : this.e) {
            if (bphVar != null) {
                bphVar.unregister();
            }
        }
    }

    public fgh(Object obj, View view, int i2) {
        this(checkAndCastToBindingComponent(obj), view, i2);
    }
}
