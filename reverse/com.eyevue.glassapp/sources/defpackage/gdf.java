package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@edf
public final class gdf<T> {
    public final T a;

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ gdf(Object obj) {
        this.a = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ gdf m1939boximpl(Object obj) {
        return new gdf(obj);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m1940constructorimpl(T t) {
        return t;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1941equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof gdf) && t08.areEqual(obj, ((gdf) obj2).m1945unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1942equalsimpl0(Object obj, Object obj2) {
        return t08.areEqual(obj, obj2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1943hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1944toStringimpl(Object obj) {
        return "StableValue(value=" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m1941equalsimpl(this.a, obj);
    }

    public final T getValue() {
        return this.a;
    }

    public int hashCode() {
        return m1943hashCodeimpl(this.a);
    }

    public String toString() {
        return m1944toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m1945unboximpl() {
        return this.a;
    }
}
