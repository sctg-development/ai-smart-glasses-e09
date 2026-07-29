package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t6g {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ti8.values().length];
            try {
                iArr[ti8.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ti8.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xgc createPlatformTextStyleInternal(ogc ogcVar, kgc kgcVar) {
        if (ogcVar == null && kgcVar == null) {
            return null;
        }
        return mv.createPlatformTextStyle(ogcVar, kgcVar);
    }

    @dza
    public static final s6g lerp(@dza s6g s6gVar, @dza s6g s6gVar2, float f) {
        return new s6g(faf.lerp(s6gVar.toSpanStyle(), s6gVar2.toSpanStyle(), f), swb.lerp(s6gVar.toParagraphStyle(), s6gVar2.toParagraphStyle(), f));
    }

    @dza
    public static final s6g resolveDefaults(@dza s6g s6gVar, @dza ti8 ti8Var) {
        return new s6g(faf.resolveSpanStyleDefaults(s6gVar.getSpanStyle$ui_text_release()), swb.resolveParagraphStyleDefaults(s6gVar.getParagraphStyle$ui_text_release(), ti8Var), s6gVar.getPlatformStyle());
    }

    /* JADX INFO: renamed from: resolveTextDirection-IhaHGbI, reason: not valid java name */
    public static final int m4481resolveTextDirectionIhaHGbI(@dza ti8 ti8Var, int i) {
        u1g.a aVar = u1g.b;
        if (u1g.m4566equalsimpl0(i, aVar.m4570getContents_7Xco())) {
            int i2 = a.a[ti8Var.ordinal()];
            if (i2 == 1) {
                return aVar.m4571getContentOrLtrs_7Xco();
            }
            if (i2 == 2) {
                return aVar.m4572getContentOrRtls_7Xco();
            }
            throw new ixa();
        }
        if (!u1g.m4566equalsimpl0(i, aVar.m4575getUnspecifieds_7Xco())) {
            return i;
        }
        int i3 = a.a[ti8Var.ordinal()];
        if (i3 == 1) {
            return aVar.m4573getLtrs_7Xco();
        }
        if (i3 == 2) {
            return aVar.m4574getRtls_7Xco();
        }
        throw new ixa();
    }
}
