package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class gv6 {

    @dza
    public static final gv6 a = new gv6();

    @dza
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @dza
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final int d = 8;

    @p9f({"SMAP\nGlobalSnapshotManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlobalSnapshotManager.android.kt\nandroidx/compose/ui/platform/GlobalSnapshotManager$ensureStarted$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,59:1\n105#2:60\n82#2,6:61\n106#2,2:67\n92#2:69\n88#2,3:70\n*S KotlinDebug\n*F\n+ 1 GlobalSnapshotManager.android.kt\nandroidx/compose/ui/platform/GlobalSnapshotManager$ensureStarted$1\n*L\n46#1:60\n46#1:61,6\n46#1:67,2\n46#1:69\n46#1:70,3\n*E\n"})
    @si3(c = "androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1", f = "GlobalSnapshotManager.android.kt", i = {0}, l = {67}, m = "invokeSuspend", n = {"$this$consume$iv$iv"}, s = {"L$0"})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public final /* synthetic */ zr1<u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(zr1<u1h> zr1Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.d = zr1Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0037 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0040 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0038, B:19:0x0040, B:14:0x002b, B:20:0x0054, B:13:0x0026), top: B:27:0x0007 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0035 -> B:17:0x0038). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.c
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r5.b
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r3 = r5.a
                bad r3 = (defpackage.bad) r3
                defpackage.opd.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L17
                goto L38
            L17:
                r6 = move-exception
                goto L5b
            L19:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L21:
                defpackage.opd.throwOnFailure(r6)
                zr1<u1h> r3 = r5.d
                ls1 r6 = r3.iterator()     // Catch: java.lang.Throwable -> L17
                r1 = r6
            L2b:
                r5.a = r3     // Catch: java.lang.Throwable -> L17
                r5.b = r1     // Catch: java.lang.Throwable -> L17
                r5.c = r2     // Catch: java.lang.Throwable -> L17
                java.lang.Object r6 = r1.hasNext(r5)     // Catch: java.lang.Throwable -> L17
                if (r6 != r0) goto L38
                return r0
            L38:
                java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L17
                boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L17
                if (r6 == 0) goto L54
                java.lang.Object r6 = r1.next()     // Catch: java.lang.Throwable -> L17
                u1h r6 = (defpackage.u1h) r6     // Catch: java.lang.Throwable -> L17
                java.util.concurrent.atomic.AtomicBoolean r6 = defpackage.gv6.access$getSent$p()     // Catch: java.lang.Throwable -> L17
                r4 = 0
                r6.set(r4)     // Catch: java.lang.Throwable -> L17
                j6f$a r6 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L17
                r6.sendApplyNotifications()     // Catch: java.lang.Throwable -> L17
                goto L2b
            L54:
                u1h r6 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L17
                r0 = 0
                defpackage.ws1.cancelConsumed(r3, r0)
                return r6
            L5b:
                throw r6     // Catch: java.lang.Throwable -> L5c
            L5c:
                r0 = move-exception
                defpackage.ws1.cancelConsumed(r3, r6)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: gv6.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b extends ah8 implements gm6<Object, u1h> {
        public final /* synthetic */ zr1<u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(zr1<u1h> zr1Var) {
            super(1);
            this.a = zr1Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Object obj) {
            if (gv6.c.compareAndSet(false, true)) {
                this.a.mo1088trySendJP2dKIU(u1h.a);
            }
        }
    }

    private gv6() {
    }

    public final void ensureStarted() {
        if (b.compareAndSet(false, true)) {
            zr1 zr1VarChannel$default = ms1.Channel$default(1, null, null, 6, null);
            of1.launch$default(s13.CoroutineScope(vv.N.getMain()), null, null, new a(zr1VarChannel$default, null), 3, null);
            j6f.e.registerGlobalWriteObserver(new b(zr1VarChannel$default));
        }
    }
}
