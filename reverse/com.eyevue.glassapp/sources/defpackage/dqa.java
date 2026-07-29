package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/MutableScatterMultiMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n*L\n1#1,4582:1\n874#2,18:4583\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/MutableScatterMultiMap\n*L\n4252#1:4583,18\n*E\n"})
public final class dqa<K, V> {

    @dza
    public final cqa<K, Object> a;

    private /* synthetic */ dqa(cqa cqaVar) {
        this.a = cqaVar;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ dqa m1468boximpl(cqa cqaVar) {
        return new dqa(cqaVar);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <K, V> cqa<K, Object> m1469constructorimpl(@dza cqa<K, Object> cqaVar) {
        return cqaVar;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1470equalsimpl(cqa<K, Object> cqaVar, Object obj) {
        return (obj instanceof dqa) && t08.areEqual(cqaVar, ((dqa) obj).m1476unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1471equalsimpl0(cqa<K, Object> cqaVar, cqa<K, Object> cqaVar2) {
        return t08.areEqual(cqaVar, cqaVar2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1472hashCodeimpl(cqa<K, Object> cqaVar) {
        return cqaVar.hashCode();
    }

    @k1b
    /* JADX INFO: renamed from: pop-impl, reason: not valid java name */
    public static final V m1473popimpl(cqa<K, Object> cqaVar, K k) {
        V v = (V) cqaVar.get(k);
        if (v == null) {
            return null;
        }
        if (kug.isMutableList(v)) {
            List listAsMutableList = kug.asMutableList(v);
            Object objRemove = listAsMutableList.remove(0);
            if (listAsMutableList.isEmpty()) {
                cqaVar.remove(k);
            }
            v = (V) objRemove;
        } else {
            cqaVar.remove(k);
        }
        t08.checkNotNull(v, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
        return v;
    }

    /* JADX INFO: renamed from: put-impl, reason: not valid java name */
    public static final void m1474putimpl(cqa<K, Object> cqaVar, K k, @dza V v) {
        int iFindInsertIndex = cqaVar.findInsertIndex(k);
        boolean z = iFindInsertIndex < 0;
        Object obj = z ? null : cqaVar.c[iFindInsertIndex];
        if (obj != null) {
            if (kug.isMutableList(obj)) {
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<V of androidx.compose.runtime.MutableScatterMultiMap.put_impl$lambda$0>");
                List listAsMutableList = kug.asMutableList(obj);
                listAsMutableList.add(v);
                v = (V) listAsMutableList;
            } else {
                v = (V) t82.mutableListOf(obj, v);
            }
        }
        if (!z) {
            cqaVar.c[iFindInsertIndex] = v;
            return;
        }
        int i = ~iFindInsertIndex;
        cqaVar.b[i] = k;
        cqaVar.c[i] = v;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1475toStringimpl(cqa<K, Object> cqaVar) {
        return "MutableScatterMultiMap(map=" + cqaVar + ')';
    }

    public boolean equals(Object obj) {
        return m1470equalsimpl(this.a, obj);
    }

    @dza
    public final cqa<K, Object> getMap() {
        return this.a;
    }

    public int hashCode() {
        return m1472hashCodeimpl(this.a);
    }

    public String toString() {
        return m1475toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ cqa m1476unboximpl() {
        return this.a;
    }
}
