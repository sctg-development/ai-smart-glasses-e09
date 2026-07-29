package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1269:1\n1045#2:1270\n33#3,6:1271\n235#3,3:1278\n33#3,4:1281\n238#3,2:1285\n38#3:1287\n240#3:1288\n101#3,2:1289\n33#3,6:1291\n103#3:1297\n235#3,3:1298\n33#3,4:1301\n238#3,2:1305\n38#3:1307\n240#3:1308\n235#3,3:1309\n33#3,4:1312\n238#3,2:1316\n38#3:1318\n240#3:1319\n235#3,3:1320\n33#3,4:1323\n238#3,2:1327\n38#3:1329\n240#3:1330\n235#3,3:1331\n33#3,4:1334\n238#3,2:1338\n38#3:1340\n240#3:1341\n101#3,2:1342\n33#3,6:1344\n103#3:1350\n1#4:1277\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n*L\n87#1:1270\n87#1:1271,6\n160#1:1278,3\n160#1:1281,4\n160#1:1285,2\n160#1:1287\n160#1:1288\n168#1:1289,2\n168#1:1291,6\n168#1:1297\n183#1:1298,3\n183#1:1301,4\n183#1:1305,2\n183#1:1307\n183#1:1308\n198#1:1309,3\n198#1:1312,4\n198#1:1316,2\n198#1:1318\n198#1:1319\n215#1:1320,3\n215#1:1323,4\n215#1:1327,2\n215#1:1329\n215#1:1330\n230#1:1331,3\n230#1:1334,4\n230#1:1338,2\n230#1:1340\n230#1:1341\n238#1:1342,2\n238#1:1344,6\n238#1:1350\n*E\n"})
public final class iz implements CharSequence {
    public static final int f = 0;

    @dza
    public final String a;

    @k1b
    public final List<c<eaf>> b;

    @k1b
    public final List<c<rwb>> c;

    @k1b
    public final List<c<? extends Object>> d;

    @dza
    public static final b e = new b(null);

    @dza
    public static final o3e<iz, ?> m = r3e.getAnnotatedStringSaver();

