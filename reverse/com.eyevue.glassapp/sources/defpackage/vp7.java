package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@db8
@p9f({"SMAP\nInlineList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class vp7<E> {

    @k1b
    public final Object a;

    private /* synthetic */ vp7(Object obj) {
        this.a = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ vp7 m4912boximpl(Object obj) {
        return new vp7(obj);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <E> Object m4913constructorimpl(@k1b Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ Object m4914constructorimpl$default(Object obj, int i, oo3 oo3Var) {
        if ((i & 1) != 0) {
            obj = null;
        }
        return m4913constructorimpl(obj);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4915equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof vp7) && t08.areEqual(obj, ((vp7) obj2).m4921unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4916equalsimpl0(Object obj, Object obj2) {
        return t08.areEqual(obj, obj2);
    }

    /* JADX INFO: renamed from: forEachReversed-impl, reason: not valid java name */
    public static final void m4917forEachReversedimpl(Object obj, @dza gm6<? super E, u1h> gm6Var) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            gm6Var.invoke(obj);
            return;
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                gm6Var.invoke((Object) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4918hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @dza
    /* JADX INFO: renamed from: plus-FjFbRPM, reason: not valid java name */
    public static final Object m4919plusFjFbRPM(Object obj, E e) {
        if (obj == null) {
            return m4913constructorimpl(e);
        }
        if (obj instanceof ArrayList) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ((ArrayList) obj).add(e);
            return m4913constructorimpl(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(e);
        return m4913constructorimpl(arrayList);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4920toStringimpl(Object obj) {
        return "InlineList(holder=" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m4915equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4918hashCodeimpl(this.a);
    }

    public String toString() {
        return m4920toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m4921unboximpl() {
        return this.a;
    }
}
