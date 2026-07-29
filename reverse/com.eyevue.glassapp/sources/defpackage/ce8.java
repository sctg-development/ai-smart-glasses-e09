package defpackage;

import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ce8 {

    public static class a {
        public static final int d = 999;
        public int[] a = new int[101];
        public qa3[] b = new qa3[101];
        public int c;

        public a() {
            clear();
        }

        public void append(int i, qa3 qa3Var) {
            if (this.b[i] != null) {
                remove(i);
            }
            this.b[i] = qa3Var;
            int[] iArr = this.a;
            int i2 = this.c;
            this.c = i2 + 1;
            iArr[i2] = i;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.a, 999);
            Arrays.fill(this.b, (Object) null);
            this.c = 0;
        }

        public void dump() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.a, this.c)));
            printStream.print("K: [");
            int i = 0;
            while (i < this.c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "" : ", ");
                sb.append(valueAt(i));
                printStream2.print(sb.toString());
                i++;
            }
            System.out.println("]");
        }

        public int keyAt(int i) {
            return this.a[i];
        }

        public void remove(int i) {
            this.b[i] = null;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = this.c;
                if (i2 >= i4) {
                    this.c = i4 - 1;
                    return;
                }
                int[] iArr = this.a;
                if (i == iArr[i2]) {
                    iArr[i2] = 999;
                    i3++;
                }
                if (i2 != i3) {
                    iArr[i2] = iArr[i3];
                }
                i3++;
                i2++;
            }
        }

        public int size() {
            return this.c;
        }

        public qa3 valueAt(int i) {
            return this.b[this.a[i]];
        }
    }

    public static class b {
        public static final int d = 999;
        public int[] a = new int[101];
        public qd3[] b = new qd3[101];
        public int c;

        public b() {
            clear();
        }

        public void append(int i, qd3 qd3Var) {
            if (this.b[i] != null) {
                remove(i);
            }
            this.b[i] = qd3Var;
            int[] iArr = this.a;
            int i2 = this.c;
            this.c = i2 + 1;
            iArr[i2] = i;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.a, 999);
            Arrays.fill(this.b, (Object) null);
            this.c = 0;
        }

        public void dump() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.a, this.c)));
            printStream.print("K: [");
            int i = 0;
            while (i < this.c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "" : ", ");
                sb.append(valueAt(i));
                printStream2.print(sb.toString());
                i++;
            }
            System.out.println("]");
        }

        public int keyAt(int i) {
            return this.a[i];
        }

        public void remove(int i) {
            this.b[i] = null;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = this.c;
                if (i2 >= i4) {
                    this.c = i4 - 1;
                    return;
                }
                int[] iArr = this.a;
                if (i == iArr[i2]) {
                    iArr[i2] = 999;
                    i3++;
                }
                if (i2 != i3) {
                    iArr[i2] = iArr[i3];
                }
                i3++;
                i2++;
            }
        }

        public int size() {
            return this.c;
        }

        public qd3 valueAt(int i) {
            return this.b[this.a[i]];
        }
    }

    public static class c {
        public static final int d = 999;
        public int[] a = new int[101];
        public float[][] b = new float[101][];
        public int c;

        public c() {
            clear();
        }

        public void append(int i, float[] fArr) {
            if (this.b[i] != null) {
                remove(i);
            }
            this.b[i] = fArr;
            int[] iArr = this.a;
            int i2 = this.c;
            this.c = i2 + 1;
            iArr[i2] = i;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.a, 999);
            Arrays.fill(this.b, (Object) null);
            this.c = 0;
        }

        public void dump() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.a, this.c)));
            printStream.print("K: [");
            int i = 0;
            while (i < this.c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "" : ", ");
                sb.append(Arrays.toString(valueAt(i)));
                printStream2.print(sb.toString());
                i++;
            }
            System.out.println("]");
        }

        public int keyAt(int i) {
            return this.a[i];
        }

        public void remove(int i) {
            this.b[i] = null;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = this.c;
                if (i2 >= i4) {
                    this.c = i4 - 1;
                    return;
                }
                int[] iArr = this.a;
                if (i == iArr[i2]) {
                    iArr[i2] = 999;
                    i3++;
                }
                if (i2 != i3) {
                    iArr[i2] = iArr[i3];
                }
                i3++;
                i2++;
            }
        }

        public int size() {
            return this.c;
        }

        public float[] valueAt(int i) {
            return this.b[this.a[i]];
        }
    }
}
