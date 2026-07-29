package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class eaf {
    public static final int q = 0;

    @dza
    public final x3g a;
    public final long b;

    @k1b
    public final rd6 c;

    @k1b
    public final nd6 d;

    @k1b
    public final od6 e;

    @k1b
    public final lc6 f;

    @k1b
    public final String g;
    public final long h;

    @k1b
    public final et0 i;

    @k1b
    public final b4g j;

    @k1b
    public final r19 k;
    public final long l;

    @k1b
    public final o1g m;

    @k1b
    public final dpe n;

    @k1b
    public final ogc o;

    @k1b
    public final fi4 p;

    @qz3(level = uz3.HIDDEN, message = "SpanStyle constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable constructor.")
    public /* synthetic */ eaf(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, oo3 oo3Var) {
        this(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar);
    }

    public static /* synthetic */ eaf merge$default(eaf eafVar, eaf eafVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            eafVar2 = null;
        }
        return eafVar.merge(eafVar2);
    }

    @qz3(level = uz3.HIDDEN, message = "SpanStyle copy constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable copy constructor.")
    /* JADX INFO: renamed from: copy-2BkPm_w, reason: not valid java name */
    public final /* synthetic */ eaf m1642copy2BkPm_w(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, ogc ogcVar) {
        return new eaf(e92.m1585equalsimpl0(j, m1648getColor0d7_KjU()) ? this.a : x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, ogcVar, (fi4) null, 32768, (oo3) null);
    }

    @dza
    /* JADX INFO: renamed from: copy-GSF8kmg, reason: not valid java name */
    public final eaf m1643copyGSF8kmg(long j, long j2, @k1b rd6 rd6Var, @k1b nd6 nd6Var, @k1b od6 od6Var, @k1b lc6 lc6Var, @k1b String str, long j3, @k1b et0 et0Var, @k1b b4g b4gVar, @k1b r19 r19Var, long j4, @k1b o1g o1gVar, @k1b dpe dpeVar, @k1b ogc ogcVar, @k1b fi4 fi4Var) {
        return new eaf(e92.m1585equalsimpl0(j, m1648getColor0d7_KjU()) ? this.a : x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, ogcVar, fi4Var, (oo3) null);
    }

    @qz3(level = uz3.HIDDEN, message = "SpanStyle copy constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable copy constructor.")
    /* JADX INFO: renamed from: copy-IuqyXdg, reason: not valid java name */
    public final /* synthetic */ eaf m1644copyIuqyXdg(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar) {
        return new eaf(e92.m1585equalsimpl0(j, m1648getColor0d7_KjU()) ? this.a : x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, this.o, this.p, (oo3) null);
    }

    @dza
    /* JADX INFO: renamed from: copy-NcG25M8, reason: not valid java name */
    public final eaf m1645copyNcG25M8(@k1b qc1 qc1Var, float f, long j, @k1b rd6 rd6Var, @k1b nd6 nd6Var, @k1b od6 od6Var, @k1b lc6 lc6Var, @k1b String str, long j2, @k1b et0 et0Var, @k1b b4g b4gVar, @k1b r19 r19Var, long j3, @k1b o1g o1gVar, @k1b dpe dpeVar, @k1b ogc ogcVar, @k1b fi4 fi4Var) {
        return new eaf(x3g.a.from(qc1Var, f), j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, ogcVar, fi4Var, (oo3) null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eaf)) {
            return false;
        }
        eaf eafVar = (eaf) obj;
        return hasSameLayoutAffectingAttributes$ui_text_release(eafVar) && hasSameNonLayoutAttributes$ui_text_release(eafVar);
    }

    public final float getAlpha() {
        return this.a.getAlpha();
    }

    /* JADX INFO: renamed from: getBackground-0d7_KjU, reason: not valid java name */
    public final long m1646getBackground0d7_KjU() {
        return this.l;
    }

    @k1b
    /* JADX INFO: renamed from: getBaselineShift-5SSeXJ0, reason: not valid java name */
    public final et0 m1647getBaselineShift5SSeXJ0() {
        return this.i;
    }

    @k1b
    public final qc1 getBrush() {
        return this.a.getBrush();
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m1648getColor0d7_KjU() {
        return this.a.mo4488getColor0d7_KjU();
    }

    @k1b
    public final fi4 getDrawStyle() {
        return this.p;
    }

    @k1b
    public final lc6 getFontFamily() {
        return this.f;
    }

    @k1b
    public final String getFontFeatureSettings() {
        return this.g;
    }

    /* JADX INFO: renamed from: getFontSize-XSAIIZE, reason: not valid java name */
    public final long m1649getFontSizeXSAIIZE() {
        return this.b;
    }

    @k1b
    /* JADX INFO: renamed from: getFontStyle-4Lr2A7w, reason: not valid java name */
    public final nd6 m1650getFontStyle4Lr2A7w() {
        return this.d;
    }

    @k1b
    /* JADX INFO: renamed from: getFontSynthesis-ZQGJjVo, reason: not valid java name */
    public final od6 m1651getFontSynthesisZQGJjVo() {
        return this.e;
    }

    @k1b
    public final rd6 getFontWeight() {
        return this.c;
    }

    /* JADX INFO: renamed from: getLetterSpacing-XSAIIZE, reason: not valid java name */
    public final long m1652getLetterSpacingXSAIIZE() {
        return this.h;
    }

    @k1b
    public final r19 getLocaleList() {
        return this.k;
    }

    @k1b
    public final ogc getPlatformStyle() {
        return this.o;
    }

    @k1b
    public final dpe getShadow() {
        return this.n;
    }

    @k1b
    public final o1g getTextDecoration() {
        return this.m;
    }

    @dza
    public final x3g getTextForegroundStyle$ui_text_release() {
        return this.a;
    }

    @k1b
    public final b4g getTextGeometricTransform() {
        return this.j;
    }

    public final boolean hasSameLayoutAffectingAttributes$ui_text_release(@dza eaf eafVar) {
        if (this == eafVar) {
            return true;
        }
        return d7g.m1253equalsimpl0(this.b, eafVar.b) && t08.areEqual(this.c, eafVar.c) && t08.areEqual(this.d, eafVar.d) && t08.areEqual(this.e, eafVar.e) && t08.areEqual(this.f, eafVar.f) && t08.areEqual(this.g, eafVar.g) && d7g.m1253equalsimpl0(this.h, eafVar.h) && t08.areEqual(this.i, eafVar.i) && t08.areEqual(this.j, eafVar.j) && t08.areEqual(this.k, eafVar.k) && e92.m1585equalsimpl0(this.l, eafVar.l) && t08.areEqual(this.o, eafVar.o);
    }

    public final boolean hasSameNonLayoutAttributes$ui_text_release(@dza eaf eafVar) {
        return t08.areEqual(this.a, eafVar.a) && t08.areEqual(this.m, eafVar.m) && t08.areEqual(this.n, eafVar.n) && t08.areEqual(this.p, eafVar.p);
    }

    public int hashCode() {
        int iM1591hashCodeimpl = e92.m1591hashCodeimpl(m1648getColor0d7_KjU()) * 31;
        qc1 brush = getBrush();
        int iHashCode = (((((iM1591hashCodeimpl + (brush != null ? brush.hashCode() : 0)) * 31) + Float.hashCode(getAlpha())) * 31) + d7g.m1257hashCodeimpl(this.b)) * 31;
        rd6 rd6Var = this.c;
        int iHashCode2 = (iHashCode + (rd6Var != null ? rd6Var.hashCode() : 0)) * 31;
        nd6 nd6Var = this.d;
        int iM3391hashCodeimpl = (iHashCode2 + (nd6Var != null ? nd6.m3391hashCodeimpl(nd6Var.m3393unboximpl()) : 0)) * 31;
        od6 od6Var = this.e;
        int iM3574hashCodeimpl = (iM3391hashCodeimpl + (od6Var != null ? od6.m3574hashCodeimpl(od6Var.m3578unboximpl()) : 0)) * 31;
        lc6 lc6Var = this.f;
        int iHashCode3 = (iM3574hashCodeimpl + (lc6Var != null ? lc6Var.hashCode() : 0)) * 31;
        String str = this.g;
        int iHashCode4 = (((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + d7g.m1257hashCodeimpl(this.h)) * 31;
        et0 et0Var = this.i;
        int iM1731hashCodeimpl = (iHashCode4 + (et0Var != null ? et0.m1731hashCodeimpl(et0Var.m1733unboximpl()) : 0)) * 31;
        b4g b4gVar = this.j;
        int iHashCode5 = (iM1731hashCodeimpl + (b4gVar != null ? b4gVar.hashCode() : 0)) * 31;
        r19 r19Var = this.k;
        int iHashCode6 = (((iHashCode5 + (r19Var != null ? r19Var.hashCode() : 0)) * 31) + e92.m1591hashCodeimpl(this.l)) * 31;
        o1g o1gVar = this.m;
        int iHashCode7 = (iHashCode6 + (o1gVar != null ? o1gVar.hashCode() : 0)) * 31;
        dpe dpeVar = this.n;
        int iHashCode8 = (iHashCode7 + (dpeVar != null ? dpeVar.hashCode() : 0)) * 31;
        ogc ogcVar = this.o;
        int iHashCode9 = (iHashCode8 + (ogcVar != null ? ogcVar.hashCode() : 0)) * 31;
        fi4 fi4Var = this.p;
        return iHashCode9 + (fi4Var != null ? fi4Var.hashCode() : 0);
    }

    public final int hashCodeLayoutAffectingAttributes$ui_text_release() {
        int iM1257hashCodeimpl = d7g.m1257hashCodeimpl(this.b) * 31;
        rd6 rd6Var = this.c;
        int iHashCode = (iM1257hashCodeimpl + (rd6Var != null ? rd6Var.hashCode() : 0)) * 31;
        nd6 nd6Var = this.d;
        int iM3391hashCodeimpl = (iHashCode + (nd6Var != null ? nd6.m3391hashCodeimpl(nd6Var.m3393unboximpl()) : 0)) * 31;
        od6 od6Var = this.e;
        int iM3574hashCodeimpl = (iM3391hashCodeimpl + (od6Var != null ? od6.m3574hashCodeimpl(od6Var.m3578unboximpl()) : 0)) * 31;
        lc6 lc6Var = this.f;
        int iHashCode2 = (iM3574hashCodeimpl + (lc6Var != null ? lc6Var.hashCode() : 0)) * 31;
        String str = this.g;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + d7g.m1257hashCodeimpl(this.h)) * 31;
        et0 et0Var = this.i;
        int iM1731hashCodeimpl = (iHashCode3 + (et0Var != null ? et0.m1731hashCodeimpl(et0Var.m1733unboximpl()) : 0)) * 31;
        b4g b4gVar = this.j;
        int iHashCode4 = (iM1731hashCodeimpl + (b4gVar != null ? b4gVar.hashCode() : 0)) * 31;
        r19 r19Var = this.k;
        int iHashCode5 = (((iHashCode4 + (r19Var != null ? r19Var.hashCode() : 0)) * 31) + e92.m1591hashCodeimpl(this.l)) * 31;
        ogc ogcVar = this.o;
        return iHashCode5 + (ogcVar != null ? ogcVar.hashCode() : 0);
    }

    @dza
    @edf
    public final eaf merge(@k1b eaf eafVar) {
        return eafVar == null ? this : faf.m1787fastMergedSHsh3o(this, eafVar.a.mo4488getColor0d7_KjU(), eafVar.a.getBrush(), eafVar.a.getAlpha(), eafVar.b, eafVar.c, eafVar.d, eafVar.e, eafVar.f, eafVar.g, eafVar.h, eafVar.i, eafVar.j, eafVar.k, eafVar.l, eafVar.m, eafVar.n, eafVar.o, eafVar.p);
    }

    @dza
    @edf
    public final eaf plus(@dza eaf eafVar) {
        return merge(eafVar);
    }

    @dza
    public String toString() {
        return "SpanStyle(color=" + ((Object) e92.m1592toStringimpl(m1648getColor0d7_KjU())) + ", brush=" + getBrush() + ", alpha=" + getAlpha() + ", fontSize=" + ((Object) d7g.m1263toStringimpl(this.b)) + ", fontWeight=" + this.c + ", fontStyle=" + this.d + ", fontSynthesis=" + this.e + ", fontFamily=" + this.f + ", fontFeatureSettings=" + this.g + ", letterSpacing=" + ((Object) d7g.m1263toStringimpl(this.h)) + ", baselineShift=" + this.i + ", textGeometricTransform=" + this.j + ", localeList=" + this.k + ", background=" + ((Object) e92.m1592toStringimpl(this.l)) + ", textDecoration=" + this.m + ", shadow=" + this.n + ", platformStyle=" + this.o + ", drawStyle=" + this.p + ')';
    }

    @qz3(level = uz3.HIDDEN, message = "SpanStyle constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable constructor.")
    public /* synthetic */ eaf(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, ogc ogcVar, oo3 oo3Var) {
        this(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, ogcVar);
    }

    public /* synthetic */ eaf(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, ogc ogcVar, fi4 fi4Var, oo3 oo3Var) {
        this(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, ogcVar, fi4Var);
    }

    public /* synthetic */ eaf(qc1 qc1Var, float f, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, ogc ogcVar, fi4 fi4Var, oo3 oo3Var) {
        this(qc1Var, f, j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, ogcVar, fi4Var);
    }

    public /* synthetic */ eaf(x3g x3gVar, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, ogc ogcVar, fi4 fi4Var, oo3 oo3Var) {
        this(x3gVar, j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, ogcVar, fi4Var);
    }

    private eaf(x3g x3gVar, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, ogc ogcVar, fi4 fi4Var) {
        this.a = x3gVar;
        this.b = j;
        this.c = rd6Var;
        this.d = nd6Var;
        this.e = od6Var;
        this.f = lc6Var;
        this.g = str;
        this.h = j2;
        this.i = et0Var;
        this.j = b4gVar;
        this.k = r19Var;
        this.l = j3;
        this.m = o1gVar;
        this.n = dpeVar;
        this.o = ogcVar;
        this.p = fi4Var;
    }

    public /* synthetic */ eaf(x3g x3gVar, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, ogc ogcVar, fi4 fi4Var, int i, oo3 oo3Var) {
        this(x3gVar, (i & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j, (i & 4) != 0 ? null : rd6Var, (i & 8) != 0 ? null : nd6Var, (i & 16) != 0 ? null : od6Var, (i & 32) != 0 ? null : lc6Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 256) != 0 ? null : et0Var, (i & 512) != 0 ? null : b4gVar, (i & 1024) != 0 ? null : r19Var, (i & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j3, (i & 4096) != 0 ? null : o1gVar, (i & 8192) != 0 ? null : dpeVar, (i & 16384) != 0 ? null : ogcVar, (i & 32768) != 0 ? null : fi4Var, (oo3) null);
    }

    public /* synthetic */ eaf(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 4) != 0 ? null : rd6Var, (i & 8) != 0 ? null : nd6Var, (i & 16) != 0 ? null : od6Var, (i & 32) != 0 ? null : lc6Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j3, (i & 256) != 0 ? null : et0Var, (i & 512) != 0 ? null : b4gVar, (i & 1024) != 0 ? null : r19Var, (i & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j4, (i & 4096) != 0 ? null : o1gVar, (i & 8192) != 0 ? null : dpeVar, (oo3) null);
    }

    private eaf(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar) {
        this(x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, (ogc) null, (fi4) null, 32768, (oo3) null);
    }

    public /* synthetic */ eaf(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, ogc ogcVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 4) != 0 ? null : rd6Var, (i & 8) != 0 ? null : nd6Var, (i & 16) != 0 ? null : od6Var, (i & 32) != 0 ? null : lc6Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j3, (i & 256) != 0 ? null : et0Var, (i & 512) != 0 ? null : b4gVar, (i & 1024) != 0 ? null : r19Var, (i & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j4, (i & 4096) != 0 ? null : o1gVar, (i & 8192) != 0 ? null : dpeVar, (i & 16384) != 0 ? null : ogcVar, (oo3) null);
    }

    private eaf(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, ogc ogcVar) {
        this(x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, ogcVar, (fi4) null, 32768, (oo3) null);
    }

    public /* synthetic */ eaf(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, ogc ogcVar, fi4 fi4Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 4) != 0 ? null : rd6Var, (i & 8) != 0 ? null : nd6Var, (i & 16) != 0 ? null : od6Var, (i & 32) != 0 ? null : lc6Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j3, (i & 256) != 0 ? null : et0Var, (i & 512) != 0 ? null : b4gVar, (i & 1024) != 0 ? null : r19Var, (i & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j4, (i & 4096) != 0 ? null : o1gVar, (i & 8192) != 0 ? null : dpeVar, (i & 16384) != 0 ? null : ogcVar, (i & 32768) != 0 ? null : fi4Var, (oo3) null);
    }

    private eaf(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, ogc ogcVar, fi4 fi4Var) {
        this(x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, ogcVar, fi4Var, (oo3) null);
    }

    public /* synthetic */ eaf(qc1 qc1Var, float f, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, ogc ogcVar, fi4 fi4Var, int i, oo3 oo3Var) {
        this(qc1Var, (i & 2) != 0 ? Float.NaN : f, (i & 4) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j, (i & 8) != 0 ? null : rd6Var, (i & 16) != 0 ? null : nd6Var, (i & 32) != 0 ? null : od6Var, (i & 64) != 0 ? null : lc6Var, (i & 128) != 0 ? null : str, (i & 256) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 512) != 0 ? null : et0Var, (i & 1024) != 0 ? null : b4gVar, (i & 2048) != 0 ? null : r19Var, (i & 4096) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j3, (i & 8192) != 0 ? null : o1gVar, (i & 16384) != 0 ? null : dpeVar, (32768 & i) != 0 ? null : ogcVar, (i & 65536) != 0 ? null : fi4Var, (oo3) null);
    }

    private eaf(qc1 qc1Var, float f, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, ogc ogcVar, fi4 fi4Var) {
        this(x3g.a.from(qc1Var, f), j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, ogcVar, fi4Var, (oo3) null);
    }
}
