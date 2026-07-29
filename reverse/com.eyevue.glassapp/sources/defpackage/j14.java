package defpackage;

/* JADX INFO: loaded from: classes.dex */
@fb8(name = "DeviceFontFamilyNameFontKt")
public final class j14 {
    @dza
    /* JADX INFO: renamed from: Font-vxs03AY, reason: not valid java name */
    public static final fc6 m2408Fontvxs03AY(@dza String str, @dza rd6 rd6Var, int i, @dza qd6.e eVar) {
        return new i14(str, rd6Var, i, eVar, null);
    }

    /* JADX INFO: renamed from: Font-vxs03AY$default, reason: not valid java name */
    public static /* synthetic */ fc6 m2409Fontvxs03AY$default(String str, rd6 rd6Var, int i, qd6.e eVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            rd6Var = rd6.b.getNormal();
        }
        if ((i2 & 4) != 0) {
            i = nd6.b.m3397getNormal_LCdwA();
        }
        if ((i2 & 8) != 0) {
            eVar = new qd6.e(new qd6.a[0]);
        }
        return m2408Fontvxs03AY(str, rd6Var, i, eVar);
    }
}
