package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
@wv1
public class r7e {
    public int A;
    public int B;
    public int C;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public r7e() {
    }

    public static r7e dark(int i) {
        return darkFromCorePalette(g03.of(i));
    }

    public static r7e darkContent(int i) {
        return darkFromCorePalette(g03.contentOf(i));
    }

    private static r7e darkFromCorePalette(g03 g03Var) {
        return new r7e().withPrimary(g03Var.a.tone(80)).withOnPrimary(g03Var.a.tone(20)).withPrimaryContainer(g03Var.a.tone(30)).withOnPrimaryContainer(g03Var.a.tone(90)).withSecondary(g03Var.b.tone(80)).withOnSecondary(g03Var.b.tone(20)).withSecondaryContainer(g03Var.b.tone(30)).withOnSecondaryContainer(g03Var.b.tone(90)).withTertiary(g03Var.c.tone(80)).withOnTertiary(g03Var.c.tone(20)).withTertiaryContainer(g03Var.c.tone(30)).withOnTertiaryContainer(g03Var.c.tone(90)).withError(g03Var.f.tone(80)).withOnError(g03Var.f.tone(20)).withErrorContainer(g03Var.f.tone(30)).withOnErrorContainer(g03Var.f.tone(80)).withBackground(g03Var.d.tone(10)).withOnBackground(g03Var.d.tone(90)).withSurface(g03Var.d.tone(10)).withOnSurface(g03Var.d.tone(90)).withSurfaceVariant(g03Var.e.tone(30)).withOnSurfaceVariant(g03Var.e.tone(80)).withOutline(g03Var.e.tone(60)).withOutlineVariant(g03Var.e.tone(30)).withShadow(g03Var.d.tone(0)).withScrim(g03Var.d.tone(0)).withInverseSurface(g03Var.d.tone(90)).withInverseOnSurface(g03Var.d.tone(20)).withInversePrimary(g03Var.a.tone(40));
    }

    public static r7e light(int i) {
        return lightFromCorePalette(g03.of(i));
    }

    public static r7e lightContent(int i) {
        return lightFromCorePalette(g03.contentOf(i));
    }

