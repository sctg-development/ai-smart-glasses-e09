package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyAnimateScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,309:1\n148#2:310\n148#2:311\n148#2:312\n*S KotlinDebug\n*F\n+ 1 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt\n*L\n36#1:310\n37#1:311\n38#1:312\n*E\n"})
public final class nk8 {
    public static final float a = yf4.m5426constructorimpl(2500);
    public static final float b = yf4.m5426constructorimpl(1500);
    public static final float c = yf4.m5426constructorimpl(50);
    public static final boolean d = false;

    @p9f({"SMAP\nLazyAnimateScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt$animateScrollToItem$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt\n*L\n1#1,309:1\n1#2:310\n42#3,4:311\n42#3,4:315\n*S KotlinDebug\n*F\n+ 1 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt$animateScrollToItem$2\n*L\n166#1:311,4\n269#1:315,4\n*E\n"})
    @si3(c = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", f = "LazyAnimateScroll.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1}, l = {uq9.D1, 272}, m = "invokeSuspend", n = {"$this$scroll", "loop", "anim", "loops", "targetDistancePx", "boundDistancePx", "minDistancePx", "forward", "$this$scroll"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "F$1", "F$2", "I$0", "L$0"})
    public static final class a extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
        public int C;
        public /* synthetic */ Object F;
        public final /* synthetic */ int H;
        public final /* synthetic */ cz3 L;
        public final /* synthetic */ om8 M;
        public final /* synthetic */ int N;
        public final /* synthetic */ int Q;
        public Object a;
        public Object b;
        public Object c;
        public float d;
        public float e;
        public float f;
        public int m;

        /* JADX INFO: renamed from: nk8$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nLazyAnimateScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt$animateScrollToItem$2$3\n+ 2 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt\n*L\n1#1,309:1\n42#2,4:310\n42#2,4:314\n42#2,4:318\n42#2,4:322\n42#2,4:326\n42#2,4:330\n42#2,4:334\n42#2,4:338\n42#2,4:342\n*S KotlinDebug\n*F\n+ 1 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt$animateScrollToItem$2$3\n*L\n187#1:310,4\n193#1:314,4\n196#1:318,4\n204#1:322,4\n209#1:326,4\n220#1:330,4\n232#1:334,4\n245#1:338,4\n256#1:342,4\n*E\n"})
        public static final class C0562a extends ah8 implements gm6<ly<Float, sy>, u1h> {
            public final /* synthetic */ float C;
            public final /* synthetic */ gdd.f F;
            public final /* synthetic */ int H;
            public final /* synthetic */ int L;
            public final /* synthetic */ gdd.h<oy<Float, sy>> M;
            public final /* synthetic */ om8 a;
            public final /* synthetic */ int b;
            public final /* synthetic */ float c;
            public final /* synthetic */ gdd.e d;
            public final /* synthetic */ c9e e;
            public final /* synthetic */ gdd.a f;
            public final /* synthetic */ boolean m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0562a(om8 om8Var, int i, float f, gdd.e eVar, c9e c9eVar, gdd.a aVar, boolean z, float f2, gdd.f fVar, int i2, int i3, gdd.h<oy<Float, sy>> hVar) {
                super(1);
                this.a = om8Var;
                this.b = i;
                this.c = f;
                this.d = eVar;
                this.e = c9eVar;
                this.f = aVar;
                this.m = z;
                this.C = f2;
                this.F = fVar;
                this.H = i2;
                this.L = i3;
                this.M = hVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(ly<Float, sy> lyVar) {
                invoke2(lyVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza ly<Float, sy> lyVar) {
                if (!nk8.isItemVisible(this.a, this.b)) {
                    float fCoerceAtMost = (this.c > 0.0f ? y6d.coerceAtMost(lyVar.getValue().floatValue(), this.c) : y6d.coerceAtLeast(lyVar.getValue().floatValue(), this.c)) - this.d.a;
                    float fScrollBy = this.e.scrollBy(fCoerceAtMost);
                    if (!nk8.isItemVisible(this.a, this.b) && !a.invokeSuspend$isOvershot(this.m, this.a, this.b, this.L)) {
                        if (fCoerceAtMost != fScrollBy) {
                            lyVar.cancelAnimation();
                            this.f.a = false;
                            return;
                        }
                        this.d.a += fCoerceAtMost;
                        if (this.m) {
                            if (lyVar.getValue().floatValue() > this.C) {
                                lyVar.cancelAnimation();
                            }
                        } else if (lyVar.getValue().floatValue() < (-this.C)) {
                            lyVar.cancelAnimation();
                        }
                        if (this.m) {
                            if (this.F.a >= 2) {
                                int lastVisibleItemIndex = this.b - this.a.getLastVisibleItemIndex();
                                int i = this.H;
                                if (lastVisibleItemIndex > i) {
                                    this.a.snapToItem(this.e, this.b - i, 0);
                                }
                            }
                        } else if (this.F.a >= 2) {
                            int firstVisibleItemIndex = this.a.getFirstVisibleItemIndex();
                            int i2 = this.b;
                            int i3 = firstVisibleItemIndex - i2;
                            int i4 = this.H;
                            if (i3 > i4) {
                                this.a.snapToItem(this.e, i2 + i4, 0);
                            }
                        }
                    }
                }
                if (!a.invokeSuspend$isOvershot(this.m, this.a, this.b, this.L)) {
                    if (nk8.isItemVisible(this.a, this.b)) {
                        throw new i38(fq9.roundToInt(this.a.calculateDistanceTo(this.b)), this.M.a);
                    }
                } else {
                    this.a.snapToItem(this.e, this.b, this.L);
                    this.f.a = false;
                    lyVar.cancelAnimation();
                }
            }
        }

        @p9f({"SMAP\nLazyAnimateScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt$animateScrollToItem$2$5\n+ 2 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt\n*L\n1#1,309:1\n42#2,4:310\n42#2,4:314\n*S KotlinDebug\n*F\n+ 1 LazyAnimateScroll.kt\nandroidx/compose/foundation/lazy/layout/LazyAnimateScrollKt$animateScrollToItem$2$5\n*L\n287#1:310,4\n292#1:314,4\n*E\n"})
        public static final class b extends ah8 implements gm6<ly<Float, sy>, u1h> {
            public final /* synthetic */ float a;
            public final /* synthetic */ gdd.e b;
            public final /* synthetic */ c9e c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(float f, gdd.e eVar, c9e c9eVar) {
                super(1);
                this.a = f;
                this.b = eVar;
                this.c = c9eVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(ly<Float, sy> lyVar) {
                invoke2(lyVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza ly<Float, sy> lyVar) {
                float f = this.a;
                float fCoerceAtLeast = 0.0f;
                if (f > 0.0f) {
                    fCoerceAtLeast = y6d.coerceAtMost(lyVar.getValue().floatValue(), this.a);
                } else if (f < 0.0f) {
                    fCoerceAtLeast = y6d.coerceAtLeast(lyVar.getValue().floatValue(), this.a);
                }
                float f2 = fCoerceAtLeast - this.b.a;
                if (f2 != this.c.scrollBy(f2) || fCoerceAtLeast != lyVar.getValue().floatValue()) {
                    lyVar.cancelAnimation();
                }
                this.b.a += f2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, cz3 cz3Var, om8 om8Var, int i2, int i3, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.H = i;
            this.L = cz3Var;
            this.M = om8Var;
            this.N = i2;
            this.Q = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$isOvershot(boolean z, om8 om8Var, int i, int i2) {
            if (z) {
                if (om8Var.getFirstVisibleItemIndex() <= i && (om8Var.getFirstVisibleItemIndex() != i || om8Var.getFirstVisibleItemScrollOffset() <= i2)) {
                    return false;
                }
            } else if (om8Var.getFirstVisibleItemIndex() >= i && (om8Var.getFirstVisibleItemIndex() != i || om8Var.getFirstVisibleItemScrollOffset() >= i2)) {
                return false;
            }
            return true;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.H, this.L, this.M, this.N, this.Q, uy2Var);
            aVar.F = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00ce A[Catch: i38 -> 0x01bb, TryCatch #7 {i38 -> 0x01bb, blocks: (B:28:0x00ca, B:30:0x00ce, B:32:0x00d6, B:44:0x0105, B:48:0x0141, B:52:0x014e), top: B:106:0x00ca }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00fe A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x0100  */
        /* JADX WARN: Code duplicated, block: B:43:0x0103  */
        /* JADX WARN: Code duplicated, block: B:46:0x013e  */
        /* JADX WARN: Code duplicated, block: B:47:0x0140  */
        /* JADX WARN: Code duplicated, block: B:50:0x0149  */
        /* JADX WARN: Code duplicated, block: B:51:0x014c  */
        /* JADX WARN: Code duplicated, block: B:59:0x0199 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:60:0x019a  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v27, types: [T, oy] */
        /* JADX WARN: Type inference failed for: r6v0, types: [T, oy] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x019a -> B:96:0x01a2). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r35) {
            /*
                Method dump skipped, instruction units count: 615
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: nk8.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @k1b
    public static final Object animateScrollToItem(@dza om8 om8Var, int i, int i2, int i3, @dza cz3 cz3Var, @dza uy2<? super u1h> uy2Var) {
        Object objScroll = om8Var.scroll(new a(i, cz3Var, om8Var, i2, i3, null), uy2Var);
        return objScroll == w08.getCOROUTINE_SUSPENDED() ? objScroll : u1h.a;
    }

    private static final void debugLog(dm6<String> dm6Var) {
    }

    public static final boolean isItemVisible(@dza om8 om8Var, int i) {
        return i <= om8Var.getLastVisibleItemIndex() && om8Var.getFirstVisibleItemIndex() <= i;
    }
}
