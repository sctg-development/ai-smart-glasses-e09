package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rn8 extends androidx.compose.ui.e.d implements qee {

    @dza
    public dm6<? extends an8> X;

    @dza
    public on8 Y;

    @dza
    public xqb Z;
    public boolean g1;
    public boolean h1;
    public p8e i1;

    @dza
    public final gm6<Object, Integer> j1 = new b();

    @k1b
    public gm6<? super Integer, Boolean> k1;

    public static final class a extends ah8 implements dm6<Float> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final Float invoke() {
            return Float.valueOf(rn8.this.Y.getViewport() - rn8.this.Y.getContentPadding());
        }
    }

    public static final class b extends ah8 implements gm6<Object, Integer> {
        public b() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Integer invoke(@dza Object obj) {
            an8 an8Var = (an8) rn8.this.X.invoke();
            int itemCount = an8Var.getItemCount();
            int i = 0;
            while (i < itemCount) {
                if (t08.areEqual(an8Var.getKey(i), obj)) {
                    return Integer.valueOf(i);
                }
                i++;
            }
            i = -1;
            return Integer.valueOf(i);
        }
    }

    public static final class c extends ah8 implements dm6<Float> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Float invoke() {
            return Float.valueOf(rn8.this.Y.getScrollOffset());
        }
    }

    public static final class d extends ah8 implements dm6<Float> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Float invoke() {
            return Float.valueOf(rn8.this.Y.getMaxScrollOffset());
        }
    }

    public static final class e extends ah8 implements gm6<Integer, Boolean> {

        @si3(c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2", f = "LazyLayoutSemantics.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ rn8 b;
            public final /* synthetic */ int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(rn8 rn8Var, int i, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = rn8Var;
                this.c = i;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    on8 on8Var = this.b.Y;
                    int i2 = this.c;
                    this.a = 1;
                    if (on8Var.scrollToItem(i2, this) == coroutine_suspended) {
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

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Boolean invoke(int i) {
            an8 an8Var = (an8) rn8.this.X.invoke();
            if (i >= 0 && i < an8Var.getItemCount()) {
                of1.launch$default(rn8.this.getCoroutineScope(), null, null, new a(rn8.this, i, null), 3, null);
                return Boolean.TRUE;
            }
            throw new IllegalArgumentException(("Can't scroll to index " + i + ", it is out of bounds [0, " + an8Var.getItemCount() + ')').toString());
        }
    }

    public rn8(@dza dm6<? extends an8> dm6Var, @dza on8 on8Var, @dza xqb xqbVar, boolean z, boolean z2) {
        this.X = dm6Var;
        this.Y = on8Var;
        this.Z = xqbVar;
        this.g1 = z;
        this.h1 = z2;
        updateCachedSemanticsValues();
    }

    private final e82 getCollectionInfo() {
        return this.Y.collectionInfo();
    }

    private final boolean isVertical() {
        return this.Z == xqb.Vertical;
    }

    private final void updateCachedSemanticsValues() {
        this.i1 = new p8e(new c(), new d(), this.h1);
        this.k1 = this.g1 ? new e() : null;
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        afe.setTraversalGroup(dfeVar, true);
        afe.indexForKey(dfeVar, this.j1);
        if (isVertical()) {
            p8e p8eVar = this.i1;
            if (p8eVar == null) {
                t08.throwUninitializedPropertyAccessException("scrollAxisRange");
                p8eVar = null;
            }
            afe.setVerticalScrollAxisRange(dfeVar, p8eVar);
        } else {
            p8e p8eVar2 = this.i1;
            if (p8eVar2 == null) {
                t08.throwUninitializedPropertyAccessException("scrollAxisRange");
                p8eVar2 = null;
            }
            afe.setHorizontalScrollAxisRange(dfeVar, p8eVar2);
        }
        gm6<? super Integer, Boolean> gm6Var = this.k1;
        if (gm6Var != null) {
            afe.scrollToIndex$default(dfeVar, null, gm6Var, 1, null);
        }
        afe.getScrollViewportLength$default(dfeVar, null, new a(), 1, null);
        afe.setCollectionInfo(dfeVar, getCollectionInfo());
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final void update(@dza dm6<? extends an8> dm6Var, @dza on8 on8Var, @dza xqb xqbVar, boolean z, boolean z2) {
        this.X = dm6Var;
        this.Y = on8Var;
        if (this.Z != xqbVar) {
            this.Z = xqbVar;
            ree.invalidateSemantics(this);
        }
        if (this.g1 == z && this.h1 == z2) {
            return;
        }
        this.g1 = z;
        this.h1 = z2;
        updateCachedSemanticsValues();
        ree.invalidateSemantics(this);
    }
}
