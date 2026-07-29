package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n+ 2 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n*L\n1#1,317:1\n306#2,10:318\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n*L\n203#1:318,10\n*E\n"})
public final class kg4 extends e.d implements crg, jg4 {

    @dza
    public static final a h1 = new a(null);
    public static final int i1 = 8;

    @dza
    public final gm6<hg4, qg4> X;

    @dza
    public final Object Y = a.C0469a.a;

    @k1b
    public jg4 Z;

    @k1b
    public qg4 g1;

    public static final class a {

        /* JADX INFO: renamed from: kg4$a$a, reason: collision with other inner class name */
        public static final class C0469a {

            @dza
            public static final C0469a a = new C0469a();

            private C0469a() {
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @p9f({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,317:1\n42#2,7:318\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n*L\n161#1:318,7\n*E\n"})
    public static final class b extends ah8 implements gm6<kg4, crg.a.EnumC0305a> {
        public final /* synthetic */ hg4 a;
        public final /* synthetic */ kg4 b;
        public final /* synthetic */ gdd.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(hg4 hg4Var, kg4 kg4Var, gdd.a aVar) {
            super(1);
            this.a = hg4Var;
            this.b = kg4Var;
            this.c = aVar;
        }

        @Override // defpackage.gm6
        @dza
        public final crg.a.EnumC0305a invoke(@dza kg4 kg4Var) {
            if (!kg4Var.isAttached()) {
                return crg.a.EnumC0305a.SkipSubtreeAndContinueTraversal;
            }
            if (!(kg4Var.g1 == null)) {
                op7.throwIllegalStateException("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            kg4Var.g1 = (qg4) kg4Var.X.invoke(this.a);
            boolean z = kg4Var.g1 != null;
            if (z) {
                xw3.requireOwner(this.b).getDragAndDropManager().registerNodeInterest(kg4Var);
            }
            gdd.a aVar = this.c;
            aVar.a = aVar.a || z;
            return crg.a.EnumC0305a.ContinueTraversal;
        }
    }

    public static final class c extends ah8 implements gm6<kg4, crg.a.EnumC0305a> {
        public final /* synthetic */ hg4 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(hg4 hg4Var) {
            super(1);
            this.a = hg4Var;
        }

        @Override // defpackage.gm6
        @dza
        public final crg.a.EnumC0305a invoke(@dza kg4 kg4Var) {
            if (!kg4Var.getNode().isAttached()) {
                return crg.a.EnumC0305a.SkipSubtreeAndContinueTraversal;
            }
            qg4 qg4Var = kg4Var.g1;
            if (qg4Var != null) {
                qg4Var.onEnded(this.a);
            }
            kg4Var.g1 = null;
            kg4Var.Z = null;
            return crg.a.EnumC0305a.ContinueTraversal;
        }
    }

    @p9f({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt$firstDescendantOrNull$1\n+ 2 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n*L\n1#1,317:1\n205#2,2:318\n*E\n"})
    public static final class d extends ah8 implements gm6<kg4, crg.a.EnumC0305a> {
        public final /* synthetic */ gdd.h a;
        public final /* synthetic */ kg4 b;
        public final /* synthetic */ hg4 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(gdd.h hVar, kg4 kg4Var, hg4 hg4Var) {
            super(1);
            this.a = hVar;
            this.b = kg4Var;
            this.c = hg4Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        @dza
        public final crg.a.EnumC0305a invoke(@dza kg4 kg4Var) {
            kg4 kg4Var2 = kg4Var;
            if (!xw3.requireOwner(this.b).getDragAndDropManager().isInterestedNode(kg4Var2) || !lg4.m3077containsUv8p0NA(kg4Var2, tg4.getPositionInRoot(this.c))) {
                return crg.a.EnumC0305a.ContinueTraversal;
            }
            this.a.a = kg4Var;
            return crg.a.EnumC0305a.CancelTraversal;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kg4(@dza gm6<? super hg4, ? extends qg4> gm6Var) {
        this.X = gm6Var;
    }

    @Override // defpackage.jg4
    public boolean acceptDragAndDropTransfer(@dza hg4 hg4Var) {
        gdd.a aVar = new gdd.a();
        lg4.traverseSelfAndDescendants(this, new b(hg4Var, this, aVar));
        return aVar.a;
    }

    @Override // defpackage.jg4
    /* JADX INFO: renamed from: drag-12SF9DM */
    public void mo2445drag12SF9DM(@dza sg4 sg4Var, long j, @dza gm6<? super wh4, u1h> gm6Var) {
        xw3.requireOwner(this).getDragAndDropManager().mo725drag12SF9DM(sg4Var, j, gm6Var);
    }

    @Override // defpackage.crg
    @dza
    public Object getTraverseKey() {
        return this.Y;
    }

    @Override // defpackage.qg4
    public void onChanged(@dza hg4 hg4Var) {
        qg4 qg4Var = this.g1;
        if (qg4Var != null) {
            qg4Var.onChanged(hg4Var);
            return;
        }
        jg4 jg4Var = this.Z;
        if (jg4Var != null) {
            jg4Var.onChanged(hg4Var);
        }
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        this.g1 = null;
        this.Z = null;
    }

    @Override // defpackage.qg4
    public boolean onDrop(@dza hg4 hg4Var) {
        jg4 jg4Var = this.Z;
        if (jg4Var != null) {
            return jg4Var.onDrop(hg4Var);
        }
        qg4 qg4Var = this.g1;
        if (qg4Var != null) {
            return qg4Var.onDrop(hg4Var);
        }
        return false;
    }

    @Override // defpackage.qg4
    public void onEnded(@dza hg4 hg4Var) {
        lg4.traverseSelfAndDescendants(this, new c(hg4Var));
    }

    @Override // defpackage.qg4
    public void onEntered(@dza hg4 hg4Var) {
        qg4 qg4Var = this.g1;
        if (qg4Var != null) {
            qg4Var.onEntered(hg4Var);
            return;
        }
        jg4 jg4Var = this.Z;
        if (jg4Var != null) {
            jg4Var.onEntered(hg4Var);
        }
    }

    @Override // defpackage.qg4
    public void onExited(@dza hg4 hg4Var) {
        qg4 qg4Var = this.g1;
        if (qg4Var != null) {
            qg4Var.onExited(hg4Var);
        }
        jg4 jg4Var = this.Z;
        if (jg4Var != null) {
            jg4Var.onExited(hg4Var);
        }
        this.Z = null;
    }

    @Override // defpackage.qg4
    public void onMoved(@dza hg4 hg4Var) {
        crg crgVar;
        jg4 jg4Var;
        jg4 jg4Var2 = this.Z;
        if (jg4Var2 == null || !lg4.m3077containsUv8p0NA(jg4Var2, tg4.getPositionInRoot(hg4Var))) {
            if (getNode().isAttached()) {
                gdd.h hVar = new gdd.h();
                drg.traverseDescendants(this, new d(hVar, this, hg4Var));
                crgVar = (crg) hVar.a;
            } else {
                crgVar = null;
            }
            jg4Var = (jg4) crgVar;
        } else {
            jg4Var = jg4Var2;
        }
        if (jg4Var != null && jg4Var2 == null) {
            lg4.dispatchEntered(jg4Var, hg4Var);
            qg4 qg4Var = this.g1;
            if (qg4Var != null) {
                qg4Var.onExited(hg4Var);
            }
        } else if (jg4Var == null && jg4Var2 != null) {
            qg4 qg4Var2 = this.g1;
            if (qg4Var2 != null) {
                lg4.dispatchEntered(qg4Var2, hg4Var);
            }
            jg4Var2.onExited(hg4Var);
        } else if (!t08.areEqual(jg4Var, jg4Var2)) {
            if (jg4Var != null) {
                lg4.dispatchEntered(jg4Var, hg4Var);
            }
            if (jg4Var2 != null) {
                jg4Var2.onExited(hg4Var);
            }
        } else if (jg4Var != null) {
            jg4Var.onMoved(hg4Var);
        } else {
            qg4 qg4Var3 = this.g1;
            if (qg4Var3 != null) {
                qg4Var3.onMoved(hg4Var);
            }
        }
        this.Z = jg4Var;
    }

    @Override // defpackage.qg4
    public void onStarted(@dza hg4 hg4Var) {
        qg4 qg4Var = this.g1;
        if (qg4Var != null) {
            qg4Var.onStarted(hg4Var);
            return;
        }
        jg4 jg4Var = this.Z;
        if (jg4Var != null) {
            jg4Var.onStarted(hg4Var);
        }
    }
}
