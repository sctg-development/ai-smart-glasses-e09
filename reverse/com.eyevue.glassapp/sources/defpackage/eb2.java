package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eb2 {

    @dza
    public static final gm6<na2, wtg<e92, vy>> a = a.a;

    public static final class a extends ah8 implements gm6<na2, wtg<e92, vy>> {
        public static final a a = new a();

        /* JADX INFO: renamed from: eb2$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nColorVectorConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorVectorConverter.kt\nandroidx/compose/animation/ColorVectorConverterKt$ColorToVector$1$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/Color\n*L\n1#1,58:1\n231#2,13:59\n*S KotlinDebug\n*F\n+ 1 ColorVectorConverter.kt\nandroidx/compose/animation/ColorVectorConverterKt$ColorToVector$1$1\n*L\n35#1:59,13\n*E\n"})
        public static final class C0337a extends ah8 implements gm6<e92, vy> {
            public static final C0337a a = new C0337a();

            public C0337a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ vy invoke(e92 e92Var) {
                return m1656invoke8_81llA(e92Var.m1594unboximpl());
            }

            @dza
            /* JADX INFO: renamed from: invoke-8_81llA, reason: not valid java name */
            public final vy m1656invoke8_81llA(long j) {
                long jM1581convertvNxB06k = e92.m1581convertvNxB06k(j, wa2.a.getOklab());
                return new vy(e92.m1586getAlphaimpl(jM1581convertvNxB06k), e92.m1590getRedimpl(jM1581convertvNxB06k), e92.m1589getGreenimpl(jM1581convertvNxB06k), e92.m1587getBlueimpl(jM1581convertvNxB06k));
            }
        }

        @p9f({"SMAP\nColorVectorConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorVectorConverter.kt\nandroidx/compose/animation/ColorVectorConverterKt$ColorToVector$1$2\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,58:1\n71#2,16:59\n71#2,16:75\n71#2,16:91\n71#2,16:107\n*S KotlinDebug\n*F\n+ 1 ColorVectorConverter.kt\nandroidx/compose/animation/ColorVectorConverterKt$ColorToVector$1$2\n*L\n40#1:59,16\n41#1:75,16\n42#1:91,16\n43#1:107,16\n*E\n"})
        public static final class b extends ah8 implements gm6<vy, e92> {
            public final /* synthetic */ na2 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(na2 na2Var) {
                super(1);
                this.a = na2Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ e92 invoke(vy vyVar) {
                return e92.m1574boximpl(m1657invokevNxB06k(vyVar));
            }

            /* JADX INFO: renamed from: invoke-vNxB06k, reason: not valid java name */
            public final long m1657invokevNxB06k(@dza vy vyVar) {
                float v2 = vyVar.getV2();
                if (v2 < 0.0f) {
                    v2 = 0.0f;
                }
                if (v2 > 1.0f) {
                    v2 = 1.0f;
                }
                float v3 = vyVar.getV3();
                if (v3 < -0.5f) {
                    v3 = -0.5f;
                }
                if (v3 > 0.5f) {
                    v3 = 0.5f;
                }
                float v4 = vyVar.getV4();
                float f = v4 >= -0.5f ? v4 : -0.5f;
                float f2 = f <= 0.5f ? f : 0.5f;
                float v1 = vyVar.getV1();
                float f3 = v1 >= 0.0f ? v1 : 0.0f;
                return e92.m1581convertvNxB06k(p92.Color(v2, v3, f2, f3 <= 1.0f ? f3 : 1.0f, wa2.a.getOklab()), this.a);
            }
        }

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final wtg<e92, vy> invoke(@dza na2 na2Var) {
            return ibh.TwoWayConverter(C0337a.a, new b(na2Var));
        }
    }

    @dza
    public static final gm6<na2, wtg<e92, vy>> getVectorConverter(@dza e92.a aVar) {
        return a;
    }
}
