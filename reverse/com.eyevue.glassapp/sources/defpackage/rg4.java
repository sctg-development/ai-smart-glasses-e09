package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDragAndDropTarget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropTarget.kt\nandroidx/compose/foundation/draganddrop/DragAndDropTargetNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
@u55
public final class rg4 extends ex3 {

    @dza
    public gm6<? super hg4, Boolean> g1;

    @dza
    public qg4 h1;

    @k1b
    public jg4 i1;

    public static final class a extends ah8 implements gm6<hg4, Boolean> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza hg4 hg4Var) {
            return (Boolean) rg4.this.g1.invoke(hg4Var);
        }
    }

    public rg4(@dza gm6<? super hg4, Boolean> gm6Var, @dza qg4 qg4Var) {
        this.g1 = gm6Var;
        this.h1 = qg4Var;
    }

    private final void createAndAttachDragAndDropModifierNode() {
        this.i1 = (jg4) a(lg4.DragAndDropModifierNode(new a(), this.h1));
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        createAndAttachDragAndDropModifierNode();
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        jg4 jg4Var = this.i1;
        t08.checkNotNull(jg4Var);
        b(jg4Var);
    }

    public final void update(@dza gm6<? super hg4, Boolean> gm6Var, @dza qg4 qg4Var) {
        this.g1 = gm6Var;
        if (t08.areEqual(qg4Var, this.h1)) {
            return;
        }
        jg4 jg4Var = this.i1;
        if (jg4Var != null) {
            b(jg4Var);
        }
        this.h1 = qg4Var;
        createAndAttachDragAndDropModifierNode();
    }
}
