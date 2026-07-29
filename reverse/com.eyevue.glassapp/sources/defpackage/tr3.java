package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class tr3 extends kvb {

    @dza
    public static final c M = new c(null);

    @dza
    public static final o3e<tr3, ?> N = sw8.listSaver(a.a, b.a);

    @dza
    public jqa<dm6<Integer>> L;

    public static final class a extends ah8 implements wm6<q3e, tr3, List<? extends Object>> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final List<Object> invoke(@dza q3e q3eVar, @dza tr3 tr3Var) {
            return t82.listOf(Integer.valueOf(tr3Var.getCurrentPage()), Float.valueOf(y6d.coerceIn(tr3Var.getCurrentPageOffsetFraction(), -0.5f, 0.5f)), Integer.valueOf(tr3Var.getPageCount()));
        }
    }

    public static final class b extends ah8 implements gm6<List, tr3> {
        public static final b a = new b();

        public static final class a extends ah8 implements dm6<Integer> {
            public final /* synthetic */ List<Object> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<? extends Object> list) {
                super(0);
                this.a = list;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Integer invoke() {
                Object obj = this.a.get(2);
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj;
            }
        }

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ tr3 invoke(List list) {
            return invoke2((List<? extends Object>) list);
        }

        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final tr3 invoke2(@dza List<? extends Object> list) {
            Object obj = list.get(0);
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(1);
            t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
            return new tr3(iIntValue, ((Float) obj2).floatValue(), new a(list));
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<tr3, ?> getSaver() {
            return tr3.N;
        }

        private c() {
        }
    }

    public tr3(int i, float f, @dza dm6<Integer> dm6Var) {
        super(i, f);
        this.L = o7f.mutableStateOf$default(dm6Var, null, 2, null);
    }

    @Override // defpackage.kvb
    public int getPageCount() {
        return this.L.getValue().invoke().intValue();
    }

    @dza
    public final jqa<dm6<Integer>> getPageCountState() {
        return this.L;
    }

    public final void setPageCountState(@dza jqa<dm6<Integer>> jqaVar) {
        this.L = jqaVar;
    }
}
