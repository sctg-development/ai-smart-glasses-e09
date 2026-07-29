package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public abstract class gv4<T> extends fre {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv4(@dza lsd lsdVar) {
        super(lsdVar);
        t08.checkNotNullParameter(lsdVar, "database");
    }

    public abstract void bind(@k1b grf grfVar, T t);

    public final void insert(T t) {
        grf grfVarAcquire = acquire();
        try {
            bind(grfVarAcquire, t);
            grfVarAcquire.executeInsert();
        } finally {
            release(grfVarAcquire);
        }
    }

    public final long insertAndReturnId(T t) {
        grf grfVarAcquire = acquire();
        try {
            bind(grfVarAcquire, t);
            return grfVarAcquire.executeInsert();
        } finally {
            release(grfVarAcquire);
        }
    }

    @dza
    public final long[] insertAndReturnIdsArray(@dza Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "entities");
        grf grfVarAcquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            int i = 0;
            for (T t : collection) {
                int i2 = i + 1;
                if (i < 0) {
                    t82.throwIndexOverflow();
                }
                bind(grfVarAcquire, t);
                jArr[i] = grfVarAcquire.executeInsert();
                i = i2;
            }
            return jArr;
        } finally {
            release(grfVarAcquire);
        }
    }

    @dza
    public final Long[] insertAndReturnIdsArrayBox(@dza Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "entities");
        grf grfVarAcquire = acquire();
        Iterator<? extends T> it = collection.iterator();
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i = 0; i < size; i++) {
                bind(grfVarAcquire, it.next());
                lArr[i] = Long.valueOf(grfVarAcquire.executeInsert());
            }
            release(grfVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(grfVarAcquire);
            throw th;
        }
    }

    @dza
    public final List<Long> insertAndReturnIdsList(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "entities");
        grf grfVarAcquire = acquire();
        try {
            List listCreateListBuilder = s82.createListBuilder();
            for (T t : tArr) {
                bind(grfVarAcquire, t);
                listCreateListBuilder.add(Long.valueOf(grfVarAcquire.executeInsert()));
            }
            return s82.build(listCreateListBuilder);
        } finally {
            release(grfVarAcquire);
        }
    }

    public final void insert(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "entities");
        grf grfVarAcquire = acquire();
        try {
            for (T t : tArr) {
                bind(grfVarAcquire, t);
                grfVarAcquire.executeInsert();
            }
            release(grfVarAcquire);
        } catch (Throwable th) {
            release(grfVarAcquire);
            throw th;
        }
    }

    @dza
    public final long[] insertAndReturnIdsArray(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "entities");
        grf grfVarAcquire = acquire();
        try {
            long[] jArr = new long[tArr.length];
            int length = tArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                bind(grfVarAcquire, tArr[i]);
                jArr[i2] = grfVarAcquire.executeInsert();
                i++;
                i2 = i3;
            }
            release(grfVarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(grfVarAcquire);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final Long[] insertAndReturnIdsArrayBox(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "entities");
        grf grfVarAcquire = acquire();
        Iterator it = h60.iterator(tArr);
        try {
            int length = tArr.length;
            Long[] lArr = new Long[length];
            for (int i = 0; i < length; i++) {
                bind(grfVarAcquire, it.next());
                lArr[i] = Long.valueOf(grfVarAcquire.executeInsert());
            }
            release(grfVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(grfVarAcquire);
            throw th;
        }
    }

    @dza
    public final List<Long> insertAndReturnIdsList(@dza Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "entities");
        grf grfVarAcquire = acquire();
        try {
            List listCreateListBuilder = s82.createListBuilder();
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                bind(grfVarAcquire, it.next());
                listCreateListBuilder.add(Long.valueOf(grfVarAcquire.executeInsert()));
            }
            return s82.build(listCreateListBuilder);
        } finally {
            release(grfVarAcquire);
        }
    }

    public final void insert(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "entities");
        grf grfVarAcquire = acquire();
        try {
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                bind(grfVarAcquire, it.next());
                grfVarAcquire.executeInsert();
            }
            release(grfVarAcquire);
        } catch (Throwable th) {
            release(grfVarAcquire);
            throw th;
        }
    }
}