    @p9f({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1269:1\n33#2,6:1270\n33#2,6:1276\n33#2,6:1282\n33#2,6:1288\n33#2,6:1294\n33#2,6:1300\n151#2,3:1307\n33#2,4:1310\n154#2,2:1314\n38#2:1316\n156#2:1317\n151#2,3:1318\n33#2,4:1321\n154#2,2:1325\n38#2:1327\n156#2:1328\n151#2,3:1329\n33#2,4:1332\n154#2,2:1336\n38#2:1338\n156#2:1339\n1#3:1306\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n*L\n435#1:1270,6\n438#1:1276,6\n442#1:1282,6\n462#1:1288,6\n465#1:1294,6\n469#1:1300,6\n741#1:1307,3\n741#1:1310,4\n741#1:1314,2\n741#1:1316\n741#1:1317\n744#1:1318,3\n744#1:1321,4\n744#1:1325,2\n744#1:1327\n744#1:1328\n747#1:1329,3\n747#1:1332,4\n747#1:1336,2\n747#1:1338\n747#1:1339\n*E\n"})
    @ddf(parameters = 0)
    public static final class a implements Appendable {
        public static final int f = 8;

        @dza
        public final StringBuilder a;

        @dza
        public final List<C0435a<eaf>> b;

        @dza
        public final List<C0435a<rwb>> c;

        @dza
        public final List<C0435a<? extends Object>> d;

        @dza
        public final List<C0435a<? extends Object>> e;

        public a() {
            this(0, 1, null);
        }

        public final void addLink(@dza eu8.b bVar, int i, int i2) {
            this.d.add(new C0435a<>(bVar, i, i2, null, 8, null));
        }

        public final void addStringAnnotation(@dza String str, @dza String str2, int i, int i2) {
            this.d.add(new C0435a<>(str2, i, i2, str));
        }

        public final void addStyle(@dza eaf eafVar, int i, int i2) {
            this.b.add(new C0435a<>(eafVar, i, i2, null, 8, null));
        }

        @n65
        public final void addTtsAnnotation(@dza otg otgVar, int i, int i2) {
            this.d.add(new C0435a<>(otgVar, i, i2, null, 8, null));
        }

        @qz3(message = "Use LinkAnnotation API for links instead", replaceWith = @bkd(expression = "addLink(, start, end)", imports = {}))
        @n65
        public final void addUrlAnnotation(@dza m6h m6hVar, int i, int i2) {
            this.d.add(new C0435a<>(m6hVar, i, i2, null, 8, null));
        }

        public final int getLength() {
            return this.a.length();
        }

        public final void pop() {
            if (this.e.isEmpty()) {
                throw new IllegalStateException("Nothing to pop.");
            }
            List<C0435a<? extends Object>> list = this.e;
            list.remove(list.size() - 1).setEnd(this.a.length());
        }

        public final int pushLink(@dza eu8 eu8Var) {
            C0435a<? extends Object> c0435a = new C0435a<>(eu8Var, this.a.length(), 0, null, 12, null);
            this.e.add(c0435a);
            this.d.add(c0435a);
            return this.e.size() - 1;
        }

        public final int pushStringAnnotation(@dza String str, @dza String str2) {
            C0435a<? extends Object> c0435a = new C0435a<>(str2, this.a.length(), 0, str, 4, null);
            this.e.add(c0435a);
            this.d.add(c0435a);
            return this.e.size() - 1;
        }

        public final int pushStyle(@dza eaf eafVar) {
            C0435a<eaf> c0435a = new C0435a<>(eafVar, this.a.length(), 0, null, 12, null);
            this.e.add(c0435a);
            this.b.add(c0435a);
            return this.e.size() - 1;
        }

        public final int pushTtsAnnotation(@dza otg otgVar) {
            C0435a<? extends Object> c0435a = new C0435a<>(otgVar, this.a.length(), 0, null, 12, null);
            this.e.add(c0435a);
            this.d.add(c0435a);
            return this.e.size() - 1;
        }

        @qz3(message = "Use LinkAnnotation API for links instead", replaceWith = @bkd(expression = "pushLink(, start, end)", imports = {}))
        @n65
        public final int pushUrlAnnotation(@dza m6h m6hVar) {
            C0435a<? extends Object> c0435a = new C0435a<>(m6hVar, this.a.length(), 0, null, 12, null);
            this.e.add(c0435a);
            this.d.add(c0435a);
            return this.e.size() - 1;
        }

        @dza
        public final iz toAnnotatedString() {
            String string = this.a.toString();
            List<C0435a<eaf>> list = this.b;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).toRange(this.a.length()));
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            List<C0435a<rwb>> list2 = this.c;
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList2.add(list2.get(i2).toRange(this.a.length()));
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            List<C0435a<? extends Object>> list3 = this.d;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                arrayList3.add(list3.get(i3).toRange(this.a.length()));
            }
            return new iz(string, arrayList, arrayList2, arrayList3.isEmpty() ? null : arrayList3);
        }

        public a(int i) {
            this.a = new StringBuilder(i);
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.d = new ArrayList();
            this.e = new ArrayList();
        }

        public final void addLink(@dza eu8.a aVar, int i, int i2) {
            this.d.add(new C0435a<>(aVar, i, i2, null, 8, null));
        }

        public final void addStyle(@dza rwb rwbVar, int i, int i2) {
            this.c.add(new C0435a<>(rwbVar, i, i2, null, 8, null));
        }

        public final void append(@dza String str) {
            this.a.append(str);
        }

