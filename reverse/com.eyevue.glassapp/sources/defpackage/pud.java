package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class pud {
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static int k;
    public nrh c;
    public nrh d;
    public int f;
    public int g;
    public int a = 0;
    public boolean b = false;
    public ArrayList<nrh> e = new ArrayList<>();

    public pud(nrh nrhVar, int i2) {
        this.c = null;
        this.d = null;
        int i3 = k;
        this.f = i3;
        k = i3 + 1;
        this.c = nrhVar;
        this.d = nrhVar;
        this.g = i2;
    }

    private boolean defineTerminalWidget(nrh nrhVar, int i2) {
        pz3 pz3Var;
        nrh nrhVar2;
        pz3 pz3Var2;
        nrh nrhVar3;
        if (!nrhVar.b.g[i2]) {
            return false;
        }
        for (jz3 jz3Var : nrhVar.h.k) {
            if ((jz3Var instanceof pz3) && (nrhVar3 = (pz3Var2 = (pz3) jz3Var).d) != nrhVar && pz3Var2 == nrhVar3.h) {
                if (nrhVar instanceof sr1) {
                    Iterator<nrh> it = ((sr1) nrhVar).k.iterator();
                    while (it.hasNext()) {
                        defineTerminalWidget(it.next(), i2);
                    }
                } else if (!(nrhVar instanceof f77)) {
                    nrhVar.b.g[i2] = false;
                }
                defineTerminalWidget(pz3Var2.d, i2);
            }
        }
        for (jz3 jz3Var2 : nrhVar.i.k) {
            if ((jz3Var2 instanceof pz3) && (nrhVar2 = (pz3Var = (pz3) jz3Var2).d) != nrhVar && pz3Var == nrhVar2.h) {
                if (nrhVar instanceof sr1) {
                    Iterator<nrh> it2 = ((sr1) nrhVar).k.iterator();
                    while (it2.hasNext()) {
                        defineTerminalWidget(it2.next(), i2);
                    }
                } else if (!(nrhVar instanceof f77)) {
                    nrhVar.b.g[i2] = false;
                }
                defineTerminalWidget(pz3Var.d, i2);
            }
        }
        return false;
    }

    private long traverseEnd(pz3 pz3Var, long j2) {
        nrh nrhVar = pz3Var.d;
        if (nrhVar instanceof f77) {
            return j2;
        }
        int size = pz3Var.k.size();
        long jMin = j2;
        for (int i2 = 0; i2 < size; i2++) {
            jz3 jz3Var = pz3Var.k.get(i2);
            if (jz3Var instanceof pz3) {
                pz3 pz3Var2 = (pz3) jz3Var;
                if (pz3Var2.d != nrhVar) {
                    jMin = Math.min(jMin, traverseEnd(pz3Var2, ((long) pz3Var2.f) + j2));
                }
            }
        }
        if (pz3Var != nrhVar.i) {
            return jMin;
        }
        long wrapDimension = j2 - nrhVar.getWrapDimension();
        return Math.min(Math.min(jMin, traverseEnd(nrhVar.h, wrapDimension)), wrapDimension - ((long) nrhVar.h.f));
    }

    private long traverseStart(pz3 pz3Var, long j2) {
        nrh nrhVar = pz3Var.d;
        if (nrhVar instanceof f77) {
            return j2;
        }
        int size = pz3Var.k.size();
        long jMax = j2;
        for (int i2 = 0; i2 < size; i2++) {
            jz3 jz3Var = pz3Var.k.get(i2);
            if (jz3Var instanceof pz3) {
                pz3 pz3Var2 = (pz3) jz3Var;
                if (pz3Var2.d != nrhVar) {
                    jMax = Math.max(jMax, traverseStart(pz3Var2, ((long) pz3Var2.f) + j2));
                }
            }
        }
        if (pz3Var != nrhVar.h) {
            return jMax;
        }
        long wrapDimension = j2 + nrhVar.getWrapDimension();
        return Math.max(Math.max(jMax, traverseStart(nrhVar.i, wrapDimension)), wrapDimension - ((long) nrhVar.i.f));
    }

    public void add(nrh nrhVar) {
        this.e.add(nrhVar);
        this.d = nrhVar;
    }

    public long computeWrapSize(ju2 ju2Var, int i2) {
        long wrapDimension;
        int i3;
        nrh nrhVar = this.c;
        if (nrhVar instanceof sr1) {
            if (((sr1) nrhVar).f != i2) {
                return 0L;
            }
        } else if (i2 == 0) {
            if (!(nrhVar instanceof a97)) {
                return 0L;
            }
        } else if (!(nrhVar instanceof mdh)) {
            return 0L;
        }
        pz3 pz3Var = (i2 == 0 ? ju2Var.e : ju2Var.f).h;
        pz3 pz3Var2 = (i2 == 0 ? ju2Var.e : ju2Var.f).i;
        boolean zContains = nrhVar.h.l.contains(pz3Var);
        boolean zContains2 = this.c.i.l.contains(pz3Var2);
        long wrapDimension2 = this.c.getWrapDimension();
        if (zContains && zContains2) {
            long jTraverseStart = traverseStart(this.c.h, 0L);
            long jTraverseEnd = traverseEnd(this.c.i, 0L);
            long j2 = jTraverseStart - wrapDimension2;
            nrh nrhVar2 = this.c;
            int i4 = nrhVar2.i.f;
            if (j2 >= (-i4)) {
                j2 += (long) i4;
            }
            int i5 = nrhVar2.h.f;
            long j3 = ((-jTraverseEnd) - wrapDimension2) - ((long) i5);
            if (j3 >= i5) {
                j3 -= (long) i5;
            }
            float biasPercent = nrhVar2.b.getBiasPercent(i2);
            float f = biasPercent > 0.0f ? (long) ((j3 / biasPercent) + (j2 / (1.0f - biasPercent))) : 0L;
            long j4 = ((long) ((f * biasPercent) + 0.5f)) + wrapDimension2 + ((long) ((f * (1.0f - biasPercent)) + 0.5f));
            nrh nrhVar3 = this.c;
            wrapDimension = ((long) nrhVar3.h.f) + j4;
            i3 = nrhVar3.i.f;
        } else {
            if (zContains) {
                pz3 pz3Var3 = this.c.h;
                return Math.max(traverseStart(pz3Var3, pz3Var3.f), ((long) this.c.h.f) + wrapDimension2);
            }
            if (zContains2) {
                pz3 pz3Var4 = this.c.i;
                return Math.max(-traverseEnd(pz3Var4, pz3Var4.f), ((long) (-this.c.i.f)) + wrapDimension2);
            }
            nrh nrhVar4 = this.c;
            wrapDimension = ((long) nrhVar4.h.f) + nrhVar4.getWrapDimension();
            i3 = this.c.i.f;
        }
        return wrapDimension - ((long) i3);
    }

    public void defineTerminalWidgets(boolean z, boolean z2) {
        if (z) {
            nrh nrhVar = this.c;
            if (nrhVar instanceof a97) {
                defineTerminalWidget(nrhVar, 0);
            }
        }
        if (z2) {
            nrh nrhVar2 = this.c;
            if (nrhVar2 instanceof mdh) {
                defineTerminalWidget(nrhVar2, 1);
            }
        }
    }
}
