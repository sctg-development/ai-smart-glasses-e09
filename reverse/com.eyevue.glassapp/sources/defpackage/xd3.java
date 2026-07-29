package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public class xd3 {
    public static final ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, h>> b = new yf9().weakKeys().makeMap();
    public static final uo8 c = new uo8(xd3.class);
    public static final ThreadLocal<ArrayList<h>> d = new a();
    public final j a;

    public class a extends ThreadLocal<ArrayList<h>> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<h> initialValue() {
            return dy8.newArrayListWithCapacity(3);
        }
    }

    public interface b {
        h getLockGraphNode();

        boolean isAcquiredByCurrentThread();
    }

    public final class c extends ReentrantLock implements b {
        public final h a;

        public /* synthetic */ c(xd3 xd3Var, h hVar, boolean z, a aVar) {
            this(hVar, z);
        }

        @Override // xd3.b
        public h getLockGraphNode() {
            return this.a;
        }

        @Override // xd3.b
        public boolean isAcquiredByCurrentThread() {
            return isHeldByCurrentThread();
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lock() {
            xd3.this.aboutToAcquire(this);
            try {
                super.lock();
            } finally {
                xd3.lockStateChanged(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            xd3.this.aboutToAcquire(this);
            try {
                super.lockInterruptibly();
            } finally {
                xd3.lockStateChanged(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            xd3.this.aboutToAcquire(this);
            try {
                return super.tryLock();
            } finally {
                xd3.lockStateChanged(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                xd3.lockStateChanged(this);
            }
        }

        private c(h lockGraphNode, boolean fair) {
            super(fair);
            this.a = (h) bqc.checkNotNull(lockGraphNode);
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long timeout, TimeUnit unit) throws InterruptedException {
            xd3.this.aboutToAcquire(this);
            try {
                return super.tryLock(timeout, unit);
            } finally {
                xd3.lockStateChanged(this);
            }
        }
    }

    public final class e extends ReentrantReadWriteLock implements b {
        public final d a;
        public final f b;
        public final h c;

        public /* synthetic */ e(xd3 xd3Var, h hVar, boolean z, a aVar) {
            this(hVar, z);
        }

        @Override // xd3.b
        public h getLockGraphNode() {
            return this.c;
        }

        @Override // xd3.b
        public boolean isAcquiredByCurrentThread() {
            return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
        }

        private e(h lockGraphNode, boolean fair) {
            super(fair);
            this.a = xd3.this.new d(this);
            this.b = xd3.this.new f(this);
            this.c = (h) bqc.checkNotNull(lockGraphNode);
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.ReadLock readLock() {
            return this.a;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.WriteLock writeLock() {
            return this.b;
        }
    }

    public static class g extends IllegalStateException {
        public static final StackTraceElement[] a = new StackTraceElement[0];
        public static final ml7<String> b = ml7.of(xd3.class.getName(), g.class.getName(), h.class.getName());

        public g(h node1, h node2) {
            super(node1.c() + " -> " + node2.c());
            StackTraceElement[] stackTrace = getStackTrace();
            int length = stackTrace.length;
            for (int i = 0; i < length; i++) {
                if (l.class.getName().equals(stackTrace[i].getClassName())) {
                    setStackTrace(a);
                    return;
                } else {
                    if (!b.contains(stackTrace[i].getClassName())) {
                        setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i, length));
                        return;
                    }
                }
            }
        }
    }

    public static class h {
        public final Map<h, g> a = new yf9().weakKeys().makeMap();
        public final Map<h, k> b = new yf9().weakKeys().makeMap();
        public final String c;

        public h(String lockName) {
            this.c = (String) bqc.checkNotNull(lockName);
        }

        @tv1
        private g findPathTo(h node, Set<h> seen) {
            if (!seen.add(this)) {
                return null;
            }
            g gVar = this.a.get(node);
            if (gVar != null) {
                return gVar;
            }
            for (Map.Entry<h, g> entry : this.a.entrySet()) {
                h key = entry.getKey();
                g gVarFindPathTo = key.findPathTo(node, seen);
                if (gVarFindPathTo != null) {
                    g gVar2 = new g(key, this);
                    gVar2.setStackTrace(entry.getValue().getStackTrace());
                    gVar2.initCause(gVarFindPathTo);
                    return gVar2;
                }
            }
            return null;
        }

        public void a(j policy, h acquiredLock) {
            bqc.checkState(this != acquiredLock, "Attempted to acquire multiple locks with the same rank %s", acquiredLock.c());
            if (this.a.containsKey(acquiredLock)) {
                return;
            }
            k kVar = this.b.get(acquiredLock);
            a aVar = null;
            if (kVar != null) {
                policy.handlePotentialDeadlock(new k(acquiredLock, this, kVar.getConflictingStackTrace(), aVar));
                return;
            }
            g gVarFindPathTo = acquiredLock.findPathTo(this, sne.newIdentityHashSet());
            if (gVarFindPathTo == null) {
                this.a.put(acquiredLock, new g(acquiredLock, this));
                return;
            }
            k kVar2 = new k(acquiredLock, this, gVarFindPathTo, aVar);
            this.b.put(acquiredLock, kVar2);
            policy.handlePotentialDeadlock(kVar2);
        }

        public void b(j policy, List<h> acquiredLocks) {
            Iterator<h> it = acquiredLocks.iterator();
            while (it.hasNext()) {
                a(policy, it.next());
            }
        }

        public String c() {
            return this.c;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class i implements j {
        public static final i a = new a("THROW", 0);
        public static final i b = new b("WARN", 1);
        public static final i c = new c("DISABLED", 2);
        public static final /* synthetic */ i[] d = $values();

        public final enum a extends i {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // xd3.j
            public void handlePotentialDeadlock(k e) {
                throw e;
            }
        }

        public final enum b extends i {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // xd3.j
            public void handlePotentialDeadlock(k e) {
                xd3.c.a().log(Level.SEVERE, "Detected potential deadlock", (Throwable) e);
            }
        }

        public final enum c extends i {
            public c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // xd3.j
            public void handlePotentialDeadlock(k e) {
            }
        }

        private static /* synthetic */ i[] $values() {
            return new i[]{a, b, c};
        }

        private i(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static i valueOf(String name) {
            return (i) Enum.valueOf(i.class, name);
        }

        public static i[] values() {
            return (i[]) d.clone();
        }

        public /* synthetic */ i(String str, int i, a aVar) {
            this(str, i);
        }
    }

    public interface j {
        void handlePotentialDeadlock(k exception);
    }

    public static final class k extends g {
        public final g c;

        public /* synthetic */ k(h hVar, h hVar2, g gVar, a aVar) {
            this(hVar, hVar2, gVar);
        }

        public g getConflictingStackTrace() {
            return this.c;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb = new StringBuilder(message);
            for (Throwable cause = this.c; cause != null; cause = cause.getCause()) {
                sb.append(", ");
                sb.append(cause.getMessage());
            }
            return sb.toString();
        }

        private k(h node1, h node2, g conflictingStackTrace) {
            super(node1, node2);
            this.c = conflictingStackTrace;
            initCause(conflictingStackTrace);
        }
    }

    public static final class l<E extends Enum<E>> extends xd3 {
        public final Map<E, h> e;

        @nkh
        public l(j policy, Map<E, h> lockGraphNodes) {
            super(policy, null);
            this.e = lockGraphNodes;
        }

        public ReentrantLock newReentrantLock(E rank) {
            return newReentrantLock((Enum) rank, false);
        }

        public ReentrantReadWriteLock newReentrantReadWriteLock(E rank) {
            return newReentrantReadWriteLock((Enum) rank, false);
        }

        public ReentrantLock newReentrantLock(E rank, boolean fair) {
            if (this.a == i.c) {
                return new ReentrantLock(fair);
            }
            h hVar = this.e.get(rank);
            Objects.requireNonNull(hVar);
            return new c(this, hVar, fair, null);
        }

        public ReentrantReadWriteLock newReentrantReadWriteLock(E rank, boolean fair) {
            if (this.a == i.c) {
                return new ReentrantReadWriteLock(fair);
            }
            h hVar = this.e.get(rank);
            Objects.requireNonNull(hVar);
            return new e(this, hVar, fair, null);
        }
    }

    public /* synthetic */ xd3(j jVar, a aVar) {
        this(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aboutToAcquire(b lock) {
        if (lock.isAcquiredByCurrentThread()) {
            return;
        }
        ArrayList<h> arrayList = d.get();
        Objects.requireNonNull(arrayList);
        h lockGraphNode = lock.getLockGraphNode();
        lockGraphNode.b(this.a, arrayList);
        arrayList.add(lockGraphNode);
    }

    @nkh
    public static <E extends Enum<E>> Map<E, h> d(Class<E> clazz) {
        EnumMap enumMapNewEnumMap = lg9.newEnumMap(clazz);
        E[] enumConstants = clazz.getEnumConstants();
        int length = enumConstants.length;
        ArrayList arrayListNewArrayListWithCapacity = dy8.newArrayListWithCapacity(length);
        int i2 = 0;
        for (E e2 : enumConstants) {
            h hVar = new h(getLockName(e2));
            arrayListNewArrayListWithCapacity.add(hVar);
            enumMapNewEnumMap.put(e2, hVar);
        }
        for (int i3 = 1; i3 < length; i3++) {
            ((h) arrayListNewArrayListWithCapacity.get(i3)).b(i.a, arrayListNewArrayListWithCapacity.subList(0, i3));
        }
        while (i2 < length - 1) {
            i2++;
            ((h) arrayListNewArrayListWithCapacity.get(i2)).b(i.c, arrayListNewArrayListWithCapacity.subList(i2, length));
        }
        return Collections.unmodifiableMap(enumMapNewEnumMap);
    }

    private static String getLockName(Enum<?> rank) {
        return rank.getDeclaringClass().getSimpleName() + "." + rank.name();
    }

    private static <E extends Enum<E>> Map<? extends E, h> getOrCreateNodes(Class<E> clazz) {
        ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, h>> concurrentMap = b;
        Map<? extends E, h> map = (Map) concurrentMap.get(clazz);
        if (map != null) {
            return map;
        }
        Map<? extends Enum<?>, h> mapD = d(clazz);
        return (Map) tia.firstNonNull(concurrentMap.putIfAbsent(clazz, mapD), mapD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lockStateChanged(b lock) {
        if (lock.isAcquiredByCurrentThread()) {
            return;
        }
        ArrayList<h> arrayList = d.get();
        Objects.requireNonNull(arrayList);
        h lockGraphNode = lock.getLockGraphNode();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == lockGraphNode) {
                arrayList.remove(size);
                return;
            }
        }
    }

    public static xd3 newInstance(j policy) {
        return new xd3(policy);
    }

    public static <E extends Enum<E>> l<E> newInstanceWithExplicitOrdering(Class<E> enumClass, j policy) {
        bqc.checkNotNull(enumClass);
        bqc.checkNotNull(policy);
        return new l<>(policy, getOrCreateNodes(enumClass));
    }

    public ReentrantLock newReentrantLock(String lockName) {
        return newReentrantLock(lockName, false);
    }

    public ReentrantReadWriteLock newReentrantReadWriteLock(String lockName) {
        return newReentrantReadWriteLock(lockName, false);
    }

    private xd3(j policy) {
        this.a = (j) bqc.checkNotNull(policy);
    }

    public ReentrantLock newReentrantLock(String lockName, boolean fair) {
        return this.a == i.c ? new ReentrantLock(fair) : new c(this, new h(lockName), fair, null);
    }

    public ReentrantReadWriteLock newReentrantReadWriteLock(String lockName, boolean fair) {
        return this.a == i.c ? new ReentrantReadWriteLock(fair) : new e(this, new h(lockName), fair, null);
    }

    public class d extends ReentrantReadWriteLock.ReadLock {

        @zoh
        public final e a;

        public d(e readWriteLock) {
            super(readWriteLock);
            this.a = readWriteLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lock() {
            xd3.this.aboutToAcquire(this.a);
            try {
                super.lock();
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            xd3.this.aboutToAcquire(this.a);
            try {
                super.lockInterruptibly();
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            xd3.this.aboutToAcquire(this.a);
            try {
                return super.tryLock();
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long timeout, TimeUnit unit) throws InterruptedException {
            xd3.this.aboutToAcquire(this.a);
            try {
                return super.tryLock(timeout, unit);
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }
    }

    public class f extends ReentrantReadWriteLock.WriteLock {

        @zoh
        public final e a;

        public f(e readWriteLock) {
            super(readWriteLock);
            this.a = readWriteLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lock() {
            xd3.this.aboutToAcquire(this.a);
            try {
                super.lock();
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            xd3.this.aboutToAcquire(this.a);
            try {
                super.lockInterruptibly();
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            xd3.this.aboutToAcquire(this.a);
            try {
                return super.tryLock();
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long timeout, TimeUnit unit) throws InterruptedException {
            xd3.this.aboutToAcquire(this.a);
            try {
                return super.tryLock(timeout, unit);
            } finally {
                xd3.lockStateChanged(this.a);
            }
        }
    }
}
