package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class s6g {
    public static final int e = 0;

    @dza
    public final eaf a;

    @dza
    public final rwb b;

    @k1b
    public final xgc c;

    @dza
    public static final a d = new a(null);

    @dza
    public static final s6g f = new s6g(0, 0, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0, (et0) null, (b4g) null, (r19) null, 0, (o1g) null, (dpe) null, (fi4) null, 0, 0, 0, (j4g) null, (xgc) null, (kt8) null, 0, 0, (t5g) null, 16777215, (oo3) null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getDefault$annotations() {
        }

        @dza
        public final s6g getDefault() {
            return s6g.f;
        }

        private a() {
        }
    }

    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, fi4 fi4Var, int i, int i2, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, int i3, int i4, t5g t5gVar, oo3 oo3Var) {
        this(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, fi4Var, i, i2, j5, j4gVar, xgcVar, kt8Var, i3, i4, t5gVar);
    }

    @qz3(level = uz3.WARNING, message = "Kept for backwards compatibility.")
    /* JADX INFO: renamed from: getHyphens-EaSxIns$annotations, reason: not valid java name */
    public static /* synthetic */ void m4276getHyphensEaSxIns$annotations() {
    }

    @qz3(level = uz3.WARNING, message = "Kept for backwards compatibility.")
    /* JADX INFO: renamed from: getLineBreak-LgCVezo$annotations, reason: not valid java name */
    public static /* synthetic */ void m4277getLineBreakLgCVezo$annotations() {
    }

    @qz3(level = uz3.WARNING, message = "Kept for backwards compatibility.")
    /* JADX INFO: renamed from: getTextAlign-buA522U$annotations, reason: not valid java name */
    public static /* synthetic */ void m4278getTextAlignbuA522U$annotations() {
    }

    @qz3(level = uz3.WARNING, message = "Kept for backwards compatibility.")
    /* JADX INFO: renamed from: getTextDirection-mmuk1to$annotations, reason: not valid java name */
    public static /* synthetic */ void m4279getTextDirectionmmuk1to$annotations() {
    }

    public static /* synthetic */ s6g merge$default(s6g s6gVar, s6g s6gVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            s6gVar2 = null;
        }
        return s6gVar.merge(s6gVar2);
    }

    @qz3(level = uz3.HIDDEN, message = "TextStyle copy constructors that do not take new stable parameters like LineBreak, Hyphens, and TextMotion are deprecated. Please use the new stable copy constructor.")
    /* JADX INFO: renamed from: copy-CXVQc50, reason: not valid java name */
    public final /* synthetic */ s6g m4282copyCXVQc50(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var) {
        return new s6g(new eaf(e92.m1585equalsimpl0(j, this.a.m1648getColor0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, getDrawStyle(), (oo3) null), new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), getTextMotion(), (oo3) null), xgcVar);
    }

    @qz3(level = uz3.HIDDEN, message = "TextStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    /* JADX INFO: renamed from: copy-HL5avdY, reason: not valid java name */
    public final /* synthetic */ s6g m4283copyHL5avdY(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar) {
        return new s6g(new eaf(e92.m1585equalsimpl0(j, this.a.m1648getColor0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, this.a.getPlatformStyle(), this.a.getDrawStyle(), (oo3) null), new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j5, j4gVar, this.b.getPlatformStyle(), getLineHeightStyle(), m4299getLineBreakrAG3T2k(), m4296getHyphensvmbZdU8(), getTextMotion(), (oo3) null), this.c);
    }

    @qz3(level = uz3.HIDDEN, message = "TextStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    /* JADX INFO: renamed from: copy-NOaFTUo, reason: not valid java name */
    public final /* synthetic */ s6g m4284copyNOaFTUo(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var) {
        return new s6g(new eaf(e92.m1585equalsimpl0(j, this.a.m1648getColor0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, this.a.getDrawStyle(), (oo3) null), new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, m4299getLineBreakrAG3T2k(), m4296getHyphensvmbZdU8(), getTextMotion(), (oo3) null), xgcVar);
    }

    @dza
    /* JADX INFO: renamed from: copy-Ns73l9s, reason: not valid java name */
    public final s6g m4285copyNs73l9s(@k1b qc1 qc1Var, float f2, long j, @k1b rd6 rd6Var, @k1b nd6 nd6Var, @k1b od6 od6Var, @k1b lc6 lc6Var, @k1b String str, long j2, @k1b et0 et0Var, @k1b b4g b4gVar, @k1b r19 r19Var, long j3, @k1b o1g o1gVar, @k1b dpe dpeVar, @k1b fi4 fi4Var, int i, int i2, long j4, @k1b j4g j4gVar, @k1b xgc xgcVar, @k1b kt8 kt8Var, int i3, int i4, @k1b t5g t5gVar) {
        return new s6g(new eaf(qc1Var, f2, j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var, (oo3) null), new rwb(i, i2, j4, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, i3, i4, t5gVar, (oo3) null), xgcVar);
    }

    @qz3(level = uz3.HIDDEN, message = "copy constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    /* JADX INFO: renamed from: copy-aIRg9q4, reason: not valid java name */
    public final /* synthetic */ s6g m4286copyaIRg9q4(qc1 qc1Var, float f2, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, fi4 fi4Var, a1g a1gVar, u1g u1gVar, long j4, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar) {
        return new s6g(new eaf(qc1Var, f2, j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var, (oo3) null), new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j4, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), t5gVar, (oo3) null), xgcVar);
    }

    @dza
    /* JADX INFO: renamed from: copy-p1EtxEg, reason: not valid java name */
    public final s6g m4287copyp1EtxEg(long j, long j2, @k1b rd6 rd6Var, @k1b nd6 nd6Var, @k1b od6 od6Var, @k1b lc6 lc6Var, @k1b String str, long j3, @k1b et0 et0Var, @k1b b4g b4gVar, @k1b r19 r19Var, long j4, @k1b o1g o1gVar, @k1b dpe dpeVar, @k1b fi4 fi4Var, int i, int i2, long j5, @k1b j4g j4gVar, @k1b xgc xgcVar, @k1b kt8 kt8Var, int i3, int i4, @k1b t5g t5gVar) {
        return new s6g(new eaf(e92.m1585equalsimpl0(j, this.a.m1648getColor0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var, (oo3) null), new rwb(i, i2, j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, i3, i4, t5gVar, (oo3) null), xgcVar);
    }

    @qz3(level = uz3.HIDDEN, message = "copy constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    /* JADX INFO: renamed from: copy-v2rsoow, reason: not valid java name */
    public final /* synthetic */ s6g m4288copyv2rsoow(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, fi4 fi4Var, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar) {
        return new s6g(new eaf(e92.m1585equalsimpl0(j, this.a.m1648getColor0d7_KjU()) ? this.a.getTextForegroundStyle$ui_text_release() : x3g.a.m5169from8_81llA(j), j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var, (oo3) null), new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), t5gVar, (oo3) null), xgcVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s6g)) {
            return false;
        }
        s6g s6gVar = (s6g) obj;
        return t08.areEqual(this.a, s6gVar.a) && t08.areEqual(this.b, s6gVar.b) && t08.areEqual(this.c, s6gVar.c);
    }

    public final float getAlpha() {
        return this.a.getAlpha();
    }

    /* JADX INFO: renamed from: getBackground-0d7_KjU, reason: not valid java name */
    public final long m4289getBackground0d7_KjU() {
        return this.a.m1646getBackground0d7_KjU();
    }

    @k1b
    /* JADX INFO: renamed from: getBaselineShift-5SSeXJ0, reason: not valid java name */
    public final et0 m4290getBaselineShift5SSeXJ0() {
        return this.a.m1647getBaselineShift5SSeXJ0();
    }

    @k1b
    public final qc1 getBrush() {
        return this.a.getBrush();
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m4291getColor0d7_KjU() {
        return this.a.m1648getColor0d7_KjU();
    }

    @k1b
    public final fi4 getDrawStyle() {
        return this.a.getDrawStyle();
    }

    @k1b
    public final lc6 getFontFamily() {
        return this.a.getFontFamily();
    }

    @k1b
    public final String getFontFeatureSettings() {
        return this.a.getFontFeatureSettings();
    }

    /* JADX INFO: renamed from: getFontSize-XSAIIZE, reason: not valid java name */
    public final long m4292getFontSizeXSAIIZE() {
        return this.a.m1649getFontSizeXSAIIZE();
    }

    @k1b
    /* JADX INFO: renamed from: getFontStyle-4Lr2A7w, reason: not valid java name */
    public final nd6 m4293getFontStyle4Lr2A7w() {
        return this.a.m1650getFontStyle4Lr2A7w();
    }

    @k1b
    /* JADX INFO: renamed from: getFontSynthesis-ZQGJjVo, reason: not valid java name */
    public final od6 m4294getFontSynthesisZQGJjVo() {
        return this.a.m1651getFontSynthesisZQGJjVo();
    }

    @k1b
    public final rd6 getFontWeight() {
        return this.a.getFontWeight();
    }

    @fb8(name = "getHyphens-EaSxIns")
    @k1b
    /* JADX INFO: renamed from: getHyphens-EaSxIns, reason: not valid java name */
    public final gc7 m4295getHyphensEaSxIns() {
        return gc7.m1929boximpl(m4296getHyphensvmbZdU8());
    }

    /* JADX INFO: renamed from: getHyphens-vmbZdU8, reason: not valid java name */
    public final int m4296getHyphensvmbZdU8() {
        return this.b.m4227getHyphensvmbZdU8();
    }

    /* JADX INFO: renamed from: getLetterSpacing-XSAIIZE, reason: not valid java name */
    public final long m4297getLetterSpacingXSAIIZE() {
        return this.a.m1652getLetterSpacingXSAIIZE();
    }

    @fb8(name = "getLineBreak-LgCVezo")
    @k1b
    /* JADX INFO: renamed from: getLineBreak-LgCVezo, reason: not valid java name */
    public final gt8 m4298getLineBreakLgCVezo() {
        return gt8.m2011boximpl(m4299getLineBreakrAG3T2k());
    }

    /* JADX INFO: renamed from: getLineBreak-rAG3T2k, reason: not valid java name */
    public final int m4299getLineBreakrAG3T2k() {
        return this.b.m4229getLineBreakrAG3T2k();
    }

    /* JADX INFO: renamed from: getLineHeight-XSAIIZE, reason: not valid java name */
    public final long m4300getLineHeightXSAIIZE() {
        return this.b.m4230getLineHeightXSAIIZE();
    }

    @k1b
    public final kt8 getLineHeightStyle() {
        return this.b.getLineHeightStyle();
    }

    @k1b
    public final r19 getLocaleList() {
        return this.a.getLocaleList();
    }

    @dza
    public final rwb getParagraphStyle$ui_text_release() {
        return this.b;
    }

    @k1b
    public final xgc getPlatformStyle() {
        return this.c;
    }

    @k1b
    public final dpe getShadow() {
        return this.a.getShadow();
    }

    @dza
    public final eaf getSpanStyle$ui_text_release() {
        return this.a;
    }

    @fb8(name = "getTextAlign-buA522U")
    @k1b
    /* JADX INFO: renamed from: getTextAlign-buA522U, reason: not valid java name */
    public final a1g m4301getTextAlignbuA522U() {
        return a1g.m0boximpl(m4302getTextAligne0LSkKk());
    }

    /* JADX INFO: renamed from: getTextAlign-e0LSkKk, reason: not valid java name */
    public final int m4302getTextAligne0LSkKk() {
        return this.b.m4232getTextAligne0LSkKk();
    }

    @k1b
    public final o1g getTextDecoration() {
        return this.a.getTextDecoration();
    }

    @fb8(name = "getTextDirection-mmuk1to")
    @k1b
    /* JADX INFO: renamed from: getTextDirection-mmuk1to, reason: not valid java name */
    public final u1g m4303getTextDirectionmmuk1to() {
        return u1g.m4563boximpl(m4304getTextDirections_7Xco());
    }

    /* JADX INFO: renamed from: getTextDirection-s_7X-co, reason: not valid java name */
    public final int m4304getTextDirections_7Xco() {
        return this.b.m4234getTextDirections_7Xco();
    }

    @k1b
    public final b4g getTextGeometricTransform() {
        return this.a.getTextGeometricTransform();
    }

    @k1b
    public final j4g getTextIndent() {
        return this.b.getTextIndent();
    }

    @k1b
    public final t5g getTextMotion() {
        return this.b.getTextMotion();
    }

    public final boolean hasSameDrawAffectingAttributes(@dza s6g s6gVar) {
        return this == s6gVar || this.a.hasSameNonLayoutAttributes$ui_text_release(s6gVar.a);
    }

    public final boolean hasSameLayoutAffectingAttributes(@dza s6g s6gVar) {
        return this == s6gVar || (t08.areEqual(this.b, s6gVar.b) && this.a.hasSameLayoutAffectingAttributes$ui_text_release(s6gVar.a));
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        xgc xgcVar = this.c;
        return iHashCode + (xgcVar != null ? xgcVar.hashCode() : 0);
    }

    public final int hashCodeLayoutAffectingAttributes$ui_text_release() {
        int iHashCodeLayoutAffectingAttributes$ui_text_release = ((this.a.hashCodeLayoutAffectingAttributes$ui_text_release() * 31) + this.b.hashCode()) * 31;
        xgc xgcVar = this.c;
        return iHashCodeLayoutAffectingAttributes$ui_text_release + (xgcVar != null ? xgcVar.hashCode() : 0);
    }

    @dza
    @edf
    public final s6g merge(@k1b s6g s6gVar) {
        return (s6gVar == null || t08.areEqual(s6gVar, f)) ? this : new s6g(toSpanStyle().merge(s6gVar.toSpanStyle()), toParagraphStyle().merge(s6gVar.toParagraphStyle()));
    }

    @qz3(level = uz3.HIDDEN, message = "merge that takes nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    @edf
    /* JADX INFO: renamed from: merge-Z1GrekI, reason: not valid java name */
    public final /* synthetic */ s6g m4305mergeZ1GrekI(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, fi4 fi4Var, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, xgc xgcVar, t5g t5gVar) {
        eaf eafVarM1787fastMergedSHsh3o = faf.m1787fastMergedSHsh3o(this.a, j, null, Float.NaN, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var);
        rwb rwbVarM4441fastMergej5T8yCg = swb.m4441fastMergej5T8yCg(this.b, a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), t5gVar);
        return (this.a == eafVarM1787fastMergedSHsh3o && this.b == rwbVarM4441fastMergej5T8yCg) ? this : new s6g(eafVarM1787fastMergedSHsh3o, rwbVarM4441fastMergej5T8yCg);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: merge-dA7vx0o, reason: not valid java name */
    public final s6g m4306mergedA7vx0o(long j, long j2, @k1b rd6 rd6Var, @k1b nd6 nd6Var, @k1b od6 od6Var, @k1b lc6 lc6Var, @k1b String str, long j3, @k1b et0 et0Var, @k1b b4g b4gVar, @k1b r19 r19Var, long j4, @k1b o1g o1gVar, @k1b dpe dpeVar, @k1b fi4 fi4Var, int i, int i2, long j5, @k1b j4g j4gVar, @k1b kt8 kt8Var, int i3, int i4, @k1b xgc xgcVar, @k1b t5g t5gVar) {
        eaf eafVarM1787fastMergedSHsh3o = faf.m1787fastMergedSHsh3o(this.a, j, null, Float.NaN, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var);
        rwb rwbVarM4441fastMergej5T8yCg = swb.m4441fastMergej5T8yCg(this.b, i, i2, j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, i3, i4, t5gVar);
        return (this.a == eafVarM1787fastMergedSHsh3o && this.b == rwbVarM4441fastMergej5T8yCg) ? this : new s6g(eafVarM1787fastMergedSHsh3o, rwbVarM4441fastMergej5T8yCg);
    }

    @dza
    @edf
    public final s6g plus(@dza s6g s6gVar) {
        return merge(s6gVar);
    }

    @dza
    @edf
    public final rwb toParagraphStyle() {
        return this.b;
    }

    @dza
    @edf
    public final eaf toSpanStyle() {
        return this.a;
    }

    @dza
    public String toString() {
        return "TextStyle(color=" + ((Object) e92.m1592toStringimpl(m4291getColor0d7_KjU())) + ", brush=" + getBrush() + ", alpha=" + getAlpha() + ", fontSize=" + ((Object) d7g.m1263toStringimpl(m4292getFontSizeXSAIIZE())) + ", fontWeight=" + getFontWeight() + ", fontStyle=" + m4293getFontStyle4Lr2A7w() + ", fontSynthesis=" + m4294getFontSynthesisZQGJjVo() + ", fontFamily=" + getFontFamily() + ", fontFeatureSettings=" + getFontFeatureSettings() + ", letterSpacing=" + ((Object) d7g.m1263toStringimpl(m4297getLetterSpacingXSAIIZE())) + ", baselineShift=" + m4290getBaselineShift5SSeXJ0() + ", textGeometricTransform=" + getTextGeometricTransform() + ", localeList=" + getLocaleList() + ", background=" + ((Object) e92.m1592toStringimpl(m4289getBackground0d7_KjU())) + ", textDecoration=" + getTextDecoration() + ", shadow=" + getShadow() + ", drawStyle=" + getDrawStyle() + ", textAlign=" + ((Object) a1g.m5toStringimpl(m4302getTextAligne0LSkKk())) + ", textDirection=" + ((Object) u1g.m4568toStringimpl(m4304getTextDirections_7Xco())) + ", lineHeight=" + ((Object) d7g.m1263toStringimpl(m4300getLineHeightXSAIIZE())) + ", textIndent=" + getTextIndent() + ", platformStyle=" + this.c + ", lineHeightStyle=" + getLineHeightStyle() + ", lineBreak=" + ((Object) gt8.m2022toStringimpl(m4299getLineBreakrAG3T2k())) + ", hyphens=" + ((Object) gc7.m1934toStringimpl(m4296getHyphensvmbZdU8())) + ", textMotion=" + getTextMotion() + ')';
    }

    @qz3(level = uz3.HIDDEN, message = "TextStyle constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, fi4 fi4Var, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar, oo3 oo3Var) {
        this(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, fi4Var, a1gVar, u1gVar, j5, j4gVar, xgcVar, kt8Var, gt8Var, gc7Var, t5gVar);
    }

    @dza
    @edf
    public final s6g plus(@dza rwb rwbVar) {
        return merge(rwbVar);
    }

    @qz3(level = uz3.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructor.")
    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, oo3 oo3Var) {
        this(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, a1gVar, u1gVar, j5, j4gVar);
    }

    @dza
    @edf
    public final s6g plus(@dza eaf eafVar) {
        return merge(eafVar);
    }

    @qz3(level = uz3.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructor.")
    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, oo3 oo3Var) {
        this(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, a1gVar, u1gVar, j5, j4gVar, xgcVar, kt8Var);
    }

    @qz3(level = uz3.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like TextMotion are deprecated. Please use the new stable constructor.")
    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, oo3 oo3Var) {
        this(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, a1gVar, u1gVar, j5, j4gVar, xgcVar, kt8Var, gt8Var, gc7Var);
    }

    public /* synthetic */ s6g(qc1 qc1Var, float f2, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, fi4 fi4Var, int i, int i2, long j4, j4g j4gVar, xgc xgcVar, kt8 kt8Var, int i3, int i4, t5g t5gVar, oo3 oo3Var) {
        this(qc1Var, f2, j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, fi4Var, i, i2, j4, j4gVar, xgcVar, kt8Var, i3, i4, t5gVar);
    }

    @dza
    @edf
    public final s6g merge(@dza eaf eafVar) {
        return new s6g(toSpanStyle().merge(eafVar), toParagraphStyle());
    }

    @qz3(level = uz3.HIDDEN, message = "TextStyle constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public /* synthetic */ s6g(qc1 qc1Var, float f2, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, fi4 fi4Var, a1g a1gVar, u1g u1gVar, long j4, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar, oo3 oo3Var) {
        this(qc1Var, f2, j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, fi4Var, a1gVar, u1gVar, j4, j4gVar, xgcVar, kt8Var, gt8Var, gc7Var, t5gVar);
    }

    public s6g(@dza eaf eafVar, @dza rwb rwbVar, @k1b xgc xgcVar) {
        this.a = eafVar;
        this.b = rwbVar;
        this.c = xgcVar;
    }

    @dza
    @edf
    public final s6g merge(@dza rwb rwbVar) {
        return new s6g(toSpanStyle(), toParagraphStyle().merge(rwbVar));
    }

    public /* synthetic */ s6g(eaf eafVar, rwb rwbVar, xgc xgcVar, int i, oo3 oo3Var) {
        this(eafVar, rwbVar, (i & 4) != 0 ? null : xgcVar);
    }

    public s6g(@dza eaf eafVar, @dza rwb rwbVar) {
        this(eafVar, rwbVar, t6g.createPlatformTextStyleInternal(eafVar.getPlatformStyle(), rwbVar.getPlatformStyle()));
    }

    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 4) != 0 ? null : rd6Var, (i & 8) != 0 ? null : nd6Var, (i & 16) != 0 ? null : od6Var, (i & 32) != 0 ? null : lc6Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j3, (i & 256) != 0 ? null : et0Var, (i & 512) != 0 ? null : b4gVar, (i & 1024) != 0 ? null : r19Var, (i & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j4, (i & 4096) != 0 ? null : o1gVar, (i & 8192) != 0 ? null : dpeVar, (i & 16384) != 0 ? null : a1gVar, (i & 32768) != 0 ? null : u1gVar, (i & 65536) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j5, (i & 131072) != 0 ? null : j4gVar, null);
    }

    private s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar) {
        eaf eafVar = new eaf(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, (ogc) null, (fi4) null, (oo3) null);
        this(eafVar, new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j5, j4gVar, (kgc) null, (kt8) null, gt8.b.m2031getUnspecifiedrAG3T2k(), gc7.b.m1938getUnspecifiedvmbZdU8(), (t5g) null, (oo3) null), null);
    }

    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 4) != 0 ? null : rd6Var, (i & 8) != 0 ? null : nd6Var, (i & 16) != 0 ? null : od6Var, (i & 32) != 0 ? null : lc6Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j3, (i & 256) != 0 ? null : et0Var, (i & 512) != 0 ? null : b4gVar, (i & 1024) != 0 ? null : r19Var, (i & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j4, (i & 4096) != 0 ? null : o1gVar, (i & 8192) != 0 ? null : dpeVar, (i & 16384) != 0 ? null : a1gVar, (i & 32768) != 0 ? null : u1gVar, (i & 65536) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j5, (i & 131072) != 0 ? null : j4gVar, (i & 262144) != 0 ? null : xgcVar, (i & 524288) != 0 ? null : kt8Var, null);
    }

    private s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var) {
        this(new eaf(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, (fi4) null, (oo3) null), new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, gt8.b.m2031getUnspecifiedrAG3T2k(), gc7.b.m1938getUnspecifiedvmbZdU8(), (t5g) null, (oo3) null), xgcVar);
    }

    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 4) != 0 ? null : rd6Var, (i & 8) != 0 ? null : nd6Var, (i & 16) != 0 ? null : od6Var, (i & 32) != 0 ? null : lc6Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j3, (i & 256) != 0 ? null : et0Var, (i & 512) != 0 ? null : b4gVar, (i & 1024) != 0 ? null : r19Var, (i & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j4, (i & 4096) != 0 ? null : o1gVar, (i & 8192) != 0 ? null : dpeVar, (i & 16384) != 0 ? null : a1gVar, (i & 32768) != 0 ? null : u1gVar, (i & 65536) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j5, (i & 131072) != 0 ? null : j4gVar, (i & 262144) != 0 ? null : xgcVar, (i & 524288) != 0 ? null : kt8Var, (i & 1048576) != 0 ? null : gt8Var, (i & 2097152) != 0 ? null : gc7Var, null);
    }

    private s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var) {
        this(new eaf(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, (fi4) null, 32768, (oo3) null), new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), (t5g) null, 256, (oo3) null), xgcVar);
    }

    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, fi4 fi4Var, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 4) != 0 ? null : rd6Var, (i & 8) != 0 ? null : nd6Var, (i & 16) != 0 ? null : od6Var, (i & 32) != 0 ? null : lc6Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j3, (i & 256) != 0 ? null : et0Var, (i & 512) != 0 ? null : b4gVar, (i & 1024) != 0 ? null : r19Var, (i & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j4, (i & 4096) != 0 ? null : o1gVar, (i & 8192) != 0 ? null : dpeVar, (i & 16384) != 0 ? null : fi4Var, (i & 32768) != 0 ? null : a1gVar, (i & 65536) != 0 ? null : u1gVar, (i & 131072) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j5, (i & 262144) != 0 ? null : j4gVar, (i & 524288) != 0 ? null : xgcVar, (i & 1048576) != 0 ? null : kt8Var, (i & 2097152) != 0 ? null : gt8Var, (i & 4194304) != 0 ? null : gc7Var, (i & 8388608) != 0 ? null : t5gVar, (oo3) null);
    }

    private s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, fi4 fi4Var, a1g a1gVar, u1g u1gVar, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar) {
        this(new eaf(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var, (oo3) null), new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), t5gVar, (oo3) null), xgcVar);
    }

    public /* synthetic */ s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, fi4 fi4Var, int i, int i2, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, int i3, int i4, t5g t5gVar, int i5, oo3 oo3Var) {
        this((i5 & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i5 & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i5 & 4) != 0 ? null : rd6Var, (i5 & 8) != 0 ? null : nd6Var, (i5 & 16) != 0 ? null : od6Var, (i5 & 32) != 0 ? null : lc6Var, (i5 & 64) != 0 ? null : str, (i5 & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j3, (i5 & 256) != 0 ? null : et0Var, (i5 & 512) != 0 ? null : b4gVar, (i5 & 1024) != 0 ? null : r19Var, (i5 & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j4, (i5 & 4096) != 0 ? null : o1gVar, (i5 & 8192) != 0 ? null : dpeVar, (i5 & 16384) != 0 ? null : fi4Var, (i5 & 32768) != 0 ? a1g.b.m13getUnspecifiede0LSkKk() : i, (i5 & 65536) != 0 ? u1g.b.m4575getUnspecifieds_7Xco() : i2, (i5 & 131072) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j5, (i5 & 262144) != 0 ? null : j4gVar, (i5 & 524288) != 0 ? null : xgcVar, (i5 & 1048576) != 0 ? null : kt8Var, (i5 & 2097152) != 0 ? gt8.b.m2031getUnspecifiedrAG3T2k() : i3, (i5 & 4194304) != 0 ? gc7.b.m1938getUnspecifiedvmbZdU8() : i4, (i5 & 8388608) != 0 ? null : t5gVar, (oo3) null);
    }

    private s6g(long j, long j2, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j3, et0 et0Var, b4g b4gVar, r19 r19Var, long j4, o1g o1gVar, dpe dpeVar, fi4 fi4Var, int i, int i2, long j5, j4g j4gVar, xgc xgcVar, kt8 kt8Var, int i3, int i4, t5g t5gVar) {
        this(new eaf(j, j2, rd6Var, nd6Var, od6Var, lc6Var, str, j3, et0Var, b4gVar, r19Var, j4, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var, (oo3) null), new rwb(i, i2, j5, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, i3, i4, t5gVar, (oo3) null), xgcVar);
    }

    public /* synthetic */ s6g(qc1 qc1Var, float f2, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, fi4 fi4Var, int i, int i2, long j4, j4g j4gVar, xgc xgcVar, kt8 kt8Var, int i3, int i4, t5g t5gVar, int i5, oo3 oo3Var) {
        this(qc1Var, (i5 & 2) != 0 ? Float.NaN : f2, (i5 & 4) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j, (i5 & 8) != 0 ? null : rd6Var, (i5 & 16) != 0 ? null : nd6Var, (i5 & 32) != 0 ? null : od6Var, (i5 & 64) != 0 ? null : lc6Var, (i5 & 128) != 0 ? null : str, (i5 & 256) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i5 & 512) != 0 ? null : et0Var, (i5 & 1024) != 0 ? null : b4gVar, (i5 & 2048) != 0 ? null : r19Var, (i5 & 4096) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j3, (i5 & 8192) != 0 ? null : o1gVar, (i5 & 16384) != 0 ? null : dpeVar, (32768 & i5) != 0 ? null : fi4Var, (65536 & i5) != 0 ? a1g.b.m13getUnspecifiede0LSkKk() : i, (131072 & i5) != 0 ? u1g.b.m4575getUnspecifieds_7Xco() : i2, (262144 & i5) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j4, (524288 & i5) != 0 ? null : j4gVar, (1048576 & i5) != 0 ? null : xgcVar, (2097152 & i5) != 0 ? null : kt8Var, (4194304 & i5) != 0 ? gt8.b.m2031getUnspecifiedrAG3T2k() : i3, (8388608 & i5) != 0 ? gc7.b.m1938getUnspecifiedvmbZdU8() : i4, (i5 & 16777216) != 0 ? null : t5gVar, (oo3) null);
    }

    private s6g(qc1 qc1Var, float f2, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, fi4 fi4Var, int i, int i2, long j4, j4g j4gVar, xgc xgcVar, kt8 kt8Var, int i3, int i4, t5g t5gVar) {
        this(new eaf(qc1Var, f2, j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var, (oo3) null), new rwb(i, i2, j4, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, i3, i4, t5gVar, (oo3) null), xgcVar);
    }

    public /* synthetic */ s6g(qc1 qc1Var, float f2, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, fi4 fi4Var, a1g a1gVar, u1g u1gVar, long j4, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar, int i, oo3 oo3Var) {
        this(qc1Var, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j, (i & 8) != 0 ? null : rd6Var, (i & 16) != 0 ? null : nd6Var, (i & 32) != 0 ? null : od6Var, (i & 64) != 0 ? null : lc6Var, (i & 128) != 0 ? null : str, (i & 256) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 512) != 0 ? null : et0Var, (i & 1024) != 0 ? null : b4gVar, (i & 2048) != 0 ? null : r19Var, (i & 4096) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j3, (i & 8192) != 0 ? null : o1gVar, (i & 16384) != 0 ? null : dpeVar, (32768 & i) != 0 ? null : fi4Var, (65536 & i) != 0 ? null : a1gVar, (131072 & i) != 0 ? null : u1gVar, (262144 & i) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j4, (524288 & i) != 0 ? null : j4gVar, (1048576 & i) != 0 ? null : xgcVar, (2097152 & i) != 0 ? null : kt8Var, (4194304 & i) != 0 ? null : gt8Var, (8388608 & i) != 0 ? null : gc7Var, (i & 16777216) != 0 ? null : t5gVar, (oo3) null);
    }

    private s6g(qc1 qc1Var, float f2, long j, rd6 rd6Var, nd6 nd6Var, od6 od6Var, lc6 lc6Var, String str, long j2, et0 et0Var, b4g b4gVar, r19 r19Var, long j3, o1g o1gVar, dpe dpeVar, fi4 fi4Var, a1g a1gVar, u1g u1gVar, long j4, j4g j4gVar, xgc xgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar) {
        this(new eaf(qc1Var, f2, j, rd6Var, nd6Var, od6Var, lc6Var, str, j2, et0Var, b4gVar, r19Var, j3, o1gVar, dpeVar, xgcVar != null ? xgcVar.getSpanStyle() : null, fi4Var, (oo3) null), new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j4, j4gVar, xgcVar != null ? xgcVar.getParagraphStyle() : null, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), t5gVar, (oo3) null), xgcVar);
    }
}
