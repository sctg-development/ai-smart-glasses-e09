package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTickerChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickerChannels.kt\nkotlinx/coroutines/channels/TickerChannelsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class kag {

    @si3(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 1, 1, 2, 2}, l = {102, 104, 105}, m = "fixedDelayTicker", n = {"channel", "delayMillis", "channel", "delayMillis", "channel", "delayMillis"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
    public static final class a extends xy2 {
        public long a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return kag.fixedDelayTicker(0L, 0L, null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {80, 84, 90, 92}, m = "fixedPeriodTicker", n = {"channel", "delayMillis", "deadline", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs"}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
    public static final class b extends xy2 {
        public long a;
        public long b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return kag.fixedPeriodTicker(0L, 0L, null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3", f = "TickerChannels.kt", i = {}, l = {68, 69}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<yvc<? super u1h>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ lag c;
        public final /* synthetic */ long d;
        public final /* synthetic */ long e;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[lag.values().length];
                try {
                    iArr[lag.FIXED_PERIOD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[lag.FIXED_DELAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(lag lagVar, long j, long j2, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = lagVar;
            this.d = j;
            this.e = j2;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            c cVar = new c(this.c, this.d, this.e, uy2Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super u1h> yvcVar, uy2<? super u1h> uy2Var) {
            return ((c) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                yvc yvcVar = (yvc) this.b;
                int i2 = a.a[this.c.ordinal()];
                if (i2 == 1) {
                    long j = this.d;
                    long j2 = this.e;
                    pfe channel = yvcVar.getChannel();
                    this.a = 1;
                    if (kag.fixedPeriodTicker(j, j2, channel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 2) {
                        throw new ixa();
                    }
                    long j3 = this.d;
                    long j4 = this.e;
                    pfe channel2 = yvcVar.getChannel();
                    this.a = 2;
                    if (kag.fixedDelayTicker(j3, j4, channel2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007d -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object fixedDelayTicker(long r6, long r8, defpackage.pfe<? super defpackage.u1h> r10, defpackage.uy2<? super defpackage.u1h> r11) {
        /*
            boolean r0 = r11 instanceof kag.a
            if (r0 == 0) goto L13
            r0 = r11
            kag$a r0 = (kag.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            kag$a r0 = new kag$a
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.c
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.d
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L53
            if (r2 == r5) goto L48
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            long r6 = r0.a
            java.lang.Object r8 = r0.b
            pfe r8 = (defpackage.pfe) r8
            defpackage.opd.throwOnFailure(r11)
        L34:
            r10 = r8
            goto L63
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            long r6 = r0.a
            java.lang.Object r8 = r0.b
            pfe r8 = (defpackage.pfe) r8
            defpackage.opd.throwOnFailure(r11)
            goto L73
        L48:
            long r6 = r0.a
            java.lang.Object r8 = r0.b
            r10 = r8
            pfe r10 = (defpackage.pfe) r10
            defpackage.opd.throwOnFailure(r11)
            goto L63
        L53:
            defpackage.opd.throwOnFailure(r11)
            r0.b = r10
            r0.a = r6
            r0.d = r5
            java.lang.Object r8 = defpackage.qw3.delay(r8, r0)
            if (r8 != r1) goto L63
            return r1
        L63:
            u1h r8 = defpackage.u1h.a
            r0.b = r10
            r0.a = r6
            r0.d = r4
            java.lang.Object r8 = r10.send(r8, r0)
            if (r8 != r1) goto L72
            return r1
        L72:
            r8 = r10
        L73:
            r0.b = r8
            r0.a = r6
            r0.d = r3
            java.lang.Object r9 = defpackage.qw3.delay(r6, r0)
            if (r9 != r1) goto L34
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kag.fixedDelayTicker(long, long, pfe, uy2):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00fc -> B:31:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0112 -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object fixedPeriodTicker(long r18, long r20, defpackage.pfe<? super defpackage.u1h> r22, defpackage.uy2<? super defpackage.u1h> r23) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kag.fixedPeriodTicker(long, long, pfe, uy2):java.lang.Object");
    }

    @dza
    @ehb
    public static final bad<u1h> ticker(long j, long j2, @dza y03 y03Var, @dza lag lagVar) {
        if (j < 0) {
            throw new IllegalArgumentException(("Expected non-negative delay, but has " + j + " ms").toString());
        }
        if (j2 >= 0) {
            return uvc.produce(ev6.a, g84.getUnconfined().plus(y03Var), 0, new c(lagVar, j, j2, null));
        }
        throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j2 + " ms").toString());
    }

    public static /* synthetic */ bad ticker$default(long j, long j2, y03 y03Var, lag lagVar, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = j;
        }
        if ((i & 4) != 0) {
            y03Var = tr4.a;
        }
        if ((i & 8) != 0) {
            lagVar = lag.FIXED_PERIOD;
        }
        return ticker(j, j2, y03Var, lagVar);
    }
}
