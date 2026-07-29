package defpackage;

import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.r;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nOneDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,266:1\n1#2:267\n48#3:268\n523#3:269\n523#3:270\n1208#4:271\n1187#4,2:272\n*S KotlinDebug\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n*L\n245#1:268\n249#1:269\n250#1:270\n257#1:271\n257#1:272,2\n*E\n"})
public final class yb6 implements Comparator<FocusTargetNode> {

    @dza
    public static final yb6 a = new yb6();

    private yb6() {
    }

    private final pqa<qj8> pathFromRoot(qj8 qj8Var) {
        pqa<qj8> pqaVar = new pqa<>(new qj8[16], 0);
        while (qj8Var != null) {
            pqaVar.add(0, qj8Var);
            qj8Var = qj8Var.getParent$ui_release();
        }
        return pqaVar;
    }

    @Override // java.util.Comparator
    public int compare(@k1b FocusTargetNode focusTargetNode, @k1b FocusTargetNode focusTargetNode2) {
        if (focusTargetNode == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets");
        }
        if (focusTargetNode2 == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets");
        }
        int i = 0;
        if (!r.isEligibleForFocusSearch(focusTargetNode) || !r.isEligibleForFocusSearch(focusTargetNode2)) {
            if (r.isEligibleForFocusSearch(focusTargetNode)) {
                return -1;
            }
            return r.isEligibleForFocusSearch(focusTargetNode2) ? 1 : 0;
        }
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(focusTargetNode);
        qj8 qj8VarRequireLayoutNode2 = xw3.requireLayoutNode(focusTargetNode2);
        if (t08.areEqual(qj8VarRequireLayoutNode, qj8VarRequireLayoutNode2)) {
            return 0;
        }
        pqa<qj8> pqaVarPathFromRoot = pathFromRoot(qj8VarRequireLayoutNode);
        pqa<qj8> pqaVarPathFromRoot2 = pathFromRoot(qj8VarRequireLayoutNode2);
        int iMin = Math.min(pqaVarPathFromRoot.getSize() - 1, pqaVarPathFromRoot2.getSize() - 1);
        if (iMin >= 0) {
            while (t08.areEqual(pqaVarPathFromRoot.getContent()[i], pqaVarPathFromRoot2.getContent()[i])) {
                if (i != iMin) {
                    i++;
                }
            }
            return t08.compare(pqaVarPathFromRoot.getContent()[i].getPlaceOrder$ui_release(), pqaVarPathFromRoot2.getContent()[i].getPlaceOrder$ui_release());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
