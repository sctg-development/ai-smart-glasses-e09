package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class vg3 {

    @dza
    public static final vg3 a = new vg3();

    private vg3() {
    }

    public static /* synthetic */ sg3 create$default(vg3 vg3Var, xhf xhfVar, akd akdVar, List list, r13 r13Var, int i, Object obj) {
        if ((i & 2) != 0) {
            akdVar = null;
        }
        if ((i & 4) != 0) {
            list = t82.emptyList();
        }
        if ((i & 8) != 0) {
            r13Var = s13.CoroutineScope(le.ioDispatcher().plus(pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null)));
        }
        return vg3Var.create(xhfVar, akdVar, list, r13Var);
    }

    @gb8
    @dza
    public final <T> sg3<T> create(@dza yie<T> yieVar, @dza dm6<? extends File> dm6Var) {
        t08.checkNotNullParameter(yieVar, "serializer");
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return create$default(this, yieVar, null, null, null, dm6Var, 14, null);
    }

    @gb8
    @dza
    public final <T> sg3<T> create(@dza yie<T> yieVar, @k1b akd<T> akdVar, @dza dm6<? extends File> dm6Var) {
        t08.checkNotNullParameter(yieVar, "serializer");
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return create$default(this, yieVar, akdVar, null, null, dm6Var, 12, null);
    }

    @gb8
    @dza
    public final <T> sg3<T> create(@dza yie<T> yieVar, @k1b akd<T> akdVar, @dza List<? extends yf3<T>> list, @dza dm6<? extends File> dm6Var) {
        t08.checkNotNullParameter(yieVar, "serializer");
        t08.checkNotNullParameter(list, "migrations");
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return create$default(this, yieVar, akdVar, list, null, dm6Var, 8, null);
    }

    public static /* synthetic */ sg3 create$default(vg3 vg3Var, yie yieVar, akd akdVar, List list, r13 r13Var, dm6 dm6Var, int i, Object obj) {
        akd akdVar2 = (i & 2) != 0 ? null : akdVar;
        if ((i & 4) != 0) {
            list = t82.emptyList();
        }
        List list2 = list;
        if ((i & 8) != 0) {
            r13Var = s13.CoroutineScope(g84.getIO().plus(pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null)));
        }
        return vg3Var.create(yieVar, akdVar2, list2, r13Var, dm6Var);
    }

    @gb8
    @dza
    public final <T> sg3<T> create(@dza xhf<T> xhfVar) {
        t08.checkNotNullParameter(xhfVar, "storage");
        return create$default(this, xhfVar, null, null, null, 14, null);
    }

    @gb8
    @dza
    public final <T> sg3<T> create(@dza xhf<T> xhfVar, @k1b akd<T> akdVar) {
        t08.checkNotNullParameter(xhfVar, "storage");
        return create$default(this, xhfVar, akdVar, null, null, 12, null);
    }

    @gb8
    @dza
    public final <T> sg3<T> create(@dza xhf<T> xhfVar, @k1b akd<T> akdVar, @dza List<? extends yf3<T>> list) {
        t08.checkNotNullParameter(xhfVar, "storage");
        t08.checkNotNullParameter(list, "migrations");
        return create$default(this, xhfVar, akdVar, list, null, 8, null);
    }

    @gb8
    @dza
    public final <T> sg3<T> create(@dza yie<T> yieVar, @k1b akd<T> akdVar, @dza List<? extends yf3<T>> list, @dza r13 r13Var, @dza dm6<? extends File> dm6Var) {
        t08.checkNotNullParameter(yieVar, "serializer");
        t08.checkNotNullParameter(list, "migrations");
        t08.checkNotNullParameter(r13Var, "scope");
        t08.checkNotNullParameter(dm6Var, "produceFile");
        return create(new ji5(yieVar, null, dm6Var, 2, null), akdVar, list, r13Var);
    }

    @gb8
    @dza
    public final <T> sg3<T> create(@dza xhf<T> xhfVar, @k1b akd<T> akdVar, @dza List<? extends yf3<T>> list, @dza r13 r13Var) {
        t08.checkNotNullParameter(xhfVar, "storage");
        t08.checkNotNullParameter(list, "migrations");
        t08.checkNotNullParameter(r13Var, "scope");
        if (akdVar == null) {
            akdVar = (akd<T>) new ywa();
        }
        return new xg3(xhfVar, s82.listOf(zf3.a.getInitializer(list)), akdVar, r13Var);
    }
}
