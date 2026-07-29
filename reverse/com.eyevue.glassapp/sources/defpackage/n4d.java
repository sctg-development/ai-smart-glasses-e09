package defpackage;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class n4d {
    public static final long a = Long.MIN_VALUE;
    public static final long b = Long.MAX_VALUE;

    private n4d() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean a(j91 cancelled) {
        try {
            return cancelled.getAsBoolean();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            return true;
        }
    }

    public static <T> boolean b(long j, oof<? super T> oofVar, Queue<T> queue, AtomicLong atomicLong, j91 j91Var) {
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                if (a(j91Var)) {
                    return true;
                }
                T tPoll = queue.poll();
                if (tPoll == null) {
                    oofVar.onComplete();
                    return true;
                }
                oofVar.onNext(tPoll);
                j2++;
            } else {
                if (a(j91Var)) {
                    return true;
                }
                if (queue.isEmpty()) {
                    oofVar.onComplete();
                    return true;
                }
                j = atomicLong.get();
                if (j == j2) {
                    long jAddAndGet = atomicLong.addAndGet(-(j2 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & jAddAndGet) == 0) {
                        return false;
                    }
                    j = jAddAndGet;
                    j2 = jAddAndGet & Long.MIN_VALUE;
                } else {
                    continue;
                }
            }
        }
    }

    public static <T, U> boolean checkTerminated(boolean d, boolean empty, oof<?> s, boolean delayError, exe<?> q, l4d<T, U> qd) {
        if (qd.cancelled()) {
            q.clear();
            return true;
        }
        if (!d) {
            return false;
        }
        if (delayError) {
            if (!empty) {
                return false;
            }
            Throwable thError = qd.error();
            if (thError != null) {
                s.onError(thError);
            } else {
                s.onComplete();
            }
            return true;
        }
        Throwable thError2 = qd.error();
        if (thError2 != null) {
            q.clear();
            s.onError(thError2);
            return true;
        }
        if (!empty) {
            return false;
        }
        s.onComplete();
        return true;
    }

    public static <T> exe<T> createQueue(int capacityHint) {
        return capacityHint < 0 ? new tcf(-capacityHint) : new rcf(capacityHint);
    }

    public static <T, U> void drainLoop(ywe<T> q, wgb<? super U> a2, boolean delayError, o84 dispose, ubb<T, U> qd) {
        int iLeave = 1;
        while (!checkTerminated(qd.done(), q.isEmpty(), a2, delayError, q, dispose, qd)) {
            while (true) {
                boolean zDone = qd.done();
                T tPoll = q.poll();
                boolean z = tPoll == null;
                if (checkTerminated(zDone, z, a2, delayError, q, dispose, qd)) {
                    return;
                }
                if (z) {
                    break;
                } else {
                    qd.accept(a2, tPoll);
                }
            }
            iLeave = qd.leave(-iLeave);
            if (iLeave == 0) {
                return;
            }
        }
    }

    public static <T, U> void drainMaxLoop(ywe<T> q, oof<? super U> a2, boolean delayError, o84 dispose, l4d<T, U> qd) {
        int iLeave = 1;
        while (true) {
            boolean zDone = qd.done();
            T tPoll = q.poll();
            boolean z = tPoll == null;
            if (checkTerminated(zDone, z, a2, delayError, q, qd)) {
                if (dispose != null) {
                    dispose.dispose();
                    return;
                }
                return;
            } else if (z) {
                iLeave = qd.leave(-iLeave);
                if (iLeave == 0) {
                    return;
                }
            } else {
                long jRequested = qd.requested();
                if (jRequested == 0) {
                    q.clear();
                    if (dispose != null) {
                        dispose.dispose();
                    }
                    a2.onError(new qfa("Could not emit value due to lack of requests."));
                    return;
                }
                if (qd.accept(a2, tPoll) && jRequested != Long.MAX_VALUE) {
                    qd.produced(1L);
                }
            }
        }
    }

    public static <T> void postComplete(oof<? super T> actual, Queue<T> queue, AtomicLong state, j91 isCancelled) {
        long j;
        long j2;
        if (queue.isEmpty()) {
            actual.onComplete();
            return;
        }
        if (b(state.get(), actual, queue, state, isCancelled)) {
            return;
        }
        do {
            j = state.get();
            if ((j & Long.MIN_VALUE) != 0) {
                return;
            } else {
                j2 = j | Long.MIN_VALUE;
            }
        } while (!state.compareAndSet(j, j2));
        if (j != 0) {
            b(j2, actual, queue, state, isCancelled);
        }
    }

    public static <T> boolean postCompleteRequest(long n, oof<? super T> actual, Queue<T> queue, AtomicLong state, j91 isCancelled) {
        long j;
        do {
            j = state.get();
        } while (!state.compareAndSet(j, wm0.addCap(Long.MAX_VALUE & j, n) | (j & Long.MIN_VALUE)));
        if (j != Long.MIN_VALUE) {
            return false;
        }
        b(n | Long.MIN_VALUE, actual, queue, state, isCancelled);
        return true;
    }

    public static void request(vof s, int prefetch) {
        s.request(prefetch < 0 ? Long.MAX_VALUE : prefetch);
    }

    public static <T, U> boolean checkTerminated(boolean d, boolean empty, wgb<?> observer, boolean delayError, exe<?> q, o84 disposable, ubb<T, U> qd) {
        if (qd.cancelled()) {
            q.clear();
            disposable.dispose();
            return true;
        }
        if (!d) {
            return false;
        }
        if (delayError) {
            if (!empty) {
                return false;
            }
            if (disposable != null) {
                disposable.dispose();
            }
            Throwable thError = qd.error();
            if (thError != null) {
                observer.onError(thError);
            } else {
                observer.onComplete();
            }
            return true;
        }
        Throwable thError2 = qd.error();
        if (thError2 != null) {
            q.clear();
            if (disposable != null) {
                disposable.dispose();
            }
            observer.onError(thError2);
            return true;
        }
        if (!empty) {
            return false;
        }
        if (disposable != null) {
            disposable.dispose();
        }
        observer.onComplete();
        return true;
    }
}
