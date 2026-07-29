package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class jn0 {

    @dza
    public static final a a = new a();

    @dza
    public static final gm6<in0, u1h> b = b.a;

    @dza
    public static final gm6<in0, u1h> c = c.a;

    public static final class a implements eha {
        @Override // defpackage.eha
        public <T> T getCurrent(@dza tga<T> tgaVar) {
            return tgaVar.getDefaultFactory$ui_release().invoke();
        }
    }

    public static final class b extends ah8 implements gm6<in0, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(in0 in0Var) {
            invoke2(in0Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza in0 in0Var) {
            in0Var.onDrawCacheReadsChanged$ui_release();
        }
    }

    public static final class c extends ah8 implements gm6<in0, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(in0 in0Var) {
            invoke2(in0Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza in0 in0Var) {
            in0Var.updateModifierLocalConsumer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isChainUpdate(in0 in0Var) {
        e.d tail$ui_release = xw3.requireLayoutNode(in0Var).getNodes$ui_release().getTail$ui_release();
        t08.checkNotNull(tail$ui_release, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((zwf) tail$ui_release).getAttachHasBeenRun();
    }
}
