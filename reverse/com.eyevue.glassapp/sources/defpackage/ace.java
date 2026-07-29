package defpackage;

import defpackage.sbe;

/* JADX INFO: loaded from: classes7.dex */
@db8
public final class ace<S extends sbe<S>> {

    @k1b
    public final Object a;

    private /* synthetic */ ace(Object obj) {
        this.a = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ace m107boximpl(Object obj) {
        return new ace(obj);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <S extends sbe<S>> Object m108constructorimpl(@k1b Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m109equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof ace) && t08.areEqual(obj, ((ace) obj2).m115unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m110equalsimpl0(Object obj, Object obj2) {
        return t08.areEqual(obj, obj2);
    }

    public static /* synthetic */ void getSegment$annotations() {
    }

    @dza
    /* JADX INFO: renamed from: getSegment-impl, reason: not valid java name */
    public static final S m111getSegmentimpl(Object obj) {
        if (obj == qp2.b) {
            throw new IllegalStateException("Does not contain segment");
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (S) obj;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m112hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: isClosed-impl, reason: not valid java name */
    public static final boolean m113isClosedimpl(Object obj) {
        return obj == qp2.b;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m114toStringimpl(Object obj) {
        return "SegmentOrClosed(value=" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m109equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m112hashCodeimpl(this.a);
    }

    public String toString() {
        return m114toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m115unboximpl() {
        return this.a;
    }
}
