package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mv {
    public static final boolean a = false;

    @dza
    public static final xgc createPlatformTextStyle(@k1b ogc ogcVar, @k1b kgc kgcVar) {
        return new xgc(ogcVar, kgcVar);
    }

    @dza
    public static final kgc lerp(@dza kgc kgcVar, @dza kgc kgcVar2, float f) {
        return kgcVar.getIncludeFontPadding() == kgcVar2.getIncludeFontPadding() ? kgcVar : new kgc(((zq4) faf.lerpDiscrete(zq4.m5659boximpl(kgcVar.m2887getEmojiSupportMatch_3YsG6Y()), zq4.m5659boximpl(kgcVar2.m2887getEmojiSupportMatch_3YsG6Y()), f)).m5665unboximpl(), ((Boolean) faf.lerpDiscrete(Boolean.valueOf(kgcVar.getIncludeFontPadding()), Boolean.valueOf(kgcVar2.getIncludeFontPadding()), f)).booleanValue(), (oo3) null);
    }

    @dza
    public static final ogc lerp(@dza ogc ogcVar, @dza ogc ogcVar2, float f) {
        return ogcVar;
    }
}
