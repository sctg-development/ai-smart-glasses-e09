package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class c5g {
    public static final int l = 8;

    @dza
    public final iz a;

    @dza
    public final s6g b;

    @dza
    public final List<iz.c<efc>> c;
    public final int d;
    public final boolean e;
    public final int f;

    @dza
    public final cz3 g;

    @dza
    public final ti8 h;

    @dza
    public final lc6.b i;
    public final long j;

    @k1b
    public fc6.b k;

    @qz3(message = "Font.ResourceLoader is replaced with FontFamily.Resolver", replaceWith = @bkd(expression = "TextLayoutInput(text, style, placeholders, maxLines, softWrap, overflow, density, layoutDirection, fontFamilyResolver, constraints", imports = {}))
    public /* synthetic */ c5g(iz izVar, s6g s6gVar, List list, int i, boolean z, int i2, cz3 cz3Var, ti8 ti8Var, fc6.b bVar, long j, oo3 oo3Var) {
        this(izVar, s6gVar, (List<iz.c<efc>>) list, i, z, i2, cz3Var, ti8Var, bVar, j);
    }

    @qz3(message = "Replaced with FontFamily.Resolver", replaceWith = @bkd(expression = "fontFamilyResolver", imports = {}))
    public static /* synthetic */ void getResourceLoader$annotations() {
    }

    @qz3(message = "Font.ResourceLoader is deprecated", replaceWith = @bkd(expression = "TextLayoutInput(text, style, placeholders, maxLines, softWrap, overFlow, density, layoutDirection, fontFamilyResolver, constraints)", imports = {}))
    @dza
    /* JADX INFO: renamed from: copy-hu-1Yfo, reason: not valid java name */
    public final c5g m996copyhu1Yfo(@dza iz izVar, @dza s6g s6gVar, @dza List<iz.c<efc>> list, int i, boolean z, int i2, @dza cz3 cz3Var, @dza ti8 ti8Var, @dza fc6.b bVar, long j) {
        return new c5g(izVar, s6gVar, list, i, z, i2, cz3Var, ti8Var, bVar, this.i, j);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c5g)) {
            return false;
        }
        c5g c5gVar = (c5g) obj;
        return t08.areEqual(this.a, c5gVar.a) && t08.areEqual(this.b, c5gVar.b) && t08.areEqual(this.c, c5gVar.c) && this.d == c5gVar.d && this.e == c5gVar.e && w5g.m5003equalsimpl0(this.f, c5gVar.f) && t08.areEqual(this.g, c5gVar.g) && this.h == c5gVar.h && t08.areEqual(this.i, c5gVar.i) && ku2.m2955equalsimpl0(this.j, c5gVar.j);
    }

    /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
    public final long m997getConstraintsmsEJaDk() {
        return this.j;
    }

    @dza
    public final cz3 getDensity() {
        return this.g;
    }

    @dza
    public final lc6.b getFontFamilyResolver() {
        return this.i;
    }

    @dza
    public final ti8 getLayoutDirection() {
        return this.h;
    }

    public final int getMaxLines() {
        return this.d;
    }

    /* JADX INFO: renamed from: getOverflow-gIe3tQ8, reason: not valid java name */
    public final int m998getOverflowgIe3tQ8() {
        return this.f;
    }

    @dza
    public final List<iz.c<efc>> getPlaceholders() {
        return this.c;
    }

    @dza
    public final fc6.b getResourceLoader() {
        fc6.b bVar = this.k;
        return bVar == null ? rz3.b.from(this.i) : bVar;
    }

    public final boolean getSoftWrap() {
        return this.e;
    }

    @dza
    public final s6g getStyle() {
        return this.b;
    }

    @dza
    public final iz getText() {
        return this.a;
    }

    public int hashCode() {
        return (((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + Boolean.hashCode(this.e)) * 31) + w5g.m5004hashCodeimpl(this.f)) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + ku2.m2965hashCodeimpl(this.j);
    }

    @dza
    public String toString() {
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + ((Object) w5g.m5005toStringimpl(this.f)) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + ((Object) ku2.m2967toStringimpl(this.j)) + ')';
    }

    public /* synthetic */ c5g(iz izVar, s6g s6gVar, List list, int i, boolean z, int i2, cz3 cz3Var, ti8 ti8Var, lc6.b bVar, long j, oo3 oo3Var) {
        this(izVar, s6gVar, (List<iz.c<efc>>) list, i, z, i2, cz3Var, ti8Var, bVar, j);
    }

    private c5g(iz izVar, s6g s6gVar, List<iz.c<efc>> list, int i, boolean z, int i2, cz3 cz3Var, ti8 ti8Var, fc6.b bVar, lc6.b bVar2, long j) {
        this.a = izVar;
        this.b = s6gVar;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = cz3Var;
        this.h = ti8Var;
        this.i = bVar2;
        this.j = j;
        this.k = bVar;
    }

    private c5g(iz izVar, s6g s6gVar, List<iz.c<efc>> list, int i, boolean z, int i2, cz3 cz3Var, ti8 ti8Var, fc6.b bVar, long j) {
        this(izVar, s6gVar, list, i, z, i2, cz3Var, ti8Var, bVar, dx3.createFontFamilyResolver(bVar), j);
    }

    private c5g(iz izVar, s6g s6gVar, List<iz.c<efc>> list, int i, boolean z, int i2, cz3 cz3Var, ti8 ti8Var, lc6.b bVar, long j) {
        this(izVar, s6gVar, list, i, z, i2, cz3Var, ti8Var, (fc6.b) null, bVar, j);
    }
}
