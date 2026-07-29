package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n9#2:364\n9#2:365\n9#2:369\n9#2:372\n9#2:378\n9#2:379\n9#2:385\n9#2:388\n9#2:389\n9#2:390\n774#3:366\n865#3,2:367\n1863#3,2:370\n1755#3,3:373\n1863#3,2:376\n1863#3,2:380\n774#3:382\n865#3,2:383\n1863#3,2:386\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl\n*L\n115#1:364\n137#1:365\n162#1:369\n186#1:372\n228#1:378\n280#1:379\n292#1:385\n304#1:388\n331#1:389\n343#1:390\n138#1:366\n138#1:367,2\n175#1:370,2\n191#1:373,3\n200#1:376,2\n282#1:380,2\n287#1:382\n287#1:383,2\n295#1:386,2\n*E\n"})
public final class ec1<E> extends te1<E> implements dc1<E> {
    public final int N;

    @dza
    public final ReentrantLock Q;

    @dza
    public List<? extends te1<E>> X;

    @k1b
    public Object Y;

    @dza
    public final HashMap<oce<?>, Object> Z;

    @p9f({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberBuffered\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n*L\n1#1,363:1\n9#2:364\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberBuffered\n*L\n311#1:364\n*E\n"})
    public final class a extends te1<E> {
        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            super(ec1.this.getCapacity(), null, 2, 0 == true ? 1 : 0);
        }

        @Override // defpackage.te1
        /* JADX INFO: renamed from: cancelImpl, reason: merged with bridge method [inline-methods] */
        public boolean cancelImpl$kotlinx_coroutines_core(@k1b Throwable th) {
            ReentrantLock reentrantLock = ec1.this.Q;
            ec1<E> ec1Var = ec1.this;
            reentrantLock.lock();
            try {
                ec1Var.removeSubscriber(this);
                return super.cancelImpl$kotlinx_coroutines_core(th);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final class b extends wq2<E> {
        public b() {
            super(1, pe1.DROP_OLDEST, null, 4, null);
        }

        @Override // defpackage.te1
        /* JADX INFO: renamed from: cancelImpl, reason: merged with bridge method [inline-methods] */
        public boolean cancelImpl$kotlinx_coroutines_core(@k1b Throwable th) {
            ec1.this.removeSubscriber(this);
            return super.cancelImpl$kotlinx_coroutines_core(th);
        }
    }

    @p9f({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$registerSelectForSend$2\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,363:1\n9#2:364\n1#3:365\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$registerSelectForSend$2\n*L\n253#1:364\n*E\n"})
    @si3(c = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", f = "BroadcastChannel.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ ec1<E> b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ oce<?> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ec1<E> ec1Var, Object obj, oce<?> oceVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.b = ec1Var;
            this.c = obj;
            this.d = oceVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new c(this.b, this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to ec1$c for r5v1 'this'  uy2
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                defpackage.opd.throwOnFailure(r6)     // Catch: java.lang.Throwable -> Lf
                goto L3e
            Lf:
                r6 = move-exception
                goto L29
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L19:
                defpackage.opd.throwOnFailure(r6)
                ec1<E> r6 = r5.b     // Catch: java.lang.Throwable -> Lf
                java.lang.Object r1 = r5.c     // Catch: java.lang.Throwable -> Lf
                r5.a = r2     // Catch: java.lang.Throwable -> Lf
                java.lang.Object r6 = r6.send(r1, r5)     // Catch: java.lang.Throwable -> Lf
                if (r6 != r0) goto L3e
                return r0
            L29:
                ec1<E> r0 = r5.b
                boolean r0 = r0.isClosedForSend()
                if (r0 == 0) goto L81
                boolean r0 = r6 instanceof defpackage.o32
                if (r0 != 0) goto L3d
                ec1<E> r0 = r5.b
                java.lang.Throwable r0 = r0.g()
                if (r0 != r6) goto L81
            L3d:
                r2 = 0
            L3e:
                ec1<E> r6 = r5.b
                java.util.concurrent.locks.ReentrantLock r6 = defpackage.ec1.access$getLock$p(r6)
                ec1<E> r0 = r5.b
                oce<?> r1 = r5.d
                r6.lock()
                java.util.HashMap r3 = defpackage.ec1.access$getOnSendInternalResult$p(r0)     // Catch: java.lang.Throwable -> L54
                if (r2 == 0) goto L56
                u1h r2 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L54
                goto L5a
            L54:
                r0 = move-exception
                goto L7d
            L56:
                usf r2 = defpackage.ue1.getCHANNEL_CLOSED()     // Catch: java.lang.Throwable -> L54
            L5a:
                r3.put(r1, r2)     // Catch: java.lang.Throwable -> L54
                java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"
                defpackage.t08.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L54
                r2 = r1
                nce r2 = (defpackage.nce) r2     // Catch: java.lang.Throwable -> L54
                r2 = r1
                nce r2 = (defpackage.nce) r2     // Catch: java.lang.Throwable -> L54
                u1h r3 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L54
                atg r2 = r2.trySelectDetailed(r0, r3)     // Catch: java.lang.Throwable -> L54
                atg r4 = defpackage.atg.REREGISTER     // Catch: java.lang.Throwable -> L54
                if (r2 == r4) goto L79
                java.util.HashMap r0 = defpackage.ec1.access$getOnSendInternalResult$p(r0)     // Catch: java.lang.Throwable -> L54
                r0.remove(r1)     // Catch: java.lang.Throwable -> L54
            L79:
                r6.unlock()
                return r3
            L7d:
                r6.unlock()
                throw r0
            L81:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ec1.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.channels.BroadcastChannelImpl", f = "BroadcastChannel.kt", i = {0, 0}, l = {179}, m = "send", n = {"this", "element"}, s = {"L$0", "L$1"})
    public static final class d extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ ec1<E> e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ec1<E> ec1Var, uy2<? super d> uy2Var) {
            super(uy2Var);
            this.e = ec1Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return this.e.send(null, this);
        }
    }

    public ec1(int i) {
        super(0, null);
        this.N = i;
        if (i >= 1 || i == -1) {
            this.Q = new ReentrantLock();
            this.X = t82.emptyList();
            this.Y = fc1.a;
            this.Z = new HashMap<>();
            return;
        }
        throw new IllegalArgumentException(("BroadcastChannel capacity must be positive or Channel.CONFLATED, but " + i + " was specified").toString());
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    public static /* synthetic */ void getValueOrNull$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void removeSubscriber(bad<? extends E> badVar) {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            List<? extends te1<E>> list = this.X;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((te1) obj) != badVar) {
                    arrayList.add(obj);
                }
            }
            this.X = arrayList;
            u1h u1hVar = u1h.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.te1
    public boolean cancelImpl$kotlinx_coroutines_core(@k1b Throwable th) {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.X.iterator();
            while (it.hasNext()) {
                ((te1) it.next()).cancelImpl$kotlinx_coroutines_core(th);
            }
            this.Y = fc1.a;
            return super.cancelImpl$kotlinx_coroutines_core(th);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.te1, defpackage.pfe
    public boolean close(@k1b Throwable th) {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.X.iterator();
            while (it.hasNext()) {
                ((te1) it.next()).close(th);
            }
            List<? extends te1<E>> list = this.X;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((te1) obj).hasElements$kotlinx_coroutines_core()) {
                    arrayList.add(obj);
                }
            }
            this.X = arrayList;
            return super.close(th);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int getCapacity() {
        return this.N;
    }

    public final E getValue() {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            if (isClosedForSend()) {
                Throwable thF = f();
                if (thF == null) {
                    throw new IllegalStateException("This broadcast channel is closed");
                }
                throw thF;
            }
            if (this.Y == fc1.a) {
                throw new IllegalStateException("No value");
            }
            E e = (E) this.Y;
            reentrantLock.unlock();
            return e;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @k1b
    public final E getValueOrNull() {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            E e = null;
            if (!isClosedForReceive() && this.Y != fc1.a) {
                e = (E) this.Y;
            }
            return e;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.te1, defpackage.pfe
    public boolean isClosedForSend() {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            return super.isClosedForSend();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.dc1
    @dza
    public bad<E> openSubscription() {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            a bVar = this.N == -1 ? new b() : new a();
            if (isClosedForSend() && this.Y == fc1.a) {
                ((te1) bVar).close(f());
                return bVar;
            }
            if (this.Y != fc1.a) {
                ((te1) bVar).mo1088trySendJP2dKIU(getValue());
            }
            this.X = d92.plus((Collection<? extends bad<E>>) this.X, bVar);
            return bVar;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.te1
    public void p(@dza oce<?> oceVar, @k1b Object obj) {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            Object objRemove = this.Z.remove(oceVar);
            if (objRemove != null) {
                oceVar.selectInRegistrationPhase(objRemove);
                reentrantLock.unlock();
            } else {
                u1h u1hVar = u1h.a;
                reentrantLock.unlock();
                of1.launch$default(s13.CoroutineScope(oceVar.getContext()), null, v13.UNDISPATCHED, new c(this, obj, oceVar, null), 1, null);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007d -> B:30:0x0080). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.te1, defpackage.pfe
    @defpackage.k1b
    public java.lang.Object send(E r7, @defpackage.dza defpackage.uy2<? super defpackage.u1h> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ec1.d
            if (r0 == 0) goto L13
            r0 = r8
            ec1$d r0 = (ec1.d) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ec1$d r0 = new ec1$d
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.f
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.c
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r2 = r0.b
            java.lang.Object r4 = r0.a
            ec1 r4 = (defpackage.ec1) r4
            defpackage.opd.throwOnFailure(r8)
            goto L80
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            defpackage.opd.throwOnFailure(r8)
            java.util.concurrent.locks.ReentrantLock r8 = r6.Q
            r8.lock()
            boolean r2 = r6.isClosedForSend()     // Catch: java.lang.Throwable -> L51
            if (r2 != 0) goto L99
            int r2 = r6.N     // Catch: java.lang.Throwable -> L51
            r4 = -1
            if (r2 != r4) goto L53
            r6.Y = r7     // Catch: java.lang.Throwable -> L51
            goto L53
        L51:
            r7 = move-exception
            goto L9e
        L53:
            java.util.List<? extends te1<E>> r2 = r6.X     // Catch: java.lang.Throwable -> L51
            r8.unlock()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r8 = r2.iterator()
            r4 = r6
            r5 = r8
            r8 = r7
            r7 = r5
        L62:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L96
            java.lang.Object r2 = r7.next()
            te1 r2 = (defpackage.te1) r2
            r0.a = r4
            r0.b = r8
            r0.c = r7
            r0.f = r3
            java.lang.Object r2 = r2.sendBroadcast$kotlinx_coroutines_core(r8, r0)
            if (r2 != r1) goto L7d
            return r1
        L7d:
            r5 = r2
            r2 = r8
            r8 = r5
        L80:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L94
            boolean r8 = r4.isClosedForSend()
            if (r8 != 0) goto L8f
            goto L94
        L8f:
            java.lang.Throwable r7 = r4.g()
            throw r7
        L94:
            r8 = r2
            goto L62
        L96:
            u1h r7 = defpackage.u1h.a
            return r7
        L99:
            java.lang.Throwable r7 = r6.g()     // Catch: java.lang.Throwable -> L51
            throw r7     // Catch: java.lang.Throwable -> L51
        L9e:
            r8.unlock()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec1.send(java.lang.Object, uy2):java.lang.Object");
    }

    @Override // defpackage.te1
    @dza
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.Y != fc1.a) {
            str = "CONFLATED_ELEMENT=" + this.Y + "; ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("BROADCAST=<");
        sb.append(super.toString());
        sb.append(">; SUBSCRIBERS=");
        sb.append(d92.joinToString$default(this.X, ";", "<", ">", 0, null, null, 56, null));
        return sb.toString();
    }

    @Override // defpackage.te1, defpackage.pfe
    @dza
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo1088trySendJP2dKIU(E e) {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            if (isClosedForSend()) {
                Object objMo1088trySendJP2dKIU = super.mo1088trySendJP2dKIU(e);
                reentrantLock.unlock();
                return objMo1088trySendJP2dKIU;
            }
            List<? extends te1<E>> list = this.X;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((te1) it.next()).shouldSendSuspend$kotlinx_coroutines_core()) {
                        Object objM4525failurePtdJZtk = ts1.b.m4525failurePtdJZtk();
                        reentrantLock.unlock();
                        return objM4525failurePtdJZtk;
                    }
                }
            }
            if (this.N == -1) {
                this.Y = e;
            }
            Iterator<T> it2 = this.X.iterator();
            while (it2.hasNext()) {
                ((te1) it2.next()).mo1088trySendJP2dKIU(e);
            }
            Object objM4526successJP2dKIU = ts1.b.m4526successJP2dKIU(u1h.a);
            reentrantLock.unlock();
            return objM4526successJP2dKIU;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
