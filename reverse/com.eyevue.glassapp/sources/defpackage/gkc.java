package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class gkc extends e.d implements crg, wkc, sn2 {
    public static final int h1 = 8;

    @dza
    public final String X;

    @dza
    public hkc Y;
    public boolean Z;
    public boolean g1;

    public static final class a extends ah8 implements gm6<gkc, Boolean> {
        public final /* synthetic */ gdd.h<gkc> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gdd.h<gkc> hVar) {
            super(1);
            this.a = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza gkc gkcVar) {
            if (this.a.a == null && gkcVar.g1) {
                this.a.a = gkcVar;
            } else if (this.a.a != null && gkcVar.getOverrideDescendants() && gkcVar.g1) {
                this.a.a = gkcVar;
            }
            return Boolean.TRUE;
        }
    }

    public static final class b extends ah8 implements gm6<gkc, crg.a.EnumC0305a> {
        public final /* synthetic */ gdd.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gdd.a aVar) {
            super(1);
            this.a = aVar;
        }

        @Override // defpackage.gm6
        @dza
        public final crg.a.EnumC0305a invoke(@dza gkc gkcVar) {
            if (!gkcVar.g1) {
                return crg.a.EnumC0305a.ContinueTraversal;
            }
            this.a.a = false;
            return crg.a.EnumC0305a.CancelTraversal;
        }
    }

    public static final class c extends ah8 implements gm6<gkc, crg.a.EnumC0305a> {
        public final /* synthetic */ gdd.h<gkc> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(gdd.h<gkc> hVar) {
            super(1);
            this.a = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        @dza
        public final crg.a.EnumC0305a invoke(@dza gkc gkcVar) {
            crg.a.EnumC0305a enumC0305a = crg.a.EnumC0305a.ContinueTraversal;
            if (!gkcVar.g1) {
                return enumC0305a;
            }
            this.a.a = gkcVar;
            return gkcVar.getOverrideDescendants() ? crg.a.EnumC0305a.SkipSubtreeAndContinueTraversal : enumC0305a;
        }
    }

    public static final class d extends ah8 implements gm6<gkc, Boolean> {
        public final /* synthetic */ gdd.h<gkc> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(gdd.h<gkc> hVar) {
            super(1);
            this.a = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza gkc gkcVar) {
            if (gkcVar.getOverrideDescendants() && gkcVar.g1) {
                this.a.a = gkcVar;
            }
            return Boolean.TRUE;
        }
    }

    public /* synthetic */ gkc(hkc hkcVar, boolean z, int i, oo3 oo3Var) {
        this(hkcVar, (i & 2) != 0 ? false : z);
    }

    private final void displayDefaultIcon() {
        kkc pointerIconService = getPointerIconService();
        if (pointerIconService != null) {
            pointerIconService.setIcon(null);
        }
    }

    private final void displayIcon() {
        hkc hkcVar;
        gkc gkcVarFindOverridingAncestorNode = findOverridingAncestorNode();
        if (gkcVarFindOverridingAncestorNode == null || (hkcVar = gkcVarFindOverridingAncestorNode.Y) == null) {
            hkcVar = this.Y;
        }
        kkc pointerIconService = getPointerIconService();
        if (pointerIconService != null) {
            pointerIconService.setIcon(hkcVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon() {
        u1h u1hVar;
        gdd.h hVar = new gdd.h();
        drg.traverseAncestors(this, new a(hVar));
        gkc gkcVar = (gkc) hVar.a;
        if (gkcVar != null) {
            gkcVar.displayIcon();
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        if (u1hVar == null) {
            displayDefaultIcon();
        }
    }

    private final void displayIconFromCurrentNodeOrDescendantsWithCursorInBounds() {
        gkc gkcVarFindDescendantNodeWithCursorInBounds;
        if (this.g1) {
            if (this.Z || (gkcVarFindDescendantNodeWithCursorInBounds = findDescendantNodeWithCursorInBounds()) == null) {
                gkcVarFindDescendantNodeWithCursorInBounds = this;
            }
            gkcVarFindDescendantNodeWithCursorInBounds.displayIcon();
        }
    }

    private final void displayIconIfDescendantsDoNotHavePriority() {
        gdd.a aVar = new gdd.a();
        aVar.a = true;
        if (!this.Z) {
            drg.traverseDescendants(this, new b(aVar));
        }
        if (aVar.a) {
            displayIcon();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final gkc findDescendantNodeWithCursorInBounds() {
        gdd.h hVar = new gdd.h();
        drg.traverseDescendants(this, new c(hVar));
        return (gkc) hVar.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final gkc findOverridingAncestorNode() {
        gdd.h hVar = new gdd.h();
        drg.traverseAncestors(this, new d(hVar));
        return (gkc) hVar.a;
    }

    private final kkc getPointerIconService() {
        return (kkc) tn2.currentValueOf(this, yn2.getLocalPointerIconService());
    }

    private final void onEnter() {
        this.g1 = true;
        displayIconIfDescendantsDoNotHavePriority();
    }

    private final void onExit() {
        if (this.g1) {
            this.g1 = false;
            if (isAttached()) {
                displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon();
            }
        }
    }

    @dza
    public final hkc getIcon() {
        return this.Y;
    }

    public final boolean getOverrideDescendants() {
        return this.Z;
    }

    @Override // defpackage.wkc
    public void onCancelPointerInput() {
        onExit();
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        onExit();
        super.onDetach();
    }

    @Override // defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j) {
        if (ckcVar == ckc.Main) {
            int iM175getType7fucELk = akcVar.m175getType7fucELk();
            ekc.a aVar = ekc.b;
            if (ekc.m1686equalsimpl0(iM175getType7fucELk, aVar.m1690getEnter7fucELk())) {
                onEnter();
            } else if (ekc.m1686equalsimpl0(akcVar.m175getType7fucELk(), aVar.m1691getExit7fucELk())) {
                onExit();
            }
        }
    }

    public final void setIcon(@dza hkc hkcVar) {
        if (t08.areEqual(this.Y, hkcVar)) {
            return;
        }
        this.Y = hkcVar;
        if (this.g1) {
            displayIconIfDescendantsDoNotHavePriority();
        }
    }

    public final void setOverrideDescendants(boolean z) {
        if (this.Z != z) {
            this.Z = z;
            if (z) {
                if (this.g1) {
                    displayIcon();
                }
            } else if (this.g1) {
                displayIconFromCurrentNodeOrDescendantsWithCursorInBounds();
            }
        }
    }

    public gkc(@dza hkc hkcVar, boolean z) {
        this.X = "androidx.compose.ui.input.pointer.PointerHoverIcon";
        this.Y = hkcVar;
        this.Z = z;
    }

    @Override // defpackage.crg
    @dza
    public String getTraverseKey() {
        return this.X;
    }
}
