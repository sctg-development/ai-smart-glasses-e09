package defpackage;

import android.database.sqlite.SQLiteConstraintException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class hv4<T> {

    @dza
    public final gv4<T> a;

    @dza
    public final fv4<T> b;

    public hv4(@dza gv4<T> gv4Var, @dza fv4<T> fv4Var) {
        t08.checkNotNullParameter(gv4Var, "insertionAdapter");
        t08.checkNotNullParameter(fv4Var, "updateAdapter");
        this.a = gv4Var;
        this.b = fv4Var;
    }

    private final void checkUniquenessException(SQLiteConstraintException sQLiteConstraintException) {
        String message = sQLiteConstraintException.getMessage();
        if (message == null || !zlf.contains((CharSequence) message, (CharSequence) iv4.a, true)) {
            throw sQLiteConstraintException;
        }
    }

    public final void upsert(T t) {
        try {
            this.a.insert(t);
        } catch (SQLiteConstraintException e) {
            checkUniquenessException(e);
            this.b.handle(t);
        }
    }

    public final long upsertAndReturnId(T t) {
        try {
            return this.a.insertAndReturnId(t);
        } catch (SQLiteConstraintException e) {
            checkUniquenessException(e);
            this.b.handle(t);
            return -1L;
        }
    }

    @dza
    public final long[] upsertAndReturnIdsArray(@dza T[] tArr) {
        long jInsertAndReturnId;
        t08.checkNotNullParameter(tArr, "entities");
        int length = tArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            try {
                jInsertAndReturnId = this.a.insertAndReturnId(tArr[i]);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.b.handle(tArr[i]);
                jInsertAndReturnId = -1;
            }
            jArr[i] = jInsertAndReturnId;
        }
        return jArr;
    }

    @dza
    public final Long[] upsertAndReturnIdsArrayBox(@dza T[] tArr) {
        long jInsertAndReturnId;
        t08.checkNotNullParameter(tArr, "entities");
        int length = tArr.length;
        Long[] lArr = new Long[length];
        for (int i = 0; i < length; i++) {
            try {
                jInsertAndReturnId = this.a.insertAndReturnId(tArr[i]);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.b.handle(tArr[i]);
                jInsertAndReturnId = -1;
            }
            lArr[i] = Long.valueOf(jInsertAndReturnId);
        }
        return lArr;
    }

    @dza
    public final List<Long> upsertAndReturnIdsList(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "entities");
        List listCreateListBuilder = s82.createListBuilder();
        for (T t : tArr) {
            try {
                listCreateListBuilder.add(Long.valueOf(this.a.insertAndReturnId(t)));
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.b.handle(t);
                listCreateListBuilder.add(-1L);
            }
        }
        return s82.build(listCreateListBuilder);
    }

    public final void upsert(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "entities");
        for (T t : tArr) {
            try {
                this.a.insert(t);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.b.handle(t);
            }
        }
    }

    @dza
    public final long[] upsertAndReturnIdsArray(@dza Collection<? extends T> collection) {
        long jInsertAndReturnId;
        t08.checkNotNullParameter(collection, "entities");
        Iterator<? extends T> it = collection.iterator();
        int size = collection.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            T next = it.next();
            try {
                jInsertAndReturnId = this.a.insertAndReturnId(next);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.b.handle(next);
                jInsertAndReturnId = -1;
            }
            jArr[i] = jInsertAndReturnId;
        }
        return jArr;
    }

    @dza
    public final Long[] upsertAndReturnIdsArrayBox(@dza Collection<? extends T> collection) {
        long jInsertAndReturnId;
        t08.checkNotNullParameter(collection, "entities");
        Iterator<? extends T> it = collection.iterator();
        int size = collection.size();
        Long[] lArr = new Long[size];
        for (int i = 0; i < size; i++) {
            T next = it.next();
            try {
                jInsertAndReturnId = this.a.insertAndReturnId(next);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.b.handle(next);
                jInsertAndReturnId = -1;
            }
            lArr[i] = Long.valueOf(jInsertAndReturnId);
        }
        return lArr;
    }

    public final void upsert(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "entities");
        for (T t : iterable) {
            try {
                this.a.insert(t);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.b.handle(t);
            }
        }
    }

    @dza
    public final List<Long> upsertAndReturnIdsList(@dza Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "entities");
        List listCreateListBuilder = s82.createListBuilder();
        for (T t : collection) {
            try {
                listCreateListBuilder.add(Long.valueOf(this.a.insertAndReturnId(t)));
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.b.handle(t);
                listCreateListBuilder.add(-1L);
            }
        }
        return s82.build(listCreateListBuilder);
    }
}
