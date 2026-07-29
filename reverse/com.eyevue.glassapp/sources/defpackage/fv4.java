package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public abstract class fv4<T> extends fre {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv4(@dza lsd lsdVar) {
        super(lsdVar);
        t08.checkNotNullParameter(lsdVar, "database");
    }

    public abstract void bind(@dza grf grfVar, T t);

    @Override // defpackage.fre
    @dza
    public abstract String createQuery();

    public final int handle(T t) {
        grf grfVarAcquire = acquire();
        try {
            bind(grfVarAcquire, t);
            return grfVarAcquire.executeUpdateDelete();
        } finally {
            release(grfVarAcquire);
        }
    }

    public final int handleMultiple(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "entities");
        grf grfVarAcquire = acquire();
        try {
            Iterator<? extends T> it = iterable.iterator();
            int iExecuteUpdateDelete = 0;
            while (it.hasNext()) {
                bind(grfVarAcquire, it.next());
                iExecuteUpdateDelete += grfVarAcquire.executeUpdateDelete();
            }
            release(grfVarAcquire);
            return iExecuteUpdateDelete;
        } catch (Throwable th) {
            release(grfVarAcquire);
            throw th;
        }
    }

    public final int handleMultiple(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "entities");
        grf grfVarAcquire = acquire();
        try {
            int iExecuteUpdateDelete = 0;
            for (T t : tArr) {
                bind(grfVarAcquire, t);
                iExecuteUpdateDelete += grfVarAcquire.executeUpdateDelete();
            }
            release(grfVarAcquire);
            return iExecuteUpdateDelete;
        } catch (Throwable th) {
            release(grfVarAcquire);
            throw th;
        }
    }
}
