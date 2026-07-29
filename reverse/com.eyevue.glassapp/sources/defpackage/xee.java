package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSemanticsOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwnerKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,104:1\n33#2,6:105\n*S KotlinDebug\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwnerKt\n*L\n93#1:105,6\n*E\n"})
public final class xee {
    @dza
    public static final List<see> getAllSemanticsNodes(@dza wee weeVar, boolean z, boolean z2) {
        return d92.toList(getAllSemanticsNodesToMap(weeVar, !z, z2).values());
    }

    public static /* synthetic */ List getAllSemanticsNodes$default(wee weeVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        return getAllSemanticsNodes(weeVar, z, z2);
    }

    @dza
    public static final Map<Integer, see> getAllSemanticsNodesToMap(@dza wee weeVar, boolean z, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        see unmergedRootSemanticsNode = z ? weeVar.getUnmergedRootSemanticsNode() : weeVar.getRootSemanticsNode();
        if (!z2 || !unmergedRootSemanticsNode.getLayoutNode$ui_release().isDeactivated()) {
            getAllSemanticsNodesToMap$findAllSemanticNodesRecursive(linkedHashMap, z2, unmergedRootSemanticsNode);
        }
        return linkedHashMap;
    }

    public static /* synthetic */ Map getAllSemanticsNodesToMap$default(wee weeVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return getAllSemanticsNodesToMap(weeVar, z, z2);
    }

    private static final void getAllSemanticsNodesToMap$findAllSemanticNodesRecursive(Map<Integer, see> map, boolean z, see seeVar) {
        map.put(Integer.valueOf(seeVar.getId()), seeVar);
        List children$ui_release$default = see.getChildren$ui_release$default(seeVar, false, false, !z, 3, null);
        int size = children$ui_release$default.size();
        for (int i = 0; i < size; i++) {
            getAllSemanticsNodesToMap$findAllSemanticNodesRecursive(map, z, (see) children$ui_release$default.get(i));
        }
    }
}
