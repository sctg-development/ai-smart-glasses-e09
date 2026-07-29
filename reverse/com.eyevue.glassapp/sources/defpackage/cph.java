package defpackage;

import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nExceptionsConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExceptionsConstructor.kt\nkotlinx/coroutines/internal/WeakMapCtorCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
public final class cph extends a93 {

    @dza
    public static final cph a = new cph();

    @dza
    public static final ReentrantReadWriteLock b = new ReentrantReadWriteLock();

    @dza
    public static final WeakHashMap<Class<? extends Throwable>, gm6<Throwable, Throwable>> c = new WeakHashMap<>();

    private cph() {
    }

    @Override // defpackage.a93
    @dza
    public gm6<Throwable, Throwable> get(@dza Class<? extends Throwable> cls) {
        ReentrantReadWriteLock reentrantReadWriteLock = b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            gm6<Throwable, Throwable> gm6Var = c.get(cls);
            lock.unlock();
            if (gm6Var != null) {
                return gm6Var;
            }
            ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                WeakHashMap<Class<? extends Throwable>, gm6<Throwable, Throwable>> weakHashMap = c;
                gm6<Throwable, Throwable> gm6Var2 = weakHashMap.get(cls);
                if (gm6Var2 != null) {
                    while (i < readHoldCount) {
                        lock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                    return gm6Var2;
                }
                gm6<Throwable, Throwable> gm6VarCreateConstructor = nz4.createConstructor(cls);
                weakHashMap.put(cls, gm6VarCreateConstructor);
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
                return gm6VarCreateConstructor;
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }
}
