package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class kz6 {
    public static final boolean a = false;
    public static final boolean b = false;

    public static mrh findDependents(iu2 iu2Var, int i, ArrayList<mrh> arrayList, mrh mrhVar) {
        int iFindGroupInDependents;
        int i2 = i == 0 ? iu2Var.S0 : iu2Var.T0;
        if (i2 != -1 && (mrhVar == null || i2 != mrhVar.b)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                mrh mrhVar2 = arrayList.get(i3);
                if (mrhVar2.getId() == i2) {
                    if (mrhVar != null) {
                        mrhVar.moveTo(i, mrhVar2);
                        arrayList.remove(mrhVar);
                    }
                    mrhVar = mrhVar2;
                    break;
                }
            }
        } else if (i2 != -1) {
            return mrhVar;
        }
        if (mrhVar == null) {
            if ((iu2Var instanceof g77) && (iFindGroupInDependents = ((g77) iu2Var).findGroupInDependents(i)) != -1) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    mrh mrhVar3 = arrayList.get(i4);
                    if (mrhVar3.getId() == iFindGroupInDependents) {
                        mrhVar = mrhVar3;
                        break;
                    }
                }
            }
            if (mrhVar == null) {
                mrhVar = new mrh(i);
            }
            arrayList.add(mrhVar);
        }
        if (mrhVar.add(iu2Var)) {
            if (iu2Var instanceof a17) {
                a17 a17Var = (a17) iu2Var;
                a17Var.getAnchor().findDependents(a17Var.getOrientation() == 0 ? 1 : 0, arrayList, mrhVar);
            }
            if (i == 0) {
                iu2Var.S0 = mrhVar.getId();
                iu2Var.Q.findDependents(i, arrayList, mrhVar);
                iu2Var.S.findDependents(i, arrayList, mrhVar);
            } else {
                iu2Var.T0 = mrhVar.getId();
                iu2Var.R.findDependents(i, arrayList, mrhVar);
                iu2Var.U.findDependents(i, arrayList, mrhVar);
                iu2Var.T.findDependents(i, arrayList, mrhVar);
            }
            iu2Var.X.findDependents(i, arrayList, mrhVar);
        }
        return mrhVar;
    }

    private static mrh findGroup(ArrayList<mrh> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mrh mrhVar = arrayList.get(i2);
            if (i == mrhVar.b) {
                return mrhVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0353  */
    public static boolean simpleSolvingPass(ju2 ju2Var, wt0.b bVar) {
        mrh mrhVar;
        boolean z;
        boolean z2;
        mrh mrhVar2;
        ArrayList<iu2> children = ju2Var.getChildren();
        int size = children.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iu2 iu2Var = children.get(i2);
            if (!validInGroup(ju2Var.getHorizontalDimensionBehaviour(), ju2Var.getVerticalDimensionBehaviour(), iu2Var.getHorizontalDimensionBehaviour(), iu2Var.getVerticalDimensionBehaviour()) || (iu2Var instanceof hu5)) {
                return false;
            }
        }
        zea zeaVar = ju2Var.G1;
        if (zeaVar != null) {
            zeaVar.Q++;
        }
        int i3 = 0;
        ArrayList arrayList = null;
        ArrayList<g77> arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList<g77> arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i3 < size) {
            iu2 iu2Var2 = children.get(i3);
            if (!validInGroup(ju2Var.getHorizontalDimensionBehaviour(), ju2Var.getVerticalDimensionBehaviour(), iu2Var2.getHorizontalDimensionBehaviour(), iu2Var2.getVerticalDimensionBehaviour())) {
                ju2.measure(i, iu2Var2, bVar, ju2Var.f2, wt0.a.k);
            }
            boolean z3 = iu2Var2 instanceof a17;
            if (z3) {
                a17 a17Var = (a17) iu2Var2;
                if (a17Var.getOrientation() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(a17Var);
                }
                if (a17Var.getOrientation() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(a17Var);
                }
            }
            if (iu2Var2 instanceof g77) {
                if (iu2Var2 instanceof ao0) {
                    ao0 ao0Var = (ao0) iu2Var2;
                    if (ao0Var.getOrientation() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(ao0Var);
                    }
                    if (ao0Var.getOrientation() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(ao0Var);
                    }
                } else {
                    g77 g77Var = (g77) iu2Var2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(g77Var);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(g77Var);
                }
            }
            if (iu2Var2.Q.f == null && iu2Var2.S.f == null && !z3 && !(iu2Var2 instanceof ao0)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(iu2Var2);
            }
            if (iu2Var2.R.f == null && iu2Var2.T.f == null && iu2Var2.U.f == null && !z3 && !(iu2Var2 instanceof ao0)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(iu2Var2);
            }
            i3++;
            i = 0;
        }
        ArrayList<mrh> arrayList7 = new ArrayList<>();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                findDependents((a17) it.next(), 0, arrayList7, null);
            }
        }
        int i4 = 0;
        mrh mrhVar3 = null;
        if (arrayList2 != null) {
            for (g77 g77Var2 : arrayList2) {
                mrh mrhVarFindDependents = findDependents(g77Var2, i4, arrayList7, mrhVar3);
                g77Var2.addDependents(arrayList7, i4, mrhVarFindDependents);
                mrhVarFindDependents.cleanup(arrayList7);
                i4 = 0;
                mrhVar3 = null;
            }
        }
        cu2 anchor = ju2Var.getAnchor(cu2.b.LEFT);
        if (anchor.getDependents() != null) {
            Iterator<cu2> it2 = anchor.getDependents().iterator();
            while (it2.hasNext()) {
                findDependents(it2.next().d, 0, arrayList7, null);
            }
        }
        cu2 anchor2 = ju2Var.getAnchor(cu2.b.RIGHT);
        if (anchor2.getDependents() != null) {
            Iterator<cu2> it3 = anchor2.getDependents().iterator();
            while (it3.hasNext()) {
                findDependents(it3.next().d, 0, arrayList7, null);
            }
        }
        cu2 anchor3 = ju2Var.getAnchor(cu2.b.CENTER);
        if (anchor3.getDependents() != null) {
            Iterator<cu2> it4 = anchor3.getDependents().iterator();
            while (it4.hasNext()) {
                findDependents(it4.next().d, 0, arrayList7, null);
            }
        }
        mrh mrhVar4 = null;
        if (arrayList5 != null) {
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                findDependents((iu2) it5.next(), 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                findDependents((a17) it6.next(), 1, arrayList7, null);
            }
        }
        int i5 = 1;
        if (arrayList4 != null) {
            for (g77 g77Var3 : arrayList4) {
                mrh mrhVarFindDependents2 = findDependents(g77Var3, i5, arrayList7, mrhVar4);
                g77Var3.addDependents(arrayList7, i5, mrhVarFindDependents2);
                mrhVarFindDependents2.cleanup(arrayList7);
                i5 = 1;
                mrhVar4 = null;
            }
        }
        cu2 anchor4 = ju2Var.getAnchor(cu2.b.TOP);
        if (anchor4.getDependents() != null) {
            Iterator<cu2> it7 = anchor4.getDependents().iterator();
            while (it7.hasNext()) {
                findDependents(it7.next().d, 1, arrayList7, null);
            }
        }
        cu2 anchor5 = ju2Var.getAnchor(cu2.b.BASELINE);
        if (anchor5.getDependents() != null) {
            Iterator<cu2> it8 = anchor5.getDependents().iterator();
            while (it8.hasNext()) {
                findDependents(it8.next().d, 1, arrayList7, null);
            }
        }
        cu2 anchor6 = ju2Var.getAnchor(cu2.b.BOTTOM);
        if (anchor6.getDependents() != null) {
            Iterator<cu2> it9 = anchor6.getDependents().iterator();
            while (it9.hasNext()) {
                findDependents(it9.next().d, 1, arrayList7, null);
            }
        }
        cu2 anchor7 = ju2Var.getAnchor(cu2.b.CENTER);
        if (anchor7.getDependents() != null) {
            Iterator<cu2> it10 = anchor7.getDependents().iterator();
            while (it10.hasNext()) {
                findDependents(it10.next().d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                findDependents((iu2) it11.next(), 1, arrayList7, null);
            }
        }
        for (int i6 = 0; i6 < size; i6++) {
            iu2 iu2Var3 = children.get(i6);
            if (iu2Var3.oppositeDimensionsTied()) {
                mrh mrhVarFindGroup = findGroup(arrayList7, iu2Var3.S0);
                mrh mrhVarFindGroup2 = findGroup(arrayList7, iu2Var3.T0);
                if (mrhVarFindGroup != null && mrhVarFindGroup2 != null) {
                    mrhVarFindGroup.moveTo(0, mrhVarFindGroup2);
                    mrhVarFindGroup2.setOrientation(2);
                    arrayList7.remove(mrhVarFindGroup);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (ju2Var.getHorizontalDimensionBehaviour() == iu2.b.WRAP_CONTENT) {
            mrhVar = null;
            int i7 = 0;
            for (mrh mrhVar5 : arrayList7) {
                if (mrhVar5.getOrientation() != 1) {
                    mrhVar5.setAuthoritative(false);
                    int iMeasureWrap = mrhVar5.measureWrap(ju2Var.getSystem(), 0);
                    if (iMeasureWrap > i7) {
                        mrhVar = mrhVar5;
                        i7 = iMeasureWrap;
                    }
                }
            }
            if (mrhVar != null) {
                ju2Var.setHorizontalDimensionBehaviour(iu2.b.FIXED);
                ju2Var.setWidth(i7);
                mrhVar.setAuthoritative(true);
            } else {
                mrhVar = null;
            }
        } else {
            mrhVar = null;
        }
        if (ju2Var.getVerticalDimensionBehaviour() == iu2.b.WRAP_CONTENT) {
            mrh mrhVar6 = null;
            int i8 = 0;
            for (mrh mrhVar7 : arrayList7) {
                if (mrhVar7.getOrientation() != 0) {
                    mrhVar7.setAuthoritative(false);
                    int iMeasureWrap2 = mrhVar7.measureWrap(ju2Var.getSystem(), 1);
                    if (iMeasureWrap2 > i8) {
                        mrhVar6 = mrhVar7;
                        i8 = iMeasureWrap2;
                    }
                }
            }
            z = false;
            z2 = true;
            if (mrhVar6 != null) {
                ju2Var.setVerticalDimensionBehaviour(iu2.b.FIXED);
                ju2Var.setHeight(i8);
                mrhVar6.setAuthoritative(true);
                mrhVar2 = mrhVar6;
            }
            return (mrhVar == null || mrhVar2 != null) ? z2 : z;
        }
        z = false;
        z2 = true;
        mrhVar2 = null;
        if (mrhVar == null) {
        }
    }

    public static boolean validInGroup(iu2.b bVar, iu2.b bVar2, iu2.b bVar3, iu2.b bVar4) {
        iu2.b bVar5;
        iu2.b bVar6;
        iu2.b bVar7 = iu2.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = iu2.b.WRAP_CONTENT) || (bVar3 == iu2.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = iu2.b.WRAP_CONTENT) || (bVar4 == iu2.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
