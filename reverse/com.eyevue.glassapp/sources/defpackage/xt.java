package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class xt {
    @dza
    public static final mwb ActualParagraphIntrinsics(@dza String str, @dza s6g s6gVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, @dza cz3 cz3Var, @dza lc6.b bVar) {
        return new wt(str, s6gVar, list, list2, bVar, cz3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getHasEmojiCompat(s6g s6gVar) {
        kgc paragraphStyle;
        xgc platformStyle = s6gVar.getPlatformStyle();
        zq4 zq4VarM5659boximpl = (platformStyle == null || (paragraphStyle = platformStyle.getParagraphStyle()) == null) ? null : zq4.m5659boximpl(paragraphStyle.m2887getEmojiSupportMatch_3YsG6Y());
        return !(zq4VarM5659boximpl == null ? false : zq4.m5662equalsimpl0(zq4VarM5659boximpl.m5665unboximpl(), zq4.b.m5668getNone_3YsG6Y()));
    }

    /* JADX INFO: renamed from: resolveTextDirectionHeuristics-HklW4sA, reason: not valid java name */
    public static final int m5238resolveTextDirectionHeuristicsHklW4sA(int i, @k1b r19 r19Var) {
        Locale platformLocale;
        u1g.a aVar = u1g.b;
        if (u1g.m4566equalsimpl0(i, aVar.m4571getContentOrLtrs_7Xco())) {
            return 2;
        }
        if (!u1g.m4566equalsimpl0(i, aVar.m4572getContentOrRtls_7Xco())) {
            if (u1g.m4566equalsimpl0(i, aVar.m4573getLtrs_7Xco())) {
                return 0;
            }
            if (u1g.m4566equalsimpl0(i, aVar.m4574getRtls_7Xco())) {
                return 1;
            }
            if (!(u1g.m4566equalsimpl0(i, aVar.m4570getContents_7Xco()) ? true : u1g.m4566equalsimpl0(i, aVar.m4575getUnspecifieds_7Xco()))) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            if (r19Var == null || (platformLocale = r19Var.get(0).getPlatformLocale()) == null) {
                platformLocale = Locale.getDefault();
            }
            int layoutDirectionFromLocale = h7g.getLayoutDirectionFromLocale(platformLocale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                return 2;
            }
        }
        return 3;
    }

    /* JADX INFO: renamed from: resolveTextDirectionHeuristics-HklW4sA$default, reason: not valid java name */
    public static /* synthetic */ int m5239resolveTextDirectionHeuristicsHklW4sA$default(int i, r19 r19Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            r19Var = null;
        }
        return m5238resolveTextDirectionHeuristicsHklW4sA(i, r19Var);
    }
}
