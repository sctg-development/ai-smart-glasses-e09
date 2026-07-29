package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class yh8 {
    public final List<nw2> a;
    public final s99 b;
    public final String c;
    public final long d;
    public final a e;
    public final long f;

    @l1b
    public final String g;
    public final List<wh9> h;
    public final hx i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final int o;
    public final int p;

    @l1b
    public final ex q;

    @l1b
    public final fx r;

    @l1b
    public final uw s;
    public final List<pf8<Float>> t;
    public final b u;
    public final boolean v;

    @l1b
    public final d81 w;

    @l1b
    public final ck4 x;

    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public yh8(List<nw2> list, s99 s99Var, String str, long j, a aVar, long j2, @l1b String str2, List<wh9> list2, hx hxVar, int i, int i2, int i3, float f, float f2, int i4, int i5, @l1b ex exVar, @l1b fx fxVar, List<pf8<Float>> list3, b bVar, @l1b uw uwVar, boolean z, @l1b d81 d81Var, @l1b ck4 ck4Var) {
        this.a = list;
        this.b = s99Var;
        this.c = str;
        this.d = j;
        this.e = aVar;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = hxVar;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = i4;
        this.p = i5;
        this.q = exVar;
        this.r = fxVar;
        this.t = list3;
        this.u = bVar;
        this.s = uwVar;
        this.v = z;
        this.w = d81Var;
        this.x = ck4Var;
    }

    public s99 a() {
        return this.b;
    }

    public List<pf8<Float>> b() {
        return this.t;
    }

    public List<wh9> c() {
        return this.h;
    }

    public b d() {
        return this.u;
    }

    public String e() {
        return this.c;
    }

    public long f() {
        return this.f;
    }

    public int g() {
        return this.p;
    }

    @l1b
    public d81 getBlurEffect() {
        return this.w;
    }

    @l1b
    public ck4 getDropShadowEffect() {
        return this.x;
    }

    public long getId() {
        return this.d;
    }

    public a getLayerType() {
        return this.e;
    }

    public int h() {
        return this.o;
    }

    @l1b
    public String i() {
        return this.g;
    }

    public boolean isHidden() {
        return this.v;
    }

    public List<nw2> j() {
        return this.a;
    }

    public int k() {
        return this.l;
    }

    public int l() {
        return this.k;
    }

    public int m() {
        return this.j;
    }

    public float n() {
        return this.n / this.b.getDurationFrames();
    }

    @l1b
    public ex o() {
        return this.q;
    }

    @l1b
    public fx p() {
        return this.r;
    }

    @l1b
    public uw q() {
        return this.s;
    }

    public float r() {
        return this.m;
    }

    public hx s() {
        return this.i;
    }

    public String toString() {
        return toString("");
    }

    public String toString(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(e());
        sb.append("\n");
        yh8 yh8VarLayerModelForId = this.b.layerModelForId(f());
        if (yh8VarLayerModelForId != null) {
            sb.append("\t\tParents: ");
            sb.append(yh8VarLayerModelForId.e());
            yh8 yh8VarLayerModelForId2 = this.b.layerModelForId(yh8VarLayerModelForId.f());
            while (yh8VarLayerModelForId2 != null) {
                sb.append("->");
                sb.append(yh8VarLayerModelForId2.e());
                yh8VarLayerModelForId2 = this.b.layerModelForId(yh8VarLayerModelForId2.f());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!c().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(c().size());
            sb.append("\n");
        }
        if (m() != 0 && l() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(m()), Integer.valueOf(l()), Integer.valueOf(k())));
        }
        if (!this.a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (nw2 nw2Var : this.a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(nw2Var);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
