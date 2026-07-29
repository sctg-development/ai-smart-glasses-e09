package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e2g {
    public static final void delete(@dza d2g d2gVar, int i, int i2) {
        d2gVar.replace(i, i2, "");
    }

    public static final void findCommonPrefixAndSuffix(@dza CharSequence charSequence, @dza CharSequence charSequence2, @dza en6<? super Integer, ? super Integer, ? super Integer, ? super Integer, u1h> en6Var) {
        int i;
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int i2 = 0;
        if (charSequence.length() <= 0 || charSequence2.length() <= 0) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            boolean z = false;
            while (true) {
                if (i2 == 0) {
                    if (charSequence.charAt(i3) == charSequence2.charAt(i)) {
                        i3++;
                        i++;
                    } else {
                        i2 = 1;
                    }
                }
                if (!z) {
                    if (charSequence.charAt(length - 1) == charSequence2.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z = true;
                    }
                }
                if (i3 >= length || i >= length2 || (i2 != 0 && z)) {
                    break;
                }
            }
            i2 = i3;
        }
        if (i2 < length || i < length2) {
            en6Var.invoke(Integer.valueOf(i2), Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(length2));
        }
    }

    @u55
    public static final void forEachChange(@dza d2g.a aVar, @dza wm6<? super e6g, ? super e6g, u1h> wm6Var) {
        for (int i = 0; i < aVar.getChangeCount(); i++) {
            wm6Var.invoke(e6g.m1541boximpl(aVar.mo1212getRangejx7JFs(i)), e6g.m1541boximpl(aVar.mo1211getOriginalRangejx7JFs(i)));
        }
    }

    @u55
    public static final void forEachChangeReversed(@dza d2g.a aVar, @dza wm6<? super e6g, ? super e6g, u1h> wm6Var) {
        for (int changeCount = aVar.getChangeCount() - 1; changeCount >= 0; changeCount--) {
            wm6Var.invoke(e6g.m1541boximpl(aVar.mo1212getRangejx7JFs(changeCount)), e6g.m1541boximpl(aVar.mo1211getOriginalRangejx7JFs(changeCount)));
        }
    }

    public static final void insert(@dza d2g d2gVar, int i, @dza String str) {
        d2gVar.replace(i, i, str);
    }

    public static final void placeCursorAtEnd(@dza d2g d2gVar) {
        d2gVar.placeCursorBeforeCharAt(d2gVar.getLength());
    }

    public static final void selectAll(@dza d2g d2gVar) {
        d2gVar.m1209setSelection5zctL8(f6g.TextRange(0, d2gVar.getLength()));
    }
}
