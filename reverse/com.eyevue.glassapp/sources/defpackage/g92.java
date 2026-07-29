package defpackage;

import android.graphics.Color;
import android.util.TimingLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class g92 {
    public static final String g = "ColorCutQuantizer";
    public static final boolean h = false;
    public static final int i = -3;
    public static final int j = -2;
    public static final int k = -1;
    public static final int l = 5;
    public static final int m = 31;
    public static final Comparator<b> n = new a();
    public final int[] a;
    public final int[] b;
    public final List<hwb.e> c;
    public final hwb.c[] e;
    public final float[] f = new float[3];

    @l1b
    public final TimingLogger d = null;

    public static class a implements Comparator<b> {
        @Override // java.util.Comparator
        public int compare(b bVar, b bVar2) {
            return bVar2.g() - bVar.g();
        }
    }

    public class b {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
            c();
        }

        public final boolean a() {
            return e() > 1;
        }

        public final int b() {
            int iF = f();
            g92 g92Var = g92.this;
            int[] iArr = g92Var.a;
            int[] iArr2 = g92Var.b;
            g92.c(iArr, iF, this.a, this.b);
            Arrays.sort(iArr, this.a, this.b + 1);
            g92.c(iArr, iF, this.a, this.b);
            int i = this.c / 2;
            int i2 = this.a;
            int i3 = 0;
            while (true) {
                int i4 = this.b;
                if (i2 > i4) {
                    return this.a;
                }
                i3 += iArr2[iArr[i2]];
                if (i3 >= i) {
                    return Math.min(i4 - 1, i2);
                }
                i2++;
            }
        }

        public final void c() {
            g92 g92Var = g92.this;
            int[] iArr = g92Var.a;
            int[] iArr2 = g92Var.b;
            int i = Integer.MAX_VALUE;
            int i2 = Integer.MIN_VALUE;
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = 0;
            int i6 = Integer.MAX_VALUE;
            int i7 = Integer.MAX_VALUE;
            for (int i8 = this.a; i8 <= this.b; i8++) {
                int i9 = iArr[i8];
                i5 += iArr2[i9];
                int iF = g92.f(i9);
                int iE = g92.e(i9);
                int iD = g92.d(i9);
                if (iF > i2) {
                    i2 = iF;
                }
                if (iF < i) {
                    i = iF;
                }
                if (iE > i3) {
                    i3 = iE;
                }
                if (iE < i6) {
                    i6 = iE;
                }
                if (iD > i4) {
                    i4 = iD;
                }
                if (iD < i7) {
                    i7 = iD;
                }
            }
            this.d = i;
            this.e = i2;
            this.f = i6;
            this.g = i3;
            this.h = i7;
            this.i = i4;
            this.c = i5;
        }

        public final hwb.e d() {
            g92 g92Var = g92.this;
            int[] iArr = g92Var.a;
            int[] iArr2 = g92Var.b;
            int iF = 0;
            int i = 0;
            int iE = 0;
            int iD = 0;
            for (int i2 = this.a; i2 <= this.b; i2++) {
                int i3 = iArr[i2];
                int i4 = iArr2[i3];
                i += i4;
                iF += g92.f(i3) * i4;
                iE += g92.e(i3) * i4;
                iD += i4 * g92.d(i3);
            }
            float f = i;
            return new hwb.e(g92.a(Math.round(iF / f), Math.round(iE / f), Math.round(iD / f)), i);
        }

        public final int e() {
            return (this.b + 1) - this.a;
        }

        public final int f() {
            int i = this.e - this.d;
            int i2 = this.g - this.f;
            int i3 = this.i - this.h;
            if (i < i2 || i < i3) {
                return (i2 < i || i2 < i3) ? -1 : -2;
            }
            return -3;
        }

        public final int g() {
            return ((this.e - this.d) + 1) * ((this.g - this.f) + 1) * ((this.i - this.h) + 1);
        }

        public final b h() {
            if (!a()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int iB = b();
            b bVar = g92.this.new b(iB + 1, this.b);
            this.b = iB;
            c();
            return bVar;
        }
    }

    public g92(int[] iArr, int i2, hwb.c[] cVarArr) {
        this.e = cVarArr;
        int[] iArr2 = new int[32768];
        this.b = iArr2;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int iQuantizeFromRgb888 = quantizeFromRgb888(iArr[i3]);
            iArr[i3] = iQuantizeFromRgb888;
            iArr2[iQuantizeFromRgb888] = iArr2[iQuantizeFromRgb888] + 1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 32768; i5++) {
            if (iArr2[i5] > 0 && shouldIgnoreColor(i5)) {
                iArr2[i5] = 0;
            }
            if (iArr2[i5] > 0) {
                i4++;
            }
        }
        int[] iArr3 = new int[i4];
        this.a = iArr3;
        int i6 = 0;
        for (int i7 = 0; i7 < 32768; i7++) {
            if (iArr2[i7] > 0) {
                iArr3[i6] = i7;
                i6++;
            }
        }
        if (i4 > i2) {
            this.c = quantizePixels(i2);
            return;
        }
        this.c = new ArrayList();
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = iArr3[i8];
            this.c.add(new hwb.e(approximateToRgb888(i9), iArr2[i9]));
        }
    }

    public static int a(int i2, int i3, int i4) {
        return Color.rgb(modifyWordWidth(i2, 5, 8), modifyWordWidth(i3, 5, 8), modifyWordWidth(i4, 5, 8));
    }

    private static int approximateToRgb888(int i2) {
        return a(f(i2), e(i2), d(i2));
    }

    public static void c(int[] iArr, int i2, int i3, int i4) {
        if (i2 == -2) {
            while (i3 <= i4) {
                int i5 = iArr[i3];
                iArr[i3] = d(i5) | (e(i5) << 10) | (f(i5) << 5);
                i3++;
            }
            return;
        }
        if (i2 != -1) {
            return;
        }
        while (i3 <= i4) {
            int i6 = iArr[i3];
            iArr[i3] = f(i6) | (d(i6) << 10) | (e(i6) << 5);
            i3++;
        }
    }

    public static int d(int i2) {
        return i2 & 31;
    }

    public static int e(int i2) {
        return (i2 >> 5) & 31;
    }

    public static int f(int i2) {
        return (i2 >> 10) & 31;
    }

    private List<hwb.e> generateAverageColors(Collection<b> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<b> it = collection.iterator();
        while (it.hasNext()) {
            hwb.e eVarD = it.next().d();
            if (!shouldIgnoreColor(eVarD)) {
                arrayList.add(eVarD);
            }
        }
        return arrayList;
    }

    private static int modifyWordWidth(int i2, int i3, int i4) {
        return (i4 > i3 ? i2 << (i4 - i3) : i2 >> (i3 - i4)) & ((1 << i4) - 1);
    }

    private static int quantizeFromRgb888(int i2) {
        return modifyWordWidth(Color.blue(i2), 8, 5) | (modifyWordWidth(Color.red(i2), 8, 5) << 10) | (modifyWordWidth(Color.green(i2), 8, 5) << 5);
    }

    private List<hwb.e> quantizePixels(int i2) {
        PriorityQueue<b> priorityQueue = new PriorityQueue<>(i2, n);
        priorityQueue.offer(new b(0, this.a.length - 1));
        splitBoxes(priorityQueue, i2);
        return generateAverageColors(priorityQueue);
    }

    private boolean shouldIgnoreColor(int i2) {
        int iApproximateToRgb888 = approximateToRgb888(i2);
        za2.colorToHSL(iApproximateToRgb888, this.f);
        return shouldIgnoreColor(iApproximateToRgb888, this.f);
    }

    private void splitBoxes(PriorityQueue<b> priorityQueue, int i2) {
        b bVarPoll;
        while (priorityQueue.size() < i2 && (bVarPoll = priorityQueue.poll()) != null && bVarPoll.a()) {
            priorityQueue.offer(bVarPoll.h());
            priorityQueue.offer(bVarPoll);
        }
    }

    public List<hwb.e> b() {
        return this.c;
    }

    private boolean shouldIgnoreColor(hwb.e eVar) {
        return shouldIgnoreColor(eVar.getRgb(), eVar.getHsl());
    }

    private boolean shouldIgnoreColor(int i2, float[] fArr) {
        hwb.c[] cVarArr = this.e;
        if (cVarArr != null && cVarArr.length > 0) {
            int length = cVarArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (!this.e[i3].isAllowed(i2, fArr)) {
                    return true;
                }
            }
        }
        return false;
    }
}
