package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPathNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathNode.kt\nandroidx/compose/ui/graphics/vector/PathNodeKt\n*L\n1#1,419:1\n338#1,7:420\n338#1,7:427\n338#1,7:434\n338#1,7:441\n338#1,7:448\n338#1,7:455\n338#1,7:462\n338#1,7:469\n338#1,7:476\n338#1,7:483\n338#1,7:490\n338#1,7:497\n338#1,7:504\n338#1,7:511\n338#1,7:518\n338#1,7:525\n*S KotlinDebug\n*F\n+ 1 PathNode.kt\nandroidx/compose/ui/graphics/vector/PathNodeKt\n*L\n158#1:420,7\n167#1:427,7\n171#1:434,7\n180#1:441,7\n189#1:448,7\n198#1:455,7\n207#1:462,7\n223#1:469,7\n234#1:476,7\n248#1:483,7\n262#1:490,7\n276#1:497,7\n285#1:504,7\n294#1:511,7\n303#1:518,7\n315#1:525,7\n*E\n"})
public final class t2c {
    public static final int A = 4;
    public static final int B = 2;
    public static final int C = 7;
    public static final char a = 'z';
    public static final char b = 'Z';
    public static final char c = 'm';
    public static final char d = 'M';
    public static final char e = 'l';
    public static final char f = 'L';
    public static final char g = 'h';
    public static final char h = 'H';
    public static final char i = 'v';
    public static final char j = 'V';
    public static final char k = 'c';
    public static final char l = 'C';
    public static final char m = 's';
    public static final char n = 'S';
    public static final char o = 'q';
    public static final char p = 'Q';
    public static final char q = 't';
    public static final char r = 'T';
    public static final char s = 'a';
    public static final char t = 'A';
    public static final int u = 2;
    public static final int v = 2;
    public static final int w = 1;
    public static final int x = 1;
    public static final int y = 6;
    public static final int z = 4;

    public static final void addPathNodes(char c2, @dza ArrayList<r2c> arrayList, @dza float[] fArr, int i2) {
        if (c2 == 'z' || c2 == 'Z') {
            arrayList.add(r2c.b.c);
            return;
        }
        if (c2 == 'm') {
            pathRelativeMoveNodeFromArgs(arrayList, fArr, i2);
            return;
        }
        if (c2 == 'M') {
            pathMoveNodeFromArgs(arrayList, fArr, i2);
            return;
        }
        int i3 = 0;
        if (c2 == 'l') {
            int i4 = i2 - 2;
            while (i3 <= i4) {
                arrayList.add(new r2c.m(fArr[i3], fArr[i3 + 1]));
                i3 += 2;
            }
            return;
        }
        if (c2 == 'L') {
            int i5 = i2 - 2;
            while (i3 <= i5) {
                arrayList.add(new r2c.e(fArr[i3], fArr[i3 + 1]));
                i3 += 2;
            }
            return;
        }
        if (c2 == 'h') {
            int i6 = i2 - 1;
            while (i3 <= i6) {
                arrayList.add(new r2c.l(fArr[i3]));
                i3++;
            }
            return;
        }
        if (c2 == 'H') {
            int i7 = i2 - 1;
            while (i3 <= i7) {
                arrayList.add(new r2c.d(fArr[i3]));
                i3++;
            }
            return;
        }
        if (c2 == 'v') {
            int i8 = i2 - 1;
            while (i3 <= i8) {
                arrayList.add(new r2c.r(fArr[i3]));
                i3++;
            }
            return;
        }
        if (c2 == 'V') {
            int i9 = i2 - 1;
            while (i3 <= i9) {
                arrayList.add(new r2c.s(fArr[i3]));
                i3++;
            }
            return;
        }
        if (c2 == 'c') {
            int i10 = i2 - 6;
            while (i3 <= i10) {
                arrayList.add(new r2c.k(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3], fArr[i3 + 4], fArr[i3 + 5]));
                i3 += 6;
            }
            return;
        }
        if (c2 == 'C') {
            int i11 = i2 - 6;
            while (i3 <= i11) {
                arrayList.add(new r2c.c(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3], fArr[i3 + 4], fArr[i3 + 5]));
                i3 += 6;
            }
            return;
        }
        if (c2 == 's') {
            int i12 = i2 - 4;
            while (i3 <= i12) {
                arrayList.add(new r2c.p(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3]));
                i3 += 4;
            }
            return;
        }
        if (c2 == 'S') {
            int i13 = i2 - 4;
            while (i3 <= i13) {
                arrayList.add(new r2c.h(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3]));
                i3 += 4;
            }
            return;
        }
        if (c2 == 'q') {
            int i14 = i2 - 4;
            while (i3 <= i14) {
                arrayList.add(new r2c.o(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3]));
                i3 += 4;
            }
            return;
        }
        if (c2 == 'Q') {
            int i15 = i2 - 4;
            while (i3 <= i15) {
                arrayList.add(new r2c.g(fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3]));
                i3 += 4;
            }
            return;
        }
        if (c2 == 't') {
            int i16 = i2 - 2;
            while (i3 <= i16) {
                arrayList.add(new r2c.q(fArr[i3], fArr[i3 + 1]));
                i3 += 2;
            }
            return;
        }
        if (c2 == 'T') {
            int i17 = i2 - 2;
            while (i3 <= i17) {
                arrayList.add(new r2c.i(fArr[i3], fArr[i3 + 1]));
                i3 += 2;
            }
            return;
        }
        if (c2 == 'a') {
            int i18 = i2 - 7;
            for (int i19 = 0; i19 <= i18; i19 += 7) {
                arrayList.add(new r2c.j(fArr[i19], fArr[i19 + 1], fArr[i19 + 2], Float.compare(fArr[i19 + 3], 0.0f) != 0, Float.compare(fArr[i19 + 4], 0.0f) != 0, fArr[i19 + 5], fArr[i19 + 6]));
            }
            return;
        }
        if (c2 != 'A') {
            throw new IllegalArgumentException("Unknown command for: " + c2);
        }
        int i20 = i2 - 7;
        for (int i21 = 0; i21 <= i20; i21 += 7) {
            arrayList.add(new r2c.a(fArr[i21], fArr[i21 + 1], fArr[i21 + 2], Float.compare(fArr[i21 + 3], 0.0f) != 0, Float.compare(fArr[i21 + 4], 0.0f) != 0, fArr[i21 + 5], fArr[i21 + 6]));
        }
    }

    private static final void pathMoveNodeFromArgs(List<r2c> list, float[] fArr, int i2) {
        int i3 = i2 - 2;
        if (i3 >= 0) {
            list.add(new r2c.f(fArr[0], fArr[1]));
            for (int i4 = 2; i4 <= i3; i4 += 2) {
                list.add(new r2c.e(fArr[i4], fArr[i4 + 1]));
            }
        }
    }

    private static final void pathNodesFromArgs(List<r2c> list, float[] fArr, int i2, int i3, wm6<? super float[], ? super Integer, ? extends r2c> wm6Var) {
        int i4 = i2 - i3;
        int i5 = 0;
        while (i5 <= i4) {
            list.add(wm6Var.invoke(fArr, Integer.valueOf(i5)));
            i5 += i3;
        }
    }

    private static final void pathRelativeMoveNodeFromArgs(List<r2c> list, float[] fArr, int i2) {
        int i3 = i2 - 2;
        if (i3 >= 0) {
            list.add(new r2c.n(fArr[0], fArr[1]));
            for (int i4 = 2; i4 <= i3; i4 += 2) {
                list.add(new r2c.m(fArr[i4], fArr[i4 + 1]));
            }
        }
    }
}
