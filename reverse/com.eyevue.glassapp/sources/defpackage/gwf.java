package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class gwf {

    @dza
    public static final b e = new b(null);
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;

    @dza
    @cb8
    public final String a;

    @dza
    @cb8
    public final Map<String, a> b;

    @dza
    @cb8
    public final Set<d> c;

    @cb8
    @k1b
    public final Set<f> d;

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final gwf read(@dza brf brfVar, @dza String str) {
            t08.checkNotNullParameter(brfVar, "database");
            t08.checkNotNullParameter(str, "tableName");
            return hwf.readTableInfo(brfVar, str);
        }

        private b() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface c {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static final class d {

        @dza
        @cb8
        public final String a;

        @dza
        @cb8
        public final String b;

        @dza
        @cb8
        public final String c;

        @dza
        @cb8
        public final List<String> d;

        @dza
        @cb8
        public final List<String> e;

        public d(@dza String str, @dza String str2, @dza String str3, @dza List<String> list, @dza List<String> list2) {
            t08.checkNotNullParameter(str, "referenceTable");
            t08.checkNotNullParameter(str2, "onDelete");
            t08.checkNotNullParameter(str3, "onUpdate");
            t08.checkNotNullParameter(list, "columnNames");
            t08.checkNotNullParameter(list2, "referenceColumnNames");
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = list;
            this.e = list2;
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (t08.areEqual(this.a, dVar.a) && t08.areEqual(this.b, dVar.b) && t08.areEqual(this.c, dVar.c) && t08.areEqual(this.d, dVar.d)) {
                return t08.areEqual(this.e, dVar.e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
        }

        @dza
        public String toString() {
            return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + " +', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
        }
    }

    public static final class e implements Comparable<e> {
        public final int a;
        public final int b;

        @dza
        public final String c;

        @dza
        public final String d;

        public e(int i, int i2, @dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, svg.h.c);
            t08.checkNotNullParameter(str2, "to");
            this.a = i;
            this.b = i2;
            this.c = str;
            this.d = str2;
        }

        @dza
        public final String getFrom() {
            return this.c;
        }

        public final int getId() {
            return this.a;
        }

        public final int getSequence() {
            return this.b;
        }

        @dza
        public final String getTo() {
            return this.d;
        }

        @Override // java.lang.Comparable
        public int compareTo(@dza e eVar) {
            t08.checkNotNullParameter(eVar, "other");
            int i = this.a - eVar.a;
            return i == 0 ? this.b - eVar.b : i;
        }
    }

    public gwf(@dza String str, @dza Map<String, a> map, @dza Set<d> set, @k1b Set<f> set2) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(map, "columns");
        t08.checkNotNullParameter(set, "foreignKeys");
        this.a = str;
        this.b = map;
        this.c = set;
        this.d = set2;
    }

    @lb8
    @dza
    public static final gwf read(@dza brf brfVar, @dza String str) {
        return e.read(brfVar, str);
    }

    public boolean equals(@k1b Object obj) {
        Set<f> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gwf)) {
            return false;
        }
        gwf gwfVar = (gwf) obj;
        if (!t08.areEqual(this.a, gwfVar.a) || !t08.areEqual(this.b, gwfVar.b) || !t08.areEqual(this.c, gwfVar.c)) {
            return false;
        }
        Set<f> set2 = this.d;
        if (set2 == null || (set = gwfVar.d) == null) {
            return true;
        }
        return t08.areEqual(set2, set);
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }

    public /* synthetic */ gwf(String str, Map map, Set set, Set set2, int i, oo3 oo3Var) {
        this(str, map, set, (i & 8) != 0 ? null : set2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public gwf(@dza String str, @dza Map<String, a> map, @dza Set<d> set) {
        this(str, map, set, vne.emptySet());
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(map, "columns");
        t08.checkNotNullParameter(set, "foreignKeys");
    }

    public static final class a {

        @dza
        public static final C0383a h = new C0383a(null);

        @dza
        @cb8
        public final String a;

        @dza
        @cb8
        public final String b;

        @cb8
        public final boolean c;

        @cb8
        public final int d;

        @cb8
        @k1b
        public final String e;

        @cb8
        public final int f;

        @cb8
        public final int g;

        /* JADX INFO: renamed from: gwf$a$a, reason: collision with other inner class name */
        public static final class C0383a {
            public /* synthetic */ C0383a(oo3 oo3Var) {
                this();
            }

            private final boolean containsSurroundingParenthesis(String str) {
                if (str.length() == 0) {
                    return false;
                }
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0 && cCharAt != '(') {
                        return false;
                    }
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt == ')' && (i2 = i2 - 1) == 0 && i3 != str.length() - 1) {
                        return false;
                    }
                    i++;
                    i3 = i4;
                }
                return i2 == 0;
            }

            @lb8
            @mkh
            @nrf({"SyntheticAccessor"})
            public final boolean defaultValueEquals(@dza String str, @k1b String str2) {
                t08.checkNotNullParameter(str, "current");
                if (t08.areEqual(str, str2)) {
                    return true;
                }
                if (!containsSurroundingParenthesis(str)) {
                    return false;
                }
                String strSubstring = str.substring(1, str.length() - 1);
                t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return t08.areEqual(zlf.trim((CharSequence) strSubstring).toString(), str2);
            }

            private C0383a() {
            }
        }

        public a(@dza String str, @dza String str2, boolean z, int i, @k1b String str3, int i2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "type");
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = i;
            this.e = str3;
            this.f = i2;
            this.g = findAffinity(str2);
        }

        @lb8
        @mkh
        @nrf({"SyntheticAccessor"})
        public static final boolean defaultValueEquals(@dza String str, @k1b String str2) {
            return h.defaultValueEquals(str, str2);
        }

        @fb2.c
        private final int findAffinity(String str) {
            if (str == null) {
                return 5;
            }
            Locale locale = Locale.US;
            t08.checkNotNullExpressionValue(locale, "US");
            String upperCase = str.toUpperCase(locale);
            t08.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            if (zlf.contains$default((CharSequence) upperCase, (CharSequence) "INT", false, 2, (Object) null)) {
                return 3;
            }
            if (zlf.contains$default((CharSequence) upperCase, (CharSequence) "CHAR", false, 2, (Object) null) || zlf.contains$default((CharSequence) upperCase, (CharSequence) "CLOB", false, 2, (Object) null) || zlf.contains$default((CharSequence) upperCase, (CharSequence) "TEXT", false, 2, (Object) null)) {
                return 2;
            }
            if (zlf.contains$default((CharSequence) upperCase, (CharSequence) "BLOB", false, 2, (Object) null)) {
                return 5;
            }
            return (zlf.contains$default((CharSequence) upperCase, (CharSequence) "REAL", false, 2, (Object) null) || zlf.contains$default((CharSequence) upperCase, (CharSequence) "FLOA", false, 2, (Object) null) || zlf.contains$default((CharSequence) upperCase, (CharSequence) "DOUB", false, 2, (Object) null)) ? 4 : 1;
        }

        @fb2.c
        public static /* synthetic */ void getAffinity$annotations() {
        }

        public boolean equals(@k1b Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a) || this.d != ((a) obj).d) {
                return false;
            }
            a aVar = (a) obj;
            if (!t08.areEqual(this.a, aVar.a) || this.c != aVar.c) {
                return false;
            }
            if (this.f == 1 && aVar.f == 2 && (str3 = this.e) != null && !h.defaultValueEquals(str3, aVar.e)) {
                return false;
            }
            if (this.f == 2 && aVar.f == 1 && (str2 = aVar.e) != null && !h.defaultValueEquals(str2, this.e)) {
                return false;
            }
            int i = this.f;
            return (i == 0 || i != aVar.f || ((str = this.e) == null ? aVar.e == null : h.defaultValueEquals(str, aVar.e))) && this.g == aVar.g;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
        }

        public final boolean isPrimaryKey() {
            return this.d > 0;
        }

        @dza
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Column{name='");
            sb.append(this.a);
            sb.append("', type='");
            sb.append(this.b);
            sb.append("', affinity='");
            sb.append(this.g);
            sb.append("', notNull=");
            sb.append(this.c);
            sb.append(", primaryKeyPosition=");
            sb.append(this.d);
            sb.append(", defaultValue='");
            String str = this.e;
            if (str == null) {
                str = "undefined";
            }
            sb.append(str);
            sb.append("'}");
            return sb.toString();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @qz3(message = "Use {@link Column#Column(String, String, boolean, int, String, int)} instead.")
        public a(@dza String str, @dza String str2, boolean z, int i) {
            this(str, str2, z, i, null, 0);
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "type");
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static final class f {

        @dza
        public static final a e = new a(null);

        @dza
        public static final String f = "index_";

        @dza
        @cb8
        public final String a;

        @cb8
        public final boolean b;

        @dza
        @cb8
        public final List<String> c;

        @dza
        @cb8
        public List<String> d;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public f(@dza String str, boolean z, @dza List<String> list, @dza List<String> list2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(list, "columns");
            t08.checkNotNullParameter(list2, "orders");
            this.a = str;
            this.b = z;
            this.c = list;
            this.d = list2;
            List<String> arrayList = list2;
            if (arrayList.isEmpty()) {
                int size = list.size();
                arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(en7.a.ASC.name());
                }
            }
            this.d = (List) arrayList;
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (this.b == fVar.b && t08.areEqual(this.c, fVar.c) && t08.areEqual(this.d, fVar.d)) {
                return ulf.startsWith$default(this.a, f, false, 2, null) ? ulf.startsWith$default(fVar.a, f, false, 2, null) : t08.areEqual(this.a, fVar.a);
            }
            return false;
        }

        public int hashCode() {
            return ((((((ulf.startsWith$default(this.a, f, false, 2, null) ? -1184239155 : this.a.hashCode()) * 31) + (this.b ? 1 : 0)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        @dza
        public String toString() {
            return "Index{name='" + this.a + "', unique=" + this.b + ", columns=" + this.c + ", orders=" + this.d + "'}";
        }

        @qz3(message = "Use {@link #Index(String, boolean, List, List)}")
        public f(@dza String str, boolean z, @dza List<String> list) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(list, "columns");
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(en7.a.ASC.name());
            }
            this(str, z, list, arrayList);
        }
    }
}
