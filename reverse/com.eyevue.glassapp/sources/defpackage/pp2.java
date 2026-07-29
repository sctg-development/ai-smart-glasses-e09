package defpackage;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public final class pp2 {
    public static /* synthetic */ void ReentrantLock$annotations() {
    }

    public static /* synthetic */ void WorkaroundAtomicReference$annotations() {
    }

    @dza
    public static final <E> Set<E> identitySet(int i) {
        return Collections.newSetFromMap(new IdentityHashMap(i));
    }

    public static final <T> T withLock(@dza ReentrantLock reentrantLock, @dza dm6<? extends T> dm6Var) {
        reentrantLock.lock();
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            reentrantLock.unlock();
            wp7.finallyEnd(1);
        }
    }
}