        /* JADX INFO: renamed from: iz$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder$MutableRange\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1269:1\n1#2:1270\n*E\n"})
        public static final class C0435a<T> {
            public final T a;
            public final int b;
            public int c;

            @dza
            public final String d;

            public C0435a(T t, int i, int i2, @dza String str) {
                this.a = t;
                this.b = i;
                this.c = i2;
                this.d = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ C0435a copy$default(C0435a c0435a, Object obj, int i, int i2, String str, int i3, Object obj2) {
                if ((i3 & 1) != 0) {
                    obj = c0435a.a;
                }
                if ((i3 & 2) != 0) {
                    i = c0435a.b;
                }
                if ((i3 & 4) != 0) {
                    i2 = c0435a.c;
                }
                if ((i3 & 8) != 0) {
                    str = c0435a.d;
                }
                return c0435a.copy(obj, i, i2, str);
            }

            public static /* synthetic */ c toRange$default(C0435a c0435a, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = Integer.MIN_VALUE;
                }
                return c0435a.toRange(i);
            }

            public final T component1() {
                return this.a;
            }

            public final int component2() {
                return this.b;
            }

            public final int component3() {
                return this.c;
            }

            @dza
            public final String component4() {
                return this.d;
            }

            @dza
            public final C0435a<T> copy(T t, int i, int i2, @dza String str) {
                return new C0435a<>(t, i, i2, str);
            }

            public boolean equals(@k1b Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0435a)) {
                    return false;
                }
                C0435a c0435a = (C0435a) obj;
                return t08.areEqual(this.a, c0435a.a) && this.b == c0435a.b && this.c == c0435a.c && t08.areEqual(this.d, c0435a.d);
            }

            public final int getEnd() {
                return this.c;
            }

            public final T getItem() {
                return this.a;
            }

            public final int getStart() {
                return this.b;
            }

            @dza
            public final String getTag() {
                return this.d;
            }

            public int hashCode() {
                T t = this.a;
                return ((((((t == null ? 0 : t.hashCode()) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode();
            }

            public final void setEnd(int i) {
                this.c = i;
            }

            @dza
            public final c<T> toRange(int i) {
                int i2 = this.c;
                if (i2 != Integer.MIN_VALUE) {
                    i = i2;
                }
                if (i != Integer.MIN_VALUE) {
                    return new c<>(this.a, this.b, i, this.d);
                }
                throw new IllegalStateException("Item.end should be set first");
            }

            @dza
            public String toString() {
                return "MutableRange(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ')';
            }

            public /* synthetic */ C0435a(Object obj, int i, int i2, String str, int i3, oo3 oo3Var) {
                this(obj, i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, (i3 & 8) != 0 ? "" : str);
            }
        }

        public final void pop(int i) {
            if (i < this.e.size()) {
                while (this.e.size() - 1 >= i) {
                    pop();
                }
            } else {
                throw new IllegalStateException((i + " should be less than " + this.e.size()).toString());
            }
        }

        public final int pushStyle(@dza rwb rwbVar) {
            C0435a<rwb> c0435a = new C0435a<>(rwbVar, this.a.length(), 0, null, 12, null);
            this.e.add(c0435a);
            this.c.add(c0435a);
            return this.e.size() - 1;
        }

        @Override // java.lang.Appendable
        @dza
        public a append(@k1b CharSequence charSequence) {
            if (charSequence instanceof iz) {
                append((iz) charSequence);
            } else {
                this.a.append(charSequence);
            }
            return this;
        }

        public /* synthetic */ a(int i, int i2, oo3 oo3Var) {
            this((i2 & 1) != 0 ? 16 : i);
        }

        public a(@dza String str) {
            this(0, 1, null);
            append(str);
        }

        @Override // java.lang.Appendable
        @dza
        public a append(@k1b CharSequence charSequence, int i, int i2) {
            if (charSequence instanceof iz) {
                append((iz) charSequence, i, i2);
            } else {
                this.a.append(charSequence, i, i2);
            }
            return this;
        }

        public a(@dza iz izVar) {
            this(0, 1, null);
            append(izVar);
        }

        @Override // java.lang.Appendable
        @dza
        public a append(char c) {
            this.a.append(c);
            return this;
        }

        public final void append(@dza iz izVar) {
            int length = this.a.length();
            this.a.append(izVar.getText());
            List<c<eaf>> spanStylesOrNull$ui_text_release = izVar.getSpanStylesOrNull$ui_text_release();
            if (spanStylesOrNull$ui_text_release != null) {
                int size = spanStylesOrNull$ui_text_release.size();
                for (int i = 0; i < size; i++) {
                    c<eaf> cVar = spanStylesOrNull$ui_text_release.get(i);
                    addStyle(cVar.getItem(), cVar.getStart() + length, cVar.getEnd() + length);
                }
            }
            List<c<rwb>> paragraphStylesOrNull$ui_text_release = izVar.getParagraphStylesOrNull$ui_text_release();
            if (paragraphStylesOrNull$ui_text_release != null) {
                int size2 = paragraphStylesOrNull$ui_text_release.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    c<rwb> cVar2 = paragraphStylesOrNull$ui_text_release.get(i2);
                    addStyle(cVar2.getItem(), cVar2.getStart() + length, cVar2.getEnd() + length);
                }
            }
            List<c<? extends Object>> annotations$ui_text_release = izVar.getAnnotations$ui_text_release();
            if (annotations$ui_text_release != null) {
                int size3 = annotations$ui_text_release.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    c<? extends Object> cVar3 = annotations$ui_text_release.get(i3);
                    this.d.add(new C0435a<>(cVar3.getItem(), cVar3.getStart() + length, cVar3.getEnd() + length, cVar3.getTag()));
                }
            }
        }

        public final void append(@dza iz izVar, int i, int i2) {
            int length = this.a.length();
            this.a.append((CharSequence) izVar.getText(), i, i2);
            List localSpanStyles = jz.getLocalSpanStyles(izVar, i, i2);
            if (localSpanStyles != null) {
                int size = localSpanStyles.size();
                for (int i3 = 0; i3 < size; i3++) {
                    c cVar = (c) localSpanStyles.get(i3);
                    addStyle((eaf) cVar.getItem(), cVar.getStart() + length, cVar.getEnd() + length);
                }
            }
            List localParagraphStyles = jz.getLocalParagraphStyles(izVar, i, i2);
            if (localParagraphStyles != null) {
                int size2 = localParagraphStyles.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    c cVar2 = (c) localParagraphStyles.get(i4);
                    addStyle((rwb) cVar2.getItem(), cVar2.getStart() + length, cVar2.getEnd() + length);
                }
            }
            List localAnnotations = jz.getLocalAnnotations(izVar, i, i2);
            if (localAnnotations != null) {
                int size3 = localAnnotations.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    c cVar3 = (c) localAnnotations.get(i5);
                    this.d.add(new C0435a<>(cVar3.getItem(), cVar3.getStart() + length, cVar3.getEnd() + length, cVar3.getTag()));
                }
            }
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<iz, ?> getSaver() {
            return iz.m;
        }

        private b() {
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n*L\n1#1,328:1\n87#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return wd2.compareValues(Integer.valueOf(((c) t).getStart()), Integer.valueOf(((c) t2).getStart()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public iz(@dza String str, @k1b List<c<eaf>> list, @k1b List<c<rwb>> list2, @k1b List<? extends c<? extends Object>> list3) {
        List listSortedWith;
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = list3;
        if (list2 == null || (listSortedWith = d92.sortedWith(list2, new d())) == null) {
            return;
        }
        int size = listSortedWith.size();
        int end = -1;
        for (int i = 0; i < size; i++) {
            c cVar = (c) listSortedWith.get(i);
            if (cVar.getStart() < end) {
                throw new IllegalArgumentException("ParagraphStyle should not overlap");
            }
            if (cVar.getEnd() > this.a.length()) {
                throw new IllegalArgumentException(("ParagraphStyle range [" + cVar.getStart() + ", " + cVar.getEnd() + ") is out of boundary").toString());
            }
            end = cVar.getEnd();
        }
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return get(i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz)) {
            return false;
        }
        iz izVar = (iz) obj;
        return t08.areEqual(this.a, izVar.a) && t08.areEqual(this.b, izVar.b) && t08.areEqual(this.c, izVar.c) && t08.areEqual(this.d, izVar.d);
    }

    public char get(int i) {
        return this.a.charAt(i);
    }

    @k1b
    public final List<c<? extends Object>> getAnnotations$ui_text_release() {
        return this.d;
    }

    public int getLength() {
        return this.a.length();
    }

    @dza
    public final List<c<eu8>> getLinkAnnotations(int i, int i2) {
        List listEmptyList;
        List<c<? extends Object>> list = this.d;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                c<? extends Object> cVar = list.get(i3);
                c<? extends Object> cVar2 = cVar;
                if ((cVar2.getItem() instanceof eu8) && jz.intersect(i, i2, cVar2.getStart(), cVar2.getEnd())) {
                    listEmptyList.add(cVar);
                }
            }
        } else {
            listEmptyList = t82.emptyList();
        }
        t08.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return listEmptyList;
    }

    @dza
    public final List<c<rwb>> getParagraphStyles() {
        List<c<rwb>> list = this.c;
        return list == null ? t82.emptyList() : list;
    }

    @k1b
    public final List<c<rwb>> getParagraphStylesOrNull$ui_text_release() {
        return this.c;
    }

    @dza
    public final List<c<eaf>> getSpanStyles() {
        List<c<eaf>> list = this.b;
        return list == null ? t82.emptyList() : list;
    }

    @k1b
    public final List<c<eaf>> getSpanStylesOrNull$ui_text_release() {
        return this.b;
    }

    @dza
    public final List<c<String>> getStringAnnotations(@dza String str, int i, int i2) {
        List listEmptyList;
        List<c<? extends Object>> list = this.d;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                c<? extends Object> cVar = list.get(i3);
                c<? extends Object> cVar2 = cVar;
                if ((cVar2.getItem() instanceof String) && t08.areEqual(str, cVar2.getTag()) && jz.intersect(i, i2, cVar2.getStart(), cVar2.getEnd())) {
                    listEmptyList.add(cVar);
                }
            }
        } else {
            listEmptyList = t82.emptyList();
        }
        t08.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return listEmptyList;
    }

    @dza
    public final String getText() {
        return this.a;
    }

    @dza
    public final List<c<otg>> getTtsAnnotations(int i, int i2) {
        List listEmptyList;
        List<c<? extends Object>> list = this.d;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                c<? extends Object> cVar = list.get(i3);
                c<? extends Object> cVar2 = cVar;
                if ((cVar2.getItem() instanceof otg) && jz.intersect(i, i2, cVar2.getStart(), cVar2.getEnd())) {
                    listEmptyList.add(cVar);
                }
            }
        } else {
            listEmptyList = t82.emptyList();
        }
        t08.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return listEmptyList;
    }

    @qz3(message = "Use LinkAnnotation API instead", replaceWith = @bkd(expression = "getLinkAnnotations(start, end)", imports = {}))
    @dza
    @n65
    public final List<c<m6h>> getUrlAnnotations(int i, int i2) {
        List listEmptyList;
        List<c<? extends Object>> list = this.d;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                c<? extends Object> cVar = list.get(i3);
                c<? extends Object> cVar2 = cVar;
                if ((cVar2.getItem() instanceof m6h) && jz.intersect(i, i2, cVar2.getStart(), cVar2.getEnd())) {
                    listEmptyList.add(cVar);
                }
            }
        } else {
            listEmptyList = t82.emptyList();
        }
        t08.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return listEmptyList;
    }

    public final boolean hasEqualAnnotations(@dza iz izVar) {
        return t08.areEqual(this.d, izVar.d);
    }

    public final boolean hasLinkAnnotations(int i, int i2) {
        List<c<? extends Object>> list = this.d;
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            c<? extends Object> cVar = list.get(i3);
            if ((cVar.getItem() instanceof eu8) && jz.intersect(i, i2, cVar.getStart(), cVar.getEnd())) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasStringAnnotations(@dza String str, int i, int i2) {
        List<c<? extends Object>> list = this.d;
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            c<? extends Object> cVar = list.get(i3);
            if ((cVar.getItem() instanceof String) && t08.areEqual(str, cVar.getTag()) && jz.intersect(i, i2, cVar.getStart(), cVar.getEnd())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List<c<eaf>> list = this.b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<c<rwb>> list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<c<? extends Object>> list3 = this.d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    @dza
    @edf
    public final iz plus(@dza iz izVar) {
        a aVar = new a(this);
        aVar.append(izVar);
        return aVar.toAnnotatedString();
    }

    @dza
    /* JADX INFO: renamed from: subSequence-5zc-tL8, reason: not valid java name */
    public final iz m2400subSequence5zctL8(long j) {
        return subSequence(e6g.m1551getMinimpl(j), e6g.m1550getMaximpl(j));
    }

    @Override // java.lang.CharSequence
    @dza
    public String toString() {
        return this.a;
    }

    @Override // java.lang.CharSequence
    @dza
    public iz subSequence(int i, int i2) {
        if (i <= i2) {
            if (i == 0 && i2 == this.a.length()) {
                return this;
            }
            String strSubstring = this.a.substring(i, i2);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return new iz(strSubstring, jz.filterRanges(this.b, i, i2), jz.filterRanges(this.c, i, i2), jz.filterRanges(this.d, i, i2));
        }
        throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
    }

    @p9f({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Range\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1269:1\n1#2:1270\n*E\n"})
    @bk7
    public static final class c<T> {
        public static final int e = 0;
        public final T a;
        public final int b;
        public final int c;

        @dza
        public final String d;

        public c(T t, int i, int i2, @dza String str) {
            this.a = t;
            this.b = i;
            this.c = i2;
            this.d = str;
            if (i > i2) {
                throw new IllegalArgumentException("Reversed range is not supported");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c copy$default(c cVar, Object obj, int i, int i2, String str, int i3, Object obj2) {
            if ((i3 & 1) != 0) {
                obj = cVar.a;
            }
            if ((i3 & 2) != 0) {
                i = cVar.b;
            }
            if ((i3 & 4) != 0) {
                i2 = cVar.c;
            }
            if ((i3 & 8) != 0) {
                str = cVar.d;
            }
            return cVar.copy(obj, i, i2, str);
        }

        public final T component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        public final int component3() {
            return this.c;
        }

        @dza
        public final String component4() {
            return this.d;
        }

        @dza
        public final c<T> copy(T t, int i, int i2, @dza String str) {
            return new c<>(t, i, i2, str);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return t08.areEqual(this.a, cVar.a) && this.b == cVar.b && this.c == cVar.c && t08.areEqual(this.d, cVar.d);
        }

        public final int getEnd() {
            return this.c;
        }

        public final T getItem() {
            return this.a;
        }

        public final int getStart() {
            return this.b;
        }

        @dza
        public final String getTag() {
            return this.d;
        }

        public int hashCode() {
            T t = this.a;
            return ((((((t == null ? 0 : t.hashCode()) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode();
        }

        @dza
        public String toString() {
            return "Range(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ')';
        }

        public c(T t, int i, int i2) {
            this(t, i, i2, "");
        }
    }

    @dza
    public final List<c<String>> getStringAnnotations(int i, int i2) {
        List listEmptyList;
        List<c<? extends Object>> list = this.d;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                c<? extends Object> cVar = list.get(i3);
                c<? extends Object> cVar2 = cVar;
                if ((cVar2.getItem() instanceof String) && jz.intersect(i, i2, cVar2.getStart(), cVar2.getEnd())) {
                    listEmptyList.add(cVar);
                }
            }
        } else {
            listEmptyList = t82.emptyList();
        }
        t08.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return listEmptyList;
    }

    public /* synthetic */ iz(String str, List list, List list2, List list3, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : list3);
    }

    public /* synthetic */ iz(String str, List list, List list2, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? t82.emptyList() : list, (i & 4) != 0 ? t82.emptyList() : list2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public iz(@dza String str, @dza List<c<eaf>> list, @dza List<c<rwb>> list2) {
        List<c<eaf>> list3 = list;
        List<c<rwb>> list4 = list2;
        this(str, list3.isEmpty() ? null : list3, list4.isEmpty() ? null : list4, null);
    }
}
