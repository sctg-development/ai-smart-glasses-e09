package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class pu8 {
    public final int a;
    public Object[] b;
    public Object[] c;
    public volatile int d;
    public int e;

    public pu8(int capacityHint) {
        this.a = capacityHint;
    }

    public void add(Object o) {
        if (this.d == 0) {
            Object[] objArr = new Object[this.a + 1];
            this.b = objArr;
            this.c = objArr;
            objArr[0] = o;
            this.e = 1;
            this.d = 1;
            return;
        }
        int i = this.e;
        int i2 = this.a;
        if (i != i2) {
            this.c[i] = o;
            this.e = i + 1;
            this.d++;
        } else {
            Object[] objArr2 = new Object[i2 + 1];
            objArr2[0] = o;
            this.c[i2] = objArr2;
            this.c = objArr2;
            this.e = 1;
            this.d++;
        }
    }

    public Object[] head() {
        return this.b;
    }

    public int size() {
        return this.d;
    }

    public String toString() {
        int i = this.a;
        int i2 = this.d;
        ArrayList arrayList = new ArrayList(i2 + 1);
        Object[] objArrHead = head();
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            arrayList.add(objArrHead[i4]);
            i3++;
            i4++;
            if (i4 == i) {
                objArrHead = (Object[]) objArrHead[i];
                i4 = 0;
            }
        }
        return arrayList.toString();
    }
}
