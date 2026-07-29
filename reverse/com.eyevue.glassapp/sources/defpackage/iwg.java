package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class iwg {
    public static final int f = 8;

    @k1b
    public final lc6 a;

    @dza
    public final rd6 b;
    public final int c;
    public final int d;

    @k1b
    public final Object e;

    public /* synthetic */ iwg(lc6 lc6Var, rd6 rd6Var, int i, int i2, Object obj, oo3 oo3Var) {
        this(lc6Var, rd6Var, i, i2, obj);
    }

    /* JADX INFO: renamed from: copy-e1PVR60$default, reason: not valid java name */
    public static /* synthetic */ iwg m2334copye1PVR60$default(iwg iwgVar, lc6 lc6Var, rd6 rd6Var, int i, int i2, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            lc6Var = iwgVar.a;
        }
        if ((i3 & 2) != 0) {
            rd6Var = iwgVar.b;
        }
        rd6 rd6Var2 = rd6Var;
        if ((i3 & 4) != 0) {
            i = iwgVar.c;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = iwgVar.d;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            obj = iwgVar.e;
        }
        return iwgVar.m2337copye1PVR60(lc6Var, rd6Var2, i4, i5, obj);
    }

    @k1b
    public final lc6 component1() {
        return this.a;
    }

    @dza
    public final rd6 component2() {
        return this.b;
    }

    /* JADX INFO: renamed from: component3-_-LCdwA, reason: not valid java name */
    public final int m2335component3_LCdwA() {
        return this.c;
    }

    /* JADX INFO: renamed from: component4-GVVA2EU, reason: not valid java name */
    public final int m2336component4GVVA2EU() {
        return this.d;
    }

    @k1b
    public final Object component5() {
        return this.e;
    }

    @dza
    /* JADX INFO: renamed from: copy-e1PVR60, reason: not valid java name */
    public final iwg m2337copye1PVR60(@k1b lc6 lc6Var, @dza rd6 rd6Var, int i, int i2, @k1b Object obj) {
        return new iwg(lc6Var, rd6Var, i, i2, obj, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwg)) {
            return false;
        }
        iwg iwgVar = (iwg) obj;
        return t08.areEqual(this.a, iwgVar.a) && t08.areEqual(this.b, iwgVar.b) && nd6.m3390equalsimpl0(this.c, iwgVar.c) && od6.m3573equalsimpl0(this.d, iwgVar.d) && t08.areEqual(this.e, iwgVar.e);
    }

    @k1b
    public final lc6 getFontFamily() {
        return this.a;
    }

    /* JADX INFO: renamed from: getFontStyle-_-LCdwA, reason: not valid java name */
    public final int m2338getFontStyle_LCdwA() {
        return this.c;
    }

    /* JADX INFO: renamed from: getFontSynthesis-GVVA2EU, reason: not valid java name */
    public final int m2339getFontSynthesisGVVA2EU() {
        return this.d;
    }

    @dza
    public final rd6 getFontWeight() {
        return this.b;
    }

    @k1b
    public final Object getResourceLoaderCacheKey() {
        return this.e;
    }

    public int hashCode() {
        lc6 lc6Var = this.a;
        int iHashCode = (((((((lc6Var == null ? 0 : lc6Var.hashCode()) * 31) + this.b.hashCode()) * 31) + nd6.m3391hashCodeimpl(this.c)) * 31) + od6.m3574hashCodeimpl(this.d)) * 31;
        Object obj = this.e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "TypefaceRequest(fontFamily=" + this.a + ", fontWeight=" + this.b + ", fontStyle=" + ((Object) nd6.m3392toStringimpl(this.c)) + ", fontSynthesis=" + ((Object) od6.m3577toStringimpl(this.d)) + ", resourceLoaderCacheKey=" + this.e + ')';
    }

    private iwg(lc6 lc6Var, rd6 rd6Var, int i, int i2, Object obj) {
        this.a = lc6Var;
        this.b = rd6Var;
        this.c = i;
        this.d = i2;
        this.e = obj;
    }
}
