package defpackage;

import androidx.core.app.NotificationCompat;
import com.haibin.calendarview.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n120#2,10:539\n120#2,10:549\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl\n*L\n130#1:539,10\n148#1:549,10\n*E\n"})
public final class xg3<T> implements sg3<T> {

    @dza
    public static final a m = new a(null);

    @dza
    public static final String n = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542";

    @dza
    public final xhf<T> a;

    @dza
    public final y13<T> b;

    @dza
    public final r13 c;

    @dza
    public final iu5<T> d;

    @dza
    public final ira e;
    public int f;

    @k1b
    public s68 g;

    @dza
    public final yg3<T> h;

    @dza
    public final xg3<T>.b i;

    @dza
    public final kk8<yhf<T>> j;

    @dza
    public final kk8 k;

    @dza
    public final pte<yba.b<T>> l;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public final class b extends sud {

        @k1b
        public List<? extends wm6<? super ep7<T>, ? super uy2<? super u1h>, ? extends Object>> c;
        public final /* synthetic */ xg3<T> d;

        @si3(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", i = {0, 1}, l = {430, h7h.e}, m = "doRun", n = {"this", "this"}, s = {"L$0", "L$0"})
        public static final class a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public final /* synthetic */ xg3<T>.b c;
            public int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(xg3<T>.b bVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.c = bVar;
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return this.c.a(this);
            }
        }

        /* JADX INFO: renamed from: xg3$b$b, reason: collision with other inner class name */
        @p9f({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n1855#2,2:539\n120#3,10:541\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1\n*L\n458#1:539,2\n461#1:541,10\n*E\n"})
        @si3(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {437, 458, 546, 468}, m = "invokeSuspend", n = {"updateLock", "initializationComplete", "currentData", "updateLock", "initializationComplete", "currentData", "api", "initializationComplete", "currentData", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
        public static final class C0771b extends yrf implements gm6<uy2<? super te3<T>>, Object> {
            public final /* synthetic */ xg3<T> C;
            public final /* synthetic */ xg3<T>.b F;
            public Object a;
            public Object b;
            public Object c;
            public Object d;
            public Object e;
            public int f;
            public int m;

            /* JADX INFO: renamed from: xg3$b$b$a */
            @p9f({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n120#2,10:539\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$InitDataStore$doRun$initData$1$api$1\n*L\n441#1:539,10\n*E\n"})
            public static final class a implements ep7<T> {
                public final /* synthetic */ ira a;
                public final /* synthetic */ gdd.a b;
                public final /* synthetic */ gdd.h<T> c;
                public final /* synthetic */ xg3<T> d;

                /* JADX INFO: renamed from: xg3$b$b$a$a, reason: collision with other inner class name */
                @si3(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", f = "DataStoreImpl.kt", i = {0, 0, 1, 2, 2}, l = {544, 447, 449}, m = "updateData", n = {"transform", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "newData"}, s = {"L$0", "L$1", "L$0", "L$0", "L$2"})
                public static final class C0772a extends xy2 {
                    public int C;
                    public Object a;
                    public Object b;
                    public Object c;
                    public Object d;
                    public Object e;
                    public /* synthetic */ Object f;

                    public C0772a(uy2<? super C0772a> uy2Var) {
                        super(uy2Var);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        this.f = obj;
                        this.C |= Integer.MIN_VALUE;
                        return a.this.updateData(null, this);
                    }
                }

                public a(ira iraVar, gdd.a aVar, gdd.h<T> hVar, xg3<T> xg3Var) {
                    this.a = iraVar;
                    this.b = aVar;
                    this.c = hVar;
                    this.d = xg3Var;
                }

                /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:40:0x00c9 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
                /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // defpackage.ep7
                @k1b
                public Object updateData(@dza wm6<? super T, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) throws Throwable {
                    C0772a c0772a;
                    ira iraVar;
                    xg3 xg3Var;
                    gdd.a aVar;
                    gdd.h<T> hVar;
                    ira iraVar2;
                    ira iraVar3;
                    xg3 xg3Var2;
                    T t;
                    gdd.h<T> hVar2;
                    if (uy2Var instanceof C0772a) {
                        c0772a = (C0772a) uy2Var;
                        int i = c0772a.C;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0772a.C = i - Integer.MIN_VALUE;
                        } else {
                            c0772a = new C0772a(uy2Var);
                        }
                    } else {
                        c0772a = new C0772a(uy2Var);
                    }
                    Object obj = c0772a.f;
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i2 = c0772a.C;
                    try {
                        if (i2 == 0) {
                            opd.throwOnFailure(obj);
                            iraVar = this.a;
                            gdd.a aVar2 = this.b;
                            gdd.h<T> hVar3 = this.c;
                            xg3Var = this.d;
                            c0772a.a = wm6Var;
                            c0772a.b = iraVar;
                            c0772a.c = aVar2;
                            c0772a.d = hVar3;
                            c0772a.e = xg3Var;
                            c0772a.C = 1;
                            if (iraVar.lock(null, c0772a) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            aVar = aVar2;
                            hVar = hVar3;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    t = (T) c0772a.c;
                                    hVar2 = (gdd.h) c0772a.b;
                                    iraVar2 = (ira) c0772a.a;
                                    try {
                                        opd.throwOnFailure(obj);
                                        hVar2.a = t;
                                        hVar = hVar2;
                                        T t2 = hVar.a;
                                        iraVar2.unlock(null);
                                        return t2;
                                    } catch (Throwable th) {
                                        th = th;
                                        iraVar2.unlock(null);
                                        throw th;
                                    }
                                }
                                xg3 xg3Var3 = (xg3) c0772a.c;
                                hVar = (gdd.h) c0772a.b;
                                iraVar3 = (ira) c0772a.a;
                                try {
                                    opd.throwOnFailure(obj);
                                    xg3Var2 = xg3Var3;
                                    if (t08.areEqual(obj, hVar.a)) {
                                        iraVar2 = iraVar3;
                                    } else {
                                        c0772a.a = iraVar3;
                                        c0772a.b = hVar;
                                        c0772a.c = obj;
                                        c0772a.C = 3;
                                        if (xg3Var2.writeData$datastore_core_release(obj, false, c0772a) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        t = (T) obj;
                                        hVar2 = hVar;
                                        iraVar2 = iraVar3;
                                        hVar2.a = t;
                                        hVar = hVar2;
                                    }
                                    T t3 = hVar.a;
                                    iraVar2.unlock(null);
                                    return t3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    iraVar2 = iraVar3;
                                    iraVar2.unlock(null);
                                    throw th;
                                }
                            }
                            xg3 xg3Var4 = (xg3) c0772a.e;
                            hVar = (gdd.h) c0772a.d;
                            aVar = (gdd.a) c0772a.c;
                            ira iraVar4 = (ira) c0772a.b;
                            wm6<? super T, ? super uy2<? super T>, ? extends Object> wm6Var2 = (wm6) c0772a.a;
                            opd.throwOnFailure(obj);
                            iraVar = iraVar4;
                            xg3Var = xg3Var4;
                            wm6Var = wm6Var2;
                        }
                        if (aVar.a) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        T t4 = hVar.a;
                        c0772a.a = iraVar;
                        c0772a.b = hVar;
                        c0772a.c = xg3Var;
                        c0772a.d = null;
                        c0772a.e = null;
                        c0772a.C = 2;
                        Object objInvoke = wm6Var.invoke(t4, c0772a);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iraVar3 = iraVar;
                        obj = objInvoke;
                        xg3Var2 = xg3Var;
                        if (t08.areEqual(obj, hVar.a)) {
                            c0772a.a = iraVar3;
                            c0772a.b = hVar;
                            c0772a.c = obj;
                            c0772a.C = 3;
                            if (xg3Var2.writeData$datastore_core_release(obj, false, c0772a) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            t = (T) obj;
                            hVar2 = hVar;
                            iraVar2 = iraVar3;
                            hVar2.a = t;
                            hVar = hVar2;
                        } else {
                            iraVar2 = iraVar3;
                        }
                        T t5 = hVar.a;
                        iraVar2.unlock(null);
                        return t5;
                    } catch (Throwable th3) {
                        th = th3;
                        iraVar2 = iraVar;
                        iraVar2.unlock(null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0771b(xg3<T> xg3Var, xg3<T>.b bVar, uy2<? super C0771b> uy2Var) {
                super(1, uy2Var);
                this.C = xg3Var;
                this.F = bVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@dza uy2<?> uy2Var) {
                return new C0771b(this.C, this.F, uy2Var);
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@k1b uy2<? super te3<T>> uy2Var) {
                return ((C0771b) create(uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
            /* JADX WARN: Code duplicated, block: B:30:0x00e6 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:31:0x00e7  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
            /* JADX WARN: Code duplicated, block: B:38:0x010d A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:39:0x010e  */
            /* JADX WARN: Code duplicated, block: B:48:0x00c8 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00aa->B:50:?, LOOP_END, SYNTHETIC] */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) throws IllegalAccessException, x13, InvocationTargetException {
                ira iraVarMutex$default;
                gdd.a aVar;
                gdd.h hVar;
                gdd.h hVar2;
                gdd.a aVar2;
                ira iraVar;
                Iterator<T> it;
                ira iraVar2;
                gdd.a aVar3;
                gdd.h hVar3;
                a aVar4;
                gdd.h hVar4;
                wm6 wm6Var;
                Object obj2;
                int iHashCode;
                int i;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = this.m;
                if (i2 != 0) {
                    if (i2 == 1) {
                        hVar = (gdd.h) this.d;
                        hVar2 = (gdd.h) this.c;
                        aVar = (gdd.a) this.b;
                        iraVarMutex$default = (ira) this.a;
                        opd.throwOnFailure(obj);
                    } else if (i2 == 2) {
                        it = (Iterator) this.e;
                        aVar4 = (a) this.d;
                        hVar3 = (gdd.h) this.c;
                        aVar3 = (gdd.a) this.b;
                        iraVar2 = (ira) this.a;
                        opd.throwOnFailure(obj);
                        while (it.hasNext()) {
                            wm6Var = (wm6) it.next();
                            this.a = iraVar2;
                            this.b = aVar3;
                            this.c = hVar3;
                            this.d = aVar4;
                            this.e = it;
                            this.m = 2;
                            if (wm6Var.invoke(aVar4, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        hVar2 = hVar3;
                        aVar2 = aVar3;
                        iraVar = iraVar2;
                        this.F.c = null;
                        this.a = aVar2;
                        this.b = hVar2;
                        this.c = iraVar;
                        this.d = null;
                        this.e = null;
                        this.m = 3;
                        if (iraVar.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        hVar4 = hVar2;
                        aVar2.a = true;
                        u1h u1hVar = u1h.a;
                        iraVar.unlock(null);
                        obj2 = hVar4.a;
                        if (obj2 != null) {
                        }
                        sw7 coordinator = this.C.getCoordinator();
                        this.a = obj2;
                        this.b = null;
                        this.c = null;
                        this.f = iHashCode;
                        this.m = 4;
                        obj = coordinator.getVersion(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = iHashCode;
                    } else if (i2 == 3) {
                        iraVar = (ira) this.c;
                        hVar4 = (gdd.h) this.b;
                        aVar2 = (gdd.a) this.a;
                        opd.throwOnFailure(obj);
                        try {
                            aVar2.a = true;
                            u1h u1hVar2 = u1h.a;
                            iraVar.unlock(null);
                            obj2 = hVar4.a;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            sw7 coordinator2 = this.C.getCoordinator();
                            this.a = obj2;
                            this.b = null;
                            this.c = null;
                            this.f = iHashCode;
                            this.m = 4;
                            obj = coordinator2.getVersion(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i = iHashCode;
                        } catch (Throwable th) {
                            iraVar.unlock(null);
                            throw th;
                        }
                    } else {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i = this.f;
                        obj2 = this.a;
                        opd.throwOnFailure(obj);
                    }
                    return new te3(obj2, i, ((Number) obj).intValue());
                }
                opd.throwOnFailure(obj);
                iraVarMutex$default = ora.Mutex$default(false, 1, null);
                aVar = new gdd.a();
                hVar = new gdd.h();
                xg3<T> xg3Var = this.C;
                this.a = iraVarMutex$default;
                this.b = aVar;
                this.c = hVar;
                this.d = hVar;
                this.m = 1;
                obj = xg3Var.readDataOrHandleCorruption(true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hVar2 = hVar;
                hVar.a = (T) ((te3) obj).getValue();
                a aVar5 = new a(iraVarMutex$default, aVar, hVar2, this.C);
                List list = this.F.c;
                if (list != null) {
                    it = list.iterator();
                    iraVar2 = iraVarMutex$default;
                    aVar3 = aVar;
                    hVar3 = hVar2;
                    aVar4 = aVar5;
                    while (it.hasNext()) {
                        wm6Var = (wm6) it.next();
                        this.a = iraVar2;
                        this.b = aVar3;
                        this.c = hVar3;
                        this.d = aVar4;
                        this.e = it;
                        this.m = 2;
                        if (wm6Var.invoke(aVar4, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    hVar2 = hVar3;
                    aVar2 = aVar3;
                    iraVar = iraVar2;
                } else {
                    aVar2 = aVar;
                    iraVar = iraVarMutex$default;
                }
                this.F.c = null;
                this.a = aVar2;
                this.b = hVar2;
                this.c = iraVar;
                this.d = null;
                this.e = null;
                this.m = 3;
                if (iraVar.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hVar4 = hVar2;
                aVar2.a = true;
                u1h u1hVar3 = u1h.a;
                iraVar.unlock(null);
                obj2 = hVar4.a;
                if (obj2 != null) {
                }
                sw7 coordinator3 = this.C.getCoordinator();
                this.a = obj2;
                this.b = null;
                this.c = null;
                this.f = iHashCode;
                this.m = 4;
                obj = coordinator3.getVersion(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = iHashCode;
                return new te3(obj2, i, ((Number) obj).intValue());
            }
        }

        public b(@dza xg3 xg3Var, List<? extends wm6<? super ep7<T>, ? super uy2<? super u1h>, ? extends Object>> list) {
            t08.checkNotNullParameter(list, "initTasksList");
            this.d = xg3Var;
            this.c = d92.toList(list);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.sud
        @k1b
        public Object a(@dza uy2<? super u1h> uy2Var) throws IllegalAccessException, x13, InvocationTargetException {
            a aVar;
            b bVar;
            te3 te3Var;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.d = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, uy2Var);
                }
            } else {
                aVar = new a(this, uy2Var);
            }
            Object dataOrHandleCorruption = aVar.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.d;
            if (i2 == 0) {
                opd.throwOnFailure(dataOrHandleCorruption);
                List<? extends wm6<? super ep7<T>, ? super uy2<? super u1h>, ? extends Object>> list = this.c;
                if (list != null) {
                    t08.checkNotNull(list);
                    if (!list.isEmpty()) {
                        sw7 coordinator = this.d.getCoordinator();
                        C0771b c0771b = new C0771b(this.d, this, null);
                        aVar.a = this;
                        aVar.d = 2;
                        dataOrHandleCorruption = coordinator.lock(c0771b, aVar);
                        if (dataOrHandleCorruption == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bVar = this;
                        te3Var = (te3) dataOrHandleCorruption;
                    }
                }
                xg3<T> xg3Var = this.d;
                aVar.a = this;
                aVar.d = 1;
                dataOrHandleCorruption = xg3Var.readDataOrHandleCorruption(false, aVar);
                if (dataOrHandleCorruption == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = this;
                te3Var = (te3) dataOrHandleCorruption;
            } else if (i2 == 1) {
                bVar = (b) aVar.a;
                opd.throwOnFailure(dataOrHandleCorruption);
                te3Var = (te3) dataOrHandleCorruption;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (b) aVar.a;
                opd.throwOnFailure(dataOrHandleCorruption);
                te3Var = (te3) dataOrHandleCorruption;
            }
            bVar.d.h.tryUpdate(te3Var);
            return u1h.a;
        }
    }

    public static final class c extends ah8 implements dm6<sw7> {
        public final /* synthetic */ xg3<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(xg3<T> xg3Var) {
            super(0);
            this.a = xg3Var;
        }

        @Override // defpackage.dm6
        @dza
        public final sw7 invoke() {
            return this.a.getStorageConnection$datastore_core_release().getCoordinator();
        }
    }

    @p9f({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,538:1\n53#2:539\n55#2:543\n50#3:540\n55#3:542\n107#4:541\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n*L\n108#1:539\n108#1:543\n108#1:540\n108#1:542\n108#1:541\n*E\n"})
    @si3(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", i = {0, 1, 1}, l = {72, 74, 100}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "startState"}, s = {"L$0", "L$0", "L$1"})
    public static final class d extends yrf implements wm6<dv5<? super T>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ xg3<T> d;

        @si3(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<dv5<? super zef<T>>, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ xg3<T> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(xg3<T> xg3Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = xg3Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza dv5<? super zef<T>> dv5Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    xg3<T> xg3Var = this.b;
                    this.a = 1;
                    if (xg3Var.incrementCollector(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
        }

        @si3(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<zef<T>, uy2<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ Object b;

            public b(uy2<? super b> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                b bVar = new b(uy2Var);
                bVar.b = obj;
                return bVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza zef<T> zefVar, @k1b uy2<? super Boolean> uy2Var) {
                return ((b) create(zefVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                return fb1.boxBoolean(!(((zef) this.b) instanceof ok5));
            }
        }

        @si3(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class c extends yrf implements wm6<zef<T>, uy2<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ zef<T> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(zef<T> zefVar, uy2<? super c> uy2Var) {
                super(2, uy2Var);
                this.c = zefVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                c cVar = new c(this.c, uy2Var);
                cVar.b = obj;
                return cVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza zef<T> zefVar, @k1b uy2<? super Boolean> uy2Var) {
                return ((c) create(zefVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                zef zefVar = (zef) this.b;
                return fb1.boxBoolean((zefVar instanceof te3) && zefVar.getVersion() <= this.c.getVersion());
            }
        }

        /* JADX INFO: renamed from: xg3$d$d, reason: collision with other inner class name */
        @si3(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0773d extends yrf implements an6<dv5<? super T>, Throwable, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ xg3<T> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0773d(xg3<T> xg3Var, uy2<? super C0773d> uy2Var) {
                super(3, uy2Var);
                this.b = xg3Var;
            }

            @Override // defpackage.an6
            @k1b
            public final Object invoke(@dza dv5<? super T> dv5Var, @k1b Throwable th, @k1b uy2<? super u1h> uy2Var) {
                return new C0773d(this.b, uy2Var).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    xg3<T> xg3Var = this.b;
                    this.a = 1;
                    if (xg3Var.decrementCollector(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
        }

        @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
        public static final class e implements iu5<T> {
            public final /* synthetic */ iu5 a;

            @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DataStoreImpl.kt\nandroidx/datastore/core/DataStoreImpl$data$1\n*L\n1#1,222:1\n54#2:223\n109#3,5:224\n*E\n"})
            public static final class a<T> implements dv5 {
                public final /* synthetic */ dv5 a;

                /* JADX INFO: renamed from: xg3$d$e$a$a, reason: collision with other inner class name */
                @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                @si3(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                public static final class C0774a extends xy2 {
                    public /* synthetic */ Object a;
                    public int b;
                    public Object c;

                    public C0774a(uy2 uy2Var) {
                        super(uy2Var);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        this.a = obj;
                        this.b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(dv5 dv5Var) {
                    this.a = dv5Var;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.dv5
                @k1b
                public final Object emit(Object obj, @dza uy2 uy2Var) throws Throwable {
                    C0774a c0774a;
                    if (uy2Var instanceof C0774a) {
                        c0774a = (C0774a) uy2Var;
                        int i = c0774a.b;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0774a.b = i - Integer.MIN_VALUE;
                        } else {
                            c0774a = new C0774a(uy2Var);
                        }
                    } else {
                        c0774a = new C0774a(uy2Var);
                    }
                    Object obj2 = c0774a.a;
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i2 = c0774a.b;
                    if (i2 == 0) {
                        opd.throwOnFailure(obj2);
                        dv5 dv5Var = this.a;
                        zef zefVar = (zef) obj;
                        if (zefVar instanceof m8d) {
                            throw ((m8d) zefVar).getReadException();
                        }
                        if (!(zefVar instanceof te3)) {
                            if (zefVar instanceof ok5 ? true : zefVar instanceof yzg) {
                                throw new IllegalStateException(xg3.n);
                            }
                            throw new ixa();
                        }
                        Object value = ((te3) zefVar).getValue();
                        c0774a.b = 1;
                        if (dv5Var.emit(value, c0774a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj2);
                    }
                    return u1h.a;
                }
            }

            public e(iu5 iu5Var) {
                this.a = iu5Var;
            }

            @Override // defpackage.iu5
            @k1b
            public Object collect(@dza dv5 dv5Var, @dza uy2 uy2Var) {
                Object objCollect = this.a.collect(new a(dv5Var), uy2Var);
                return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(xg3<T> xg3Var, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.d = xg3Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            d dVar = new d(this.d, uy2Var);
            dVar.c = obj;
            return dVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza dv5<? super T> dv5Var, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00bc A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [dv5, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6, types: [dv5] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v5 */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) throws Throwable {
            ?? r1;
            zef zefVar;
            ?? r3;
            zef zefVar2;
            ?? r2;
            iu5 iu5VarOnCompletion;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i != 0) {
                if (i == 1) {
                    dv5 dv5Var = (dv5) this.c;
                    opd.throwOnFailure(obj);
                    r1 = dv5Var;
                } else if (i == 2) {
                    zefVar2 = (zef) this.a;
                    dv5 dv5Var2 = (dv5) this.c;
                    opd.throwOnFailure(obj);
                    r3 = dv5Var2;
                    zefVar = zefVar2;
                    r2 = r3;
                    r2 = r1;
                    iu5VarOnCompletion = mv5.onCompletion(new e(mv5.dropWhile(mv5.takeWhile(mv5.onStart(this.d.h.getFlow(), new a(this.d, null)), new b(null)), new c(zefVar, null))), new C0773d(this.d, null));
                    this.c = null;
                    this.a = null;
                    this.b = 3;
                    if (mv5.emitAll((dv5) r2, iu5VarOnCompletion, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            dv5 dv5Var3 = (dv5) this.c;
            xg3<T> xg3Var = this.d;
            this.c = dv5Var3;
            this.b = 1;
            Object state = xg3Var.readState(false, this);
            if (state == coroutine_suspended) {
                return coroutine_suspended;
            }
            r1 = dv5Var3;
            obj = state;
            zefVar = (zef) obj;
            if (zefVar instanceof te3) {
                Object value = ((te3) zefVar).getValue();
                this.c = r1;
                this.a = zefVar;
                this.b = 2;
                if (r1.emit(value, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r3 = r1;
                zefVar2 = zefVar;
                zefVar = zefVar2;
                r2 = r3;
            } else {
                if (zefVar instanceof yzg) {
                    throw new IllegalStateException(xg3.n);
                }
                if (zefVar instanceof m8d) {
                    throw ((m8d) zefVar).getReadException();
                }
                if (zefVar instanceof ok5) {
                    r2 = r1;
                    return u1h.a;
                }
            }
            r2 = r1;
            iu5VarOnCompletion = mv5.onCompletion(new e(mv5.dropWhile(mv5.takeWhile(mv5.onStart(this.d.h.getFlow(), new a(this.d, null)), new b(null)), new c(zefVar, null))), new C0773d(this.d, null));
            this.c = null;
            this.a = null;
            this.b = 3;
            if (mv5.emitAll((dv5) r2, iu5VarOnCompletion, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0}, l = {544}, m = "decrementCollector", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class e extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ xg3<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(xg3<T> xg3Var, uy2<? super e> uy2Var) {
            super(uy2Var);
            this.d = xg3Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.decrementCollector(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", i = {}, l = {416}, m = "invokeSuspend", n = {}, s = {})
    public static final class f<R> extends yrf implements gm6<uy2<? super R>, Object> {
        public int a;
        public final /* synthetic */ gm6<uy2<? super R>, Object> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(gm6<? super uy2<? super R>, ? extends Object> gm6Var, uy2<? super f> uy2Var) {
            super(1, uy2Var);
            this.b = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new f(this.b, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super R> uy2Var) {
            return ((f) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                gm6<uy2<? super R>, Object> gm6Var = this.b;
                this.a = 1;
                obj = gm6Var.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {1, 1}, l = {237, 243, 246}, m = "handleUpdate", n = {"update", "$this$handleUpdate_u24lambda_u242"}, s = {"L$0", "L$1"})
    public static final class g extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ xg3<T> e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(xg3<T> xg3Var, uy2<? super g> uy2Var) {
            super(uy2Var);
            this.e = xg3Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return this.e.handleUpdate(null, this);
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0}, l = {544}, m = "incrementCollector", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class h extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ xg3<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(xg3<T> xg3Var, uy2<? super h> uy2Var) {
            super(uy2Var);
            this.d = xg3Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.incrementCollector(this);
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", i = {}, l = {134, 135}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ xg3<T> b;

        public static final class a<T> implements dv5 {
            public final /* synthetic */ xg3<T> a;

            public a(xg3<T> xg3Var) {
                this.a = xg3Var;
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return emit((u1h) obj, (uy2<? super u1h>) uy2Var);
            }

            @k1b
            public final Object emit(@dza u1h u1hVar, @dza uy2<? super u1h> uy2Var) {
                if (this.a.h.getCurrentState() instanceof ok5) {
                    return u1h.a;
                }
                Object dataAndUpdateCache = this.a.readDataAndUpdateCache(true, uy2Var);
                return dataAndUpdateCache == w08.getCOROUTINE_SUSPENDED() ? dataAndUpdateCache : u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(xg3<T> xg3Var, uy2<? super i> uy2Var) {
            super(2, uy2Var);
            this.b = xg3Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new i(this.b, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((i) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            b bVar = this.b.i;
            this.a = 1;
            if (bVar.awaitComplete(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            iu5 iu5VarConflate = mv5.conflate(this.b.getCoordinator().getUpdateNotifications());
            a aVar = new a(this.b);
            this.a = 2;
            if (iu5VarConflate.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 1, 1}, l = {androidx.mediarouter.media.g.e.c.n, MediaPlayer.Event.EncounteredError}, m = "readAndInitOrPropagateAndThrowFailure", n = {"this", "this", "preReadVersion"}, s = {"L$0", "L$0", "I$0"})
    public static final class j extends xy2 {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ xg3<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(xg3<T> xg3Var, uy2<? super j> uy2Var) {
            super(uy2Var);
            this.d = xg3Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.readAndInitOrPropagateAndThrowFailure(this);
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 2}, l = {287, 296, 304}, m = "readDataAndUpdateCache", n = {"this", "currentState", "requireLock", "this", "this"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$0"})
    public static final class k extends xy2 {
        public Object a;
        public Object b;
        public boolean c;
        public /* synthetic */ Object d;
        public final /* synthetic */ xg3<T> e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(xg3<T> xg3Var, uy2<? super k> uy2Var) {
            super(uy2Var);
            this.e = xg3Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return this.e.readDataAndUpdateCache(false, this);
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", i = {}, l = {298, 300}, m = "invokeSuspend", n = {}, s = {})
    public static final class l extends yrf implements gm6<uy2<? super zvb<? extends zef<T>, ? extends Boolean>>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ xg3<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(xg3<T> xg3Var, uy2<? super l> uy2Var) {
            super(1, uy2Var);
            this.c = xg3Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new l(this.c, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super zvb<? extends zef<T>, Boolean>> uy2Var) {
            return ((l) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Throwable th;
            zef m8dVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    xg3<T> xg3Var = this.c;
                    this.b = 1;
                    obj = xg3Var.readDataOrHandleCorruption(true, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.a;
                        opd.throwOnFailure(obj);
                        m8dVar = new m8d(th, ((Number) obj).intValue());
                        return rtg.to(m8dVar, fb1.boxBoolean(true));
                    }
                    opd.throwOnFailure(obj);
                }
                m8dVar = (zef) obj;
            } catch (Throwable th2) {
                sw7 coordinator = this.c.getCoordinator();
                this.a = th2;
                this.b = 2;
                Object version = coordinator.getVersion(this);
                if (version == coroutine_suspended) {
                    return coroutine_suspended;
                }
                th = th2;
                obj = version;
            }
            return rtg.to(m8dVar, fb1.boxBoolean(true));
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", i = {0, 1}, l = {306, 309}, m = "invokeSuspend", n = {"locked", "locked"}, s = {"Z$0", "Z$0"})
    public static final class m extends yrf implements wm6<Boolean, uy2<? super zvb<? extends zef<T>, ? extends Boolean>>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ boolean c;
        public final /* synthetic */ xg3<T> d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(xg3<T> xg3Var, int i, uy2<? super m> uy2Var) {
            super(2, uy2Var);
            this.d = xg3Var;
            this.e = i;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            m mVar = new m(this.d, this.e, uy2Var);
            mVar.c = ((Boolean) obj).booleanValue();
            return mVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Object obj) {
            return invoke(bool.booleanValue(), (uy2) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r4v0 */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Throwable th;
            int iIntValue;
            ?? r0;
            ?? r1;
            zef zefVar;
            ?? r2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            ?? r3 = this.b;
            try {
                if (r3 == 0) {
                    opd.throwOnFailure(obj);
                    boolean z = this.c;
                    xg3<T> xg3Var = this.d;
                    this.c = z;
                    this.b = 1;
                    obj = xg3Var.readDataOrHandleCorruption(z, this);
                    r3 = z;
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (r3 != 1) {
                        if (r3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z2 = this.c;
                        th = (Throwable) this.a;
                        opd.throwOnFailure(obj);
                        r1 = z2;
                        iIntValue = ((Number) obj).intValue();
                        r0 = r1;
                        m8d m8dVar = new m8d(th, iIntValue);
                        r2 = r0;
                        zefVar = m8dVar;
                        return rtg.to(zefVar, fb1.boxBoolean(r2));
                    }
                    boolean z3 = this.c;
                    opd.throwOnFailure(obj);
                    r3 = z3;
                }
                zefVar = (zef) obj;
                r2 = r3;
            } catch (Throwable th2) {
                if (r3 != 0) {
                    sw7 coordinator = this.d.getCoordinator();
                    this.a = th2;
                    this.c = r3;
                    this.b = 2;
                    Object version = coordinator.getVersion(this);
                    if (version == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r1 = r3;
                    th = th2;
                    obj = version;
                } else {
                    ?? r4 = r3;
                    th = th2;
                    iIntValue = this.e;
                    r0 = r4 == true ? 1 : 0;
                }
                m8d m8dVar2 = new m8d(th, iIntValue);
                r2 = r0;
                zefVar = m8dVar2;
                return rtg.to(zefVar, fb1.boxBoolean(r2));
            }
            return rtg.to(zefVar, fb1.boxBoolean(r2));
        }

        @k1b
        public final Object invoke(boolean z, @k1b uy2<? super zvb<? extends zef<T>, Boolean>> uy2Var) {
            return ((m) create(Boolean.valueOf(z), uy2Var)).invokeSuspend(u1h.a);
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 4, 5, 5, 5}, l = {365, 366, BuildConfig.VERSION_CODE, 369, 380, 384}, m = "readDataOrHandleCorruption", n = {"this", "hasWriteFileLock", "this", "hasWriteFileLock", "this", "hasWriteFileLock", "this", "hasWriteFileLock", "this", "ex", "newData", "hasWriteFileLock", "ex", "newData", "version"}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2"})
    public static final class n extends xy2 {
        public final /* synthetic */ xg3<T> C;
        public int F;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public boolean e;
        public int f;
        public /* synthetic */ Object m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(xg3<T> xg3Var, uy2<? super n> uy2Var) {
            super(uy2Var);
            this.C = xg3Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.m = obj;
            this.F |= Integer.MIN_VALUE;
            return this.C.readDataOrHandleCorruption(false, this);
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", i = {0, 1}, l = {370, 371}, m = "invokeSuspend", n = {"locked", "data"}, s = {"Z$0", "L$0"})
    public static final class o extends yrf implements wm6<Boolean, uy2<? super te3<T>>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ boolean c;
        public final /* synthetic */ xg3<T> d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(xg3<T> xg3Var, int i, uy2<? super o> uy2Var) {
            super(2, uy2Var);
            this.d = xg3Var;
            this.e = i;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            o oVar = new o(this.d, this.e, uy2Var);
            oVar.c = ((Boolean) obj).booleanValue();
            return oVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Object obj) {
            return invoke(bool.booleanValue(), (uy2) obj);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x005e  */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            boolean z;
            Object obj2;
            int iIntValue;
            int iHashCode;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i != 0) {
                if (i == 1) {
                    z = this.c;
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.a;
                    opd.throwOnFailure(obj);
                }
                iIntValue = ((Number) obj).intValue();
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new te3(obj2, iHashCode, iIntValue);
            }
            opd.throwOnFailure(obj);
            z = this.c;
            xg3<T> xg3Var = this.d;
            this.c = z;
            this.b = 1;
            obj = xg3Var.readDataFromFileOrDefault(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (z) {
                sw7 coordinator = this.d.getCoordinator();
                this.a = obj;
                this.b = 2;
                Object version = coordinator.getVersion(this);
                if (version == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = obj;
                obj = version;
                iIntValue = ((Number) obj).intValue();
            } else {
                obj2 = obj;
                iIntValue = this.e;
            }
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new te3(obj2, iHashCode, iIntValue);
        }

        @k1b
        public final Object invoke(boolean z, @k1b uy2<? super te3<T>> uy2Var) {
            return ((o) create(Boolean.valueOf(z), uy2Var)).invokeSuspend(u1h.a);
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", i = {}, l = {387, 388, 390}, m = "invokeSuspend", n = {}, s = {})
    public static final class p extends yrf implements gm6<uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ gdd.h<T> c;
        public final /* synthetic */ xg3<T> d;
        public final /* synthetic */ gdd.f e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(gdd.h<T> hVar, xg3<T> xg3Var, gdd.f fVar, uy2<? super p> uy2Var) {
            super(1, uy2Var);
            this.c = hVar;
            this.d = xg3Var;
            this.e = fVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new p(this.c, this.d, this.e, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super u1h> uy2Var) {
            return ((p) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            gdd.f fVar;
            gdd.h<T> hVar;
            gdd.f fVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            try {
                if (i != 0) {
                    if (i == 1) {
                        hVar = (gdd.h) this.a;
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            fVar = (gdd.f) this.a;
                            opd.throwOnFailure(obj);
                            fVar.a = ((Number) obj).intValue();
                            return u1h.a;
                        }
                        fVar2 = (gdd.f) this.a;
                        opd.throwOnFailure(obj);
                    }
                    fVar2.a = ((Number) obj).intValue();
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                hVar = this.c;
                xg3<T> xg3Var = this.d;
                this.a = hVar;
                this.b = 1;
                obj = (T) xg3Var.readDataFromFileOrDefault(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hVar.a = (T) obj;
                fVar2 = this.e;
                sw7 coordinator = this.d.getCoordinator();
                this.a = fVar2;
                this.b = 2;
                obj = (T) coordinator.getVersion(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fVar2.a = ((Number) obj).intValue();
            } catch (x13 unused) {
                gdd.f fVar3 = this.e;
                xg3<T> xg3Var2 = this.d;
                T t = this.c.a;
                this.a = fVar3;
                this.b = 3;
                Object objWriteData$datastore_core_release = xg3Var2.writeData$datastore_core_release(t, true, this);
                if (objWriteData$datastore_core_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fVar = fVar3;
                obj = (T) objWriteData$datastore_core_release;
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", i = {}, l = {lq3.j, rb2.h}, m = "invokeSuspend", n = {}, s = {})
    public static final class q extends yrf implements wm6<r13, uy2<? super zef<T>>, Object> {
        public int a;
        public final /* synthetic */ xg3<T> b;
        public final /* synthetic */ boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(xg3<T> xg3Var, boolean z, uy2<? super q> uy2Var) {
            super(2, uy2Var);
            this.b = xg3Var;
            this.c = z;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new q(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super zef<T>> uy2Var) {
            return ((q) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i != 0) {
                    if (i == 1) {
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return (zef) obj;
                }
                opd.throwOnFailure(obj);
                if (this.b.h.getCurrentState() instanceof ok5) {
                    return this.b.h.getCurrentState();
                }
                xg3<T> xg3Var = this.b;
                this.a = 1;
                if (xg3Var.readAndInitOrPropagateAndThrowFailure(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xg3<T> xg3Var2 = this.b;
                boolean z = this.c;
                this.a = 2;
                obj = xg3Var2.readDataAndUpdateCache(z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (zef) obj;
            } catch (Throwable th) {
                return new m8d(th, -1);
            }
        }
    }

    public static final class r extends ah8 implements dm6<yhf<T>> {
        public final /* synthetic */ xg3<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(xg3<T> xg3Var) {
            super(0);
            this.a = xg3Var;
        }

        @Override // defpackage.dm6
        @dza
        public final yhf<T> invoke() {
            return this.a.a.createConnection();
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", i = {1, 2}, l = {330, 331, 337}, m = "invokeSuspend", n = {"curData", "newData"}, s = {"L$0", "L$0"})
    public static final class s extends yrf implements gm6<uy2<? super T>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ xg3<T> c;
        public final /* synthetic */ y03 d;
        public final /* synthetic */ wm6<T, uy2<? super T>, Object> e;

        @si3(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", i = {}, l = {331}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super T>, Object> {
            public int a;
            public final /* synthetic */ wm6<T, uy2<? super T>, Object> b;
            public final /* synthetic */ te3<T> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(wm6<? super T, ? super uy2<? super T>, ? extends Object> wm6Var, te3<T> te3Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = wm6Var;
                this.c = te3Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super T> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to xg3$s$a for r3v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // defpackage.wo0
            @defpackage.k1b
            public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r3.a
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    defpackage.opd.throwOnFailure(r4)
                    goto L2b
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r0)
                    throw r4
                L17:
                    defpackage.opd.throwOnFailure(r4)
                    wm6<T, uy2<? super T>, java.lang.Object> r4 = r3.b
                    te3<T> r1 = r3.c
                    java.lang.Object r1 = r1.getValue()
                    r3.a = r2
                    java.lang.Object r4 = r4.invoke(r1, r3)
                    if (r4 != r0) goto L2b
                    return r0
                L2b:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: xg3.s.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(xg3<T> xg3Var, y03 y03Var, wm6<? super T, ? super uy2<? super T>, ? extends Object> wm6Var, uy2<? super s> uy2Var) {
            super(1, uy2Var);
            this.c = xg3Var;
            this.d = y03Var;
            this.e = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return new s(this.c, this.d, this.e, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super T> uy2Var) {
            return ((s) create(uy2Var)).invokeSuspend(u1h.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to xg3$s for r8v1 'this'  uy2
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r8.b
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r0 = r8.a
                defpackage.opd.throwOnFailure(r9)
                goto L6c
            L17:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1f:
                java.lang.Object r1 = r8.a
                te3 r1 = (defpackage.te3) r1
                defpackage.opd.throwOnFailure(r9)
                goto L51
            L27:
                defpackage.opd.throwOnFailure(r9)
                goto L39
            L2b:
                defpackage.opd.throwOnFailure(r9)
                xg3<T> r9 = r8.c
                r8.b = r4
                java.lang.Object r9 = defpackage.xg3.access$readDataOrHandleCorruption(r9, r4, r8)
                if (r9 != r0) goto L39
                return r0
            L39:
                r1 = r9
                te3 r1 = (defpackage.te3) r1
                y03 r9 = r8.d
                xg3$s$a r5 = new xg3$s$a
                wm6<T, uy2<? super T>, java.lang.Object> r6 = r8.e
                r7 = 0
                r5.<init>(r6, r1, r7)
                r8.a = r1
                r8.b = r3
                java.lang.Object r9 = defpackage.mf1.withContext(r9, r5, r8)
                if (r9 != r0) goto L51
                return r0
            L51:
                r1.checkHashCode()
                java.lang.Object r1 = r1.getValue()
                boolean r1 = defpackage.t08.areEqual(r1, r9)
                if (r1 != 0) goto L6d
                xg3<T> r1 = r8.c
                r8.a = r9
                r8.b = r2
                java.lang.Object r1 = r1.writeData$datastore_core_release(r9, r4, r8)
                if (r1 != r0) goto L6b
                return r0
            L6b:
                r0 = r9
            L6c:
                r9 = r0
            L6d:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: xg3.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", i = {}, l = {cea.F}, m = "invokeSuspend", n = {}, s = {})
    public static final class t extends yrf implements wm6<r13, uy2<? super T>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ xg3<T> c;
        public final /* synthetic */ wm6<T, uy2<? super T>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(xg3<T> xg3Var, wm6<? super T, ? super uy2<? super T>, ? extends Object> wm6Var, uy2<? super t> uy2Var) {
            super(2, uy2Var);
            this.c = xg3Var;
            this.d = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            t tVar = new t(this.c, this.d, uy2Var);
            tVar.b = obj;
            return tVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super T> uy2Var) {
            return ((t) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) throws Throwable {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                ff2 ff2VarCompletableDeferred$default = hf2.CompletableDeferred$default(null, 1, null);
                this.c.l.offer(new yba.b(this.d, ff2VarCompletableDeferred$default, this.c.h.getCurrentState(), r13Var.getCoroutineContext()));
                this.a = 1;
                obj = ff2VarCompletableDeferred$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public static final class u extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ xg3<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(xg3<T> xg3Var) {
            super(1);
            this.a = xg3Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            if (th != null) {
                this.a.h.tryUpdate(new ok5(th));
            }
            if (this.a.j.isInitialized()) {
                this.a.getStorageConnection$datastore_core_release().close();
            }
        }
    }

    public static final class v extends ah8 implements wm6<yba.b<T>, Throwable, u1h> {
        public static final v a = new v();

        public v() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj, Throwable th) {
            invoke((yba.b) obj, th);
            return u1h.a;
        }

        public final void invoke(@dza yba.b<T> bVar, @k1b Throwable th) {
            t08.checkNotNullParameter(bVar, NotificationCompat.CATEGORY_MESSAGE);
            ff2<T> ack = bVar.getAck();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            ack.completeExceptionally(th);
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$writeActor$3", f = "DataStoreImpl.kt", i = {}, l = {qm2.q}, m = "invokeSuspend", n = {}, s = {})
    public static final class w extends yrf implements wm6<yba.b<T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ xg3<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(xg3<T> xg3Var, uy2<? super w> uy2Var) {
            super(2, uy2Var);
            this.c = xg3Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            w wVar = new w(this.c, uy2Var);
            wVar.b = obj;
            return wVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza yba.b<T> bVar, @k1b uy2<? super u1h> uy2Var) {
            return ((w) create(bVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                yba.b bVar = (yba.b) this.b;
                xg3<T> xg3Var = this.c;
                this.a = 1;
                if (xg3Var.handleUpdate(bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0}, l = {348}, m = "writeData$datastore_core_release", n = {"newVersion"}, s = {"L$0"})
    public static final class x extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ xg3<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(xg3<T> xg3Var, uy2<? super x> uy2Var) {
            super(uy2Var);
            this.c = xg3Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.writeData$datastore_core_release(null, false, this);
        }
    }

    @si3(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", i = {0}, l = {352, 353}, m = "invokeSuspend", n = {"$this$writeScope"}, s = {"L$0"})
    public static final class y extends yrf implements wm6<nzh<T>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ gdd.f d;
        public final /* synthetic */ xg3<T> e;
        public final /* synthetic */ T f;
        public final /* synthetic */ boolean m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(gdd.f fVar, xg3<T> xg3Var, T t, boolean z, uy2<? super y> uy2Var) {
            super(2, uy2Var);
            this.d = fVar;
            this.e = xg3Var;
            this.f = t;
            this.m = z;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            y yVar = new y(this.d, this.e, this.f, this.m, uy2Var);
            yVar.c = obj;
            return yVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza nzh<T> nzhVar, @k1b uy2<? super u1h> uy2Var) {
            return ((y) create(nzhVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0061  */
        /* JADX WARN: Code duplicated, block: B:21:0x006d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0072  */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            gdd.f fVar;
            nzh nzhVar;
            T t;
            int iHashCode;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i != 0) {
                if (i == 1) {
                    fVar = (gdd.f) this.a;
                    nzhVar = (nzh) this.c;
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                if (this.m) {
                    yg3 yg3Var = this.e.h;
                    t = this.f;
                    if (t != null) {
                        iHashCode = t.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    yg3Var.tryUpdate(new te3(t, iHashCode, this.d.a));
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            nzh nzhVar2 = (nzh) this.c;
            fVar = this.d;
            sw7 coordinator = this.e.getCoordinator();
            this.c = nzhVar2;
            this.a = fVar;
            this.b = 1;
            Object objIncrementAndGetVersion = coordinator.incrementAndGetVersion(this);
            if (objIncrementAndGetVersion == coroutine_suspended) {
                return coroutine_suspended;
            }
            nzhVar = nzhVar2;
            obj = objIncrementAndGetVersion;
            fVar.a = ((Number) obj).intValue();
            T t2 = this.f;
            this.c = null;
            this.a = null;
            this.b = 2;
            if (nzhVar.writeData(t2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (this.m) {
                yg3 yg3Var2 = this.e.h;
                t = this.f;
                if (t != null) {
                    iHashCode = t.hashCode();
                } else {
                    iHashCode = 0;
                }
                yg3Var2.tryUpdate(new te3(t, iHashCode, this.d.a));
            }
            return u1h.a;
        }
    }

    public xg3(@dza xhf<T> xhfVar, @dza List<? extends wm6<? super ep7<T>, ? super uy2<? super u1h>, ? extends Object>> list, @dza y13<T> y13Var, @dza r13 r13Var) {
        t08.checkNotNullParameter(xhfVar, "storage");
        t08.checkNotNullParameter(list, "initTasksList");
        t08.checkNotNullParameter(y13Var, "corruptionHandler");
        t08.checkNotNullParameter(r13Var, "scope");
        this.a = xhfVar;
        this.b = y13Var;
        this.c = r13Var;
        this.d = mv5.flow(new d(this, null));
        this.e = ora.Mutex$default(false, 1, null);
        this.h = new yg3<>();
        this.i = new b(this, list);
        this.j = mm8.lazy(new r(this));
        this.k = mm8.lazy(new c(this));
        this.l = new pte<>(r13Var, new u(this), v.a, new w(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object decrementCollector(uy2<? super u1h> uy2Var) {
        e eVar;
        xg3<T> xg3Var;
        ira iraVar;
        if (uy2Var instanceof e) {
            eVar = (e) uy2Var;
            int i2 = eVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.e = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, uy2Var);
            }
        } else {
            eVar = new e(this, uy2Var);
        }
        Object obj = eVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = eVar.e;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            ira iraVar2 = this.e;
            eVar.a = this;
            eVar.b = iraVar2;
            eVar.e = 1;
            if (iraVar2.lock(null, eVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            xg3Var = this;
            iraVar = iraVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iraVar = (ira) eVar.b;
            xg3Var = (xg3) eVar.a;
            opd.throwOnFailure(obj);
        }
        try {
            int i4 = xg3Var.f - 1;
            xg3Var.f = i4;
            if (i4 == 0) {
                s68 s68Var = xg3Var.g;
                if (s68Var != null) {
                    s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
                }
                xg3Var.g = null;
            }
            return u1h.a;
        } finally {
            iraVar.unlock(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <R> Object doWithWriteFileLock(boolean z, gm6<? super uy2<? super R>, ? extends Object> gm6Var, uy2<? super R> uy2Var) {
        return z ? gm6Var.invoke(uy2Var) : getCoordinator().lock(new f(gm6Var, null), uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final sw7 getCoordinator() {
        return (sw7) this.k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [xg3] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, xg3, xg3<T>] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, yba$b, yba$b<T>] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [yba$b] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [ff2] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public final Object handleUpdate(yba.b<T> bVar, uy2<? super u1h> uy2Var) {
        g gVar;
        Object objM3125constructorimpl;
        ?? r9;
        ff2 ack;
        ?? r2;
        Object objTransformAndWrite;
        ?? r10;
        ff2 ff2Var;
        if (uy2Var instanceof g) {
            gVar = (g) uy2Var;
            int i2 = gVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.f = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, uy2Var);
            }
        } else {
            gVar = new g(this, uy2Var);
        }
        Object obj = gVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = gVar.f;
        boolean z = true;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    ff2Var = (ff2) gVar.a;
                } else if (i3 == 2) {
                    ff2 ff2Var2 = (ff2) gVar.c;
                    xg3 xg3Var = (xg3) gVar.b;
                    yba.b bVar2 = (yba.b) gVar.a;
                    opd.throwOnFailure(obj);
                    ack = ff2Var2;
                    r2 = xg3Var;
                    r10 = (yba.b<T>) bVar2;
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ff2Var = (yba.b<T>) ((ff2) gVar.a);
                }
                opd.throwOnFailure(obj);
                bVar = ff2Var;
                objM3125constructorimpl = lpd.m3125constructorimpl(obj);
                r9 = bVar;
                hf2.completeWith(r9, objM3125constructorimpl);
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            ack = bVar.getAck();
            try {
                lpd.a aVar = lpd.b;
                zef<T> currentState = this.h.getCurrentState();
                if (currentState instanceof te3) {
                    wm6 transform = bVar.getTransform();
                    y03 callerContext = bVar.getCallerContext();
                    gVar.a = ack;
                    gVar.f = 1;
                    objTransformAndWrite = transformAndWrite(transform, callerContext, gVar);
                    if (objTransformAndWrite == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (!(currentState instanceof m8d)) {
                        z = currentState instanceof yzg;
                    }
                    if (!z) {
                        if (currentState instanceof ok5) {
                            throw ((ok5) currentState).getFinalException();
                        }
                        throw new ixa();
                    }
                    if (currentState != bVar.getLastState()) {
                        t08.checkNotNull(currentState, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                        throw ((m8d) currentState).getReadException();
                    }
                    gVar.a = bVar;
                    gVar.b = this;
                    gVar.c = ack;
                    gVar.f = 2;
                    if (readAndInitOrPropagateAndThrowFailure(gVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = this;
                    r10 = bVar;
                }
                ff2 ff2Var3 = ack;
                obj = objTransformAndWrite;
                bVar = ff2Var3;
                objM3125constructorimpl = lpd.m3125constructorimpl(obj);
                r9 = bVar;
            } catch (Throwable th) {
                th = th;
                bVar = ack;
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
                r9 = bVar;
            }
            hf2.completeWith(r9, objM3125constructorimpl);
            return u1h.a;
            wm6 transform2 = r10.getTransform();
            y03 callerContext2 = r10.getCallerContext();
            gVar.a = ack;
            gVar.b = null;
            gVar.c = null;
            gVar.f = 3;
            objTransformAndWrite = r2.transformAndWrite(transform2, callerContext2, gVar);
            if (objTransformAndWrite == coroutine_suspended) {
                return coroutine_suspended;
            }
            ff2 ff2Var4 = ack;
            obj = objTransformAndWrite;
            bVar = ff2Var4;
            objM3125constructorimpl = lpd.m3125constructorimpl(obj);
            r9 = bVar;
        } catch (Throwable th2) {
            th = th2;
        }
        hf2.completeWith(r9, objM3125constructorimpl);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object incrementCollector(uy2<? super u1h> uy2Var) {
        h hVar;
        xg3<T> xg3Var;
        ira iraVar;
        if (uy2Var instanceof h) {
            hVar = (h) uy2Var;
            int i2 = hVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.e = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, uy2Var);
            }
        } else {
            hVar = new h(this, uy2Var);
        }
        Object obj = hVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = hVar.e;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            ira iraVar2 = this.e;
            hVar.a = this;
            hVar.b = iraVar2;
            hVar.e = 1;
            if (iraVar2.lock(null, hVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            xg3Var = this;
            iraVar = iraVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iraVar = (ira) hVar.b;
            xg3Var = (xg3) hVar.a;
            opd.throwOnFailure(obj);
        }
        try {
            int i4 = xg3Var.f + 1;
            xg3Var.f = i4;
            if (i4 == 1) {
                xg3Var.g = of1.launch$default(xg3Var.c, null, null, new i(xg3Var, null), 3, null);
            }
            return u1h.a;
        } finally {
            iraVar.unlock(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object readAndInitOrPropagateAndThrowFailure(uy2<? super u1h> uy2Var) throws Throwable {
        j jVar;
        xg3<T> xg3Var;
        int iIntValue;
        int i2;
        Throwable th;
        xg3<T> xg3Var2;
        if (uy2Var instanceof j) {
            jVar = (j) uy2Var;
            int i3 = jVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jVar.e = i3 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, uy2Var);
            }
        } else {
            jVar = new j(this, uy2Var);
        }
        Object version = jVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i4 = jVar.e;
        try {
            if (i4 == 0) {
                opd.throwOnFailure(version);
                sw7 coordinator = getCoordinator();
                jVar.a = this;
                jVar.e = 1;
                version = coordinator.getVersion(jVar);
                if (version == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xg3Var = this;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = jVar.b;
                    xg3Var2 = (xg3) jVar.a;
                    try {
                        opd.throwOnFailure(version);
                        return u1h.a;
                    } catch (Throwable th2) {
                        th = th2;
                        xg3Var2.h.tryUpdate(new m8d(th, i2));
                        throw th;
                    }
                }
                xg3Var = (xg3) jVar.a;
                opd.throwOnFailure(version);
            }
            xg3<T>.b bVar = xg3Var.i;
            jVar.a = xg3Var;
            jVar.b = iIntValue;
            jVar.e = 2;
            if (bVar.runIfNeeded(jVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        } catch (Throwable th3) {
            i2 = iIntValue;
            th = th3;
            xg3Var2 = xg3Var;
            xg3Var2.h.tryUpdate(new m8d(th, i2));
            throw th;
        }
        iIntValue = ((Number) version).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object readDataAndUpdateCache(boolean z, uy2<? super zef<T>> uy2Var) {
        k kVar;
        zef<T> zefVar;
        Object obj;
        boolean z2;
        xg3<T> xg3Var;
        zvb zvbVar;
        zef<T> zefVar2;
        if (uy2Var instanceof k) {
            kVar = (k) uy2Var;
            int i2 = kVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.f = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, uy2Var);
            }
        } else {
            kVar = new k(this, uy2Var);
        }
        Object objTryLock = kVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = kVar.f;
        if (i3 == 0) {
            opd.throwOnFailure(objTryLock);
            zef<T> currentState = this.h.getCurrentState();
            if (currentState instanceof yzg) {
                throw new IllegalStateException(n);
            }
            sw7 coordinator = getCoordinator();
            kVar.a = this;
            kVar.b = currentState;
            kVar.c = z;
            kVar.f = 1;
            Object version = coordinator.getVersion(kVar);
            if (version == coroutine_suspended) {
                return coroutine_suspended;
            }
            zefVar = currentState;
            obj = version;
            z2 = z;
            xg3Var = this;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    xg3Var = (xg3) kVar.a;
                    opd.throwOnFailure(objTryLock);
                    zvbVar = (zvb) objTryLock;
                    zefVar2 = (zef) zvbVar.component1();
                    if (((Boolean) zvbVar.component2()).booleanValue()) {
                        xg3Var.h.tryUpdate(zefVar2);
                    }
                    return zefVar2;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xg3Var = (xg3) kVar.a;
                opd.throwOnFailure(objTryLock);
                zvbVar = (zvb) objTryLock;
                zefVar2 = (zef) zvbVar.component1();
                if (((Boolean) zvbVar.component2()).booleanValue()) {
                    xg3Var.h.tryUpdate(zefVar2);
                }
                return zefVar2;
            }
            boolean z3 = kVar.c;
            zef<T> zefVar3 = (zef) kVar.b;
            xg3<T> xg3Var2 = (xg3) kVar.a;
            opd.throwOnFailure(objTryLock);
            z2 = z3;
            xg3Var = xg3Var2;
            zefVar = zefVar3;
            obj = objTryLock;
        }
        int iIntValue = ((Number) obj).intValue();
        boolean z4 = zefVar instanceof te3;
        int version2 = z4 ? zefVar.getVersion() : -1;
        if (z4 && iIntValue == version2) {
            return zefVar;
        }
        if (z2) {
            sw7 coordinator2 = xg3Var.getCoordinator();
            l lVar = new l(xg3Var, null);
            kVar.a = xg3Var;
            kVar.b = null;
            kVar.f = 2;
            objTryLock = coordinator2.lock(lVar, kVar);
            if (objTryLock == coroutine_suspended) {
                return coroutine_suspended;
            }
            zvbVar = (zvb) objTryLock;
            zefVar2 = (zef) zvbVar.component1();
            if (((Boolean) zvbVar.component2()).booleanValue()) {
                xg3Var.h.tryUpdate(zefVar2);
            }
            return zefVar2;
        }
        sw7 coordinator3 = xg3Var.getCoordinator();
        m mVar = new m(xg3Var, version2, null);
        kVar.a = xg3Var;
        kVar.b = null;
        kVar.f = 3;
        objTryLock = coordinator3.tryLock(mVar, kVar);
        if (objTryLock == coroutine_suspended) {
            return coroutine_suspended;
        }
        zvbVar = (zvb) objTryLock;
        zefVar2 = (zef) zvbVar.component1();
        if (((Boolean) zvbVar.component2()).booleanValue()) {
            xg3Var.h.tryUpdate(zefVar2);
        }
        return zefVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readDataFromFileOrDefault(uy2<? super T> uy2Var) {
        return zhf.readData(getStorageConnection$datastore_core_release(), uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x012a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x012b  */
    /* JADX WARN: Code duplicated, block: B:70:0x014b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0154  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, xg3, xg3<T>] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, xg3] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r6v10, types: [xg3] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, xg3] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, xg3] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [xg3] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final Object readDataOrHandleCorruption(boolean z, uy2<? super te3<T>> uy2Var) throws IllegalAccessException, x13, InvocationTargetException {
        n nVar;
        ?? r7;
        gdd.h hVar;
        Object objHandleCorruption;
        x13 x13Var;
        gdd.h hVar2;
        ?? r8;
        gdd.f fVar;
        x13 x13Var2;
        p pVar;
        gdd.f fVar2;
        gdd.h hVar3;
        ?? r2;
        ?? r6;
        int iHashCode;
        Object version;
        boolean z2;
        int i2;
        Object obj;
        ?? r9;
        ?? r10;
        if (uy2Var instanceof n) {
            nVar = (n) uy2Var;
            int i3 = nVar.F;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nVar.F = i3 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, uy2Var);
            }
        } else {
            nVar = new n(this, uy2Var);
        }
        Object obj2 = (T) nVar.m;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        ?? r3 = nVar.F;
        try {
            switch (r3) {
                case 0:
                    opd.throwOnFailure(obj2);
                    try {
                        if (!z) {
                            sw7 coordinator = getCoordinator();
                            nVar.a = this;
                            nVar.e = z;
                            nVar.F = 3;
                            obj2 = (T) coordinator.getVersion(nVar);
                            if (obj2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r2 = this;
                            int iIntValue = ((Number) obj2).intValue();
                            sw7 coordinator2 = r2.getCoordinator();
                            o oVar = new o(r2, iIntValue, null);
                            nVar.a = r2;
                            nVar.e = z;
                            nVar.F = 4;
                            obj2 = (T) coordinator2.tryLock(oVar, nVar);
                            if (obj2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (te3) obj2;
                        }
                        nVar.a = this;
                        nVar.e = z;
                        nVar.F = 1;
                        obj2 = (T) readDataFromFileOrDefault(nVar);
                        if (obj2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r6 = this;
                        if (obj2 != null) {
                            try {
                                iHashCode = obj2.hashCode();
                            } catch (x13 e2) {
                                e = e2;
                                r9 = r6;
                                r7 = r9;
                                hVar = new gdd.h();
                                y13<T> y13Var = r7.b;
                                nVar.a = r7;
                                nVar.b = e;
                                nVar.c = hVar;
                                nVar.d = hVar;
                                nVar.e = z;
                                nVar.F = 5;
                                objHandleCorruption = y13Var.handleCorruption(e, nVar);
                                if (objHandleCorruption == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                x13Var = e;
                                obj2 = (T) objHandleCorruption;
                                hVar2 = hVar;
                                r8 = r7;
                                hVar2.a = (T) obj2;
                                fVar = new gdd.f();
                                try {
                                    pVar = new p(hVar, r8, fVar, null);
                                    nVar.a = x13Var;
                                    nVar.b = hVar;
                                    nVar.c = fVar;
                                    nVar.d = null;
                                    nVar.F = 6;
                                    if (r8.doWithWriteFileLock(z, pVar, nVar) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    fVar2 = fVar;
                                    hVar3 = hVar;
                                    T t2 = hVar3.a;
                                    return new te3(t2, t2 != null ? t2.hashCode() : 0, fVar2.a);
                                } catch (Throwable th) {
                                    th = th;
                                    x13Var2 = x13Var;
                                    rz4.addSuppressed(x13Var2, th);
                                    throw x13Var2;
                                }
                            }
                        } else {
                            iHashCode = 0;
                        }
                        sw7 coordinator3 = r6.getCoordinator();
                        nVar.a = r6;
                        nVar.b = obj2;
                        nVar.e = z;
                        nVar.f = iHashCode;
                        nVar.F = 2;
                        version = coordinator3.getVersion(nVar);
                        if (version == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        int i4 = iHashCode;
                        z2 = z;
                        i2 = i4;
                        obj = obj2;
                        obj2 = (T) version;
                        r10 = r6;
                        return new te3(obj, i2, ((Number) obj2).intValue());
                    } catch (x13 e3) {
                        e = e3;
                        r7 = this;
                        hVar = new gdd.h();
                        y13<T> y13Var2 = r7.b;
                        nVar.a = r7;
                        nVar.b = e;
                        nVar.c = hVar;
                        nVar.d = hVar;
                        nVar.e = z;
                        nVar.F = 5;
                        objHandleCorruption = y13Var2.handleCorruption(e, nVar);
                        if (objHandleCorruption == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        x13Var = e;
                        obj2 = (T) objHandleCorruption;
                        hVar2 = hVar;
                        r8 = r7;
                        hVar2.a = (T) obj2;
                        fVar = new gdd.f();
                        pVar = new p(hVar, r8, fVar, null);
                        nVar.a = x13Var;
                        nVar.b = hVar;
                        nVar.c = fVar;
                        nVar.d = null;
                        nVar.F = 6;
                        if (r8.doWithWriteFileLock(z, pVar, nVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fVar2 = fVar;
                        hVar3 = hVar;
                        T t3 = hVar3.a;
                        return new te3(t3, t3 != null ? t3.hashCode() : 0, fVar2.a);
                    }
                case 1:
                    z = nVar.e;
                    xg3 xg3Var = (xg3) nVar.a;
                    opd.throwOnFailure(obj2);
                    r6 = xg3Var;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    sw7 coordinator4 = r6.getCoordinator();
                    nVar.a = r6;
                    nVar.b = obj2;
                    nVar.e = z;
                    nVar.f = iHashCode;
                    nVar.F = 2;
                    version = coordinator4.getVersion(nVar);
                    if (version == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    int i5 = iHashCode;
                    z2 = z;
                    i2 = i5;
                    obj = obj2;
                    obj2 = (T) version;
                    r10 = r6;
                    return new te3(obj, i2, ((Number) obj2).intValue());
                case 2:
                    i2 = nVar.f;
                    z2 = nVar.e;
                    obj = nVar.b;
                    r10 = (xg3) nVar.a;
                    try {
                        opd.throwOnFailure(obj2);
                        r10 = r10;
                        return new te3(obj, i2, ((Number) obj2).intValue());
                    } catch (x13 e4) {
                        e = e4;
                        z = z2;
                        r9 = r10;
                        r7 = r9;
                        hVar = new gdd.h();
                        y13<T> y13Var3 = r7.b;
                        nVar.a = r7;
                        nVar.b = e;
                        nVar.c = hVar;
                        nVar.d = hVar;
                        nVar.e = z;
                        nVar.F = 5;
                        objHandleCorruption = y13Var3.handleCorruption(e, nVar);
                        if (objHandleCorruption == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        x13Var = e;
                        obj2 = (T) objHandleCorruption;
                        hVar2 = hVar;
                        r8 = r7;
                        hVar2.a = (T) obj2;
                        fVar = new gdd.f();
                        pVar = new p(hVar, r8, fVar, null);
                        nVar.a = x13Var;
                        nVar.b = hVar;
                        nVar.c = fVar;
                        nVar.d = null;
                        nVar.F = 6;
                        if (r8.doWithWriteFileLock(z, pVar, nVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fVar2 = fVar;
                        hVar3 = hVar;
                        T t4 = hVar3.a;
                        return new te3(t4, t4 != null ? t4.hashCode() : 0, fVar2.a);
                    }
                case 3:
                    z = nVar.e;
                    xg3 xg3Var2 = (xg3) nVar.a;
                    opd.throwOnFailure(obj2);
                    r2 = xg3Var2;
                    int iIntValue2 = ((Number) obj2).intValue();
                    sw7 coordinator5 = r2.getCoordinator();
                    o oVar2 = new o(r2, iIntValue2, null);
                    nVar.a = r2;
                    nVar.e = z;
                    nVar.F = 4;
                    obj2 = (T) coordinator5.tryLock(oVar2, nVar);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (te3) obj2;
                case 4:
                    boolean z3 = nVar.e;
                    opd.throwOnFailure(obj2);
                    return (te3) obj2;
                case 5:
                    z = nVar.e;
                    gdd.h hVar4 = (gdd.h) nVar.d;
                    gdd.h hVar5 = (gdd.h) nVar.c;
                    x13Var = (x13) nVar.b;
                    xg3 xg3Var3 = (xg3) nVar.a;
                    opd.throwOnFailure(obj2);
                    hVar2 = hVar4;
                    hVar = hVar5;
                    r8 = xg3Var3;
                    hVar2.a = (T) obj2;
                    fVar = new gdd.f();
                    pVar = new p(hVar, r8, fVar, null);
                    nVar.a = x13Var;
                    nVar.b = hVar;
                    nVar.c = fVar;
                    nVar.d = null;
                    nVar.F = 6;
                    if (r8.doWithWriteFileLock(z, pVar, nVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    fVar2 = fVar;
                    hVar3 = hVar;
                    T t5 = hVar3.a;
                    return new te3(t5, t5 != null ? t5.hashCode() : 0, fVar2.a);
                case 6:
                    fVar2 = (gdd.f) nVar.c;
                    hVar3 = (gdd.h) nVar.b;
                    x13Var2 = (x13) nVar.a;
                    try {
                        opd.throwOnFailure(obj2);
                        T t6 = hVar3.a;
                        return new te3(t6, t6 != null ? t6.hashCode() : 0, fVar2.a);
                    } catch (Throwable th2) {
                        th = th2;
                        rz4.addSuppressed(x13Var2, th);
                        throw x13Var2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (x13 e5) {
            e = e5;
            r7 = r3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readState(boolean z, uy2<? super zef<T>> uy2Var) {
        return mf1.withContext(this.c.getCoroutineContext(), new q(this, z, null), uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object transformAndWrite(wm6<? super T, ? super uy2<? super T>, ? extends Object> wm6Var, y03 y03Var, uy2<? super T> uy2Var) {
        return getCoordinator().lock(new s(this, y03Var, wm6Var, null), uy2Var);
    }

    @Override // defpackage.sg3
    @dza
    public iu5<T> getData() {
        return this.d;
    }

    @dza
    public final yhf<T> getStorageConnection$datastore_core_release() {
        return this.j.getValue();
    }

    @Override // defpackage.sg3
    @k1b
    public Object updateData(@dza wm6<? super T, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        k5h k5hVar = (k5h) uy2Var.getContext().get(k5h.a.C0462a.a);
        if (k5hVar != null) {
            k5hVar.checkNotUpdating(this);
        }
        return mf1.withContext(new k5h(k5hVar, this), new t(this, wm6Var, null), uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object writeData$datastore_core_release(T t2, boolean z, @dza uy2<? super Integer> uy2Var) {
        x xVar;
        gdd.f fVar;
        if (uy2Var instanceof x) {
            xVar = (x) uy2Var;
            int i2 = xVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xVar.d = i2 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, uy2Var);
            }
        } else {
            xVar = new x(this, uy2Var);
        }
        Object obj = xVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = xVar.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.f fVar2 = new gdd.f();
            yhf<T> storageConnection$datastore_core_release = getStorageConnection$datastore_core_release();
            y yVar = new y(fVar2, this, t2, z, null);
            xVar.a = fVar2;
            xVar.d = 1;
            if (storageConnection$datastore_core_release.writeScope(yVar, xVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            fVar = fVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (gdd.f) xVar.a;
            opd.throwOnFailure(obj);
        }
        return fb1.boxInt(fVar.a);
    }

    public /* synthetic */ xg3(xhf xhfVar, List list, y13 y13Var, r13 r13Var, int i2, oo3 oo3Var) {
        this(xhfVar, (i2 & 2) != 0 ? t82.emptyList() : list, (i2 & 4) != 0 ? new ywa() : y13Var, (i2 & 8) != 0 ? s13.CoroutineScope(le.ioDispatcher().plus(pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null))) : r13Var);
    }
}
