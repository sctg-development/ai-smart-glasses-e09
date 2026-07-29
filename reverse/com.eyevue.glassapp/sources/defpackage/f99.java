package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f99 {
    @dza
    public static final c99 getRootLookaheadDelegate(@dza c99 c99Var) {
        qj8 layoutNode = c99Var.getLayoutNode();
        while (true) {
            qj8 parent$ui_release = layoutNode.getParent$ui_release();
            if ((parent$ui_release != null ? parent$ui_release.getLookaheadRoot$ui_release() : null) == null) {
                c99 lookaheadDelegate = layoutNode.getOuterCoordinator$ui_release().getLookaheadDelegate();
                t08.checkNotNull(lookaheadDelegate);
                return lookaheadDelegate;
            }
            qj8 parent$ui_release2 = layoutNode.getParent$ui_release();
            qj8 lookaheadRoot$ui_release = parent$ui_release2 != null ? parent$ui_release2.getLookaheadRoot$ui_release() : null;
            t08.checkNotNull(lookaheadRoot$ui_release);
            if (lookaheadRoot$ui_release.isVirtualLookaheadRoot$ui_release()) {
                layoutNode = layoutNode.getParent$ui_release();
                t08.checkNotNull(layoutNode);
            } else {
                qj8 parent$ui_release3 = layoutNode.getParent$ui_release();
                t08.checkNotNull(parent$ui_release3);
                layoutNode = parent$ui_release3.getLookaheadRoot$ui_release();
                t08.checkNotNull(layoutNode);
            }
        }
    }
}
