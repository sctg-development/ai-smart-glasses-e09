package defpackage;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import androidx.compose.ui.platform.AndroidViewsHandler;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSemanticsUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsUtils_androidKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,234:1\n288#2,2:235\n26#3:237\n26#3:238\n26#3:239\n26#3:240\n26#3:241\n26#3:242\n26#3:243\n26#3:244\n26#3:245\n26#3:246\n26#3:247\n26#3:248\n*S KotlinDebug\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsUtils_androidKt\n*L\n137#1:235,2\n162#1:237\n163#1:238\n164#1:239\n165#1:240\n178#1:241\n179#1:242\n180#1:243\n181#1:244\n215#1:245\n216#1:246\n217#1:247\n218#1:248\n*E\n"})
public final class ffe {

    @dza
    public static final ocd a = new ocd(0.0f, 0.0f, 10.0f, 10.0f);

    @k1b
    public static final b9e findById(@dza List<b9e> list, int i) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (list.get(i2).getSemanticsNodeId() == i) {
                return list.get(i2);
            }
        }
        return null;
    }

    @dza
    public static final eu7<vee> getAllUncoveredSemanticsNodesToIntObjectMap(@dza wee weeVar) {
        see unmergedRootSemanticsNode = weeVar.getUnmergedRootSemanticsNode();
        soa soaVarMutableIntObjectMapOf = fu7.mutableIntObjectMapOf();
        if (unmergedRootSemanticsNode.getLayoutNode$ui_release().isPlaced() && unmergedRootSemanticsNode.getLayoutNode$ui_release().isAttached()) {
            ocd boundsInRoot = unmergedRootSemanticsNode.getBoundsInRoot();
            getAllUncoveredSemanticsNodesToIntObjectMap$findAllSemanticNodesRecursive(new Region(Math.round(boundsInRoot.getLeft()), Math.round(boundsInRoot.getTop()), Math.round(boundsInRoot.getRight()), Math.round(boundsInRoot.getBottom())), unmergedRootSemanticsNode, soaVarMutableIntObjectMapOf, unmergedRootSemanticsNode, new Region());
        }
        return soaVarMutableIntObjectMapOf;
    }

    private static final void getAllUncoveredSemanticsNodesToIntObjectMap$findAllSemanticNodesRecursive(Region region, see seeVar, soa<vee> soaVar, see seeVar2, Region region2) {
        cj8 layoutInfo;
        boolean z = (seeVar2.getLayoutNode$ui_release().isPlaced() && seeVar2.getLayoutNode$ui_release().isAttached()) ? false : true;
        if (!region.isEmpty() || seeVar2.getId() == seeVar.getId()) {
            if (!z || seeVar2.isFake$ui_release()) {
                ocd touchBoundsInRoot = seeVar2.getTouchBoundsInRoot();
                int iRound = Math.round(touchBoundsInRoot.getLeft());
                int iRound2 = Math.round(touchBoundsInRoot.getTop());
                int iRound3 = Math.round(touchBoundsInRoot.getRight());
                int iRound4 = Math.round(touchBoundsInRoot.getBottom());
                region2.set(iRound, iRound2, iRound3, iRound4);
                int id = seeVar2.getId() == seeVar.getId() ? -1 : seeVar2.getId();
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (seeVar2.isFake$ui_release()) {
                        see parent = seeVar2.getParent();
                        ocd boundsInRoot = (parent == null || (layoutInfo = parent.getLayoutInfo()) == null || !layoutInfo.isPlaced()) ? a : parent.getBoundsInRoot();
                        soaVar.set(id, new vee(seeVar2, new Rect(Math.round(boundsInRoot.getLeft()), Math.round(boundsInRoot.getTop()), Math.round(boundsInRoot.getRight()), Math.round(boundsInRoot.getBottom()))));
                        return;
                    } else {
                        if (id == -1) {
                            soaVar.set(id, new vee(seeVar2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                soaVar.set(id, new vee(seeVar2, region2.getBounds()));
                List<see> replacedChildren$ui_release = seeVar2.getReplacedChildren$ui_release();
                for (int size = replacedChildren$ui_release.size() - 1; -1 < size; size--) {
                    getAllUncoveredSemanticsNodesToIntObjectMap$findAllSemanticNodesRecursive(region, seeVar, soaVar, replacedChildren$ui_release.get(size), region2);
                }
                if (isImportantForAccessibility(seeVar2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    @dza
    public static final ocd getDefaultFakeNodeBounds() {
        return a;
    }

    @k1b
    @nrf({"PrimitiveInCollection"})
    public static final Float getScrollViewportLength(@dza mee meeVar) {
        gm6 gm6Var;
        ArrayList arrayList = new ArrayList();
        e6 e6Var = (e6) nee.getOrNull(meeVar, lee.a.getGetScrollViewportLength());
        if (e6Var == null || (gm6Var = (gm6) e6Var.getAction()) == null || !((Boolean) gm6Var.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    @k1b
    public static final d5g getTextLayoutResult(@dza mee meeVar) {
        gm6 gm6Var;
        ArrayList arrayList = new ArrayList();
        e6 e6Var = (e6) nee.getOrNull(meeVar, lee.a.getGetTextLayoutResult());
        if (e6Var == null || (gm6Var = (gm6) e6Var.getAction()) == null || !((Boolean) gm6Var.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (d5g) arrayList.get(0);
    }

    public static final boolean isAncestorOf(@dza qj8 qj8Var, @dza qj8 qj8Var2) {
        qj8 parent$ui_release = qj8Var2.getParent$ui_release();
        if (parent$ui_release == null) {
            return false;
        }
        return t08.areEqual(parent$ui_release, qj8Var) || isAncestorOf(qj8Var, parent$ui_release);
    }

    public static final boolean isImportantForAccessibility(@dza see seeVar) {
        return seeVar.getUnmergedConfig$ui_release().isMergingSemanticsOfDescendants() || seeVar.getUnmergedConfig$ui_release().containsImportantForAccessibility$ui_release();
    }

    @k1b
    public static final View semanticsIdToView(@dza AndroidViewsHandler androidViewsHandler, int i) {
        Object next;
        Iterator<T> it = androidViewsHandler.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((qj8) ((Map.Entry) next).getKey()).getSemanticsId() != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AndroidViewHolder) entry.getValue();
        }
        return null;
    }

    @k1b
    /* JADX INFO: renamed from: toLegacyClassName-V4PA4sw, reason: not valid java name */
    public static final String m1819toLegacyClassNameV4PA4sw(int i) {
        asd.a aVar = asd.b;
        if (asd.m767equalsimpl0(i, aVar.m771getButtono7Vup1c())) {
            return Chip.y1;
        }
        if (asd.m767equalsimpl0(i, aVar.m772getCheckboxo7Vup1c())) {
            return "android.widget.CheckBox";
        }
        if (asd.m767equalsimpl0(i, aVar.m775getRadioButtono7Vup1c())) {
            return Chip.z1;
        }
        if (asd.m767equalsimpl0(i, aVar.m774getImageo7Vup1c())) {
            return "android.widget.ImageView";
        }
        if (asd.m767equalsimpl0(i, aVar.m773getDropdownListo7Vup1c())) {
            return "android.widget.Spinner";
        }
        return null;
    }
}
