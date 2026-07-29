package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class o1g {
    public static final int c = 0;
    public final int a;

    @dza
    public static final a b = new a(null);

    @dza
    public static final o1g d = new o1g(0);

    @dza
    public static final o1g e = new o1g(1);

    @dza
    public static final o1g f = new o1g(2);

    @p9f({"SMAP\nTextDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDecoration.kt\nandroidx/compose/ui/text/style/TextDecoration$Companion\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,111:1\n256#2,3:112\n33#2,4:115\n259#2,2:119\n38#2:121\n261#2:122\n*S KotlinDebug\n*F\n+ 1 TextDecoration.kt\nandroidx/compose/ui/text/style/TextDecoration$Companion\n*L\n57#1:112,3\n57#1:115,4\n57#1:119,2\n57#1:121\n57#1:122\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getLineThrough$annotations() {
        }

        @edf
        public static /* synthetic */ void getNone$annotations() {
        }

        @edf
        public static /* synthetic */ void getUnderline$annotations() {
        }

        @dza
        public final o1g combine(@dza List<o1g> list) {
            Integer numValueOf = 0;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                numValueOf = Integer.valueOf(numValueOf.intValue() | list.get(i).getMask());
            }
            return new o1g(numValueOf.intValue());
        }

        @dza
        public final o1g getLineThrough() {
            return o1g.f;
        }

        @dza
        public final o1g getNone() {
            return o1g.d;
        }

        @dza
        public final o1g getUnderline() {
            return o1g.e;
        }

        private a() {
        }
    }

    public o1g(int i) {
        this.a = i;
    }

    public final boolean contains(@dza o1g o1gVar) {
        int i = this.a;
        return (o1gVar.a | i) == i;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o1g) && this.a == ((o1g) obj).a;
    }

    public final int getMask() {
        return this.a;
    }

    public int hashCode() {
        return this.a;
    }

    @dza
    public final o1g plus(@dza o1g o1gVar) {
        return new o1g(o1gVar.a | this.a);
    }

    @dza
    public String toString() {
        if (this.a == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.a & e.a) != 0) {
            arrayList.add("Underline");
        }
        if ((this.a & f.a) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + ww8.fastJoinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null) + g2.l;
    }
}
