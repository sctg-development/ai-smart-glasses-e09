package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@db8
@nxe(version = "1.3")
public final class lpd<T> implements Serializable {

    @dza
    public static final a b = new a(null);

    @k1b
    public final Object a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @fb8(name = "failure")
        @bq7
        private final <T> Object failure(Throwable th) {
            t08.checkNotNullParameter(th, "exception");
            return lpd.m3125constructorimpl(opd.createFailure(th));
        }

        @fb8(name = FirebaseAnalytics.d.H)
        @bq7
        private final <T> Object success(T t) {
            return lpd.m3125constructorimpl(t);
        }

        private a() {
        }
    }

    public static final class b implements Serializable {

        @dza
        @cb8
        public final Throwable a;

        public b(@dza Throwable th) {
            t08.checkNotNullParameter(th, "exception");
            this.a = th;
        }

        public boolean equals(@k1b Object obj) {
            return (obj instanceof b) && t08.areEqual(this.a, ((b) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @dza
        public String toString() {
            return "Failure(" + this.a + ')';
        }
    }

    @o1d
    private /* synthetic */ lpd(Object obj) {
        this.a = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ lpd m3124boximpl(Object obj) {
        return new lpd(obj);
    }

    @dza
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m3125constructorimpl(@k1b Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3126equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof lpd) && t08.areEqual(obj, ((lpd) obj2).m3134unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3127equalsimpl0(Object obj, Object obj2) {
        return t08.areEqual(obj, obj2);
    }

    @k1b
    /* JADX INFO: renamed from: exceptionOrNull-impl, reason: not valid java name */
    public static final Throwable m3128exceptionOrNullimpl(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    /* JADX INFO: renamed from: getOrNull-impl, reason: not valid java name */
    private static final T m3129getOrNullimpl(Object obj) {
        if (m3131isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    @o1d
    public static /* synthetic */ void getValue$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3130hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m3131isFailureimpl(Object obj) {
        return obj instanceof b;
    }

    /* JADX INFO: renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m3132isSuccessimpl(Object obj) {
        return !(obj instanceof b);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3133toStringimpl(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m3126equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3130hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m3133toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m3134unboximpl() {
        return this.a;
    }
}
