package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class jv8 extends j0 {
    public final iv8 a;
    public boolean b;
    public int c;

    public static class a extends k0 {
        @Override // defpackage.r41
        public x41 tryStart(c1c c1cVar, ni9 ni9Var) {
            q41 matchedBlockParser = ni9Var.getMatchedBlockParser();
            if (c1cVar.getIndent() >= e1c.k) {
                return x41.none();
            }
            b list = jv8.parseList(c1cVar.getLine(), c1cVar.getNextNonSpaceIndex(), c1cVar.getColumn() + c1cVar.getIndent(), ni9Var.getParagraphContent() != null);
            if (list == null) {
                return x41.none();
            }
            int i = list.b;
            iw8 iw8Var = new iw8(i - c1cVar.getColumn());
            if ((matchedBlockParser instanceof jv8) && jv8.listsMatch((iv8) matchedBlockParser.getBlock(), list.a)) {
                return x41.of(iw8Var).atColumn(i);
            }
            jv8 jv8Var = new jv8(list.a);
            list.a.setTight(true);
            return x41.of(jv8Var, iw8Var).atColumn(i);
        }
    }

    public static class b {
        public final iv8 a;
        public final int b;

        public b(iv8 iv8Var, int i) {
            this.a = iv8Var;
            this.b = i;
        }
    }

    public static class c {
        public final iv8 a;
        public final int b;

        public c(iv8 iv8Var, int i) {
            this.a = iv8Var;
            this.b = i;
        }
    }

    public jv8(iv8 iv8Var) {
        this.a = iv8Var;
    }

    private static boolean equals(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    private static boolean isSpaceTabOrEnd(CharSequence charSequence, int i) {
        char cCharAt;
        return i >= charSequence.length() || (cCharAt = charSequence.charAt(i)) == '\t' || cCharAt == ' ';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean listsMatch(iv8 iv8Var, iv8 iv8Var2) {
        if ((iv8Var instanceof rf1) && (iv8Var2 instanceof rf1)) {
            return equals(Character.valueOf(((rf1) iv8Var).getBulletMarker()), Character.valueOf(((rf1) iv8Var2).getBulletMarker()));
        }
        if ((iv8Var instanceof tqb) && (iv8Var2 instanceof tqb)) {
            return equals(Character.valueOf(((tqb) iv8Var).getDelimiter()), Character.valueOf(((tqb) iv8Var2).getDelimiter()));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b parseList(CharSequence charSequence, int i, int i2, boolean z) {
        boolean z2;
        c listMarker = parseListMarker(charSequence, i);
        if (listMarker == null) {
            return null;
        }
        iv8 iv8Var = listMarker.a;
        int i3 = listMarker.b;
        int i4 = i2 + (i3 - i);
        int length = charSequence.length();
        int iColumnsToNextTabStop = i4;
        while (true) {
            if (i3 >= length) {
                z2 = false;
                break;
            }
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt != '\t') {
                if (cCharAt != ' ') {
                    z2 = true;
                    break;
                }
                iColumnsToNextTabStop++;
            } else {
                iColumnsToNextTabStop += e1c.columnsToNextTabStop(iColumnsToNextTabStop);
            }
            i3++;
        }
        if (z && (((iv8Var instanceof tqb) && ((tqb) iv8Var).getStartNumber() != 1) || !z2)) {
            return null;
        }
        if (!z2 || iColumnsToNextTabStop - i4 > e1c.k) {
            iColumnsToNextTabStop = i4 + 1;
        }
        return new b(iv8Var, iColumnsToNextTabStop);
    }

    private static c parseListMarker(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt != '*' && cCharAt != '+' && cCharAt != '-') {
            return parseOrderedList(charSequence, i);
        }
        int i2 = i + 1;
        if (!isSpaceTabOrEnd(charSequence, i2)) {
            return null;
        }
        rf1 rf1Var = new rf1();
        rf1Var.setBulletMarker(cCharAt);
        return new c(rf1Var, i2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:5:0x0009  */
    private static c parseOrderedList(CharSequence charSequence, int i) {
        int i2;
        int length = charSequence.length();
        int i3 = 0;
        for (int i4 = i; i4 < length; i4++) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt != ')' || cCharAt == '.') {
                if (i3 >= 1) {
                    i2 = i4 + 1;
                    if (isSpaceTabOrEnd(charSequence, i2)) {
                        String string = charSequence.subSequence(i, i4).toString();
                        tqb tqbVar = new tqb();
                        tqbVar.setStartNumber(Integer.parseInt(string));
                        tqbVar.setDelimiter(cCharAt);
                        return new c(tqbVar, i2);
                    }
                }
                return null;
            }
            switch (cCharAt) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    i3++;
                    if (i3 > 9) {
                        return null;
                    }
                    break;
                    break;
                default:
                    return null;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 != ')') {
                }
                if (i3 >= 1) {
                    i2 = i4 + 1;
                    if (isSpaceTabOrEnd(charSequence, i2)) {
                        String string2 = charSequence.subSequence(i, i4).toString();
                        tqb tqbVar2 = new tqb();
                        tqbVar2.setStartNumber(Integer.parseInt(string2));
                        tqbVar2.setDelimiter(cCharAt2);
                        return new c(tqbVar2, i2);
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean canContain(f41 f41Var) {
        if (!(f41Var instanceof hw8)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.a.setTight(false);
            this.b = false;
        }
        return true;
    }

    @Override // defpackage.q41
    public f41 getBlock() {
        return this.a;
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean isContainer() {
        return true;
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        if (c1cVar.isBlank()) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return h41.atIndex(c1cVar.getIndex());
    }
}
