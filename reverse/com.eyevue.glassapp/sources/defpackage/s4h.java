package defpackage;

import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nUpdatableAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatableAnimationState.kt\nandroidx/compose/foundation/gestures/UpdatableAnimationState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n1#2:171\n*E\n"})
public final class s4h {

    @Deprecated
    public static final float h = 0.01f;

    @dza
    public final vbh<sy> a;
    public long b = Long.MIN_VALUE;

    @dza
    public sy c = i;
    public boolean d;
    public float e;

    @dza
    public static final a f = new a(null);
    public static final int g = 8;

    @dza
    public static final sy i = new sy(0.0f);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final sy getZeroVector() {
            return s4h.i;
        }

        public final boolean isZeroish(float f) {
            return Math.abs(f) < 0.01f;
        }

        private a() {
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.UpdatableAnimationState", f = "UpdatableAnimationState.kt", i = {0, 0, 0, 0, 1, 1}, l = {101, BuiltinOperator.BUCKETIZE}, m = "animateToZero", n = {"this", "beforeFrame", "afterFrame", "durationScale", "this", "afterFrame"}, s = {"L$0", "L$1", "L$2", "F$0", "L$0", "L$1"})
    public static final class b extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public float d;
        public /* synthetic */ Object e;
        public int m;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return s4h.this.animateToZero(null, null, this);
        }
    }

    public static final class c extends ah8 implements gm6<Long, u1h> {
        public final /* synthetic */ float b;
        public final /* synthetic */ gm6<Float, u1h> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(float f, gm6<? super Float, u1h> gm6Var) {
            super(1);
            this.b = f;
            this.c = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        public final void invoke(long j) {
            if (s4h.this.b == Long.MIN_VALUE) {
                s4h.this.b = j;
            }
            sy syVar = new sy(s4h.this.getValue());
            long durationNanos = this.b == 0.0f ? s4h.this.a.getDurationNanos(new sy(s4h.this.getValue()), s4h.f.getZeroVector(), s4h.this.c) : fq9.roundToLong((j - s4h.this.b) / this.b);
            float value = ((sy) s4h.this.a.getValueFromNanos(durationNanos, syVar, s4h.f.getZeroVector(), s4h.this.c)).getValue();
            s4h s4hVar = s4h.this;
            s4hVar.c = (sy) s4hVar.a.getVelocityFromNanos(durationNanos, syVar, s4h.f.getZeroVector(), s4h.this.c);
            s4h.this.b = j;
            float value2 = s4h.this.getValue() - value;
            s4h.this.setValue(value);
            this.c.invoke(Float.valueOf(value2));
        }
    }

    public static final class d extends ah8 implements gm6<Long, u1h> {
        public final /* synthetic */ gm6<Float, u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(gm6<? super Float, u1h> gm6Var) {
            super(1);
            this.b = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        public final void invoke(long j) {
            float value = s4h.this.getValue();
            s4h.this.setValue(0.0f);
            this.b.invoke(Float.valueOf(value));
        }
    }

    public s4h(@dza my<Float> myVar) {
        this.a = myVar.vectorize(ibh.getVectorConverter(ns5.a));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[Catch: all -> 0x00ae, PHI: r0 r2 r13 r14 r15
      0x0082: PHI (r0v9 ??) = (r0v3 ??), (r0v15 ??) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r2v4 s4h$b) = (r2v2 s4h$b), (r2v5 s4h$b) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r13v6 float) = (r13v4 float), (r13v7 float) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r14v7 gm6<? super java.lang.Float, u1h>) = (r14v4 gm6<? super java.lang.Float, u1h>), (r14v8 gm6<? super java.lang.Float, u1h>) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r15v15 s4h) = (r15v9 s4h), (r15v16 s4h) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x00ae, blocks: (B:36:0x00a2, B:31:0x0082, B:33:0x008c), top: B:59:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[Catch: all -> 0x00ae, TryCatch #2 {all -> 0x00ae, blocks: (B:36:0x00a2, B:31:0x0082, B:33:0x008c), top: B:59:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [dm6] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v11, types: [dm6] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0, types: [dm6<u1h>] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [s4h] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [s4h] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x009f -> B:59:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    public final java.lang.Object animateToZero(@defpackage.dza defpackage.gm6<? super java.lang.Float, defpackage.u1h> r13, @defpackage.dza defpackage.dm6<defpackage.u1h> r14, @defpackage.dza defpackage.uy2<? super defpackage.u1h> r15) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4h.animateToZero(gm6, dm6, uy2):java.lang.Object");
    }

    public final float getValue() {
        return this.e;
    }

    public final void setValue(float f2) {
        this.e = f2;
    }
}
