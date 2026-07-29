package defpackage;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nLocks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Locks.kt\nkotlin/concurrent/LocksKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
@fb8(name = "LocksKt")
public final class o49 {
    @bq7
    private static final <T> T read(ReentrantReadWriteLock reentrantReadWriteLock, dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(reentrantReadWriteLock, "<this>");
        t08.checkNotNullParameter(dm6Var, "action");
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            lock.unlock();
            wp7.finallyEnd(1);
        }
    }

    @bq7
    private static final <T> T withLock(Lock lock, dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(lock, "<this>");
        t08.checkNotNullParameter(dm6Var, "action");
        lock.lock();
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            lock.unlock();
            wp7.finallyEnd(1);
        }
    }

    @bq7
    private static final <T> T write(ReentrantReadWriteLock reentrantReadWriteLock, dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(reentrantReadWriteLock, "<this>");
        t08.checkNotNullParameter(dm6Var, "action");
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            wp7.finallyEnd(1);
        }
    }
}
