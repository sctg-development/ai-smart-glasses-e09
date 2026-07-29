package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class r40 extends oa3 {
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 3;
    public final double[] d;
    public a[] e;
    public boolean f = true;

    public static class a {
        public static final String s = "Arc";
        public static double[] t = new double[91];
        public static final double u = 0.001d;
        public double[] a;
        public double b;
        public double c;
        public double d;
        public double e;
        public double f;
        public double g;
        public double h;
        public double i;
        public double j;
        public double k;
        public double l;
        public double m;
        public double n;
        public double o;
        public double p;
        public boolean q;
        public boolean r;

        public a(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            this.r = false;
            this.q = i == 1;
            this.c = d;
            this.d = d2;
            this.i = 1.0d / (d2 - d);
            if (3 == i) {
                this.r = true;
            }
            double d7 = d5 - d3;
            double d8 = d6 - d4;
            if (!this.r && Math.abs(d7) >= 0.001d && Math.abs(d8) >= 0.001d) {
                this.a = new double[101];
                boolean z = this.q;
                this.j = d7 * ((double) (z ? -1 : 1));
                this.k = d8 * ((double) (z ? 1 : -1));
                this.l = z ? d5 : d3;
                this.m = z ? d4 : d6;
                buildTable(d3, d4, d5, d6);
                this.n = this.b * this.i;
                return;
            }
            this.r = true;
            this.e = d3;
            this.f = d5;
            this.g = d4;
            this.h = d6;
            double dHypot = Math.hypot(d8, d7);
            this.b = dHypot;
            this.n = dHypot * this.i;
            double d9 = this.d;
            double d10 = this.c;
            this.l = d7 / (d9 - d10);
            this.m = d8 / (d9 - d10);
        }

        private void buildTable(double d, double d2, double d3, double d4) {
            double dHypot;
            double d5 = d3 - d;
            double d6 = d2 - d4;
            int i = 0;
            double d7 = 0.0d;
            double d8 = 0.0d;
            double d9 = 0.0d;
            while (true) {
                double[] dArr = t;
                if (i >= dArr.length) {
                    break;
                }
                double d10 = d7;
                double radians = Math.toRadians((((double) i) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d5;
                double dCos = Math.cos(radians) * d6;
                if (i > 0) {
                    dHypot = Math.hypot(dSin - d8, dCos - d9) + d10;
                    t[i] = dHypot;
                } else {
                    dHypot = d10;
                }
                i++;
                d9 = dCos;
                d7 = dHypot;
                d8 = dSin;
            }
            double d11 = d7;
            this.b = d11;
            int i2 = 0;
            while (true) {
                double[] dArr2 = t;
                if (i2 >= dArr2.length) {
                    break;
                }
                dArr2[i2] = dArr2[i2] / d11;
                i2++;
            }
            int i3 = 0;
            while (true) {
                double[] dArr3 = this.a;
                if (i3 >= dArr3.length) {
                    return;
                }
                double length = ((double) i3) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(t, length);
                if (iBinarySearch >= 0) {
                    this.a[i3] = ((double) iBinarySearch) / ((double) (t.length - 1));
                } else if (iBinarySearch == -1) {
                    this.a[i3] = 0.0d;
                } else {
                    int i4 = -iBinarySearch;
                    int i5 = i4 - 2;
                    double[] dArr4 = t;
                    double d12 = dArr4[i5];
                    this.a[i3] = (((double) i5) + ((length - d12) / (dArr4[i4 - 1] - d12))) / ((double) (dArr4.length - 1));
                }
                i3++;
            }
        }

        public double a() {
            double d = this.j * this.p;
            double dHypot = this.n / Math.hypot(d, (-this.k) * this.o);
            if (this.q) {
                d = -d;
            }
            return d * dHypot;
        }

        public double b() {
            double d = this.j * this.p;
            double d2 = (-this.k) * this.o;
            double dHypot = this.n / Math.hypot(d, d2);
            return this.q ? (-d2) * dHypot : d2 * dHypot;
        }

        public double c() {
            return this.l + (this.j * this.o);
        }

        public double d() {
            return this.m + (this.k * this.p);
        }

        public double e(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.a;
            double length = d * ((double) (dArr.length - 1));
            int i = (int) length;
            double d2 = length - ((double) i);
            double d3 = dArr[i];
            return d3 + (d2 * (dArr[i + 1] - d3));
        }

        public void f(double d) {
            double dE = e((this.q ? this.d - d : d - this.c) * this.i) * 1.5707963267948966d;
            this.o = Math.sin(dE);
            this.p = Math.cos(dE);
        }

        public double getLinearDX(double d) {
            return this.l;
        }

        public double getLinearDY(double d) {
            return this.m;
        }

        public double getLinearX(double d) {
            double d2 = (d - this.c) * this.i;
            double d3 = this.e;
            return d3 + (d2 * (this.f - d3));
        }

        public double getLinearY(double d) {
            double d2 = (d - this.c) * this.i;
            double d3 = this.g;
            return d3 + (d2 * (this.h - d3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    public r40(int[] iArr, double[] dArr, double[][] dArr2) {
        this.d = dArr;
        this.e = new a[dArr.length - 1];
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (true) {
            a[] aVarArr = this.e;
            if (i4 >= aVarArr.length) {
                return;
            }
            int i5 = iArr[i4];
            if (i5 == 0) {
                i3 = 3;
            } else if (i5 == 1) {
                i2 = 1;
                i3 = i2;
            } else {
                if (i5 != 2) {
                    if (i5 == 3) {
                        if (i2 != 1) {
                            i2 = 1;
                        }
                        i3 = i2;
                    }
                }
                i2 = 2;
                i3 = i2;
            }
            double d = dArr[i4];
            int i6 = i4 + 1;
            double d2 = dArr[i6];
            double[] dArr3 = dArr2[i4];
            double d3 = dArr3[0];
            double d4 = dArr3[1];
            double[] dArr4 = dArr2[i6];
            aVarArr[i4] = new a(i3, d, d2, d3, d4, dArr4[0], dArr4[1]);
            i4 = i6;
        }
    }

    @Override // defpackage.oa3
    public void getPos(double d, double[] dArr) {
        if (this.f) {
            a[] aVarArr = this.e;
            a aVar = aVarArr[0];
            double d2 = aVar.c;
            if (d < d2) {
                double d3 = d - d2;
                if (aVar.r) {
                    dArr[0] = aVar.getLinearX(d2) + (this.e[0].getLinearDX(d2) * d3);
                    dArr[1] = this.e[0].getLinearY(d2) + (d3 * this.e[0].getLinearDY(d2));
                    return;
                } else {
                    aVar.f(d2);
                    dArr[0] = this.e[0].c() + (this.e[0].a() * d3);
                    dArr[1] = this.e[0].d() + (d3 * this.e[0].b());
                    return;
                }
            }
            if (d > aVarArr[aVarArr.length - 1].d) {
                double d4 = aVarArr[aVarArr.length - 1].d;
                double d5 = d - d4;
                int length = aVarArr.length - 1;
                a aVar2 = aVarArr[length];
                if (aVar2.r) {
                    dArr[0] = aVar2.getLinearX(d4) + (this.e[length].getLinearDX(d4) * d5);
                    dArr[1] = this.e[length].getLinearY(d4) + (d5 * this.e[length].getLinearDY(d4));
                    return;
                } else {
                    aVar2.f(d);
                    dArr[0] = this.e[length].c() + (this.e[length].a() * d5);
                    dArr[1] = this.e[length].d() + (d5 * this.e[length].b());
                    return;
                }
            }
        } else {
            a[] aVarArr2 = this.e;
            double d6 = aVarArr2[0].c;
            if (d < d6) {
                d = d6;
            }
            if (d > aVarArr2[aVarArr2.length - 1].d) {
                d = aVarArr2[aVarArr2.length - 1].d;
            }
        }
        int i2 = 0;
        while (true) {
            a[] aVarArr3 = this.e;
            if (i2 >= aVarArr3.length) {
                return;
            }
            a aVar3 = aVarArr3[i2];
            if (d <= aVar3.d) {
                if (aVar3.r) {
                    dArr[0] = aVar3.getLinearX(d);
                    dArr[1] = this.e[i2].getLinearY(d);
                    return;
                } else {
                    aVar3.f(d);
                    dArr[0] = this.e[i2].c();
                    dArr[1] = this.e[i2].d();
                    return;
                }
            }
            i2++;
        }
    }

    @Override // defpackage.oa3
    public void getSlope(double d, double[] dArr) {
        a[] aVarArr = this.e;
        double d2 = aVarArr[0].c;
        if (d < d2) {
            d = d2;
        } else if (d > aVarArr[aVarArr.length - 1].d) {
            d = aVarArr[aVarArr.length - 1].d;
        }
        int i2 = 0;
        while (true) {
            a[] aVarArr2 = this.e;
            if (i2 >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i2];
            if (d <= aVar.d) {
                if (aVar.r) {
                    dArr[0] = aVar.getLinearDX(d);
                    dArr[1] = this.e[i2].getLinearDY(d);
                    return;
                } else {
                    aVar.f(d);
                    dArr[0] = this.e[i2].a();
                    dArr[1] = this.e[i2].b();
                    return;
                }
            }
            i2++;
        }
    }

    @Override // defpackage.oa3
    public double[] getTimePoints() {
        return this.d;
    }

    @Override // defpackage.oa3
    public double getSlope(double d, int i2) {
        a[] aVarArr = this.e;
        int i3 = 0;
        double d2 = aVarArr[0].c;
        if (d < d2) {
            d = d2;
        }
        if (d > aVarArr[aVarArr.length - 1].d) {
            d = aVarArr[aVarArr.length - 1].d;
        }
        while (true) {
            a[] aVarArr2 = this.e;
            if (i3 >= aVarArr2.length) {
                return Double.NaN;
            }
            a aVar = aVarArr2[i3];
            if (d <= aVar.d) {
                if (aVar.r) {
                    if (i2 == 0) {
                        return aVar.getLinearDX(d);
                    }
                    return aVar.getLinearDY(d);
                }
                aVar.f(d);
                if (i2 == 0) {
                    return this.e[i3].a();
                }
                return this.e[i3].b();
            }
            i3++;
        }
    }

    @Override // defpackage.oa3
    public void getPos(double d, float[] fArr) {
        if (this.f) {
            a[] aVarArr = this.e;
            a aVar = aVarArr[0];
            double d2 = aVar.c;
            if (d < d2) {
                double d3 = d - d2;
                if (aVar.r) {
                    fArr[0] = (float) (aVar.getLinearX(d2) + (this.e[0].getLinearDX(d2) * d3));
                    fArr[1] = (float) (this.e[0].getLinearY(d2) + (d3 * this.e[0].getLinearDY(d2)));
                    return;
                } else {
                    aVar.f(d2);
                    fArr[0] = (float) (this.e[0].c() + (this.e[0].a() * d3));
                    fArr[1] = (float) (this.e[0].d() + (d3 * this.e[0].b()));
                    return;
                }
            }
            if (d > aVarArr[aVarArr.length - 1].d) {
                double d4 = aVarArr[aVarArr.length - 1].d;
                double d5 = d - d4;
                int length = aVarArr.length - 1;
                a aVar2 = aVarArr[length];
                if (aVar2.r) {
                    fArr[0] = (float) (aVar2.getLinearX(d4) + (this.e[length].getLinearDX(d4) * d5));
                    fArr[1] = (float) (this.e[length].getLinearY(d4) + (d5 * this.e[length].getLinearDY(d4)));
                    return;
                } else {
                    aVar2.f(d);
                    fArr[0] = (float) this.e[length].c();
                    fArr[1] = (float) this.e[length].d();
                    return;
                }
            }
        } else {
            a[] aVarArr2 = this.e;
            double d6 = aVarArr2[0].c;
            if (d < d6) {
                d = d6;
            } else if (d > aVarArr2[aVarArr2.length - 1].d) {
                d = aVarArr2[aVarArr2.length - 1].d;
            }
        }
        int i2 = 0;
        while (true) {
            a[] aVarArr3 = this.e;
            if (i2 >= aVarArr3.length) {
                return;
            }
            a aVar3 = aVarArr3[i2];
            if (d <= aVar3.d) {
                if (aVar3.r) {
                    fArr[0] = (float) aVar3.getLinearX(d);
                    fArr[1] = (float) this.e[i2].getLinearY(d);
                    return;
                } else {
                    aVar3.f(d);
                    fArr[0] = (float) this.e[i2].c();
                    fArr[1] = (float) this.e[i2].d();
                    return;
                }
            }
            i2++;
        }
    }

    @Override // defpackage.oa3
    public double getPos(double d, int i2) {
        double linearY;
        double linearDY;
        double d2;
        double dB;
        double linearY2;
        double linearDY2;
        int i3 = 0;
        if (this.f) {
            a[] aVarArr = this.e;
            a aVar = aVarArr[0];
            double d3 = aVar.c;
            if (d < d3) {
                double d4 = d - d3;
                if (aVar.r) {
                    if (i2 == 0) {
                        linearY2 = aVar.getLinearX(d3);
                        linearDY2 = this.e[0].getLinearDX(d3);
                    } else {
                        linearY2 = aVar.getLinearY(d3);
                        linearDY2 = this.e[0].getLinearDY(d3);
                    }
                    return linearY2 + (d4 * linearDY2);
                }
                aVar.f(d3);
                if (i2 == 0) {
                    d2 = this.e[0].c();
                    dB = this.e[0].a();
                } else {
                    d2 = this.e[0].d();
                    dB = this.e[0].b();
                }
                return d2 + (d4 * dB);
            }
            if (d > aVarArr[aVarArr.length - 1].d) {
                double d5 = aVarArr[aVarArr.length - 1].d;
                double d6 = d - d5;
                int length = aVarArr.length - 1;
                if (i2 == 0) {
                    linearY = aVarArr[length].getLinearX(d5);
                    linearDY = this.e[length].getLinearDX(d5);
                } else {
                    linearY = aVarArr[length].getLinearY(d5);
                    linearDY = this.e[length].getLinearDY(d5);
                }
                return linearY + (d6 * linearDY);
            }
        } else {
            a[] aVarArr2 = this.e;
            double d7 = aVarArr2[0].c;
            if (d < d7) {
                d = d7;
            } else if (d > aVarArr2[aVarArr2.length - 1].d) {
                d = aVarArr2[aVarArr2.length - 1].d;
            }
        }
        while (true) {
            a[] aVarArr3 = this.e;
            if (i3 >= aVarArr3.length) {
                return Double.NaN;
            }
            a aVar2 = aVarArr3[i3];
            if (d <= aVar2.d) {
                if (aVar2.r) {
                    if (i2 == 0) {
                        return aVar2.getLinearX(d);
                    }
                    return aVar2.getLinearY(d);
                }
                aVar2.f(d);
                if (i2 == 0) {
                    return this.e[i3].c();
                }
                return this.e[i3].d();
            }
            i3++;
        }
    }
}
