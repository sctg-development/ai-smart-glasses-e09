package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nDelegatingNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n*L\n1#1,288:1\n245#1,6:289\n245#1,6:295\n245#1,6:321\n245#1,6:327\n245#1,6:333\n245#1,6:339\n245#1,6:345\n42#2,7:301\n42#2,7:314\n76#3:308\n76#3:310\n76#3:312\n59#4:309\n59#4:311\n59#4:313\n*S KotlinDebug\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n46#1:289,6\n64#1:295,6\n254#1:321,6\n265#1:327,6\n273#1:333,6\n279#1:339,6\n285#1:345,6\n95#1:301,7\n192#1:314,7\n117#1:308\n173#1:310\n187#1:312\n117#1:309\n173#1:311\n187#1:313\n*E\n"})
public abstract class ex3 extends e.d {
    public static final int Z = 8;
    public final int X = rxa.calculateNodeKindSetFrom(this);

    @k1b
    public e.d Y;

    public static /* synthetic */ void getSelfKindSet$ui_release$annotations() {
    }

    private final void updateNodeKindSet(int i, boolean z) {
        e.d child$ui_release;
        int kindSet$ui_release = getKindSet$ui_release();
        setKindSet$ui_release(i);
        if (kindSet$ui_release != i) {
            if (xw3.isDelegationRoot(this)) {
                setAggregateChildKindSet$ui_release(i);
            }
            if (isAttached()) {
                e.d node = getNode();
                e.d parent$ui_release = this;
                while (parent$ui_release != null) {
                    i |= parent$ui_release.getKindSet$ui_release();
                    parent$ui_release.setKindSet$ui_release(i);
                    if (parent$ui_release == node) {
                        break;
                    } else {
                        parent$ui_release = parent$ui_release.getParent$ui_release();
                    }
                }
                if (z && parent$ui_release == node) {
                    i = rxa.calculateNodeKindSetFromIncludingDelegates(node);
                    node.setKindSet$ui_release(i);
                }
                int aggregateChildKindSet$ui_release = i | ((parent$ui_release == null || (child$ui_release = parent$ui_release.getChild$ui_release()) == null) ? 0 : child$ui_release.getAggregateChildKindSet$ui_release());
                while (parent$ui_release != null) {
                    aggregateChildKindSet$ui_release |= parent$ui_release.getKindSet$ui_release();
                    parent$ui_release.setAggregateChildKindSet$ui_release(aggregateChildKindSet$ui_release);
                    parent$ui_release = parent$ui_release.getParent$ui_release();
                }
            }
        }
    }

