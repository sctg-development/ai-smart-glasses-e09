package defpackage;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class o4d {
    public static final long a = Long.MIN_VALUE;
    public static final long b = Long.MAX_VALUE;

    private o4d() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean a(l91 l91Var) {
        try {
            return l91Var.getAsBoolean();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            return true;
        }
    }

    public static <T> boolean b(long j, oof<? super T> oofVar, Queue<T> queue, AtomicLong atomicLong, l91 l91Var) {
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                if (a(l91Var)) {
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
                if (a(l91Var)) {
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

    public static <T, U> boolean checkTerminated(boolean z, boolean z2, oof<?> oofVar, boolean z3, fxe<?> fxeVar, m4d<T, U> m4dVar) {
        if (m4dVar.cancelled()) {
            fxeVar.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        if (z3) {
            if (!z2) {
                return false;
            }
            Throwable thError = m4dVar.error();
            if (thError != null) {
                oofVar.onError(thError);
            } else {
                oofVar.onComplete();
            }
            return true;
        }
        Throwable thError2 = m4dVar.error();
        if (thError2 != null) {
            fxeVar.clear();
            oofVar.onError(thError2);
            return true;
        }
        if (!z2) {
            return false;
        }
        oofVar.onComplete();
        return true;
    }

    public static <T> fxe<T> createQueue(int i) {
        return i < 0 ? new ucf(-i) : new scf(i);
    }

    public static <T, U> void drainLoop(zwe<T> zweVar, vgb<? super U> vgbVar, boolean z, p84 p84Var, vbb<T, U> vbbVar) {
        int iLeave = 1;
        while (!checkTerminated(vbbVar.done(), zweVar.isEmpty(), vgbVar, z, zweVar, p84Var, vbbVar)) {
            while (true) {
                boolean zDone = vbbVar.done();
                T tPoll = zweVar.poll();
                boolean z2 = tPoll == null;
                if (checkTerminated(zDone, z2, vgbVar, z, zweVar, p84Var, vbbVar)) {
                    return;
                }
                if (z2) {
                    break;
                } else {
                    vbbVar.accept(vgbVar, tPoll);
                }
            }
            iLeave = vbbVar.leave(-iLeave);
            if (iLeave == 0) {
                return;
            }
        }
    }

    public static <T, U> void drainMaxLoop(zwe<T> zweVar, oof<? super U> oofVar, boolean z, p84 p84Var, m4d<T, U> m4dVar) {
        int iLeave = 1;
        while (true) {
            boolean zDone = m4dVar.done();
            T tPoll = zweVar.poll();
            boolean z2 = tPoll == null;
            if (checkTerminated(zDone, z2, oofVar, z, zweVar, m4dVar)) {
                if (p84Var != null) {
                    p84Var.dispose();
                    return;
                }
                return;
            } else if (z2) {
                iLeave = m4dVar.leave(-iLeave);
                if (iLeave == 0) {
                    return;
                }
            } else {
                long jRequested = m4dVar.requested();
                if (jRequested == 0) {
                    zweVar.clear();
                    if (p84Var != null) {
                        p84Var.dispose();
                    }
                    oofVar.onError(new rfa("Could not emit value due to lack of requests."));
                    return;
                }
                if (m4dVar.accept(oofVar, tPoll) && jRequested != Long.MAX_VALUE) {
                    m4dVar.produced(1L);
                }
            }
        }
    }

    public static <T> void postComplete(oof<? super T> oofVar, Queue<T> queue, AtomicLong atomicLong, l91 l91Var) {
        long j;
        long j2;
        if (queue.isEmpty()) {
            oofVar.onComplete();
            return;
        }
        if (b(atomicLong.get(), oofVar, queue, atomicLong, l91Var)) {
            return;
        }
        do {
            j = atomicLong.get();
            if ((j & Long.MIN_VALUE) != 0) {
                return;
            } else {
                j2 = j | Long.MIN_VALUE;
            }
        } while (!atomicLong.compareAndSet(j, j2));
        if (j != 0) {
            b(j2, oofVar, queue, atomicLong, l91Var);
        }
    }

    public static <T> boolean postCompleteRequest(long j, oof<? super T> oofVar, Queue<T> queue, AtomicLong atomicLong, l91 l91Var) {
        long j2;
        do {
            j2 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j2, xm0.addCap(Long.MAX_VALUE & j2, j) | (j2 & Long.MIN_VALUE)));
        if (j2 != Long.MIN_VALUE) {
            return false;
        }
        b(j | Long.MIN_VALUE, oofVar, queue, atomicLong, l91Var);
        return true;
    }

    public static void request(vof vofVar, int i) {
        vofVar.request(i < 0 ? Long.MAX_VALUE : i);
    }

    public static <T, U> boolean checkTerminated(boolean z, boolean z2, vgb<?> vgbVar, boolean z3, fxe<?> fxeVar, p84 p84Var, vbb<T, U> vbbVar) {
        if (vbbVar.cancelled()) {
            fxeVar.clear();
            p84Var.dispose();
            return true;
        }
        if (!z) {
            return false;
        }
        if (z3) {
            if (!z2) {
                return false;
            }
            if (p84Var != null) {
                p84Var.dispose();
            }
            Throwable thError = vbbVar.error();
            if (thError != null) {
                vgbVar.onError(thError);
            } else {
                vgbVar.onComplete();
            }
            return true;
        }
        Throwable thError2 = vbbVar.error();
        if (thError2 != null) {
            fxeVar.clear();
            if (p84Var != null) {
                p84Var.dispose();
            }
            vgbVar.onError(thError2);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (p84Var != null) {
            p84Var.dispose();
        }
        vgbVar.onComplete();
        return true;
    }
}
