package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSemanticsConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsConfiguration.kt\nandroidx/compose/ui/semantics/SemanticsConfiguration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,199:1\n1747#2,3:200\n*S KotlinDebug\n*F\n+ 1 SemanticsConfiguration.kt\nandroidx/compose/ui/semantics/SemanticsConfiguration\n*L\n78#1:200,3\n*E\n"})
public final class mee implements dfe, Iterable<Map.Entry<? extends cfe<?>, ? extends Object>>, cc8 {
    public static final int d = 8;

    @dza
    public final Map<cfe<?>, Object> a = new LinkedHashMap();
    public boolean b;
    public boolean c;

    public final void collapsePeer$ui_release(@dza mee meeVar) {
        if (meeVar.b) {
            this.b = true;
        }
        if (meeVar.c) {
            this.c = true;
        }
        for (Map.Entry<cfe<?>, Object> entry : meeVar.a.entrySet()) {
            cfe<?> key = entry.getKey();
            Object value = entry.getValue();
            if (!this.a.containsKey(key)) {
                this.a.put(key, value);
            } else if (value instanceof e6) {
                Object obj = this.a.get(key);
                t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                e6 e6Var = (e6) obj;
                Map<cfe<?>, Object> map = this.a;
                String label = e6Var.getLabel();
                if (label == null) {
                    label = ((e6) value).getLabel();
                }
                km6 action = e6Var.getAction();
                if (action == null) {
                    action = ((e6) value).getAction();
                }
                map.put(key, new e6(label, action));
            }
        }
    }

    public final <T> boolean contains(@dza cfe<T> cfeVar) {
        return this.a.containsKey(cfeVar);
    }

    public final boolean containsImportantForAccessibility$ui_release() {
        Set<cfe<?>> setKeySet = this.a.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            if (((cfe) it.next()).isImportantForAccessibility$ui_release()) {
                return true;
            }
        }
        return false;
    }

    @dza
    public final mee copy() {
        mee meeVar = new mee();
        meeVar.b = this.b;
        meeVar.c = this.c;
        meeVar.a.putAll(this.a);
        return meeVar;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mee)) {
            return false;
        }
        mee meeVar = (mee) obj;
        return t08.areEqual(this.a, meeVar.a) && this.b == meeVar.b && this.c == meeVar.c;
    }

    public final <T> T get(@dza cfe<T> cfeVar) {
        T t = (T) this.a.get(cfeVar);
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Key not present: " + cfeVar + " - consider getOrElse or getOrNull");
    }

    public final <T> T getOrElse(@dza cfe<T> cfeVar, @dza dm6<? extends T> dm6Var) {
        T t = (T) this.a.get(cfeVar);
        return t == null ? dm6Var.invoke() : t;
    }

    @k1b
    public final <T> T getOrElseNullable(@dza cfe<T> cfeVar, @dza dm6<? extends T> dm6Var) {
        T t = (T) this.a.get(cfeVar);
        return t == null ? dm6Var.invoke() : t;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + Boolean.hashCode(this.b)) * 31) + Boolean.hashCode(this.c);
    }

    public final boolean isClearingSemantics() {
        return this.c;
    }

    public final boolean isMergingSemanticsOfDescendants() {
        return this.b;
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<Map.Entry<? extends cfe<?>, ? extends Object>> iterator() {
        return this.a.entrySet().iterator();
    }

    public final void mergeChild$ui_release(@dza mee meeVar) {
        for (Map.Entry<cfe<?>, Object> entry : meeVar.a.entrySet()) {
            cfe<?> key = entry.getKey();
            Object value = entry.getValue();
            Object obj = this.a.get(key);
            t08.checkNotNull(key, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
            Object objMerge = key.merge(obj, value);
            if (objMerge != null) {
                this.a.put(key, objMerge);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dfe
    public <T> void set(@dza cfe<T> cfeVar, T t) {
        if (!(t instanceof e6) || !contains(cfeVar)) {
            this.a.put(cfeVar, t);
            return;
        }
        Object obj = this.a.get(cfeVar);
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        e6 e6Var = (e6) obj;
        Map<cfe<?>, Object> map = this.a;
        e6 e6Var2 = (e6) t;
        String label = e6Var2.getLabel();
        if (label == null) {
            label = e6Var.getLabel();
        }
        km6 action = e6Var2.getAction();
        if (action == null) {
            action = e6Var.getAction();
        }
        map.put(cfeVar, new e6(label, action));
    }

    public final void setClearingSemantics(boolean z) {
        this.c = z;
    }

    public final void setMergingSemanticsOfDescendants(boolean z) {
        this.b = z;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = "";
        if (this.b) {
            sb.append("");
            sb.append("mergeDescendants=true");
            str = ", ";
        }
        if (this.c) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry<cfe<?>, Object> entry : this.a.entrySet()) {
            cfe<?> key = entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(key.getName());
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return ma8.simpleIdentityToString(this, null) + "{ " + ((Object) sb) + " }";
    }
}
