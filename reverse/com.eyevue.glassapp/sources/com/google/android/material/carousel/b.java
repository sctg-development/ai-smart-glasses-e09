package com.google.android.material.carousel;

import defpackage.qy;
import defpackage.rq1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static final int h = -1;
    public final a a;
    public final List<a> b;
    public final List<a> c;
    public final float[] d;
    public final float[] e;
    public final float f;
    public final float g;

    private b(a aVar, List<a> list, List<a> list2) {
        this.a = aVar;
        this.b = Collections.unmodifiableList(list);
        this.c = Collections.unmodifiableList(list2);
        float f = list.get(list.size() - 1).c().a - aVar.c().a;
        this.f = f;
        float f2 = aVar.h().a - list2.get(list2.size() - 1).h().a;
        this.g = f2;
        this.d = getStateStepInterpolationPoints(f, list, true);
        this.e = getStateStepInterpolationPoints(f2, list2, false);
    }

    public static b a(rq1 rq1Var, a aVar) {
        return new b(aVar, getStateStepsLeft(aVar), getStateStepsRight(rq1Var, aVar));
    }

    private static int findFirstInBoundsKeylineIndex(a aVar) {
        for (int i = 0; i < aVar.e().size(); i++) {
            if (aVar.e().get(i).b >= 0.0f) {
                return i;
            }
        }
        return -1;
    }

    private static int findFirstIndexAfterLastFocalKeylineWithMask(a aVar, float f) {
        for (int iG = aVar.g(); iG < aVar.e().size(); iG++) {
            if (f == aVar.e().get(iG).c) {
                return iG;
            }
        }
        return aVar.e().size() - 1;
    }

    private static int findLastInBoundsKeylineIndex(rq1 rq1Var, a aVar) {
        for (int size = aVar.e().size() - 1; size >= 0; size--) {
            if (aVar.e().get(size).b <= rq1Var.getContainerWidth()) {
                return size;
            }
        }
        return -1;
    }

    private static int findLastIndexBeforeFirstFocalKeylineWithMask(a aVar, float f) {
        for (int iB = aVar.b() - 1; iB >= 0; iB--) {
            if (f == aVar.e().get(iB).c) {
                return iB;
            }
        }
        return 0;
    }

    private static float[] getStateStepInterpolationPoints(float f, List<a> list, boolean z) {
        int size = list.size();
        float[] fArr = new float[size];
        int i = 1;
        while (i < size) {
            int i2 = i - 1;
            a aVar = list.get(i2);
            a aVar2 = list.get(i);
            fArr[i] = i == size + (-1) ? 1.0f : fArr[i2] + ((z ? aVar2.c().a - aVar.c().a : aVar.h().a - aVar2.h().a) / f);
            i++;
        }
        return fArr;
    }

    private static List<a> getStateStepsLeft(a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        int iFindFirstInBoundsKeylineIndex = findFirstInBoundsKeylineIndex(aVar);
        if (!isFirstFocalItemAtLeftOfContainer(aVar) && iFindFirstInBoundsKeylineIndex != -1) {
            int iB = (aVar.b() - 1) - iFindFirstInBoundsKeylineIndex;
            float f = aVar.c().b - (aVar.c().d / 2.0f);
            for (int i = 0; i <= iB; i++) {
                a aVar2 = (a) arrayList.get(arrayList.size() - 1);
                int size = aVar.e().size() - 1;
                int i2 = (iFindFirstInBoundsKeylineIndex + i) - 1;
                if (i2 >= 0) {
                    size = findFirstIndexAfterLastFocalKeylineWithMask(aVar2, aVar.e().get(i2).c) - 1;
                }
                arrayList.add(moveKeylineAndCreateKeylineState(aVar2, iFindFirstInBoundsKeylineIndex, size, f, (aVar.b() - i) - 1, (aVar.g() - i) - 1));
            }
        }
        return arrayList;
    }

    private static List<a> getStateStepsRight(rq1 rq1Var, a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        int iFindLastInBoundsKeylineIndex = findLastInBoundsKeylineIndex(rq1Var, aVar);
        if (!isLastFocalItemAtRightOfContainer(rq1Var, aVar) && iFindLastInBoundsKeylineIndex != -1) {
            int iG = iFindLastInBoundsKeylineIndex - aVar.g();
            float f = aVar.c().b - (aVar.c().d / 2.0f);
            for (int i = 0; i < iG; i++) {
                a aVar2 = (a) arrayList.get(arrayList.size() - 1);
                int i2 = (iFindLastInBoundsKeylineIndex - i) + 1;
                arrayList.add(moveKeylineAndCreateKeylineState(aVar2, iFindLastInBoundsKeylineIndex, i2 < aVar.e().size() ? findLastIndexBeforeFirstFocalKeylineWithMask(aVar2, aVar.e().get(i2).c) + 1 : 0, f, aVar.b() + i + 1, aVar.g() + i + 1));
            }
        }
        return arrayList;
    }

    private static boolean isFirstFocalItemAtLeftOfContainer(a aVar) {
        return aVar.a().b - (aVar.a().d / 2.0f) <= 0.0f || aVar.a() == aVar.c();
    }

    private static boolean isLastFocalItemAtRightOfContainer(rq1 rq1Var, a aVar) {
        return aVar.f().b + (aVar.f().d / 2.0f) >= ((float) rq1Var.getContainerWidth()) || aVar.f() == aVar.h();
    }

    private static a lerp(List<a> list, float f, float[] fArr) {
        int size = list.size();
        float f2 = fArr[0];
        int i = 1;
        while (i < size) {
            float f3 = fArr[i];
            if (f <= f3) {
                return a.i(list.get(i - 1), list.get(i), qy.lerp(0.0f, 1.0f, f2, f3, f));
            }
            i++;
            f2 = f3;
        }
        return list.get(0);
    }

    private static a moveKeylineAndCreateKeylineState(a aVar, int i, int i2, float f, int i3, int i4) {
        ArrayList arrayList = new ArrayList(aVar.e());
        arrayList.add(i2, (a.c) arrayList.remove(i));
        a.b bVar = new a.b(aVar.d());
        int i5 = 0;
        while (i5 < arrayList.size()) {
            a.c cVar = (a.c) arrayList.get(i5);
            float f2 = cVar.d;
            bVar.b((f2 / 2.0f) + f, cVar.c, f2, i5 >= i3 && i5 <= i4);
            f += cVar.d;
            i5++;
        }
        return bVar.e();
    }

    public a b() {
        return this.a;
    }

    public a c() {
        List<a> list = this.b;
        return list.get(list.size() - 1);
    }

    public a d() {
        List<a> list = this.c;
        return list.get(list.size() - 1);
    }

    public a getShiftedState(float f, float f2, float f3) {
        float f4 = this.f + f2;
        float f5 = f3 - this.g;
        if (f < f4) {
            return lerp(this.b, qy.lerp(1.0f, 0.0f, f2, f4, f), this.d);
        }
        if (f <= f5) {
            return this.a;
        }
        return lerp(this.c, qy.lerp(0.0f, 1.0f, f5, f3, f), this.e);
    }
}
