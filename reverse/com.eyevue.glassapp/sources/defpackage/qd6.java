package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class qd6 {

    @dza
    public static final qd6 a = new qd6();
    public static final int b = 0;

    @bk7
    public interface a {
        @dza
        String getAxisName();

        boolean getNeedsDensity();

        float toVariationValue(@k1b cz3 cz3Var);
    }

    @bk7
    public static final class b implements a {

        @dza
        public final String a;
        public final float b;
        public final boolean c;

        public b(@dza String str, float f) {
            this.a = str;
            this.b = f;
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t08.areEqual(getAxisName(), bVar.getAxisName()) && this.b == bVar.b;
        }

        @Override // qd6.a
        @dza
        public String getAxisName() {
            return this.a;
        }

        @Override // qd6.a
        public boolean getNeedsDensity() {
            return this.c;
        }

        public final float getValue() {
            return this.b;
        }

        public int hashCode() {
            return (getAxisName().hashCode() * 31) + Float.hashCode(this.b);
        }

        @dza
        public String toString() {
            return "FontVariation.Setting(axisName='" + getAxisName() + "', value=" + this.b + ')';
        }

        @Override // qd6.a
        public float toVariationValue(@k1b cz3 cz3Var) {
            return this.b;
        }
    }

    @bk7
    public static final class c implements a {

        @dza
        public final String a;
        public final int b;
        public final boolean c;

        public c(@dza String str, int i) {
            this.a = str;
            this.b = i;
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return t08.areEqual(getAxisName(), cVar.getAxisName()) && this.b == cVar.b;
        }

        @Override // qd6.a
        @dza
        public String getAxisName() {
            return this.a;
        }

        @Override // qd6.a
        public boolean getNeedsDensity() {
            return this.c;
        }

        public final int getValue() {
            return this.b;
        }

        public int hashCode() {
            return (getAxisName().hashCode() * 31) + this.b;
        }

        @dza
        public String toString() {
            return "FontVariation.Setting(axisName='" + getAxisName() + "', value=" + this.b + ')';
        }

        @Override // qd6.a
        public float toVariationValue(@k1b cz3 cz3Var) {
            return this.b;
        }
    }

    @p9f({"SMAP\nFontVariation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$SettingTextUnit\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,373:1\n1#2:374\n*E\n"})
    @bk7
    public static final class d implements a {

        @dza
        public final String a;
        public final long b;
        public final boolean c;

        public /* synthetic */ d(String str, long j, oo3 oo3Var) {
            this(str, j);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return t08.areEqual(getAxisName(), dVar.getAxisName()) && d7g.m1253equalsimpl0(this.b, dVar.b);
        }

        @Override // qd6.a
        @dza
        public String getAxisName() {
            return this.a;
        }

        @Override // qd6.a
        public boolean getNeedsDensity() {
            return this.c;
        }

        /* JADX INFO: renamed from: getValue-XSAIIZE, reason: not valid java name */
        public final long m3949getValueXSAIIZE() {
            return this.b;
        }

        public int hashCode() {
            return (getAxisName().hashCode() * 31) + d7g.m1257hashCodeimpl(this.b);
        }

        @dza
        public String toString() {
            return "FontVariation.Setting(axisName='" + getAxisName() + "', value=" + ((Object) d7g.m1263toStringimpl(this.b)) + ')';
        }

        @Override // qd6.a
        public float toVariationValue(@k1b cz3 cz3Var) {
            if (cz3Var != null) {
                return d7g.m1256getValueimpl(this.b) * cz3Var.getFontScale();
            }
            throw new IllegalArgumentException("density must not be null");
        }

        private d(String str, long j) {
            this.a = str;
            this.b = j;
            this.c = true;
        }
    }

    @p9f({"SMAP\nFontVariation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$Settings\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,373:1\n10783#2:374\n11008#2,3:375\n11011#2,3:385\n361#3,7:378\n76#4:388\n96#4,5:389\n101#5,2:394\n33#5,6:396\n103#5:402\n*S KotlinDebug\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$Settings\n*L\n52#1:374\n52#1:375,3\n52#1:385,3\n52#1:378,7\n53#1:388\n53#1:389,5\n60#1:394,2\n60#1:396,6\n60#1:402\n*E\n"})
    @bk7
    public static final class e {
        public static final int c = 0;

        @dza
        public final List<a> a;
        public final boolean b;

        public e(@dza a... aVarArr) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            boolean z = false;
            for (a aVar : aVarArr) {
                String axisName = aVar.getAxisName();
                Object arrayList = linkedHashMap.get(axisName);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(axisName, arrayList);
                }
                ((List) arrayList).add(aVar);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (list.size() != 1) {
                    throw new IllegalArgumentException(('\'' + str + "' must be unique. Actual [ [" + d92.joinToString$default(list, null, null, null, 0, null, null, 63, null) + g2.l).toString());
                }
                y82.addAll(arrayList2, list);
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            this.a = arrayList3;
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                if (((a) arrayList3.get(i)).getNeedsDensity()) {
                    z = true;
                    break;
                }
            }
            this.b = z;
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && t08.areEqual(this.a, ((e) obj).a);
        }

        public final boolean getNeedsDensity$ui_text_release() {
            return this.b;
        }

        @dza
        public final List<a> getSettings() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    private qd6() {
    }

    @dza
    public final a Setting(@dza String str, float f) {
        if (str.length() == 4) {
            return new b(str, f);
        }
        throw new IllegalArgumentException(("Name must be exactly four characters. Actual: '" + str + '\'').toString());
    }

    @dza
    /* JADX INFO: renamed from: Settings-6EWAqTQ, reason: not valid java name */
    public final e m3947Settings6EWAqTQ(@dza rd6 rd6Var, int i, @dza a... aVarArr) {
        icf icfVar = new icf(3);
        icfVar.add(weight(rd6Var.getWeight()));
        icfVar.add(italic(i));
        icfVar.addSpread(aVarArr);
        return new e((a[]) icfVar.toArray(new a[icfVar.size()]));
    }

    @dza
    public final a grade(int i) {
        if (-1000 > i || i >= 1001) {
            throw new IllegalArgumentException("'GRAD' must be in -1000..1000");
        }
        return new c("GRAD", i);
    }

    @dza
    public final a italic(float f) {
        if (0.0f <= f && f <= 1.0f) {
            return new b("ital", f);
        }
        throw new IllegalArgumentException(("'ital' must be in 0.0f..1.0f. Actual: " + f).toString());
    }

    @dza
    /* JADX INFO: renamed from: opticalSizing--R2X_6o, reason: not valid java name */
    public final a m3948opticalSizingR2X_6o(long j) {
        if (d7g.m1259isSpimpl(j)) {
            return new d("opsz", j, null);
        }
        throw new IllegalArgumentException("'opsz' must be provided in sp units");
    }

    @dza
    public final a slant(float f) {
        if (-90.0f <= f && f <= 90.0f) {
            return new b("slnt", f);
        }
        throw new IllegalArgumentException(("'slnt' must be in -90f..90f. Actual: " + f).toString());
    }

    @dza
    public final a weight(int i) {
        if (1 <= i && i < 1001) {
            return new c("wght", i);
        }
        throw new IllegalArgumentException(("'wght' value must be in [1, 1000]. Actual: " + i).toString());
    }

    @dza
    public final a width(float f) {
        if (f > 0.0f) {
            return new b("wdth", f);
        }
        throw new IllegalArgumentException(("'wdth' must be strictly > 0.0f. Actual: " + f).toString());
    }
}
