package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,317:1\n56#2,4:318\n70#3,4:322\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n*L\n286#1:318,4\n287#1:322,4\n*E\n"})
public final class lg4 {

    public static final class a extends ah8 implements gm6<hg4, qg4> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final qg4 invoke(@dza hg4 hg4Var) {
            return null;
        }
    }

    public static final class b extends ah8 implements gm6<hg4, qg4> {
        public final /* synthetic */ gm6<hg4, Boolean> a;
        public final /* synthetic */ qg4 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super hg4, Boolean> gm6Var, qg4 qg4Var) {
            super(1);
            this.a = gm6Var;
            this.b = qg4Var;
        }

        @Override // defpackage.gm6
        @k1b
        public final qg4 invoke(@dza hg4 hg4Var) {
            if (this.a.invoke(hg4Var).booleanValue()) {
                return this.b;
            }
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt$firstDescendantOrNull$1\n*L\n1#1,317:1\n*E\n"})
    public static final class c<T> extends ah8 implements gm6<T, crg.a.EnumC0305a> {
        public final /* synthetic */ gm6<T, Boolean> a;
        public final /* synthetic */ gdd.h<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(gm6<? super T, Boolean> gm6Var, gdd.h<T> hVar) {
            super(1);
            this.a = gm6Var;
            this.b = hVar;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Lcrg$a$a; */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        @dza
        public final crg.a.EnumC0305a invoke(@dza crg crgVar) {
            if (!this.a.invoke(crgVar).booleanValue()) {
                return crg.a.EnumC0305a.ContinueTraversal;
            }
            this.b.a = crgVar;
            return crg.a.EnumC0305a.CancelTraversal;
        }
    }

    @dza
    public static final jg4 DragAndDropModifierNode() {
        return new kg4(a.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: contains-Uv8p0NA, reason: not valid java name */
    public static final boolean m3077containsUv8p0NA(jg4 jg4Var, long j) {
        if (!jg4Var.getNode().isAttached()) {
            return false;
        }
        ri8 coordinates = xw3.requireLayoutNode(jg4Var).getCoordinates();
        if (!coordinates.isAttached()) {
            return false;
        }
        long jMo1626getSizeYbymL2g = coordinates.mo1626getSizeYbymL2g();
        int iM5248getWidthimpl = xu7.m5248getWidthimpl(jMo1626getSizeYbymL2g);
        int iM5247getHeightimpl = xu7.m5247getHeightimpl(jMo1626getSizeYbymL2g);
        long jPositionInRoot = si8.positionInRoot(coordinates);
        float fM2899getXimpl = kib.m2899getXimpl(jPositionInRoot);
        float fM2900getYimpl = kib.m2900getYimpl(jPositionInRoot);
        float f = iM5248getWidthimpl + fM2899getXimpl;
        float f2 = iM5247getHeightimpl + fM2900getYimpl;
        float fM2899getXimpl2 = kib.m2899getXimpl(j);
        if (fM2899getXimpl > fM2899getXimpl2 || fM2899getXimpl2 > f) {
            return false;
        }
        float fM2900getYimpl2 = kib.m2900getYimpl(j);
        return fM2900getYimpl <= fM2900getYimpl2 && fM2900getYimpl2 <= f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchEntered(qg4 qg4Var, hg4 hg4Var) {
        qg4Var.onEntered(hg4Var);
        qg4Var.onMoved(hg4Var);
    }

    private static final <T extends crg> T firstDescendantOrNull(T t, gm6<? super T, Boolean> gm6Var) {
        if (!t.getNode().isAttached()) {
            return null;
        }
        gdd.h hVar = new gdd.h();
        drg.traverseDescendants(t, new c(gm6Var, hVar));
        return (T) hVar.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends crg> void traverseSelfAndDescendants(T t, gm6<? super T, ? extends crg.a.EnumC0305a> gm6Var) {
        if (gm6Var.invoke(t) != crg.a.EnumC0305a.ContinueTraversal) {
            return;
        }
        drg.traverseDescendants(t, gm6Var);
    }

    @dza
    public static final jg4 DragAndDropModifierNode(@dza gm6<? super hg4, Boolean> gm6Var, @dza qg4 qg4Var) {
        return new kg4(new b(gm6Var, qg4Var));
    }
}
