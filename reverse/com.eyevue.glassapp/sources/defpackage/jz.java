package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1269:1\n33#2,6:1270\n235#2,3:1276\n33#2,4:1279\n238#2,2:1283\n38#2:1285\n240#2:1286\n151#2,3:1287\n33#2,4:1290\n154#2,2:1294\n38#2:1296\n156#2:1297\n235#2,3:1298\n33#2,4:1301\n238#2,2:1305\n38#2:1307\n240#2:1308\n151#2,3:1309\n33#2,4:1312\n154#2,2:1316\n38#2:1318\n156#2:1319\n235#2,3:1320\n33#2,4:1323\n238#2,2:1327\n38#2:1329\n240#2:1330\n151#2,3:1331\n33#2,4:1334\n154#2,2:1338\n38#2:1340\n156#2:1341\n151#2,3:1342\n33#2,4:1345\n154#2,2:1349\n38#2:1351\n156#2:1352\n235#2,3:1354\n33#2,4:1357\n238#2,2:1361\n38#2:1363\n240#2:1364\n151#2,3:1365\n33#2,4:1368\n154#2,2:1372\n38#2:1374\n156#2:1375\n1#3:1353\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n788#1:1270,6\n824#1:1276,3\n824#1:1279,4\n824#1:1283,2\n824#1:1285\n824#1:1286\n825#1:1287,3\n825#1:1290,4\n825#1:1294,2\n825#1:1296\n825#1:1297\n851#1:1298,3\n851#1:1301,4\n851#1:1305,2\n851#1:1307\n851#1:1308\n852#1:1309,3\n852#1:1312,4\n852#1:1316,2\n852#1:1318\n852#1:1319\n878#1:1320,3\n878#1:1323,4\n878#1:1327,2\n878#1:1329\n878#1:1330\n879#1:1331,3\n879#1:1334,4\n879#1:1338,2\n879#1:1340\n879#1:1341\n915#1:1342,3\n915#1:1345,4\n915#1:1349,2\n915#1:1351\n915#1:1352\n1191#1:1354,3\n1191#1:1357,4\n1191#1:1361,2\n1191#1:1363\n1191#1:1364\n1191#1:1365,3\n1191#1:1368,4\n1191#1:1372,2\n1191#1:1374\n1191#1:1375\n*E\n"})
public final class jz {

    @dza
    public static final iz a = new iz("", null, null, 6, null);

    public static final class a extends ah8 implements an6<String, Integer, Integer, String> {
        public final /* synthetic */ r19 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r19 r19Var) {
            super(3);
            this.a = r19Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ String invoke(String str, Integer num, Integer num2) {
            return invoke(str, num.intValue(), num2.intValue());
        }

        @dza
        public final String invoke(@dza String str, int i, int i2) {
            if (i == 0) {
                String strSubstring = str.substring(i, i2);
                t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return okf.capitalize(strSubstring, this.a);
            }
            String strSubstring2 = str.substring(i, i2);
            t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring2;
        }
    }

    public static final class b extends ah8 implements an6<String, Integer, Integer, String> {
        public final /* synthetic */ r19 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(r19 r19Var) {
            super(3);
            this.a = r19Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ String invoke(String str, Integer num, Integer num2) {
            return invoke(str, num.intValue(), num2.intValue());
        }

        @dza
        public final String invoke(@dza String str, int i, int i2) {
            if (i == 0) {
                String strSubstring = str.substring(i, i2);
                t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return okf.decapitalize(strSubstring, this.a);
            }
            String strSubstring2 = str.substring(i, i2);
            t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring2;
        }
    }

    public static final class c extends ah8 implements an6<String, Integer, Integer, String> {
        public final /* synthetic */ r19 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(r19 r19Var) {
            super(3);
            this.a = r19Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ String invoke(String str, Integer num, Integer num2) {
            return invoke(str, num.intValue(), num2.intValue());
        }

        @dza
        public final String invoke(@dza String str, int i, int i2) {
            String strSubstring = str.substring(i, i2);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return okf.toLowerCase(strSubstring, this.a);
        }
    }

    public static final class d extends ah8 implements an6<String, Integer, Integer, String> {
        public final /* synthetic */ r19 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(r19 r19Var) {
            super(3);
            this.a = r19Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ String invoke(String str, Integer num, Integer num2) {
            return invoke(str, num.intValue(), num2.intValue());
        }

        @dza
        public final String invoke(@dza String str, int i, int i2) {
            String strSubstring = str.substring(i, i2);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return okf.toUpperCase(strSubstring, this.a);
        }
    }

