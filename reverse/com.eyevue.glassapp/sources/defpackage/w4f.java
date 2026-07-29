package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class w4f {
    public static final Comparator<b> h = new Comparator() { // from class: u4f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return w4f.lambda$static$0((w4f.b) obj, (w4f.b) obj2);
        }
    };
    public static final Comparator<b> i = new Comparator() { // from class: v4f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return w4f.lambda$static$1((w4f.b) obj, (w4f.b) obj2);
        }
    };
    public static final int j = -1;
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 5;
    public final int a;
    public int e;
    public int f;
    public int g;
    public final b[] c = new b[5];
    public final ArrayList<b> b = new ArrayList<>();
    public int d = -1;

    public static class b {
        public int a;
        public int b;
        public float c;

        private b() {
        }
    }

    public w4f(int i2) {
        this.a = i2;
    }

    private void ensureSortedByIndex() {
        if (this.d != 1) {
            Collections.sort(this.b, h);
            this.d = 1;
        }
    }

    private void ensureSortedByValue() {
        if (this.d != 0) {
            Collections.sort(this.b, i);
            this.d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$0(b bVar, b bVar2) {
        return bVar.a - bVar2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$1(b bVar, b bVar2) {
        return Float.compare(bVar.c, bVar2.c);
    }

    public void addSample(int i2, float f) {
        b bVar;
        ensureSortedByIndex();
        int i3 = this.g;
        if (i3 > 0) {
            b[] bVarArr = this.c;
            int i4 = i3 - 1;
            this.g = i4;
            bVar = bVarArr[i4];
        } else {
            bVar = new b();
        }
        int i5 = this.e;
        this.e = i5 + 1;
        bVar.a = i5;
        bVar.b = i2;
        bVar.c = f;
        this.b.add(bVar);
        this.f += i2;
        while (true) {
            int i6 = this.f;
            int i7 = this.a;
            if (i6 <= i7) {
                return;
            }
            int i8 = i6 - i7;
            b bVar2 = this.b.get(0);
            int i9 = bVar2.b;
            if (i9 <= i8) {
                this.f -= i9;
                this.b.remove(0);
                int i10 = this.g;
                if (i10 < 5) {
                    b[] bVarArr2 = this.c;
                    this.g = i10 + 1;
                    bVarArr2[i10] = bVar2;
                }
            } else {
                bVar2.b = i9 - i8;
                this.f -= i8;
            }
        }
    }

    public float getPercentile(float f) {
        ensureSortedByValue();
        float f2 = f * this.f;
        int i2 = 0;
        for (int i3 = 0; i3 < this.b.size(); i3++) {
            b bVar = this.b.get(i3);
            i2 += bVar.b;
            if (i2 >= f2) {
                return bVar.c;
            }
        }
        if (this.b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<b> arrayList = this.b;
        return arrayList.get(arrayList.size() - 1).c;
    }

    public void reset() {
        this.b.clear();
        this.d = -1;
        this.e = 0;
        this.f = 0;
    }
}
