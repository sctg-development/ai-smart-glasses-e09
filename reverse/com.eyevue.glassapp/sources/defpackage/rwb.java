package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class rwb {
    public static final int j = 0;
    public final int a;
    public final int b;
    public final long c;

    @k1b
    public final j4g d;

    @k1b
    public final kgc e;

    @k1b
    public final kt8 f;
    public final int g;
    public final int h;

    @k1b
    public final t5g i;

    public /* synthetic */ rwb(int i, int i2, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, int i3, int i4, t5g t5gVar, oo3 oo3Var) {
        this(i, i2, j2, j4gVar, kgcVar, kt8Var, i3, i4, t5gVar);
    }

    /* JADX INFO: renamed from: copy-Elsmlbk$default, reason: not valid java name */
    public static /* synthetic */ rwb m4212copyElsmlbk$default(rwb rwbVar, a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, int i, Object obj) {
        if ((i & 1) != 0) {
            a1gVar = a1g.m0boximpl(rwbVar.a);
        }
        if ((i & 2) != 0) {
            u1gVar = u1g.m4563boximpl(rwbVar.b);
        }
        u1g u1gVar2 = u1gVar;
        if ((i & 4) != 0) {
            j2 = rwbVar.c;
        }
        long j3 = j2;
        if ((i & 8) != 0) {
            j4gVar = rwbVar.d;
        }
        return rwbVar.m4221copyElsmlbk(a1gVar, u1gVar2, j3, j4gVar);
    }

    /* JADX INFO: renamed from: copy-xPh5V4g$default, reason: not valid java name */
    public static /* synthetic */ rwb m4215copyxPh5V4g$default(rwb rwbVar, a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, int i, Object obj) {
        if ((i & 1) != 0) {
            a1gVar = a1g.m0boximpl(rwbVar.a);
        }
        if ((i & 2) != 0) {
            u1gVar = u1g.m4563boximpl(rwbVar.b);
        }
        u1g u1gVar2 = u1gVar;
        if ((i & 4) != 0) {
            j2 = rwbVar.c;
        }
        long j3 = j2;
        if ((i & 8) != 0) {
            j4gVar = rwbVar.d;
        }
        j4g j4gVar2 = j4gVar;
        if ((i & 16) != 0) {
            kgcVar = rwbVar.e;
        }
        kgc kgcVar2 = kgcVar;
        if ((i & 32) != 0) {
            kt8Var = rwbVar.f;
        }
        return rwbVar.m4224copyxPh5V4g(a1gVar, u1gVar2, j3, j4gVar2, kgcVar2, kt8Var);
    }

    @qz3(level = uz3.WARNING, message = "Kept for backwards compatibility.")
    /* JADX INFO: renamed from: getHyphens-EaSxIns$annotations, reason: not valid java name */
    public static /* synthetic */ void m4217getHyphensEaSxIns$annotations() {
    }

    @qz3(level = uz3.WARNING, message = "Kept for backwards compatibility.")
    /* JADX INFO: renamed from: getLineBreak-LgCVezo$annotations, reason: not valid java name */
    public static /* synthetic */ void m4218getLineBreakLgCVezo$annotations() {
    }

    @qz3(level = uz3.WARNING, message = "Kept for backwards compatibility.")
    /* JADX INFO: renamed from: getTextAlign-buA522U$annotations, reason: not valid java name */
    public static /* synthetic */ void m4219getTextAlignbuA522U$annotations() {
    }

    @qz3(level = uz3.WARNING, message = "Kept for backwards compatibility.")
    /* JADX INFO: renamed from: getTextDirection-mmuk1to$annotations, reason: not valid java name */
    public static /* synthetic */ void m4220getTextDirectionmmuk1to$annotations() {
    }

    public static /* synthetic */ rwb merge$default(rwb rwbVar, rwb rwbVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            rwbVar2 = null;
        }
        return rwbVar.merge(rwbVar2);
    }

    @qz3(level = uz3.HIDDEN, message = "ParagraphStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    /* JADX INFO: renamed from: copy-Elsmlbk, reason: not valid java name */
    public final /* synthetic */ rwb m4221copyElsmlbk(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar) {
        return new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j2, j4gVar, this.e, this.f, this.g, this.h, this.i, (oo3) null);
    }

    @qz3(level = uz3.HIDDEN, message = "ParagraphStyle copy constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    /* JADX INFO: renamed from: copy-NH1kkwU, reason: not valid java name */
    public final /* synthetic */ rwb m4222copyNH1kkwU(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar) {
        return new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j2, j4gVar, kgcVar, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), t5gVar, (oo3) null);
    }

    @qz3(level = uz3.HIDDEN, message = "ParagraphStyle copy constructors that do not take new stable parameters like LineBreak, Hyphens, TextMotion are deprecated. Please use the new stable copy constructor.")
    /* JADX INFO: renamed from: copy-ciSxzs0, reason: not valid java name */
    public final /* synthetic */ rwb m4223copyciSxzs0(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var) {
        return new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j2, j4gVar, kgcVar, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), this.i, (oo3) null);
    }

    @qz3(level = uz3.HIDDEN, message = "ParagraphStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    /* JADX INFO: renamed from: copy-xPh5V4g, reason: not valid java name */
    public final /* synthetic */ rwb m4224copyxPh5V4g(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var) {
        return new rwb(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j2, j4gVar, kgcVar, kt8Var, this.g, this.h, this.i, (oo3) null);
    }

    @dza
    /* JADX INFO: renamed from: copy-ykzQM6k, reason: not valid java name */
    public final rwb m4225copyykzQM6k(int i, int i2, long j2, @k1b j4g j4gVar, @k1b kgc kgcVar, @k1b kt8 kt8Var, int i3, int i4, @k1b t5g t5gVar) {
        return new rwb(i, i2, j2, j4gVar, kgcVar, kt8Var, i3, i4, t5gVar, (oo3) null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rwb)) {
            return false;
        }
        rwb rwbVar = (rwb) obj;
        return a1g.m3equalsimpl0(this.a, rwbVar.a) && u1g.m4566equalsimpl0(this.b, rwbVar.b) && d7g.m1253equalsimpl0(this.c, rwbVar.c) && t08.areEqual(this.d, rwbVar.d) && t08.areEqual(this.e, rwbVar.e) && t08.areEqual(this.f, rwbVar.f) && gt8.m2017equalsimpl0(this.g, rwbVar.g) && gc7.m1932equalsimpl0(this.h, rwbVar.h) && t08.areEqual(this.i, rwbVar.i);
    }

    @fb8(name = "getHyphens-EaSxIns")
    @k1b
    /* JADX INFO: renamed from: getHyphens-EaSxIns, reason: not valid java name */
    public final gc7 m4226getHyphensEaSxIns() {
        return gc7.m1929boximpl(this.h);
    }

    /* JADX INFO: renamed from: getHyphens-vmbZdU8, reason: not valid java name */
    public final int m4227getHyphensvmbZdU8() {
        return this.h;
    }

    @fb8(name = "getLineBreak-LgCVezo")
    @k1b
    /* JADX INFO: renamed from: getLineBreak-LgCVezo, reason: not valid java name */
    public final gt8 m4228getLineBreakLgCVezo() {
        return gt8.m2011boximpl(this.g);
    }

    /* JADX INFO: renamed from: getLineBreak-rAG3T2k, reason: not valid java name */
    public final int m4229getLineBreakrAG3T2k() {
        return this.g;
    }

    /* JADX INFO: renamed from: getLineHeight-XSAIIZE, reason: not valid java name */
    public final long m4230getLineHeightXSAIIZE() {
        return this.c;
    }

    @k1b
    public final kt8 getLineHeightStyle() {
        return this.f;
    }

    @k1b
    public final kgc getPlatformStyle() {
        return this.e;
    }

    @fb8(name = "getTextAlign-buA522U")
    @k1b
    /* JADX INFO: renamed from: getTextAlign-buA522U, reason: not valid java name */
    public final a1g m4231getTextAlignbuA522U() {
        return a1g.m0boximpl(this.a);
    }

    /* JADX INFO: renamed from: getTextAlign-e0LSkKk, reason: not valid java name */
    public final int m4232getTextAligne0LSkKk() {
        return this.a;
    }

    @fb8(name = "getTextDirection-mmuk1to")
    @k1b
    /* JADX INFO: renamed from: getTextDirection-mmuk1to, reason: not valid java name */
    public final u1g m4233getTextDirectionmmuk1to() {
        return u1g.m4563boximpl(this.b);
    }

    /* JADX INFO: renamed from: getTextDirection-s_7X-co, reason: not valid java name */
    public final int m4234getTextDirections_7Xco() {
        return this.b;
    }

    @k1b
    public final j4g getTextIndent() {
        return this.d;
    }

    @k1b
    public final t5g getTextMotion() {
        return this.i;
    }

    public int hashCode() {
        int iM4hashCodeimpl = ((((a1g.m4hashCodeimpl(this.a) * 31) + u1g.m4567hashCodeimpl(this.b)) * 31) + d7g.m1257hashCodeimpl(this.c)) * 31;
        j4g j4gVar = this.d;
        int iHashCode = (iM4hashCodeimpl + (j4gVar != null ? j4gVar.hashCode() : 0)) * 31;
        kgc kgcVar = this.e;
        int iHashCode2 = (iHashCode + (kgcVar != null ? kgcVar.hashCode() : 0)) * 31;
        kt8 kt8Var = this.f;
        int iHashCode3 = (((((iHashCode2 + (kt8Var != null ? kt8Var.hashCode() : 0)) * 31) + gt8.m2021hashCodeimpl(this.g)) * 31) + gc7.m1933hashCodeimpl(this.h)) * 31;
        t5g t5gVar = this.i;
        return iHashCode3 + (t5gVar != null ? t5gVar.hashCode() : 0);
    }

    @dza
    @edf
    public final rwb merge(@k1b rwb rwbVar) {
        return rwbVar == null ? this : swb.m4441fastMergej5T8yCg(this, rwbVar.a, rwbVar.b, rwbVar.c, rwbVar.d, rwbVar.e, rwbVar.f, rwbVar.g, rwbVar.h, rwbVar.i);
    }

    @dza
    @edf
    public final rwb plus(@dza rwb rwbVar) {
        return merge(rwbVar);
    }

    @dza
    public String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) a1g.m5toStringimpl(this.a)) + ", textDirection=" + ((Object) u1g.m4568toStringimpl(this.b)) + ", lineHeight=" + ((Object) d7g.m1263toStringimpl(this.c)) + ", textIndent=" + this.d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f + ", lineBreak=" + ((Object) gt8.m2022toStringimpl(this.g)) + ", hyphens=" + ((Object) gc7.m1934toStringimpl(this.h)) + ", textMotion=" + this.i + ')';
    }

    @qz3(level = uz3.HIDDEN, message = "ParagraphStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructor.")
    public /* synthetic */ rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, oo3 oo3Var) {
        this(a1gVar, u1gVar, j2, j4gVar);
    }

    @qz3(level = uz3.HIDDEN, message = "ParagraphStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructors.")
    public /* synthetic */ rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, oo3 oo3Var) {
        this(a1gVar, u1gVar, j2, j4gVar, kgcVar, kt8Var);
    }

    @qz3(level = uz3.HIDDEN, message = "ParagraphStyle constructors that do not take new stable parameters like LineBreak, Hyphens, TextMotion are deprecated. Please use the new stable constructors.")
    public /* synthetic */ rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, oo3 oo3Var) {
        this(a1gVar, u1gVar, j2, j4gVar, kgcVar, kt8Var, gt8Var, gc7Var);
    }

    @qz3(level = uz3.HIDDEN, message = "ParagraphStyle constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public /* synthetic */ rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar, oo3 oo3Var) {
        this(a1gVar, u1gVar, j2, j4gVar, kgcVar, kt8Var, gt8Var, gc7Var, t5gVar);
    }

    private rwb(int i, int i2, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, int i3, int i4, t5g t5gVar) {
        this.a = i;
        this.b = i2;
        this.c = j2;
        this.d = j4gVar;
        this.e = kgcVar;
        this.f = kt8Var;
        this.g = i3;
        this.h = i4;
        this.i = t5gVar;
        if (d7g.m1253equalsimpl0(j2, d7g.b.m1267getUnspecifiedXSAIIZE()) || d7g.m1256getValueimpl(j2) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + d7g.m1256getValueimpl(j2) + ')').toString());
    }

    public /* synthetic */ rwb(int i, int i2, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, int i3, int i4, t5g t5gVar, int i5, oo3 oo3Var) {
        this((i5 & 1) != 0 ? a1g.b.m13getUnspecifiede0LSkKk() : i, (i5 & 2) != 0 ? u1g.b.m4575getUnspecifieds_7Xco() : i2, (i5 & 4) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i5 & 8) != 0 ? null : j4gVar, (i5 & 16) != 0 ? null : kgcVar, (i5 & 32) != 0 ? null : kt8Var, (i5 & 64) != 0 ? gt8.b.m2031getUnspecifiedrAG3T2k() : i3, (i5 & 128) != 0 ? gc7.b.m1938getUnspecifiedvmbZdU8() : i4, (i5 & 256) == 0 ? t5gVar : null, (oo3) null);
    }

    public /* synthetic */ rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : a1gVar, (i & 2) != 0 ? null : u1gVar, (i & 4) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 8) != 0 ? null : j4gVar, (i & 16) != 0 ? null : kgcVar, (i & 32) != 0 ? null : kt8Var, (i & 64) != 0 ? null : gt8Var, (i & 128) != 0 ? null : gc7Var, (i & 256) == 0 ? t5gVar : null, (oo3) null);
    }

    private rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, t5g t5gVar) {
        this(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j2, j4gVar, kgcVar, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), t5gVar, (oo3) null);
    }

    public /* synthetic */ rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : a1gVar, (i & 2) != 0 ? null : u1gVar, (i & 4) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 8) != 0 ? null : j4gVar, null);
    }

    private rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar) {
        this(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j2, j4gVar, (kgc) null, (kt8) null, gt8.b.m2031getUnspecifiedrAG3T2k(), gc7.b.m1938getUnspecifiedvmbZdU8(), (t5g) null, (oo3) null);
    }

    public /* synthetic */ rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : a1gVar, (i & 2) != 0 ? null : u1gVar, (i & 4) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 8) != 0 ? null : j4gVar, (i & 16) != 0 ? null : kgcVar, (i & 32) == 0 ? kt8Var : null, null);
    }

    private rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var) {
        this(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j2, j4gVar, kgcVar, kt8Var, gt8.b.m2031getUnspecifiedrAG3T2k(), gc7.b.m1938getUnspecifiedvmbZdU8(), (t5g) null, (oo3) null);
    }

    public /* synthetic */ rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : a1gVar, (i & 2) != 0 ? null : u1gVar, (i & 4) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : j2, (i & 8) != 0 ? null : j4gVar, (i & 16) != 0 ? null : kgcVar, (i & 32) != 0 ? null : kt8Var, (i & 64) != 0 ? null : gt8Var, (i & 128) == 0 ? gc7Var : null, (oo3) null);
    }

    private rwb(a1g a1gVar, u1g u1gVar, long j2, j4g j4gVar, kgc kgcVar, kt8 kt8Var, gt8 gt8Var, gc7 gc7Var) {
        this(a1gVar != null ? a1gVar.m6unboximpl() : a1g.b.m13getUnspecifiede0LSkKk(), u1gVar != null ? u1gVar.m4569unboximpl() : u1g.b.m4575getUnspecifieds_7Xco(), j2, j4gVar, kgcVar, kt8Var, gt8Var != null ? gt8Var.m2023unboximpl() : gt8.b.m2031getUnspecifiedrAG3T2k(), gc7Var != null ? gc7Var.m1935unboximpl() : gc7.b.m1938getUnspecifiedvmbZdU8(), (t5g) null, (oo3) null);
    }
}