    private final void validateDelegateKindSet(int i, e.d dVar) {
        int kindSet$ui_release = getKindSet$ui_release();
        if ((i & qxa.m4014constructorimpl(2)) == 0 || (qxa.m4014constructorimpl(2) & kindSet$ui_release) == 0 || (this instanceof jj8)) {
            return;
        }
        op7.throwIllegalStateException("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + dVar);
    }

    @dza
    public final <T extends ww3> T a(@dza T t) {
        e.d node = t.getNode();
        if (node != t) {
            e.d dVar = t instanceof e.d ? (e.d) t : null;
            e.d parent$ui_release = dVar != null ? dVar.getParent$ui_release() : null;
            if (node == getNode() && t08.areEqual(parent$ui_release, this)) {
                return t;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (node.isAttached()) {
            op7.throwIllegalStateException("Cannot delegate to an already attached node");
        }
        node.setAsDelegateTo$ui_release(getNode());
        int kindSet$ui_release = getKindSet$ui_release();
        int iCalculateNodeKindSetFromIncludingDelegates = rxa.calculateNodeKindSetFromIncludingDelegates(node);
        node.setKindSet$ui_release(iCalculateNodeKindSetFromIncludingDelegates);
        validateDelegateKindSet(iCalculateNodeKindSetFromIncludingDelegates, node);
        node.setChild$ui_release(this.Y);
        this.Y = node;
        node.setParent$ui_release(this);
        updateNodeKindSet(getKindSet$ui_release() | iCalculateNodeKindSetFromIncludingDelegates, false);
        if (isAttached()) {
            if ((iCalculateNodeKindSetFromIncludingDelegates & qxa.m4014constructorimpl(2)) == 0 || (kindSet$ui_release & qxa.m4014constructorimpl(2)) != 0) {
                updateCoordinator$ui_release(getCoordinator$ui_release());
            } else {
                lxa nodes$ui_release = xw3.requireLayoutNode(this).getNodes$ui_release();
                getNode().updateCoordinator$ui_release(null);
                nodes$ui_release.syncCoordinators();
            }
            node.markAsAttached$ui_release();
            node.runAttachLifecycle$ui_release();
            rxa.autoInvalidateInsertedNode(node);
        }
        return t;
    }

    public final void b(@dza ww3 ww3Var) {
        e.d dVar = null;
        for (e.d child$ui_release = this.Y; child$ui_release != null; child$ui_release = child$ui_release.getChild$ui_release()) {
            if (child$ui_release == ww3Var) {
                if (child$ui_release.isAttached()) {
                    rxa.autoInvalidateRemovedNode(child$ui_release);
                    child$ui_release.runDetachLifecycle$ui_release();
                    child$ui_release.markAsDetached$ui_release();
                }
                child$ui_release.setAsDelegateTo$ui_release(child$ui_release);
                child$ui_release.setAggregateChildKindSet$ui_release(0);
                if (dVar == null) {
                    this.Y = child$ui_release.getChild$ui_release();
                } else {
                    dVar.setChild$ui_release(child$ui_release.getChild$ui_release());
                }
                child$ui_release.setChild$ui_release(null);
                child$ui_release.setParent$ui_release(null);
                int kindSet$ui_release = getKindSet$ui_release();
                int iCalculateNodeKindSetFromIncludingDelegates = rxa.calculateNodeKindSetFromIncludingDelegates(this);
                updateNodeKindSet(iCalculateNodeKindSetFromIncludingDelegates, true);
                if (isAttached() && (kindSet$ui_release & qxa.m4014constructorimpl(2)) != 0 && (qxa.m4014constructorimpl(2) & iCalculateNodeKindSetFromIncludingDelegates) == 0) {
                    lxa nodes$ui_release = xw3.requireLayoutNode(this).getNodes$ui_release();
                    getNode().updateCoordinator$ui_release(null);
                    nodes$ui_release.syncCoordinators();
                    return;
                }
                return;
            }
            dVar = child$ui_release;
        }
        throw new IllegalStateException(("Could not find delegate: " + ww3Var).toString());
    }

    @c0g
    @dza
    public final <T extends ww3> T delegateUnprotected$ui_release(@dza T t) {
        return (T) a(t);
    }

    public final void forEachImmediateDelegate$ui_release(@dza gm6<? super e.d, u1h> gm6Var) {
        for (e.d delegate$ui_release = getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            gm6Var.invoke(delegate$ui_release);
        }
    }

    @k1b
    public final e.d getDelegate$ui_release() {
        return this.Y;
    }

    public final int getSelfKindSet$ui_release() {
        return this.X;
    }

    @Override // androidx.compose.ui.e.d
    public void markAsAttached$ui_release() {
        super.markAsAttached$ui_release();
        for (e.d delegate$ui_release = getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            delegate$ui_release.updateCoordinator$ui_release(getCoordinator$ui_release());
            if (!delegate$ui_release.isAttached()) {
                delegate$ui_release.markAsAttached$ui_release();
            }
        }
    }

    @Override // androidx.compose.ui.e.d
    public void markAsDetached$ui_release() {
        for (e.d delegate$ui_release = getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            delegate$ui_release.markAsDetached$ui_release();
        }
        super.markAsDetached$ui_release();
    }

    @Override // androidx.compose.ui.e.d
    public void reset$ui_release() {
        super.reset$ui_release();
        for (e.d delegate$ui_release = getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            delegate$ui_release.reset$ui_release();
        }
    }

    @Override // androidx.compose.ui.e.d
    public void runAttachLifecycle$ui_release() {
        for (e.d delegate$ui_release = getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            delegate$ui_release.runAttachLifecycle$ui_release();
        }
        super.runAttachLifecycle$ui_release();
    }

    @Override // androidx.compose.ui.e.d
    public void runDetachLifecycle$ui_release() {
        super.runDetachLifecycle$ui_release();
        for (e.d delegate$ui_release = getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            delegate$ui_release.runDetachLifecycle$ui_release();
        }
    }

    @Override // androidx.compose.ui.e.d
    public void setAsDelegateTo$ui_release(@dza e.d dVar) {
        super.setAsDelegateTo$ui_release(dVar);
        for (e.d delegate$ui_release = getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            delegate$ui_release.setAsDelegateTo$ui_release(dVar);
        }
    }

    public final void setDelegate$ui_release(@k1b e.d dVar) {
        this.Y = dVar;
    }

    @c0g
    public final void undelegateUnprotected$ui_release(@dza ww3 ww3Var) {
        b(ww3Var);
    }

    @Override // androidx.compose.ui.e.d
    public void updateCoordinator$ui_release(@k1b nxa nxaVar) {
        super.updateCoordinator$ui_release(nxaVar);
        for (e.d delegate$ui_release = getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            delegate$ui_release.updateCoordinator$ui_release(nxaVar);
        }
    }
}
