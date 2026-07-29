package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sc6 {
    @dza
    @n65
    /* JADX INFO: renamed from: Font-F3nL8kk, reason: not valid java name */
    public static final fc6 m4318FontF3nL8kk(int i, @dza rd6 rd6Var, int i2, int i3, @dza qd6.e eVar) {
        return new ynd(i, rd6Var, i2, eVar, i3, null);
    }

    /* JADX INFO: renamed from: Font-F3nL8kk$default, reason: not valid java name */
    public static /* synthetic */ fc6 m4319FontF3nL8kk$default(int i, rd6 rd6Var, int i2, int i3, qd6.e eVar, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            rd6Var = rd6.b.getNormal();
        }
        if ((i4 & 4) != 0) {
            i2 = nd6.b.m3397getNormal_LCdwA();
        }
        if ((i4 & 8) != 0) {
            i3 = wc6.b.m5022getBlockingPKNRLFQ();
        }
        if ((i4 & 16) != 0) {
            eVar = qd6.a.m3947Settings6EWAqTQ(rd6Var, i2, new qd6.a[0]);
        }
        return m4318FontF3nL8kk(i, rd6Var, i2, i3, eVar);
    }

    @qz3(level = uz3.HIDDEN, message = "Maintained for binary compatibility until Compose 1.3.", replaceWith = @bkd(expression = "Font(resId, weight, style)", imports = {}))
    @edf
    /* JADX INFO: renamed from: Font-RetOiIg, reason: not valid java name */
    public static final /* synthetic */ fc6 m4320FontRetOiIg(int i, rd6 rd6Var, int i2) {
        return new ynd(i, rd6Var, i2, null, wc6.b.m5022getBlockingPKNRLFQ(), 8, null);
    }

    /* JADX INFO: renamed from: Font-RetOiIg$default, reason: not valid java name */
    public static /* synthetic */ fc6 m4321FontRetOiIg$default(int i, rd6 rd6Var, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            rd6Var = rd6.b.getNormal();
        }
        if ((i3 & 4) != 0) {
            i2 = nd6.b.m3397getNormal_LCdwA();
        }
        return m4320FontRetOiIg(i, rd6Var, i2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: Font-YpTlLL0, reason: not valid java name */
    public static final fc6 m4322FontYpTlLL0(int i, @dza rd6 rd6Var, int i2, int i3) {
        return new ynd(i, rd6Var, i2, new qd6.e(new qd6.a[0]), i3, null);
    }

    /* JADX INFO: renamed from: Font-YpTlLL0$default, reason: not valid java name */
    public static /* synthetic */ fc6 m4323FontYpTlLL0$default(int i, rd6 rd6Var, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            rd6Var = rd6.b.getNormal();
        }
        if ((i4 & 4) != 0) {
            i2 = nd6.b.m3397getNormal_LCdwA();
        }
        if ((i4 & 8) != 0) {
            i3 = wc6.b.m5022getBlockingPKNRLFQ();
        }
        return m4322FontYpTlLL0(i, rd6Var, i2, i3);
    }

    @dza
    @edf
    public static final lc6 toFontFamily(@dza fc6 fc6Var) {
        return mc6.FontFamily(fc6Var);
    }
}
