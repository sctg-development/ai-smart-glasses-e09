package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {o65.class})
@nxe(version = "1.9")
public final class ccg<T> {
    public final T a;
    public final long b;

    public /* synthetic */ ccg(Object obj, long j, oo3 oo3Var) {
        this(obj, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-RFiDyg4$default, reason: not valid java name */
    public static /* synthetic */ ccg m1013copyRFiDyg4$default(ccg ccgVar, Object obj, long j, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = ccgVar.a;
        }
        if ((i & 2) != 0) {
            j = ccgVar.b;
        }
        return ccgVar.m1015copyRFiDyg4(obj, j);
    }

    public final T component1() {
        return this.a;
    }

    /* JADX INFO: renamed from: component2-UwyO8pc, reason: not valid java name */
    public final long m1014component2UwyO8pc() {
        return this.b;
    }

    @dza
    /* JADX INFO: renamed from: copy-RFiDyg4, reason: not valid java name */
    public final ccg<T> m1015copyRFiDyg4(T t, long j) {
        return new ccg<>(t, j, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccg)) {
            return false;
        }
        ccg ccgVar = (ccg) obj;
        return t08.areEqual(this.a, ccgVar.a) && dl4.m1364equalsimpl0(this.b, ccgVar.b);
    }

    /* JADX INFO: renamed from: getDuration-UwyO8pc, reason: not valid java name */
    public final long m1016getDurationUwyO8pc() {
        return this.b;
    }

    public final T getValue() {
        return this.a;
    }

    public int hashCode() {
        T t = this.a;
        return ((t == null ? 0 : t.hashCode()) * 31) + dl4.m1380hashCodeimpl(this.b);
    }

    @dza
    public String toString() {
        return "TimedValue(value=" + this.a + ", duration=" + ((Object) dl4.m1399toStringimpl(this.b)) + ')';
    }

    private ccg(T t, long j) {
        this.a = t;
        this.b = j;
    }
}