    @dza
    public static final iz AnnotatedString(@dza String str, @dza eaf eafVar, @k1b rwb rwbVar) {
        return new iz(str, s82.listOf(new iz.c(eafVar, 0, str.length())), rwbVar == null ? t82.emptyList() : s82.listOf(new iz.c(rwbVar, 0, str.length())));
    }

    public static /* synthetic */ iz AnnotatedString$default(String str, eaf eafVar, rwb rwbVar, int i, Object obj) {
        if ((i & 4) != 0) {
            rwbVar = null;
        }
        return AnnotatedString(str, eafVar, rwbVar);
    }

    @dza
    public static final iz buildAnnotatedString(@dza gm6<? super iz.a, u1h> gm6Var) {
        iz.a aVar = new iz.a(0, 1, null);
        gm6Var.invoke(aVar);
        return aVar.toAnnotatedString();
    }

    @dza
    public static final iz capitalize(@dza iz izVar, @dza r19 r19Var) {
        return na8.transform(izVar, new a(r19Var));
    }

    public static /* synthetic */ iz capitalize$default(iz izVar, r19 r19Var, int i, Object obj) {
        if ((i & 1) != 0) {
            r19Var = r19.c.getCurrent();
        }
        return capitalize(izVar, r19Var);
    }

    public static final boolean contains(int i, int i2, int i3, int i4) {
        if (i > i3 || i4 > i2) {
            return false;
        }
        if (i2 == i4) {
            if ((i3 == i4) != (i == i2)) {
                return false;
            }
        }
        return true;
    }

    @dza
    public static final iz decapitalize(@dza iz izVar, @dza r19 r19Var) {
        return na8.transform(izVar, new b(r19Var));
    }

    public static /* synthetic */ iz decapitalize$default(iz izVar, r19 r19Var, int i, Object obj) {
        if ((i & 1) != 0) {
            r19Var = r19.c.getCurrent();
        }
        return decapitalize(izVar, r19Var);
    }

