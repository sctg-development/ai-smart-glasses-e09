package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class r69 {
    public static tj5 a(tj5 tj5Var) {
        assertFieldFilterOrCompositeFilter(tj5Var);
        if (isSingleFieldFilter(tj5Var)) {
            return tj5Var;
        }
        bn2 bn2Var = (bn2) tj5Var;
        List<tj5> filters = bn2Var.getFilters();
        if (filters.size() == 1) {
            return a(filters.get(0));
        }
        if (bn2Var.isFlat()) {
            return bn2Var;
        }
        ArrayList<tj5> arrayList = new ArrayList();
        Iterator<tj5> it = filters.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (tj5 tj5Var2 : arrayList) {
            if (tj5Var2 instanceof hg5) {
                arrayList2.add(tj5Var2);
            } else if (tj5Var2 instanceof bn2) {
                bn2 bn2Var2 = (bn2) tj5Var2;
                if (bn2Var2.getOperator().equals(bn2Var.getOperator())) {
                    arrayList2.addAll(bn2Var2.getFilters());
                } else {
                    arrayList2.add(bn2Var2);
                }
            }
        }
        return arrayList2.size() == 1 ? (tj5) arrayList2.get(0) : new bn2(arrayList2, bn2Var.getOperator());
    }

    private static tj5 applyDistribution(hg5 hg5Var, hg5 hg5Var2) {
        return new bn2(Arrays.asList(hg5Var, hg5Var2), bn2.a.AND);
    }

    private static void assertFieldFilterOrCompositeFilter(tj5 tj5Var) {
        n80.hardAssert((tj5Var instanceof hg5) || (tj5Var instanceof bn2), "Only field filters and composite filters are accepted.", new Object[0]);
    }

    public static tj5 b(tj5 tj5Var, tj5 tj5Var2) {
        tj5 tj5VarApplyDistribution;
        assertFieldFilterOrCompositeFilter(tj5Var);
        assertFieldFilterOrCompositeFilter(tj5Var2);
        boolean z = tj5Var instanceof hg5;
        if (z && (tj5Var2 instanceof hg5)) {
            tj5VarApplyDistribution = applyDistribution((hg5) tj5Var, (hg5) tj5Var2);
        } else if (z && (tj5Var2 instanceof bn2)) {
            tj5VarApplyDistribution = applyDistribution((hg5) tj5Var, (bn2) tj5Var2);
        } else {
            tj5VarApplyDistribution = ((tj5Var instanceof bn2) && (tj5Var2 instanceof hg5)) ? applyDistribution((hg5) tj5Var2, (bn2) tj5Var) : applyDistribution((bn2) tj5Var, (bn2) tj5Var2);
        }
        return a(tj5VarApplyDistribution);
    }

    public static tj5 c(tj5 tj5Var) {
        assertFieldFilterOrCompositeFilter(tj5Var);
        if (tj5Var instanceof hg5) {
            return tj5Var;
        }
        bn2 bn2Var = (bn2) tj5Var;
        if (bn2Var.getFilters().size() == 1) {
            return c(tj5Var.getFilters().get(0));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<tj5> it = bn2Var.getFilters().iterator();
        while (it.hasNext()) {
            arrayList.add(c(it.next()));
        }
        tj5 tj5VarA = a(new bn2(arrayList, bn2Var.getOperator()));
        if (isDisjunctiveNormalForm(tj5VarA)) {
            return tj5VarA;
        }
        n80.hardAssert(tj5VarA instanceof bn2, "field filters are already in DNF form.", new Object[0]);
        bn2 bn2Var2 = (bn2) tj5VarA;
        n80.hardAssert(bn2Var2.isConjunction(), "Disjunction of filters all of which are already in DNF form is itself in DNF form.", new Object[0]);
        n80.hardAssert(bn2Var2.getFilters().size() > 1, "Single-filter composite filters are already in DNF form.", new Object[0]);
        tj5 tj5VarB = bn2Var2.getFilters().get(0);
        for (int i = 1; i < bn2Var2.getFilters().size(); i++) {
            tj5VarB = b(tj5VarB, bn2Var2.getFilters().get(i));
        }
        return tj5VarB;
    }

    public static tj5 d(tj5 tj5Var) {
        assertFieldFilterOrCompositeFilter(tj5Var);
        ArrayList arrayList = new ArrayList();
        if (!(tj5Var instanceof hg5)) {
            bn2 bn2Var = (bn2) tj5Var;
            Iterator<tj5> it = bn2Var.getFilters().iterator();
            while (it.hasNext()) {
                arrayList.add(d(it.next()));
            }
            return new bn2(arrayList, bn2Var.getOperator());
        }
        if (!(tj5Var instanceof lm7)) {
            return tj5Var;
        }
        lm7 lm7Var = (lm7) tj5Var;
        Iterator<fah> it2 = lm7Var.getValue().getArrayValue().getValuesList().iterator();
        while (it2.hasNext()) {
            arrayList.add(hg5.create(lm7Var.getField(), hg5.b.EQUAL, it2.next()));
        }
        return new bn2(arrayList, bn2.a.OR);
    }

    public static List<tj5> getDnfTerms(bn2 bn2Var) {
        if (bn2Var.getFilters().isEmpty()) {
            return Collections.emptyList();
        }
        tj5 tj5VarC = c(d(bn2Var));
        n80.hardAssert(isDisjunctiveNormalForm(tj5VarC), "computeDistributedNormalForm did not result in disjunctive normal form", new Object[0]);
        return (isSingleFieldFilter(tj5VarC) || isFlatConjunction(tj5VarC)) ? Collections.singletonList(tj5VarC) : tj5VarC.getFilters();
    }

    private static boolean isDisjunctionOfFieldFiltersAndFlatConjunctions(tj5 tj5Var) {
        if (tj5Var instanceof bn2) {
            bn2 bn2Var = (bn2) tj5Var;
            if (bn2Var.isDisjunction()) {
                for (tj5 tj5Var2 : bn2Var.getFilters()) {
                    if (!isSingleFieldFilter(tj5Var2) && !isFlatConjunction(tj5Var2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private static boolean isDisjunctiveNormalForm(tj5 tj5Var) {
        return isSingleFieldFilter(tj5Var) || isFlatConjunction(tj5Var) || isDisjunctionOfFieldFiltersAndFlatConjunctions(tj5Var);
    }

    private static boolean isFlatConjunction(tj5 tj5Var) {
        return (tj5Var instanceof bn2) && ((bn2) tj5Var).isFlatConjunction();
    }

    private static boolean isSingleFieldFilter(tj5 tj5Var) {
        return tj5Var instanceof hg5;
    }

    private static tj5 applyDistribution(hg5 hg5Var, bn2 bn2Var) {
        if (bn2Var.isConjunction()) {
            return bn2Var.withAddedFilters(Collections.singletonList(hg5Var));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<tj5> it = bn2Var.getFilters().iterator();
        while (it.hasNext()) {
            arrayList.add(b(hg5Var, it.next()));
        }
        return new bn2(arrayList, bn2.a.OR);
    }

    private static tj5 applyDistribution(bn2 bn2Var, bn2 bn2Var2) {
        n80.hardAssert((bn2Var.getFilters().isEmpty() || bn2Var2.getFilters().isEmpty()) ? false : true, "Found an empty composite filter", new Object[0]);
        if (bn2Var.isConjunction() && bn2Var2.isConjunction()) {
            return bn2Var.withAddedFilters(bn2Var2.getFilters());
        }
        bn2 bn2Var3 = bn2Var.isDisjunction() ? bn2Var : bn2Var2;
        if (bn2Var.isDisjunction()) {
            bn2Var = bn2Var2;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<tj5> it = bn2Var3.getFilters().iterator();
        while (it.hasNext()) {
            arrayList.add(b(it.next(), bn2Var));
        }
        return new bn2(arrayList, bn2.a.OR);
    }
}
