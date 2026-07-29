package androidx.lifecycle;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.e63;
import defpackage.gb8;
import defpackage.jhh;
import defpackage.k1b;
import defpackage.kk8;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.t08;
import defpackage.thh;
import defpackage.wb8;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelLazy.kt\nandroidx/lifecycle/ViewModelLazy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class e0<VM extends jhh> implements kk8<VM> {

    @dza
    public final wb8<VM> a;

    @dza
    public final dm6<thh> b;

    @dza
    public final dm6<f0.c> c;

    @dza
    public final dm6<e63> d;

    @k1b
    public VM e;

    public static final class a extends ah8 implements dm6<e63.a> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final e63.a invoke() {
            return e63.a.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public e0(@dza wb8<VM> wb8Var, @dza dm6<? extends thh> dm6Var, @dza dm6<? extends f0.c> dm6Var2) {
        this(wb8Var, dm6Var, dm6Var2, null, 8, null);
        t08.checkNotNullParameter(wb8Var, "viewModelClass");
        t08.checkNotNullParameter(dm6Var, "storeProducer");
        t08.checkNotNullParameter(dm6Var2, "factoryProducer");
    }

    @Override // defpackage.kk8
    public boolean isInitialized() {
        return this.e != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public e0(@dza wb8<VM> wb8Var, @dza dm6<? extends thh> dm6Var, @dza dm6<? extends f0.c> dm6Var2, @dza dm6<? extends e63> dm6Var3) {
        t08.checkNotNullParameter(wb8Var, "viewModelClass");
        t08.checkNotNullParameter(dm6Var, "storeProducer");
        t08.checkNotNullParameter(dm6Var2, "factoryProducer");
        t08.checkNotNullParameter(dm6Var3, "extrasProducer");
        this.a = wb8Var;
        this.b = dm6Var;
        this.c = dm6Var2;
        this.d = dm6Var3;
    }

    @Override // defpackage.kk8
    @dza
    public VM getValue() {
        VM vm = this.e;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) f0.b.create(this.b.invoke(), this.c.invoke(), this.d.invoke()).get(this.a);
        this.e = vm2;
        return vm2;
    }

    public /* synthetic */ e0(wb8 wb8Var, dm6 dm6Var, dm6 dm6Var2, dm6 dm6Var3, int i, oo3 oo3Var) {
        this(wb8Var, dm6Var, dm6Var2, (i & 8) != 0 ? a.a : dm6Var3);
    }
}
