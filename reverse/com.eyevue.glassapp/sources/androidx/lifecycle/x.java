package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.lifecycle.x;
import defpackage.be9;
import defpackage.dg1;
import defpackage.dza;
import defpackage.eff;
import defpackage.fpd;
import defpackage.gff;
import defpackage.k1b;
import defpackage.k3e;
import defpackage.kqa;
import defpackage.lb8;
import defpackage.mv5;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.pg9;
import defpackage.rtg;
import defpackage.t08;
import defpackage.wne;
import defpackage.yoa;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSavedStateHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandle.kt\nandroidx/lifecycle/SavedStateHandle\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,489:1\n361#2,3:490\n364#2,4:494\n1#3:493\n*S KotlinDebug\n*F\n+ 1 SavedStateHandle.kt\nandroidx/lifecycle/SavedStateHandle\n*L\n227#1:490,3\n227#1:494,4\n*E\n"})
public final class x {

    @dza
    public static final String g = "values";

    @dza
    public static final String h = "keys";

    @dza
    public final Map<String, Object> a;

    @dza
    public final Map<String, k3e.c> b;

    @dza
    public final Map<String, b<?>> c;

    @dza
    public final Map<String, kqa<Object>> d;

    @dza
    public final k3e.c e;

    @dza
    public static final a f = new a(null);

