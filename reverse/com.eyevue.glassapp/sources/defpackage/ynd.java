package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ynd implements fc6 {
    public static final int h = 0;
    public final int c;

    @dza
    public final rd6 d;
    public final int e;

    @dza
    public final qd6.e f;
    public final int g;

    public /* synthetic */ ynd(int i, rd6 rd6Var, int i2, @n65 qd6.e eVar, int i3, oo3 oo3Var) {
        this(i, rd6Var, i2, eVar, i3);
    }

    /* JADX INFO: renamed from: copy-F3nL8kk$default, reason: not valid java name */
    public static /* synthetic */ ynd m5460copyF3nL8kk$default(ynd yndVar, int i, rd6 rd6Var, int i2, int i3, qd6.e eVar, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = yndVar.c;
        }
        if ((i4 & 2) != 0) {
            rd6Var = yndVar.getWeight();
        }
        rd6 rd6Var2 = rd6Var;
        if ((i4 & 4) != 0) {
            i2 = yndVar.mo1790getStyle_LCdwA();
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = yndVar.mo1789getLoadingStrategyPKNRLFQ();
        }
        int i6 = i3;
        if ((i4 & 16) != 0) {
            eVar = yndVar.f;
        }
        return yndVar.m5463copyF3nL8kk(i, rd6Var2, i5, i6, eVar);
    }

    /* JADX INFO: renamed from: copy-RetOiIg$default, reason: not valid java name */
    public static /* synthetic */ ynd m5461copyRetOiIg$default(ynd yndVar, int i, rd6 rd6Var, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = yndVar.c;
        }
        if ((i3 & 2) != 0) {
            rd6Var = yndVar.getWeight();
        }
        if ((i3 & 4) != 0) {
            i2 = yndVar.mo1790getStyle_LCdwA();
        }
        return yndVar.m5464copyRetOiIg(i, rd6Var, i2);
    }

    @n65
    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ$annotations, reason: not valid java name */
    public static /* synthetic */ void m5462getLoadingStrategyPKNRLFQ$annotations() {
    }

    @dza
    @n65
    /* JADX INFO: renamed from: copy-F3nL8kk, reason: not valid java name */
    public final ynd m5463copyF3nL8kk(int i, @dza rd6 rd6Var, int i2, int i3, @dza qd6.e eVar) {
        return new ynd(i, rd6Var, i2, eVar, i3, null);
    }

    @dza
    /* JADX INFO: renamed from: copy-RetOiIg, reason: not valid java name */
    public final ynd m5464copyRetOiIg(int i, @dza rd6 rd6Var, int i2) {
        return m5460copyF3nL8kk$default(this, i, rd6Var, i2, mo1789getLoadingStrategyPKNRLFQ(), null, 16, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ynd)) {
            return false;
        }
        ynd yndVar = (ynd) obj;
        return this.c == yndVar.c && t08.areEqual(getWeight(), yndVar.getWeight()) && nd6.m3390equalsimpl0(mo1790getStyle_LCdwA(), yndVar.mo1790getStyle_LCdwA()) && t08.areEqual(this.f, yndVar.f) && wc6.m5017equalsimpl0(mo1789getLoadingStrategyPKNRLFQ(), yndVar.mo1789getLoadingStrategyPKNRLFQ());
    }

    @Override // defpackage.fc6
    @n65
    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ */
    public int mo1789getLoadingStrategyPKNRLFQ() {
        return this.g;
    }

    public final int getResId() {
        return this.c;
    }

    @Override // defpackage.fc6
    /* JADX INFO: renamed from: getStyle-_-LCdwA */
    public int mo1790getStyle_LCdwA() {
        return this.e;
    }

    @dza
    @n65
    public final qd6.e getVariationSettings() {
        return this.f;
    }

    @Override // defpackage.fc6
    @dza
    public rd6 getWeight() {
        return this.d;
    }

    public int hashCode() {
        return (((((((this.c * 31) + getWeight().hashCode()) * 31) + nd6.m3391hashCodeimpl(mo1790getStyle_LCdwA())) * 31) + wc6.m5018hashCodeimpl(mo1789getLoadingStrategyPKNRLFQ())) * 31) + this.f.hashCode();
    }

    @dza
    public String toString() {
        return "ResourceFont(resId=" + this.c + ", weight=" + getWeight() + ", style=" + ((Object) nd6.m3392toStringimpl(mo1790getStyle_LCdwA())) + ", loadingStrategy=" + ((Object) wc6.m5019toStringimpl(mo1789getLoadingStrategyPKNRLFQ())) + ')';
    }

    private ynd(int i, rd6 rd6Var, int i2, qd6.e eVar, int i3) {
        this.c = i;
        this.d = rd6Var;
        this.e = i2;
        this.f = eVar;
        this.g = i3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ynd(int i, rd6 rd6Var, int i2, qd6.e eVar, int i3, int i4, oo3 oo3Var) {
        rd6 normal = (i4 & 2) != 0 ? rd6.b.getNormal() : rd6Var;
        int iM3397getNormal_LCdwA = (i4 & 4) != 0 ? nd6.b.m3397getNormal_LCdwA() : i2;
        this(i, normal, iM3397getNormal_LCdwA, (i4 & 8) != 0 ? qd6.a.m3947Settings6EWAqTQ(normal, iM3397getNormal_LCdwA, new qd6.a[0]) : eVar, (i4 & 16) != 0 ? wc6.b.m5021getAsyncPKNRLFQ() : i3, null);
    }
}
