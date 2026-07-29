package defpackage;

/* JADX INFO: loaded from: classes.dex */
@u55
public final class zg4 extends ex3 {

    @dza
    public wm6<? super pg4, ? super uy2<? super u1h>, ? extends Object> g1;

    public static final class a extends ah8 implements gm6<wh4, u1h> {
        public final /* synthetic */ ok1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ok1 ok1Var) {
            super(1);
            this.a = ok1Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(wh4 wh4Var) {
            invoke2(wh4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza wh4 wh4Var) {
            this.a.drawDragShadow(wh4Var);
        }
    }

    @si3(c = "androidx.compose.foundation.draganddrop.DragSourceNodeWithDefaultPainter$2", f = "AndroidDragAndDropSource.android.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<pg4, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = zg4.this.new b(uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza pg4 pg4Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(pg4Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                pg4 pg4Var = (pg4) this.b;
                wm6<pg4, uy2<? super u1h>, Object> dragAndDropSourceHandler = zg4.this.getDragAndDropSourceHandler();
                this.a = 1;
                if (dragAndDropSourceHandler.invoke(pg4Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public /* synthetic */ class c extends eo6 implements gm6<nk1, vh4> {
        public c(Object obj) {
            super(1, obj, ok1.class, "cachePicture", "cachePicture(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", 0);
        }

        @Override // defpackage.gm6
        @dza
        public final vh4 invoke(@dza nk1 nk1Var) {
            return ((ok1) this.receiver).cachePicture(nk1Var);
        }
    }

    public zg4(@dza wm6<? super pg4, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.g1 = wm6Var;
        ok1 ok1Var = new ok1();
        a(androidx.compose.ui.draw.a.CacheDrawModifierNode(new c(ok1Var)));
        a(new og4(new a(ok1Var), new b(null)));
    }

    @dza
    public final wm6<pg4, uy2<? super u1h>, Object> getDragAndDropSourceHandler() {
        return this.g1;
    }

    public final void setDragAndDropSourceHandler(@dza wm6<? super pg4, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.g1 = wm6Var;
    }
}
