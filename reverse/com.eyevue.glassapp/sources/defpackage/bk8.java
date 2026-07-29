package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLayoutTreeConsistencyChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutTreeConsistencyChecker.kt\nandroidx/compose/ui/node/LayoutTreeConsistencyChecker\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,143:1\n33#2,6:144\n116#2,2:150\n33#2,6:152\n118#2:158\n116#2,2:159\n33#2,6:161\n118#2:167\n33#2,6:168\n*S KotlinDebug\n*F\n+ 1 LayoutTreeConsistencyChecker.kt\nandroidx/compose/ui/node/LayoutTreeConsistencyChecker\n*L\n44#1:144,6\n59#1:150,2\n59#1:152,6\n59#1:158\n84#1:159,2\n84#1:161,6\n84#1:167\n136#1:168,6\n*E\n"})
public final class bk8 {
    public static final int d = 8;

    @dza
    public final qj8 a;

    @dza
    public final wz3 b;

    @dza
    public final List<gy9.a> c;

    public bk8(@dza qj8 qj8Var, @dza wz3 wz3Var, @dza List<gy9.a> list) {
        this.a = qj8Var;
        this.b = wz3Var;
        this.c = list;
    }

    private final boolean consistentLayoutState(qj8 qj8Var) {
        gy9.a aVar;
        qj8 parent$ui_release = qj8Var.getParent$ui_release();
        gy9.a aVar2 = null;
        qj8.e layoutState$ui_release = parent$ui_release != null ? parent$ui_release.getLayoutState$ui_release() : null;
        if (qj8Var.isPlaced() || (qj8Var.getPlaceOrder$ui_release() != Integer.MAX_VALUE && parent$ui_release != null && parent$ui_release.isPlaced())) {
            if (qj8Var.getMeasurePending$ui_release()) {
                List<gy9.a> list = this.c;
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        aVar = null;
                        break;
                    }
                    aVar = list.get(i);
                    gy9.a aVar3 = aVar;
                    if (t08.areEqual(aVar3.getNode(), qj8Var) && !aVar3.isLookahead()) {
                        break;
                    }
                    i++;
                }
                if (aVar != null) {
                    return true;
                }
            }
            if (qj8Var.getMeasurePending$ui_release()) {
                return this.b.contains(qj8Var) || qj8Var.getLayoutState$ui_release() == qj8.e.LookaheadMeasuring || (parent$ui_release != null && parent$ui_release.getMeasurePending$ui_release()) || ((parent$ui_release != null && parent$ui_release.getLookaheadMeasurePending$ui_release()) || layoutState$ui_release == qj8.e.Measuring);
            }
            if (qj8Var.getLayoutPending$ui_release()) {
                return this.b.contains(qj8Var) || parent$ui_release == null || parent$ui_release.getMeasurePending$ui_release() || parent$ui_release.getLayoutPending$ui_release() || layoutState$ui_release == qj8.e.Measuring || layoutState$ui_release == qj8.e.LayingOut;
            }
        }
        if (t08.areEqual(qj8Var.isPlacedInLookahead(), Boolean.TRUE)) {
            if (qj8Var.getLookaheadMeasurePending$ui_release()) {
                List<gy9.a> list2 = this.c;
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    gy9.a aVar4 = list2.get(i2);
                    gy9.a aVar5 = aVar4;
                    if (t08.areEqual(aVar5.getNode(), qj8Var) && aVar5.isLookahead()) {
                        aVar2 = aVar4;
                        break;
                    }
                }
                if (aVar2 != null) {
                    return true;
                }
            }
            if (qj8Var.getLookaheadMeasurePending$ui_release()) {
                return this.b.contains(qj8Var, true) || (parent$ui_release != null && parent$ui_release.getLookaheadMeasurePending$ui_release()) || layoutState$ui_release == qj8.e.LookaheadMeasuring || (parent$ui_release != null && parent$ui_release.getMeasurePending$ui_release() && t08.areEqual(qj8Var.getLookaheadRoot$ui_release(), qj8Var));
            }
            if (qj8Var.getLookaheadLayoutPending$ui_release()) {
                return this.b.contains(qj8Var, true) || parent$ui_release == null || parent$ui_release.getLookaheadMeasurePending$ui_release() || parent$ui_release.getLookaheadLayoutPending$ui_release() || layoutState$ui_release == qj8.e.LookaheadMeasuring || layoutState$ui_release == qj8.e.LookaheadLayingOut || (parent$ui_release.getLayoutPending$ui_release() && t08.areEqual(qj8Var.getLookaheadRoot$ui_release(), qj8Var));
            }
        }
        return true;
    }

    private final boolean isTreeConsistent(qj8 qj8Var) {
        if (!consistentLayoutState(qj8Var)) {
            return false;
        }
        List<qj8> children$ui_release = qj8Var.getChildren$ui_release();
        int size = children$ui_release.size();
        for (int i = 0; i < size; i++) {
            if (!isTreeConsistent(children$ui_release.get(i))) {
                return false;
            }
        }
        return true;
    }

    private final String logTree() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tree state:");
        t08.checkNotNullExpressionValue(sb, "append(value)");
        sb.append('\n');
        t08.checkNotNullExpressionValue(sb, "append('\\n')");
        logTree$printSubTree(this, sb, this.a, 0);
        return sb.toString();
    }

    private static final void logTree$printSubTree(bk8 bk8Var, StringBuilder sb, qj8 qj8Var, int i) {
        String strNodeToString = bk8Var.nodeToString(qj8Var);
        if (strNodeToString.length() > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("..");
            }
            sb.append(strNodeToString);
            t08.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            t08.checkNotNullExpressionValue(sb, "append('\\n')");
            i++;
        }
        List<qj8> children$ui_release = qj8Var.getChildren$ui_release();
        int size = children$ui_release.size();
        for (int i3 = 0; i3 < size; i3++) {
            logTree$printSubTree(bk8Var, sb, children$ui_release.get(i3), i);
        }
    }

    private final String nodeToString(qj8 qj8Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(qj8Var);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(g2.k);
        sb2.append(qj8Var.getLayoutState$ui_release());
        sb2.append(g2.l);
        sb.append(sb2.toString());
        if (!qj8Var.isPlaced()) {
            sb.append("[!isPlaced]");
        }
        sb.append("[measuredByParent=" + qj8Var.getMeasuredByParent$ui_release() + g2.l);
        if (!consistentLayoutState(qj8Var)) {
            sb.append("[INCONSISTENT]");
        }
        return sb.toString();
    }

    public final void assertConsistent() {
        if (isTreeConsistent(this.a)) {
            return;
        }
        System.out.println((Object) logTree());
        throw new IllegalStateException("Inconsistency found!");
    }
}