    @dza
    public static final iz emptyAnnotatedString() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> List<iz.c<T>> filterRanges(List<? extends iz.c<? extends T>> list, int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("start (" + i + ") should be less than or equal to end (" + i2 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            iz.c<? extends T> cVar = list.get(i3);
            iz.c<? extends T> cVar2 = cVar;
            if (intersect(i, i2, cVar2.getStart(), cVar2.getEnd())) {
                arrayList.add(cVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            iz.c cVar3 = (iz.c) arrayList.get(i4);
            arrayList2.add(new iz.c(cVar3.getItem(), Math.max(i, cVar3.getStart()) - i, Math.min(i2, cVar3.getEnd()) - i, cVar3.getTag()));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<iz.c<? extends Object>> getLocalAnnotations(iz izVar, int i, int i2) {
        List<iz.c<? extends Object>> annotations$ui_text_release;
        if (i == i2 || (annotations$ui_text_release = izVar.getAnnotations$ui_text_release()) == null) {
            return null;
        }
        if (i == 0 && i2 >= izVar.getText().length()) {
            return annotations$ui_text_release;
        }
        ArrayList arrayList = new ArrayList(annotations$ui_text_release.size());
        int size = annotations$ui_text_release.size();
        for (int i3 = 0; i3 < size; i3++) {
            iz.c<? extends Object> cVar = annotations$ui_text_release.get(i3);
            iz.c<? extends Object> cVar2 = cVar;
            if (intersect(i, i2, cVar2.getStart(), cVar2.getEnd())) {
                arrayList.add(cVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            iz.c cVar3 = (iz.c) arrayList.get(i4);
            arrayList2.add(new iz.c(cVar3.getItem(), y6d.coerceIn(cVar3.getStart(), i, i2) - i, y6d.coerceIn(cVar3.getEnd(), i, i2) - i, cVar3.getTag()));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<iz.c<rwb>> getLocalParagraphStyles(iz izVar, int i, int i2) {
        List<iz.c<rwb>> paragraphStylesOrNull$ui_text_release;
        if (i == i2 || (paragraphStylesOrNull$ui_text_release = izVar.getParagraphStylesOrNull$ui_text_release()) == null) {
            return null;
        }
        if (i == 0 && i2 >= izVar.getText().length()) {
            return paragraphStylesOrNull$ui_text_release;
        }
        ArrayList arrayList = new ArrayList(paragraphStylesOrNull$ui_text_release.size());
        int size = paragraphStylesOrNull$ui_text_release.size();
        for (int i3 = 0; i3 < size; i3++) {
            iz.c<rwb> cVar = paragraphStylesOrNull$ui_text_release.get(i3);
            iz.c<rwb> cVar2 = cVar;
            if (intersect(i, i2, cVar2.getStart(), cVar2.getEnd())) {
                arrayList.add(cVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            iz.c cVar3 = (iz.c) arrayList.get(i4);
            arrayList2.add(new iz.c(cVar3.getItem(), y6d.coerceIn(cVar3.getStart(), i, i2) - i, y6d.coerceIn(cVar3.getEnd(), i, i2) - i));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<iz.c<eaf>> getLocalSpanStyles(iz izVar, int i, int i2) {
        List<iz.c<eaf>> spanStylesOrNull$ui_text_release;
        if (i == i2 || (spanStylesOrNull$ui_text_release = izVar.getSpanStylesOrNull$ui_text_release()) == null) {
            return null;
        }
        if (i == 0 && i2 >= izVar.getText().length()) {
            return spanStylesOrNull$ui_text_release;
        }
        ArrayList arrayList = new ArrayList(spanStylesOrNull$ui_text_release.size());
        int size = spanStylesOrNull$ui_text_release.size();
        for (int i3 = 0; i3 < size; i3++) {
            iz.c<eaf> cVar = spanStylesOrNull$ui_text_release.get(i3);
            iz.c<eaf> cVar2 = cVar;
            if (intersect(i, i2, cVar2.getStart(), cVar2.getEnd())) {
                arrayList.add(cVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            iz.c cVar3 = (iz.c) arrayList.get(i4);
            arrayList2.add(new iz.c(cVar3.getItem(), y6d.coerceIn(cVar3.getStart(), i, i2) - i, y6d.coerceIn(cVar3.getEnd(), i, i2) - i));
        }
        return arrayList2;
    }

    public static final boolean intersect(int i, int i2, int i3, int i4) {
        return Math.max(i, i3) < Math.min(i2, i4) || contains(i, i2, i3, i4) || contains(i3, i4, i, i2);
    }

    @dza
    public static final <T> List<T> mapEachParagraphStyle(@dza iz izVar, @dza rwb rwbVar, @dza wm6<? super iz, ? super iz.c<rwb>, ? extends T> wm6Var) {
        List<iz.c<rwb>> listNormalizedParagraphStyles = normalizedParagraphStyles(izVar, rwbVar);
        ArrayList arrayList = new ArrayList(listNormalizedParagraphStyles.size());
        int size = listNormalizedParagraphStyles.size();
        for (int i = 0; i < size; i++) {
            iz.c<rwb> cVar = listNormalizedParagraphStyles.get(i);
            arrayList.add(wm6Var.invoke(substringWithoutParagraphStyles(izVar, cVar.getStart(), cVar.getEnd()), cVar));
        }
        return arrayList;
    }

    @dza
    public static final List<iz.c<rwb>> normalizedParagraphStyles(@dza iz izVar, @dza rwb rwbVar) {
        int length = izVar.getText().length();
        List<iz.c<rwb>> paragraphStylesOrNull$ui_text_release = izVar.getParagraphStylesOrNull$ui_text_release();
        if (paragraphStylesOrNull$ui_text_release == null) {
            paragraphStylesOrNull$ui_text_release = t82.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = paragraphStylesOrNull$ui_text_release.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            iz.c<rwb> cVar = paragraphStylesOrNull$ui_text_release.get(i);
            rwb rwbVarComponent1 = cVar.component1();
            int iComponent2 = cVar.component2();
            int iComponent3 = cVar.component3();
            if (iComponent2 != i2) {
                arrayList.add(new iz.c(rwbVar, i2, iComponent2));
            }
            arrayList.add(new iz.c(rwbVar.merge(rwbVarComponent1), iComponent2, iComponent3));
            i++;
            i2 = iComponent3;
        }
        if (i2 != length) {
            arrayList.add(new iz.c(rwbVar, i2, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new iz.c(rwbVar, 0, 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iz substringWithoutParagraphStyles(iz izVar, int i, int i2) {
        String strSubstring;
        if (i != i2) {
            strSubstring = izVar.getText().substring(i, i2);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            strSubstring = "";
        }
        return new iz(strSubstring, getLocalSpanStyles(izVar, i, i2), null, null, 12, null);
    }

    @dza
    public static final iz toLowerCase(@dza iz izVar, @dza r19 r19Var) {
        return na8.transform(izVar, new c(r19Var));
    }

    public static /* synthetic */ iz toLowerCase$default(iz izVar, r19 r19Var, int i, Object obj) {
        if ((i & 1) != 0) {
            r19Var = r19.c.getCurrent();
        }
        return toLowerCase(izVar, r19Var);
    }

    @dza
    public static final iz toUpperCase(@dza iz izVar, @dza r19 r19Var) {
        return na8.transform(izVar, new d(r19Var));
    }

    public static /* synthetic */ iz toUpperCase$default(iz izVar, r19 r19Var, int i, Object obj) {
        if ((i & 1) != 0) {
            r19Var = r19.c.getCurrent();
        }
        return toUpperCase(izVar, r19Var);
    }

    @dza
    @n65
    public static final <R> R withAnnotation(@dza iz.a aVar, @dza String str, @dza String str2, @dza gm6<? super iz.a, ? extends R> gm6Var) {
        int iPushStringAnnotation = aVar.pushStringAnnotation(str, str2);
        try {
            return gm6Var.invoke(aVar);
        } finally {
            wp7.finallyStart(1);
            aVar.pop(iPushStringAnnotation);
            wp7.finallyEnd(1);
        }
    }

    @dza
    public static final <R> R withLink(@dza iz.a aVar, @dza eu8 eu8Var, @dza gm6<? super iz.a, ? extends R> gm6Var) {
        int iPushLink = aVar.pushLink(eu8Var);
        try {
            return gm6Var.invoke(aVar);
        } finally {
            wp7.finallyStart(1);
            aVar.pop(iPushLink);
            wp7.finallyEnd(1);
        }
    }

    @dza
    public static final <R> R withStyle(@dza iz.a aVar, @dza eaf eafVar, @dza gm6<? super iz.a, ? extends R> gm6Var) {
        int iPushStyle = aVar.pushStyle(eafVar);
        try {
            return gm6Var.invoke(aVar);
        } finally {
            wp7.finallyStart(1);
            aVar.pop(iPushStyle);
            wp7.finallyEnd(1);
        }
    }

    @dza
    @n65
    public static final <R> R withAnnotation(@dza iz.a aVar, @dza otg otgVar, @dza gm6<? super iz.a, ? extends R> gm6Var) {
        int iPushTtsAnnotation = aVar.pushTtsAnnotation(otgVar);
        try {
            return gm6Var.invoke(aVar);
        } finally {
            wp7.finallyStart(1);
            aVar.pop(iPushTtsAnnotation);
            wp7.finallyEnd(1);
        }
    }

    @dza
    public static final <R> R withStyle(@dza iz.a aVar, @dza rwb rwbVar, @dza gm6<? super iz.a, ? extends R> gm6Var) {
        int iPushStyle = aVar.pushStyle(rwbVar);
        try {
            return gm6Var.invoke(aVar);
        } finally {
            wp7.finallyStart(1);
            aVar.pop(iPushStyle);
            wp7.finallyEnd(1);
        }
    }

    @dza
    public static final iz AnnotatedString(@dza String str, @dza rwb rwbVar) {
        return new iz(str, t82.emptyList(), s82.listOf(new iz.c(rwbVar, 0, str.length())));
    }

    @qz3(message = "Use LinkAnnotation API for links instead", replaceWith = @bkd(expression = "withLink(, block)", imports = {}))
    @dza
    @n65
    public static final <R> R withAnnotation(@dza iz.a aVar, @dza m6h m6hVar, @dza gm6<? super iz.a, ? extends R> gm6Var) {
        int iPushUrlAnnotation = aVar.pushUrlAnnotation(m6hVar);
        try {
            return gm6Var.invoke(aVar);
        } finally {
            wp7.finallyStart(1);
            aVar.pop(iPushUrlAnnotation);
            wp7.finallyEnd(1);
        }
    }
}
