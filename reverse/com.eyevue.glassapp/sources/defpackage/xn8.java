package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class xn8 extends vm8<wn8> implements mo8 {
    public static final int d = 8;

    @dza
    public final xoa<wn8> b = new xoa<>();

    @k1b
    public List<Integer> c;

    public static final class a extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj) {
            super(1);
            this.a = obj;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Object invoke(int i) {
            return this.a;
        }
    }

    public static final class b extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj) {
            super(1);
            this.a = obj;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @k1b
        public final Object invoke(int i) {
            return this.a;
        }
    }

    public static final class c extends ah8 implements en6<km8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ an6<km8, jm2, Integer, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(an6<? super km8, ? super jm2, ? super Integer, u1h> an6Var) {
            super(4);
            this.a = an6Var;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(km8 km8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(km8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        @rk2
        public final void invoke(@dza km8 km8Var, int i, @k1b jm2 jm2Var, int i2) {
            if ((i2 & 6) == 0) {
                i2 |= jm2Var.changed(km8Var) ? 4 : 2;
            }
            if ((i2 & 131) == 130 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1010194746, i2, -1, "androidx.compose.foundation.lazy.LazyListIntervalContent.item.<anonymous> (LazyListIntervalContent.kt:58)");
            }
            this.a.invoke(km8Var, jm2Var, Integer.valueOf(i2 & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public xn8(@dza gm6<? super mo8, u1h> gm6Var) {
        gm6Var.invoke(this);
    }

    @dza
    public final List<Integer> getHeaderIndexes() {
        List<Integer> list = this.c;
        return list == null ? t82.emptyList() : list;
    }

    @Override // defpackage.mo8
    public void item(@k1b Object obj, @k1b Object obj2, @dza an6<? super km8, ? super jm2, ? super Integer, u1h> an6Var) {
        getIntervals().addInterval(1, new wn8(obj != null ? new a(obj) : null, new b(obj2), wk2.composableLambdaInstance(-1010194746, true, new c(an6Var))));
    }

    @Override // defpackage.mo8
    public void items(int i, @k1b gm6<? super Integer, ? extends Object> gm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @dza en6<? super km8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
        getIntervals().addInterval(i, new wn8(gm6Var, gm6Var2, en6Var));
    }

    @Override // defpackage.mo8
    @u55
    public void stickyHeader(@k1b Object obj, @k1b Object obj2, @dza an6<? super km8, ? super jm2, ? super Integer, u1h> an6Var) {
        List arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(Integer.valueOf(getIntervals().getSize()));
        item(obj, obj2, an6Var);
    }

    @Override // defpackage.vm8
    @dza
    public xoa<wn8> getIntervals() {
        return this.b;
    }
}