    private static r7e lightFromCorePalette(g03 g03Var) {
        return new r7e().withPrimary(g03Var.a.tone(40)).withOnPrimary(g03Var.a.tone(100)).withPrimaryContainer(g03Var.a.tone(90)).withOnPrimaryContainer(g03Var.a.tone(10)).withSecondary(g03Var.b.tone(40)).withOnSecondary(g03Var.b.tone(100)).withSecondaryContainer(g03Var.b.tone(90)).withOnSecondaryContainer(g03Var.b.tone(10)).withTertiary(g03Var.c.tone(40)).withOnTertiary(g03Var.c.tone(100)).withTertiaryContainer(g03Var.c.tone(90)).withOnTertiaryContainer(g03Var.c.tone(10)).withError(g03Var.f.tone(40)).withOnError(g03Var.f.tone(100)).withErrorContainer(g03Var.f.tone(90)).withOnErrorContainer(g03Var.f.tone(10)).withBackground(g03Var.d.tone(99)).withOnBackground(g03Var.d.tone(10)).withSurface(g03Var.d.tone(99)).withOnSurface(g03Var.d.tone(10)).withSurfaceVariant(g03Var.e.tone(90)).withOnSurfaceVariant(g03Var.e.tone(30)).withOutline(g03Var.e.tone(50)).withOutlineVariant(g03Var.e.tone(80)).withShadow(g03Var.d.tone(0)).withScrim(g03Var.d.tone(0)).withInverseSurface(g03Var.d.tone(20)).withInverseOnSurface(g03Var.d.tone(95)).withInversePrimary(g03Var.a.tone(80));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r7e) || !super.equals(obj)) {
            return false;
        }
        r7e r7eVar = (r7e) obj;
        return this.a == r7eVar.a && this.b == r7eVar.b && this.c == r7eVar.c && this.d == r7eVar.d && this.e == r7eVar.e && this.f == r7eVar.f && this.g == r7eVar.g && this.h == r7eVar.h && this.i == r7eVar.i && this.j == r7eVar.j && this.k == r7eVar.k && this.l == r7eVar.l && this.m == r7eVar.m && this.n == r7eVar.n && this.o == r7eVar.o && this.p == r7eVar.p && this.q == r7eVar.q && this.r == r7eVar.r && this.s == r7eVar.s && this.t == r7eVar.t && this.u == r7eVar.u && this.v == r7eVar.v && this.w == r7eVar.w && this.x == r7eVar.x && this.y == r7eVar.y && this.z == r7eVar.z && this.A == r7eVar.A && this.B == r7eVar.B && this.C == r7eVar.C;
    }

    public int getBackground() {
        return this.q;
    }

    public int getError() {
        return this.m;
    }

    public int getErrorContainer() {
        return this.o;
    }

    public int getInverseOnSurface() {
        return this.B;
    }

    public int getInversePrimary() {
        return this.C;
    }

    public int getInverseSurface() {
        return this.A;
    }

    public int getOnBackground() {
        return this.r;
    }

    public int getOnError() {
        return this.n;
    }

    public int getOnErrorContainer() {
        return this.p;
    }

    public int getOnPrimary() {
        return this.b;
    }

    public int getOnPrimaryContainer() {
        return this.d;
    }

    public int getOnSecondary() {
        return this.f;
    }

    public int getOnSecondaryContainer() {
        return this.h;
    }

    public int getOnSurface() {
        return this.t;
    }

    public int getOnSurfaceVariant() {
        return this.v;
    }

    public int getOnTertiary() {
        return this.j;
    }

    public int getOnTertiaryContainer() {
        return this.l;
    }

    public int getOutline() {
        return this.w;
    }

    public int getOutlineVariant() {
        return this.x;
    }

    public int getPrimary() {
        return this.a;
    }

    public int getPrimaryContainer() {
        return this.c;
    }

    public int getScrim() {
        return this.z;
    }

    public int getSecondary() {
        return this.e;
    }

    public int getSecondaryContainer() {
        return this.g;
    }

    public int getShadow() {
        return this.y;
    }

    public int getSurface() {
        return this.s;
    }

    public int getSurfaceVariant() {
        return this.u;
    }

    public int getTertiary() {
        return this.i;
    }

    public int getTertiaryContainer() {
        return this.k;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31) + this.m) * 31) + this.n) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31) + this.r) * 31) + this.s) * 31) + this.t) * 31) + this.u) * 31) + this.v) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31) + this.B) * 31) + this.C;
    }

    public void setBackground(int i) {
        this.q = i;
    }

    public void setError(int i) {
        this.m = i;
    }

    public void setErrorContainer(int i) {
        this.o = i;
    }

    public void setInverseOnSurface(int i) {
        this.B = i;
    }

    public void setInversePrimary(int i) {
        this.C = i;
    }

    public void setInverseSurface(int i) {
        this.A = i;
    }

    public void setOnBackground(int i) {
        this.r = i;
    }

    public void setOnError(int i) {
        this.n = i;
    }

    public void setOnErrorContainer(int i) {
        this.p = i;
    }

    public void setOnPrimary(int i) {
        this.b = i;
    }

    public void setOnPrimaryContainer(int i) {
        this.d = i;
    }

    public void setOnSecondary(int i) {
        this.f = i;
    }

    public void setOnSecondaryContainer(int i) {
        this.h = i;
    }

    public void setOnSurface(int i) {
        this.t = i;
    }

    public void setOnSurfaceVariant(int i) {
        this.v = i;
    }

    public void setOnTertiary(int i) {
        this.j = i;
    }

    public void setOnTertiaryContainer(int i) {
        this.l = i;
    }

    public void setOutline(int i) {
        this.w = i;
    }

    public void setOutlineVariant(int i) {
        this.x = i;
    }

    public void setPrimary(int i) {
        this.a = i;
    }

    public void setPrimaryContainer(int i) {
        this.c = i;
    }

    public void setScrim(int i) {
        this.z = i;
    }

    public void setSecondary(int i) {
        this.e = i;
    }

    public void setSecondaryContainer(int i) {
        this.g = i;
    }

    public void setShadow(int i) {
        this.y = i;
    }

    public void setSurface(int i) {
        this.s = i;
    }

    public void setSurfaceVariant(int i) {
        this.u = i;
    }

    public void setTertiary(int i) {
        this.i = i;
    }

    public void setTertiaryContainer(int i) {
        this.k = i;
    }

    public String toString() {
        return "Scheme{primary=" + this.a + ", onPrimary=" + this.b + ", primaryContainer=" + this.c + ", onPrimaryContainer=" + this.d + ", secondary=" + this.e + ", onSecondary=" + this.f + ", secondaryContainer=" + this.g + ", onSecondaryContainer=" + this.h + ", tertiary=" + this.i + ", onTertiary=" + this.j + ", tertiaryContainer=" + this.k + ", onTertiaryContainer=" + this.l + ", error=" + this.m + ", onError=" + this.n + ", errorContainer=" + this.o + ", onErrorContainer=" + this.p + ", background=" + this.q + ", onBackground=" + this.r + ", surface=" + this.s + ", onSurface=" + this.t + ", surfaceVariant=" + this.u + ", onSurfaceVariant=" + this.v + ", outline=" + this.w + ", outlineVariant=" + this.x + ", shadow=" + this.y + ", scrim=" + this.z + ", inverseSurface=" + this.A + ", inverseOnSurface=" + this.B + ", inversePrimary=" + this.C + '}';
    }

    @vn1
    public r7e withBackground(int i) {
        this.q = i;
        return this;
    }

    @vn1
    public r7e withError(int i) {
        this.m = i;
        return this;
    }

    @vn1
    public r7e withErrorContainer(int i) {
        this.o = i;
        return this;
    }

    @vn1
    public r7e withInverseOnSurface(int i) {
        this.B = i;
        return this;
    }

    @vn1
    public r7e withInversePrimary(int i) {
        this.C = i;
        return this;
    }

    @vn1
    public r7e withInverseSurface(int i) {
        this.A = i;
        return this;
    }

    @vn1
    public r7e withOnBackground(int i) {
        this.r = i;
        return this;
    }

    @vn1
    public r7e withOnError(int i) {
        this.n = i;
        return this;
    }

    @vn1
    public r7e withOnErrorContainer(int i) {
        this.p = i;
        return this;
    }

    @vn1
    public r7e withOnPrimary(int i) {
        this.b = i;
        return this;
    }

    @vn1
    public r7e withOnPrimaryContainer(int i) {
        this.d = i;
        return this;
    }

    @vn1
    public r7e withOnSecondary(int i) {
        this.f = i;
        return this;
    }

    @vn1
    public r7e withOnSecondaryContainer(int i) {
        this.h = i;
        return this;
    }

    @vn1
    public r7e withOnSurface(int i) {
        this.t = i;
        return this;
    }

    @vn1
    public r7e withOnSurfaceVariant(int i) {
        this.v = i;
        return this;
    }

    @vn1
    public r7e withOnTertiary(int i) {
        this.j = i;
        return this;
    }

    @vn1
    public r7e withOnTertiaryContainer(int i) {
        this.l = i;
        return this;
    }

    @vn1
    public r7e withOutline(int i) {
        this.w = i;
        return this;
    }

    @vn1
    public r7e withOutlineVariant(int i) {
        this.x = i;
        return this;
    }

    @vn1
    public r7e withPrimary(int i) {
        this.a = i;
        return this;
    }

    @vn1
    public r7e withPrimaryContainer(int i) {
        this.c = i;
        return this;
    }

    @vn1
    public r7e withScrim(int i) {
        this.z = i;
        return this;
    }

    @vn1
    public r7e withSecondary(int i) {
        this.e = i;
        return this;
    }

    @vn1
    public r7e withSecondaryContainer(int i) {
        this.g = i;
        return this;
    }

    @vn1
    public r7e withShadow(int i) {
        this.y = i;
        return this;
    }

    @vn1
    public r7e withSurface(int i) {
        this.s = i;
        return this;
    }

    @vn1
    public r7e withSurfaceVariant(int i) {
        this.u = i;
        return this;
    }

    @vn1
    public r7e withTertiary(int i) {
        this.i = i;
        return this;
    }

    @vn1
    public r7e withTertiaryContainer(int i) {
        this.k = i;
        return this;
    }

    public r7e(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
        this.j = i10;
        this.k = i11;
        this.l = i12;
        this.m = i13;
        this.n = i14;
        this.o = i15;
        this.p = i16;
        this.q = i17;
        this.r = i18;
        this.s = i19;
        this.t = i20;
        this.u = i21;
        this.v = i22;
        this.w = i23;
        this.x = i24;
        this.y = i25;
        this.z = i26;
        this.A = i27;
        this.B = i28;
        this.C = i29;
    }
}