    @dza
    public static final Class<? extends Object>[] i = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY_GROUP})
        public final x createHandle(@k1b Bundle bundle, @k1b Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new x();
                }
                HashMap map = new HashMap();
                for (String str : bundle2.keySet()) {
                    t08.checkNotNullExpressionValue(str, "key");
                    map.put(str, bundle2.get(str));
                }
                return new x(map);
            }
            ClassLoader classLoader = x.class.getClassLoader();
            t08.checkNotNull(classLoader);
            bundle.setClassLoader(classLoader);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(x.g);
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i = 0; i < size; i++) {
                Object obj = parcelableArrayList.get(i);
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i));
            }
            return new x(linkedHashMap);
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        public final boolean validateValue(@k1b Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : x.i) {
                t08.checkNotNull(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        private a() {
        }
    }

    public x(@dza Map<String, ? extends Object> map) {
        t08.checkNotNullParameter(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new k3e.c() { // from class: g3e
            @Override // k3e.c
            public final Bundle saveState() {
                return x.savedStateProvider$lambda$0(this.a);
            }
        };
        linkedHashMap.putAll(map);
    }

    @lb8
    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final x createHandle(@k1b Bundle bundle, @k1b Bundle bundle2) {
        return f.createHandle(bundle, bundle2);
    }

    private final <T> yoa<T> getLiveDataInternal(String str, boolean z, T t) {
        b<?> bVar;
        b<?> bVar2 = this.c.get(str);
        b<?> bVar3 = bVar2 instanceof yoa ? bVar2 : null;
        if (bVar3 != null) {
            return bVar3;
        }
        if (this.a.containsKey(str)) {
            bVar = new b<>(this, str, this.a.get(str));
        } else if (z) {
            this.a.put(str, t);
            bVar = new b<>(this, str, t);
        } else {
            bVar = new b<>(this, str);
        }
        this.c.put(str, bVar);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle savedStateProvider$lambda$0(x xVar) {
        t08.checkNotNullParameter(xVar, "this$0");
        for (Map.Entry entry : pg9.toMap(xVar.b).entrySet()) {
            xVar.set((String) entry.getKey(), ((k3e.c) entry.getValue()).saveState());
        }
        Set<String> setKeySet = xVar.a.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(xVar.a.get(str));
        }
        return dg1.bundleOf(rtg.to("keys", arrayList), rtg.to(g, arrayList2));
    }

    @be9
    public final void clearSavedStateProvider(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        this.b.remove(str);
    }

    @be9
    public final boolean contains(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        return this.a.containsKey(str);
    }

    @be9
    @k1b
    public final <T> T get(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        try {
            return (T) this.a.get(str);
        } catch (ClassCastException unused) {
            remove(str);
            return null;
        }
    }

    @be9
    @dza
    public final <T> yoa<T> getLiveData(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        yoa<T> liveDataInternal = getLiveDataInternal(str, false, null);
        t08.checkNotNull(liveDataInternal, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>");
        return liveDataInternal;
    }

    @be9
    @dza
    public final <T> eff<T> getStateFlow(@dza String str, T t) {
        t08.checkNotNullParameter(str, "key");
        Map<String, kqa<Object>> map = this.d;
        kqa<Object> kqaVarMutableStateFlow = map.get(str);
        if (kqaVarMutableStateFlow == null) {
            if (!this.a.containsKey(str)) {
                this.a.put(str, t);
            }
            kqaVarMutableStateFlow = gff.MutableStateFlow(this.a.get(str));
            this.d.put(str, kqaVarMutableStateFlow);
            map.put(str, kqaVarMutableStateFlow);
        }
        eff<T> effVarAsStateFlow = mv5.asStateFlow(kqaVarMutableStateFlow);
        t08.checkNotNull(effVarAsStateFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.StateFlow<T of androidx.lifecycle.SavedStateHandle.getStateFlow>");
        return effVarAsStateFlow;
    }

    @be9
    @dza
    public final Set<String> keys() {
        return wne.plus(wne.plus((Set) this.a.keySet(), (Iterable) this.b.keySet()), (Iterable) this.c.keySet());
    }

    @be9
    @k1b
    public final <T> T remove(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        T t = (T) this.a.remove(str);
        b<?> bVarRemove = this.c.remove(str);
        if (bVarRemove != null) {
            bVarRemove.detach();
        }
        this.d.remove(str);
        return t;
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public final k3e.c savedStateProvider() {
        return this.e;
    }

    @be9
    public final <T> void set(@dza String str, @k1b T t) {
        t08.checkNotNullParameter(str, "key");
        if (!f.validateValue(t)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can't put value with type ");
            t08.checkNotNull(t);
            sb.append(t.getClass());
            sb.append(" into saved state");
            throw new IllegalArgumentException(sb.toString());
        }
        b<?> bVar = this.c.get(str);
        b<?> bVar2 = bVar instanceof yoa ? bVar : null;
        if (bVar2 != null) {
            bVar2.setValue(t);
        } else {
            this.a.put(str, t);
        }
        kqa<Object> kqaVar = this.d.get(str);
        if (kqaVar == null) {
            return;
        }
        kqaVar.setValue(t);
    }

    @be9
    public final void setSavedStateProvider(@dza String str, @dza k3e.c cVar) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(cVar, "provider");
        this.b.put(str, cVar);
    }

    @be9
    @dza
    public final <T> yoa<T> getLiveData(@dza String str, T t) {
        t08.checkNotNullParameter(str, "key");
        return getLiveDataInternal(str, true, t);
    }

    public static final class b<T> extends yoa<T> {

        @dza
        public String m;

        @k1b
        public x n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@k1b x xVar, @dza String str, T t) {
            super(t);
            t08.checkNotNullParameter(str, "key");
            this.m = str;
            this.n = xVar;
        }

        public final void detach() {
            this.n = null;
        }

        @Override // defpackage.yoa, androidx.lifecycle.q
        public void setValue(T t) {
            x xVar = this.n;
            if (xVar != null) {
                xVar.a.put(this.m, t);
                kqa kqaVar = (kqa) xVar.d.get(this.m);
                if (kqaVar != null) {
                    kqaVar.setValue(t);
                }
            }
            super.setValue(t);
        }

        public b(@k1b x xVar, @dza String str) {
            t08.checkNotNullParameter(str, "key");
            this.m = str;
            this.n = xVar;
        }
    }

    public x() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new k3e.c() { // from class: g3e
            @Override // k3e.c
            public final Bundle saveState() {
                return x.savedStateProvider$lambda$0(this.a);
            }
        };
    }
}
