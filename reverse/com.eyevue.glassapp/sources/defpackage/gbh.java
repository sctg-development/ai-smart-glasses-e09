package defpackage;

import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nVectorCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorCompose.kt\nandroidx/compose/ui/graphics/vector/VectorComposeKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,165:1\n328#2,12:166\n254#2,11:178\n*S KotlinDebug\n*F\n+ 1 VectorCompose.kt\nandroidx/compose/ui/graphics/vector/VectorComposeKt\n*L\n59#1:166,12\n116#1:178,11\n*E\n"})
public final class gbh {

    public static final class a extends ah8 implements dm6<zy6> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final zy6 invoke() {
            return new zy6();
        }
    }

    public static final class a0 extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ float C;
        public final /* synthetic */ int F;
        public final /* synthetic */ int H;
        public final /* synthetic */ float L;
        public final /* synthetic */ float M;
        public final /* synthetic */ float N;
        public final /* synthetic */ float Q;
        public final /* synthetic */ int X;
        public final /* synthetic */ int Y;
        public final /* synthetic */ int Z;
        public final /* synthetic */ List<r2c> a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;
        public final /* synthetic */ qc1 d;
        public final /* synthetic */ float e;
        public final /* synthetic */ qc1 f;
        public final /* synthetic */ float m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a0(List<? extends r2c> list, int i, String str, qc1 qc1Var, float f, qc1 qc1Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, int i4, int i5, int i6) {
            super(2);
            this.a = list;
            this.b = i;
            this.c = str;
            this.d = qc1Var;
            this.e = f;
            this.f = qc1Var2;
            this.m = f2;
            this.C = f3;
            this.F = i2;
            this.H = i3;
            this.L = f4;
            this.M = f5;
            this.N = f6;
            this.Q = f7;
            this.X = i4;
            this.Y = i5;
            this.Z = i6;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            gbh.m1925Path9cdaXJ4(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M, this.N, this.Q, jm2Var, oad.updateChangedFlags(this.X | 1), oad.updateChangedFlags(this.Y), this.Z);
        }
    }

    public static final class b extends ah8 implements wm6<zy6, String, u1h> {
        public static final b a = new b();

        public b() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(zy6 zy6Var, String str) {
            invoke2(zy6Var, str);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza zy6 zy6Var, @dza String str) {
            zy6Var.setName(str);
        }
    }

    public static final class c extends ah8 implements wm6<zy6, Float, u1h> {
        public static final c a = new c();

        public c() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(zy6 zy6Var, Float f) {
            invoke(zy6Var, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza zy6 zy6Var, float f) {
            zy6Var.setRotation(f);
        }
    }

    public static final class d extends ah8 implements wm6<zy6, Float, u1h> {
        public static final d a = new d();

        public d() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(zy6 zy6Var, Float f) {
            invoke(zy6Var, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza zy6 zy6Var, float f) {
            zy6Var.setPivotX(f);
        }
    }

    public static final class e extends ah8 implements wm6<zy6, Float, u1h> {
        public static final e a = new e();

        public e() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(zy6 zy6Var, Float f) {
            invoke(zy6Var, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza zy6 zy6Var, float f) {
            zy6Var.setPivotY(f);
        }
    }

    public static final class f extends ah8 implements wm6<zy6, Float, u1h> {
        public static final f a = new f();

        public f() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(zy6 zy6Var, Float f) {
            invoke(zy6Var, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza zy6 zy6Var, float f) {
            zy6Var.setScaleX(f);
        }
    }

    public static final class g extends ah8 implements wm6<zy6, Float, u1h> {
        public static final g a = new g();

        public g() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(zy6 zy6Var, Float f) {
            invoke(zy6Var, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza zy6 zy6Var, float f) {
            zy6Var.setScaleY(f);
        }
    }

    public static final class h extends ah8 implements wm6<zy6, Float, u1h> {
        public static final h a = new h();

        public h() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(zy6 zy6Var, Float f) {
            invoke(zy6Var, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza zy6 zy6Var, float f) {
            zy6Var.setTranslationX(f);
        }
    }

    public static final class i extends ah8 implements wm6<zy6, Float, u1h> {
        public static final i a = new i();

        public i() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(zy6 zy6Var, Float f) {
            invoke(zy6Var, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza zy6 zy6Var, float f) {
            zy6Var.setTranslationY(f);
        }
    }

    public static final class j extends ah8 implements wm6<zy6, List<? extends r2c>, u1h> {
        public static final j a = new j();

        public j() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(zy6 zy6Var, List<? extends r2c> list) {
            invoke2(zy6Var, list);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza zy6 zy6Var, @dza List<? extends r2c> list) {
            zy6Var.setClipPathData(list);
        }
    }

    public static final class k extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ float C;
        public final /* synthetic */ List<r2c> F;
        public final /* synthetic */ wm6<jm2, Integer, u1h> H;
        public final /* synthetic */ int L;
        public final /* synthetic */ int M;
        public final /* synthetic */ String a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;
        public final /* synthetic */ float f;
        public final /* synthetic */ float m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List<? extends r2c> list, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
            super(2);
            this.a = str;
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f = f5;
            this.m = f6;
            this.C = f7;
            this.F = list;
            this.H = wm6Var;
            this.L = i;
            this.M = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            gbh.Group(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, jm2Var, oad.updateChangedFlags(this.L | 1), this.M);
        }
    }

    public static final class l extends ah8 implements dm6<y1c> {
        public static final l a = new l();

        public l() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final y1c invoke() {
            return new y1c();
        }
    }

    public static final class m extends ah8 implements wm6<y1c, smf, u1h> {
        public static final m a = new m();

        public m() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, smf smfVar) {
            m1926invokeCSYIeUk(y1cVar, smfVar.m4404unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-CSYIeUk, reason: not valid java name */
        public final void m1926invokeCSYIeUk(@dza y1c y1cVar, int i) {
            y1cVar.m5353setStrokeLineCapBeK7IIE(i);
        }
    }

    public static final class n extends ah8 implements wm6<y1c, Float, u1h> {
        public static final n a = new n();

        public n() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, Float f) {
            invoke(y1cVar, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza y1c y1cVar, float f) {
            y1cVar.setStrokeLineMiter(f);
        }
    }

    public static final class o extends ah8 implements wm6<y1c, Float, u1h> {
        public static final o a = new o();

        public o() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, Float f) {
            invoke(y1cVar, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza y1c y1cVar, float f) {
            y1cVar.setTrimPathStart(f);
        }
    }

    public static final class p extends ah8 implements wm6<y1c, Float, u1h> {
        public static final p a = new p();

        public p() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, Float f) {
            invoke(y1cVar, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza y1c y1cVar, float f) {
            y1cVar.setTrimPathEnd(f);
        }
    }

    public static final class q extends ah8 implements wm6<y1c, Float, u1h> {
        public static final q a = new q();

        public q() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, Float f) {
            invoke(y1cVar, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza y1c y1cVar, float f) {
            y1cVar.setTrimPathOffset(f);
        }
    }

    public static final class r extends ah8 implements wm6<y1c, String, u1h> {
        public static final r a = new r();

        public r() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, String str) {
            invoke2(y1cVar, str);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza y1c y1cVar, @dza String str) {
            y1cVar.setName(str);
        }
    }

    public static final class s extends ah8 implements wm6<y1c, List<? extends r2c>, u1h> {
        public static final s a = new s();

        public s() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, List<? extends r2c> list) {
            invoke2(y1cVar, list);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza y1c y1cVar, @dza List<? extends r2c> list) {
            y1cVar.setPathData(list);
        }
    }

    public static final class t extends ah8 implements wm6<y1c, c2c, u1h> {
        public static final t a = new t();

        public t() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, c2c c2cVar) {
            m1927invokepweu1eQ(y1cVar, c2cVar.m979unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-pweu1eQ, reason: not valid java name */
        public final void m1927invokepweu1eQ(@dza y1c y1cVar, int i) {
            y1cVar.m5352setPathFillTypeoQ8Xj4U(i);
        }
    }

    public static final class u extends ah8 implements wm6<y1c, qc1, u1h> {
        public static final u a = new u();

        public u() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, qc1 qc1Var) {
            invoke2(y1cVar, qc1Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza y1c y1cVar, @k1b qc1 qc1Var) {
            y1cVar.setFill(qc1Var);
        }
    }

    public static final class v extends ah8 implements wm6<y1c, Float, u1h> {
        public static final v a = new v();

        public v() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, Float f) {
            invoke(y1cVar, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza y1c y1cVar, float f) {
            y1cVar.setFillAlpha(f);
        }
    }

    public static final class w extends ah8 implements wm6<y1c, qc1, u1h> {
        public static final w a = new w();

        public w() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, qc1 qc1Var) {
            invoke2(y1cVar, qc1Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza y1c y1cVar, @k1b qc1 qc1Var) {
            y1cVar.setStroke(qc1Var);
        }
    }

    public static final class x extends ah8 implements wm6<y1c, Float, u1h> {
        public static final x a = new x();

        public x() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, Float f) {
            invoke(y1cVar, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza y1c y1cVar, float f) {
            y1cVar.setStrokeAlpha(f);
        }
    }

    public static final class y extends ah8 implements wm6<y1c, Float, u1h> {
        public static final y a = new y();

        public y() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, Float f) {
            invoke(y1cVar, f.floatValue());
            return u1h.a;
        }

        public final void invoke(@dza y1c y1cVar, float f) {
            y1cVar.setStrokeLineWidth(f);
        }
    }

    public static final class z extends ah8 implements wm6<y1c, umf, u1h> {
        public static final z a = new z();

        public z() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(y1c y1cVar, umf umfVar) {
            m1928invokekLtJ_vA(y1cVar, umfVar.m4677unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-kLtJ_vA, reason: not valid java name */
        public final void m1928invokekLtJ_vA(@dza y1c y1cVar, int i) {
            y1cVar.m5354setStrokeLineJoinWw9F2mQ(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0118  */
    /* JADX WARN: Code duplicated, block: B:101:0x011b  */
    /* JADX WARN: Code duplicated, block: B:103:0x011f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0125  */
    /* JADX WARN: Code duplicated, block: B:106:0x0128  */
    /* JADX WARN: Code duplicated, block: B:110:0x0134  */
    /* JADX WARN: Code duplicated, block: B:114:0x014e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0158  */
    /* JADX WARN: Code duplicated, block: B:123:0x0171 A[PHI: r2 r3 r4 r5 r7 r8 r9 r13 r15
      0x0171: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:148:0x019f, B:122:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r3v19 float) = (r3v15 float), (r3v21 float) binds: [B:148:0x019f, B:122:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r4v31 int) = (r4v23 int), (r4v32 int) binds: [B:148:0x019f, B:122:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r5v5 float) = (r5v2 float), (r5v6 float) binds: [B:148:0x019f, B:122:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r7v10 float) = (r7v6 float), (r7v11 float) binds: [B:148:0x019f, B:122:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r8v7 float) = (r8v3 float), (r8v2 float) binds: [B:148:0x019f, B:122:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r9v10 float) = (r9v6 float), (r9v11 float) binds: [B:148:0x019f, B:122:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r13v6 float) = (r13v3 float), (r13v2 float) binds: [B:148:0x019f, B:122:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r15v6 float) = (r15v3 float), (r15v2 float) binds: [B:148:0x019f, B:122:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0176  */
    /* JADX WARN: Code duplicated, block: B:126:0x0179  */
    /* JADX WARN: Code duplicated, block: B:129:0x017e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0180  */
    /* JADX WARN: Code duplicated, block: B:132:0x0184  */
    /* JADX WARN: Code duplicated, block: B:134:0x0187  */
    /* JADX WARN: Code duplicated, block: B:137:0x018c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0190  */
    /* JADX WARN: Code duplicated, block: B:142:0x0194  */
    /* JADX WARN: Code duplicated, block: B:143:0x0196  */
    /* JADX WARN: Code duplicated, block: B:146:0x019b  */
    /* JADX WARN: Code duplicated, block: B:149:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01af  */
    /* JADX WARN: Code duplicated, block: B:155:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:162:0x0236  */
    /* JADX WARN: Code duplicated, block: B:166:0x0248  */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    @fbh
    @rk2
    public static final void Group(@k1b String str, float f2, float f3, float f4, float f5, float f6, float f7, float f8, @k1b List<? extends r2c> list, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        int i5;
        float f9;
        int i6;
        int i7;
        float f10;
        int i8;
        int i9;
        float f11;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str2;
        float f12;
        float f13;
        float f14;
        float f15;
        List<? extends r2c> emptyPath;
        a aVar;
        float f16;
        float f17;
        float f18;
        List<? extends r2c> list2;
        float f19;
        float f20;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-213417674);
        int i18 = i3 & 1;
        if (i18 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i19 = i3 & 2;
        if (i19 == 0) {
            if ((i2 & 48) == 0) {
                i4 |= jm2VarStartRestartGroup.changed(f2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    f9 = f3;
                    if (jm2VarStartRestartGroup.changed(f9)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & gu1.l) == 0) {
                        f10 = f4;
                        if (jm2VarStartRestartGroup.changed(f10)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((i2 & CpioConstants.C_ISBLK) == 0) {
                            f11 = f5;
                            if (jm2VarStartRestartGroup.changed(f11)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        i11 = i3 & 32;
                        if (i11 != 0) {
                            i4 |= androidx.profileinstaller.d.c.k;
                        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changed(f6)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i4 |= i12;
                        }
                        i13 = i3 & 64;
                        if (i13 != 0) {
                            i4 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(f7)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        i15 = i3 & 128;
                        if (i15 != 0) {
                            i4 |= RecordingService.f;
                        } else if ((i2 & RecordingService.f) == 0) {
                            if (jm2VarStartRestartGroup.changed(f8)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i4 |= i16;
                        }
                        if ((i2 & 100663296) != 0) {
                            i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                        }
                        if ((i3 & 512) != 0) {
                            i4 |= 805306368;
                        } else if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i4 |= i17;
                        }
                        if ((306783379 & i4) == 306783378 || !jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                if (i18 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i19 != 0) {
                                    f12 = 0.0f;
                                } else {
                                    f12 = f2;
                                }
                                if (i5 != 0) {
                                    f9 = 0.0f;
                                }
                                if (i7 != 0) {
                                    f10 = 0.0f;
                                }
                                if (i9 != 0) {
                                    f11 = 1.0f;
                                }
                                f13 = i11 == 0 ? f6 : 1.0f;
                                if (i13 != 0) {
                                    f14 = 0.0f;
                                } else {
                                    f14 = f7;
                                }
                                f15 = i15 == 0 ? f8 : 0.0f;
                                if ((i3 & 256) != 0) {
                                    emptyPath = nbh.getEmptyPath();
                                    i4 &= -234881025;
                                }
                                jm2VarStartRestartGroup.endDefaults();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                                }
                                aVar = a.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(aVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, str2, b.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f12), c.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f9), d.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f10), e.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f11), f.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f13), g.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f14), h.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f15), i.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, emptyPath, j.a);
                                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f13;
                                f17 = f14;
                                f18 = f10;
                                list2 = emptyPath;
                                float f21 = f9;
                                f19 = f15;
                                f20 = f21;
                            } else {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 256) != 0) {
                                    i4 &= -234881025;
                                }
                                str2 = str;
                                f12 = f2;
                                f13 = f6;
                                f14 = f7;
                                f15 = f8;
                            }
                            emptyPath = list;
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                            }
                            aVar = a.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(aVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl2, str2, b.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f12), c.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f9), d.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f10), e.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f11), f.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f13), g.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f14), h.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f15), i.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl2, emptyPath, j.a);
                            wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f13;
                            f17 = f14;
                            f18 = f10;
                            list2 = emptyPath;
                            float f22 = f9;
                            f19 = f15;
                            f20 = f22;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            str2 = str;
                            f12 = f2;
                            f16 = f6;
                            f17 = f7;
                            list2 = list;
                            f20 = f9;
                            f18 = f10;
                            f19 = f8;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                        }
                    }
                    i4 |= CpioConstants.C_ISBLK;
                    f11 = f5;
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(f6)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 128;
                    if (i15 != 0) {
                        i4 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(f8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i4 |= i16;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                    }
                    if ((i3 & 512) != 0) {
                        i4 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i4 |= i17;
                    }
                    if ((306783379 & i4) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        aVar = a.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(aVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl3 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl3, str2, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f12), c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f9), d.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f10), e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f11), f.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f13), g.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f14), h.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f15), i.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl3, emptyPath, j.a);
                        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f13;
                        f17 = f14;
                        f18 = f10;
                        list2 = emptyPath;
                        float f23 = f9;
                        f19 = f15;
                        f20 = f23;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        aVar = a.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(aVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl4 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl4, str2, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f12), c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f9), d.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f10), e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f11), f.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f13), g.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f14), h.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f15), i.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl4, emptyPath, j.a);
                        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f13;
                        f17 = f14;
                        f18 = f10;
                        list2 = emptyPath;
                        float f24 = f9;
                        f19 = f15;
                        f20 = f24;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                    }
                }
                i4 |= gu1.l;
                f10 = f4;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        f11 = f5;
                        if (jm2VarStartRestartGroup.changed(f11)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(f6)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 128;
                    if (i15 != 0) {
                        i4 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(f8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i4 |= i16;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                    }
                    if ((i3 & 512) != 0) {
                        i4 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i4 |= i17;
                    }
                    if ((306783379 & i4) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        aVar = a.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(aVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl5 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl5, str2, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f12), c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f9), d.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f10), e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f11), f.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f13), g.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f14), h.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f15), i.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl5, emptyPath, j.a);
                        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f13;
                        f17 = f14;
                        f18 = f10;
                        list2 = emptyPath;
                        float f25 = f9;
                        f19 = f15;
                        f20 = f25;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        aVar = a.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(aVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl6 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl6, str2, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f12), c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f9), d.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f10), e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f11), f.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f13), g.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f14), h.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f15), i.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl6, emptyPath, j.a);
                        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f13;
                        f17 = f14;
                        f18 = f10;
                        list2 = emptyPath;
                        float f26 = f9;
                        f19 = f15;
                        f20 = f26;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                f11 = f5;
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 128;
                if (i15 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i4 |= i16;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                }
                if ((i3 & 512) != 0) {
                    i4 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i4 |= i17;
                }
                if ((306783379 & i4) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl7 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl7, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl7, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f27 = f9;
                    f19 = f15;
                    f20 = f27;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl8 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl8, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl8, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f28 = f9;
                    f19 = f15;
                    f20 = f28;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                }
            }
            i4 |= 384;
            f9 = f3;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    f10 = f4;
                    if (jm2VarStartRestartGroup.changed(f10)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        f11 = f5;
                        if (jm2VarStartRestartGroup.changed(f11)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(f6)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 128;
                    if (i15 != 0) {
                        i4 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(f8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i4 |= i16;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                    }
                    if ((i3 & 512) != 0) {
                        i4 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i4 |= i17;
                    }
                    if ((306783379 & i4) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        aVar = a.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(aVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl9 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl9, str2, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f12), c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f9), d.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f10), e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f11), f.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f13), g.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f14), h.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f15), i.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl9, emptyPath, j.a);
                        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f13;
                        f17 = f14;
                        f18 = f10;
                        list2 = emptyPath;
                        float f29 = f9;
                        f19 = f15;
                        f20 = f29;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        aVar = a.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(aVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl10 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl10, str2, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f12), c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f9), d.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f10), e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f11), f.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f13), g.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f14), h.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f15), i.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl10, emptyPath, j.a);
                        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f13;
                        f17 = f14;
                        f18 = f10;
                        list2 = emptyPath;
                        float f210 = f9;
                        f19 = f15;
                        f20 = f210;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                f11 = f5;
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 128;
                if (i15 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i4 |= i16;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                }
                if ((i3 & 512) != 0) {
                    i4 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i4 |= i17;
                }
                if ((306783379 & i4) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f211 = f9;
                    f19 = f15;
                    f20 = f211;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl12 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl12, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl12, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f212 = f9;
                    f19 = f15;
                    f20 = f212;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            f10 = f4;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    f11 = f5;
                    if (jm2VarStartRestartGroup.changed(f11)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 128;
                if (i15 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i4 |= i16;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                }
                if ((i3 & 512) != 0) {
                    i4 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i4 |= i17;
                }
                if ((306783379 & i4) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl13 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl13, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl13, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f213 = f9;
                    f19 = f15;
                    f20 = f213;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl14 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl14, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl14, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f214 = f9;
                    f19 = f15;
                    f20 = f214;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            f11 = f5;
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(f6)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            i15 = i3 & 128;
            if (i15 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(f8)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i4 |= i16;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
            }
            if ((i3 & 512) != 0) {
                i4 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i4 |= i17;
            }
            if ((306783379 & i4) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                aVar = a.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(aVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl15 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl15, str2, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f12), c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f9), d.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f10), e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f11), f.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f13), g.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f14), h.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f15), i.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl15, emptyPath, j.a);
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f13;
                f17 = f14;
                f18 = f10;
                list2 = emptyPath;
                float f215 = f9;
                f19 = f15;
                f20 = f215;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                aVar = a.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(aVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl16 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl16, str2, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f12), c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f9), d.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f10), e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f11), f.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f13), g.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f14), h.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f15), i.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl16, emptyPath, j.a);
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f13;
                f17 = f14;
                f18 = f10;
                list2 = emptyPath;
                float f216 = f9;
                f19 = f15;
                f20 = f216;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
            }
        }
        i4 |= 48;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                f9 = f3;
                if (jm2VarStartRestartGroup.changed(f9)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    f10 = f4;
                    if (jm2VarStartRestartGroup.changed(f10)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        f11 = f5;
                        if (jm2VarStartRestartGroup.changed(f11)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(f6)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 128;
                    if (i15 != 0) {
                        i4 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(f8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i4 |= i16;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                    }
                    if ((i3 & 512) != 0) {
                        i4 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i4 |= i17;
                    }
                    if ((306783379 & i4) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        aVar = a.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(aVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl17 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl17, str2, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f12), c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f9), d.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f10), e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f11), f.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f13), g.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f14), h.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f15), i.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl17, emptyPath, j.a);
                        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f13;
                        f17 = f14;
                        f18 = f10;
                        list2 = emptyPath;
                        float f217 = f9;
                        f19 = f15;
                        f20 = f217;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        } else {
                            if (i18 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i19 != 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = f2;
                            }
                            if (i5 != 0) {
                                f9 = 0.0f;
                            }
                            if (i7 != 0) {
                                f10 = 0.0f;
                            }
                            if (i9 != 0) {
                                f11 = 1.0f;
                            }
                            if (i11 == 0) {
                            }
                            if (i13 != 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i15 == 0) {
                            }
                            if ((i3 & 256) != 0) {
                                emptyPath = nbh.getEmptyPath();
                                i4 &= -234881025;
                            } else {
                                emptyPath = list;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                        }
                        aVar = a.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(aVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl18 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl18, str2, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f12), c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f9), d.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f10), e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f11), f.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f13), g.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f14), h.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f15), i.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl18, emptyPath, j.a);
                        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f13;
                        f17 = f14;
                        f18 = f10;
                        list2 = emptyPath;
                        float f218 = f9;
                        f19 = f15;
                        f20 = f218;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                f11 = f5;
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 128;
                if (i15 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i4 |= i16;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                }
                if ((i3 & 512) != 0) {
                    i4 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i4 |= i17;
                }
                if ((306783379 & i4) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl19 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl19, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl19, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f219 = f9;
                    f19 = f15;
                    f20 = f219;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl110, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl110, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f2110 = f9;
                    f19 = f15;
                    f20 = f2110;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            f10 = f4;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    f11 = f5;
                    if (jm2VarStartRestartGroup.changed(f11)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 128;
                if (i15 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i4 |= i16;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                }
                if ((i3 & 512) != 0) {
                    i4 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i4 |= i17;
                }
                if ((306783379 & i4) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f2111 = f9;
                    f19 = f15;
                    f20 = f2111;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl112, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl112, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f2112 = f9;
                    f19 = f15;
                    f20 = f2112;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            f11 = f5;
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(f6)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            i15 = i3 & 128;
            if (i15 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(f8)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i4 |= i16;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
            }
            if ((i3 & 512) != 0) {
                i4 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i4 |= i17;
            }
            if ((306783379 & i4) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                aVar = a.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(aVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl113, str2, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f12), c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f9), d.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f10), e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f11), f.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f13), g.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f14), h.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f15), i.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl113, emptyPath, j.a);
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f13;
                f17 = f14;
                f18 = f10;
                list2 = emptyPath;
                float f2113 = f9;
                f19 = f15;
                f20 = f2113;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                aVar = a.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(aVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl114, str2, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f12), c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f9), d.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f10), e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f11), f.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f13), g.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f14), h.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f15), i.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl114, emptyPath, j.a);
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f13;
                f17 = f14;
                f18 = f10;
                list2 = emptyPath;
                float f2114 = f9;
                f19 = f15;
                f20 = f2114;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
            }
        }
        i4 |= 384;
        f9 = f3;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & gu1.l) == 0) {
                f10 = f4;
                if (jm2VarStartRestartGroup.changed(f10)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    f11 = f5;
                    if (jm2VarStartRestartGroup.changed(f11)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 128;
                if (i15 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i4 |= i16;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
                }
                if ((i3 & 512) != 0) {
                    i4 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i4 |= i17;
                }
                if ((306783379 & i4) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl115, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl115, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f2115 = f9;
                    f19 = f15;
                    f20 = f2115;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    } else {
                        if (i18 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i19 != 0) {
                            f12 = 0.0f;
                        } else {
                            f12 = f2;
                        }
                        if (i5 != 0) {
                            f9 = 0.0f;
                        }
                        if (i7 != 0) {
                            f10 = 0.0f;
                        }
                        if (i9 != 0) {
                            f11 = 1.0f;
                        }
                        if (i11 == 0) {
                        }
                        if (i13 != 0) {
                            f14 = 0.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i15 == 0) {
                        }
                        if ((i3 & 256) != 0) {
                            emptyPath = nbh.getEmptyPath();
                            i4 &= -234881025;
                        } else {
                            emptyPath = list;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                    }
                    aVar = a.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(aVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl116, str2, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f12), c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f9), d.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f10), e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f11), f.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f13), g.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f14), h.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f15), i.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl116, emptyPath, j.a);
                    wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f13;
                    f17 = f14;
                    f18 = f10;
                    list2 = emptyPath;
                    float f2116 = f9;
                    f19 = f15;
                    f20 = f2116;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            f11 = f5;
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(f6)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            i15 = i3 & 128;
            if (i15 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(f8)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i4 |= i16;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
            }
            if ((i3 & 512) != 0) {
                i4 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i4 |= i17;
            }
            if ((306783379 & i4) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                aVar = a.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(aVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl117, str2, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f12), c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f9), d.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f10), e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f11), f.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f13), g.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f14), h.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f15), i.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl117, emptyPath, j.a);
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f13;
                f17 = f14;
                f18 = f10;
                list2 = emptyPath;
                float f2117 = f9;
                f19 = f15;
                f20 = f2117;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                aVar = a.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(aVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl118, str2, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f12), c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f9), d.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f10), e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f11), f.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f13), g.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f14), h.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f15), i.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl118, emptyPath, j.a);
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f13;
                f17 = f14;
                f18 = f10;
                list2 = emptyPath;
                float f2118 = f9;
                f19 = f15;
                f20 = f2118;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        f10 = f4;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                f11 = f5;
                if (jm2VarStartRestartGroup.changed(f11)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(f6)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            i15 = i3 & 128;
            if (i15 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(f8)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i4 |= i16;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
            }
            if ((i3 & 512) != 0) {
                i4 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i4 |= i17;
            }
            if ((306783379 & i4) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                aVar = a.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(aVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl119, str2, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f12), c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f9), d.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f10), e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f11), f.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f13), g.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f14), h.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f15), i.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl119, emptyPath, j.a);
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f13;
                f17 = f14;
                f18 = f10;
                list2 = emptyPath;
                float f2119 = f9;
                f19 = f15;
                f20 = f2119;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                } else {
                    if (i18 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i19 != 0) {
                        f12 = 0.0f;
                    } else {
                        f12 = f2;
                    }
                    if (i5 != 0) {
                        f9 = 0.0f;
                    }
                    if (i7 != 0) {
                        f10 = 0.0f;
                    }
                    if (i9 != 0) {
                        f11 = 1.0f;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f14 = 0.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i15 == 0) {
                    }
                    if ((i3 & 256) != 0) {
                        emptyPath = nbh.getEmptyPath();
                        i4 &= -234881025;
                    } else {
                        emptyPath = list;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                }
                aVar = a.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(aVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1110, str2, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f12), c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f9), d.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f10), e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f11), f.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f13), g.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f14), h.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f15), i.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1110, emptyPath, j.a);
                wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f13;
                f17 = f14;
                f18 = f10;
                list2 = emptyPath;
                float f21110 = f9;
                f19 = f15;
                f20 = f21110;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        f11 = f5;
        i11 = i3 & 32;
        if (i11 != 0) {
            i4 |= androidx.profileinstaller.d.c.k;
        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changed(f6)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i4 |= i12;
        }
        i13 = i3 & 64;
        if (i13 != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changed(f7)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i4 |= i14;
        }
        i15 = i3 & 128;
        if (i15 != 0) {
            i4 |= RecordingService.f;
        } else if ((i2 & RecordingService.f) == 0) {
            if (jm2VarStartRestartGroup.changed(f8)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i4 |= i16;
        }
        if ((i2 & 100663296) != 0) {
            i4 |= ((i3 & 256) == 0 || !jm2VarStartRestartGroup.changedInstance(list)) ? 33554432 : 67108864;
        }
        if ((i3 & 512) != 0) {
            i4 |= 805306368;
        } else if ((i2 & 805306368) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                i17 = 536870912;
            } else {
                i17 = 268435456;
            }
            i4 |= i17;
        }
        if ((306783379 & i4) == 306783378) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i18 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i19 != 0) {
                    f12 = 0.0f;
                } else {
                    f12 = f2;
                }
                if (i5 != 0) {
                    f9 = 0.0f;
                }
                if (i7 != 0) {
                    f10 = 0.0f;
                }
                if (i9 != 0) {
                    f11 = 1.0f;
                }
                if (i11 == 0) {
                }
                if (i13 != 0) {
                    f14 = 0.0f;
                } else {
                    f14 = f7;
                }
                if (i15 == 0) {
                }
                if ((i3 & 256) != 0) {
                    emptyPath = nbh.getEmptyPath();
                    i4 &= -234881025;
                } else {
                    emptyPath = list;
                }
            } else {
                if (i18 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i19 != 0) {
                    f12 = 0.0f;
                } else {
                    f12 = f2;
                }
                if (i5 != 0) {
                    f9 = 0.0f;
                }
                if (i7 != 0) {
                    f10 = 0.0f;
                }
                if (i9 != 0) {
                    f11 = 1.0f;
                }
                if (i11 == 0) {
                }
                if (i13 != 0) {
                    f14 = 0.0f;
                } else {
                    f14 = f7;
                }
                if (i15 == 0) {
                }
                if ((i3 & 256) != 0) {
                    emptyPath = nbh.getEmptyPath();
                    i4 &= -234881025;
                } else {
                    emptyPath = list;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
            }
            aVar = a.a;
            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(aVar);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl1111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, str2, b.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f12), c.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f9), d.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f10), e.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f11), f.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f13), g.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f14), h.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f15), i.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, emptyPath, j.a);
            wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            f16 = f13;
            f17 = f14;
            f18 = f10;
            list2 = emptyPath;
            float f21111 = f9;
            f19 = f15;
            f20 = f21111;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i18 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i19 != 0) {
                    f12 = 0.0f;
                } else {
                    f12 = f2;
                }
                if (i5 != 0) {
                    f9 = 0.0f;
                }
                if (i7 != 0) {
                    f10 = 0.0f;
                }
                if (i9 != 0) {
                    f11 = 1.0f;
                }
                if (i11 == 0) {
                }
                if (i13 != 0) {
                    f14 = 0.0f;
                } else {
                    f14 = f7;
                }
                if (i15 == 0) {
                }
                if ((i3 & 256) != 0) {
                    emptyPath = nbh.getEmptyPath();
                    i4 &= -234881025;
                } else {
                    emptyPath = list;
                }
            } else {
                if (i18 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i19 != 0) {
                    f12 = 0.0f;
                } else {
                    f12 = f2;
                }
                if (i5 != 0) {
                    f9 = 0.0f;
                }
                if (i7 != 0) {
                    f10 = 0.0f;
                }
                if (i9 != 0) {
                    f11 = 1.0f;
                }
                if (i11 == 0) {
                }
                if (i13 != 0) {
                    f14 = 0.0f;
                } else {
                    f14 = f7;
                }
                if (i15 == 0) {
                }
                if ((i3 & 256) != 0) {
                    emptyPath = nbh.getEmptyPath();
                    i4 &= -234881025;
                } else {
                    emptyPath = list;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-213417674, i4, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
            }
            aVar = a.a;
            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(aVar);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl1112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, str2, b.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f12), c.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f9), d.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f10), e.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f11), f.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f13), g.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f14), h.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f15), i.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, emptyPath, j.a);
            wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 27) & 14));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            f16 = f13;
            f17 = f14;
            f18 = f10;
            list2 = emptyPath;
            float f21112 = f9;
            f19 = f15;
            f20 = f21112;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new k(str2, f12, f20, f18, f11, f16, f17, f19, list2, wm6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0124  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0135  */
    /* JADX WARN: Code duplicated, block: B:110:0x013a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0140  */
    /* JADX WARN: Code duplicated, block: B:114:0x0146  */
    /* JADX WARN: Code duplicated, block: B:115:0x0149  */
    /* JADX WARN: Code duplicated, block: B:117:0x014e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0154  */
    /* JADX WARN: Code duplicated, block: B:122:0x0159  */
    /* JADX WARN: Code duplicated, block: B:124:0x015f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0165  */
    /* JADX WARN: Code duplicated, block: B:127:0x0168  */
    /* JADX WARN: Code duplicated, block: B:131:0x0171  */
    /* JADX WARN: Code duplicated, block: B:133:0x0176  */
    /* JADX WARN: Code duplicated, block: B:135:0x017a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0182  */
    /* JADX WARN: Code duplicated, block: B:138:0x0185  */
    /* JADX WARN: Code duplicated, block: B:142:0x018d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0192  */
    /* JADX WARN: Code duplicated, block: B:146:0x0196  */
    /* JADX WARN: Code duplicated, block: B:148:0x019e  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x01da  */
    /* JADX WARN: Code duplicated, block: B:160:0x01df  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:165:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:166:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:169:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:171:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:172:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:174:0x0200  */
    /* JADX WARN: Code duplicated, block: B:175:0x0203  */
    /* JADX WARN: Code duplicated, block: B:178:0x0209  */
    /* JADX WARN: Code duplicated, block: B:179:0x020c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0210  */
    /* JADX WARN: Code duplicated, block: B:182:0x0215  */
    /* JADX WARN: Code duplicated, block: B:184:0x0219  */
    /* JADX WARN: Code duplicated, block: B:185:0x021e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0222  */
    /* JADX WARN: Code duplicated, block: B:188:0x0225  */
    /* JADX WARN: Code duplicated, block: B:190:0x0229  */
    /* JADX WARN: Code duplicated, block: B:191:0x022c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0230  */
    /* JADX WARN: Code duplicated, block: B:194:0x0233  */
    /* JADX WARN: Code duplicated, block: B:197:0x0238  */
    /* JADX WARN: Code duplicated, block: B:200:0x0240  */
    /* JADX WARN: Code duplicated, block: B:203:0x0252  */
    /* JADX WARN: Code duplicated, block: B:206:0x025e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0262  */
    /* JADX WARN: Code duplicated, block: B:210:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:214:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0106  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    @fbh
    @rk2
    /* JADX INFO: renamed from: Path-9cdaXJ4, reason: not valid java name */
    public static final void m1925Path9cdaXJ4(@dza List<? extends r2c> list, int i2, @k1b String str, @k1b qc1 qc1Var, float f2, @k1b qc1 qc1Var2, float f3, float f4, int i3, int i4, float f5, float f6, float f7, float f8, @k1b jm2 jm2Var, int i5, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int defaultFillType;
        String str2;
        qc1 qc1Var3;
        float f9;
        qc1 qc1Var4;
        float f10;
        float f11;
        int defaultStrokeLineCap;
        int defaultStrokeLineJoin;
        float f12;
        float f13;
        float f14;
        float f15;
        l lVar;
        float f16;
        String str3;
        float f17;
        float f18;
        int i34;
        float f19;
        qc1 qc1Var5;
        float f20;
        float f21;
        int i35;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1478270750);
        if ((i7 & 1) != 0) {
            i8 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i8 = (jm2VarStartRestartGroup.changedInstance(list) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        int i36 = i7 & 2;
        if (i36 == 0) {
            if ((i5 & 48) == 0) {
                i8 |= jm2VarStartRestartGroup.changed(i2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i5 & 384) == 0) {
                    if (jm2VarStartRestartGroup.changed(str)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i5 & gu1.l) == 0) {
                        if (jm2VarStartRestartGroup.changed(qc1Var)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i5 & CpioConstants.C_ISBLK) == 0) {
                            if (jm2VarStartRestartGroup.changed(f2)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        i15 = i7 & 32;
                        if (i15 != 0) {
                            i8 |= androidx.profileinstaller.d.c.k;
                        } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                        i17 = i7 & 64;
                        if (i17 != 0) {
                            i8 |= 1572864;
                        } else if ((i5 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(f3)) {
                                i18 = 1048576;
                            } else {
                                i18 = 524288;
                            }
                            i8 |= i18;
                        }
                        i19 = i7 & 128;
                        if (i19 != 0) {
                            i8 |= RecordingService.f;
                        } else if ((i5 & RecordingService.f) == 0) {
                            if (jm2VarStartRestartGroup.changed(f4)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i8 |= i20;
                        }
                        i21 = i7 & 256;
                        if (i21 != 0) {
                            i8 |= 100663296;
                        } else if ((i5 & 100663296) == 0) {
                            if (jm2VarStartRestartGroup.changed(i3)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i8 |= i22;
                        }
                        i23 = i7 & 512;
                        if (i23 != 0) {
                            i8 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changed(i4)) {
                                i24 = 536870912;
                            } else {
                                i24 = 268435456;
                            }
                            i8 |= i24;
                        }
                        i25 = i7 & 1024;
                        if (i25 != 0) {
                            i26 = i6 | 6;
                        } else if ((i6 & 6) == 0) {
                            if (jm2VarStartRestartGroup.changed(f5)) {
                                i27 = 4;
                            } else {
                                i27 = 2;
                            }
                            i26 = i6 | i27;
                        } else {
                            i26 = i6;
                        }
                        i28 = i7 & 2048;
                        if (i28 != 0) {
                            i26 |= 48;
                        } else if ((i6 & 48) == 0) {
                            if (jm2VarStartRestartGroup.changed(f6)) {
                                i29 = 32;
                            } else {
                                i29 = 16;
                            }
                            i26 |= i29;
                        }
                        i30 = i26;
                        i31 = i7 & 4096;
                        if (i31 != 0) {
                            if ((i6 & 384) == 0) {
                                if (jm2VarStartRestartGroup.changed(f7)) {
                                    i32 = 256;
                                } else {
                                    i32 = 128;
                                }
                                i30 |= i32;
                            }
                            i33 = i7 & 8192;
                            if (i33 != 0) {
                                if ((i6 & gu1.l) == 0) {
                                    i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                                }
                                if ((i8 & 306783379) != 306783378 && (i30 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
                                    jm2VarStartRestartGroup.skipToGroupEnd();
                                    defaultFillType = i2;
                                    str3 = str;
                                    qc1Var5 = qc1Var;
                                    f18 = f2;
                                    qc1Var4 = qc1Var2;
                                    f20 = f3;
                                    f17 = f4;
                                    i35 = i3;
                                    i34 = i4;
                                    f16 = f5;
                                    f19 = f6;
                                    f21 = f7;
                                    f15 = f8;
                                } else {
                                    if (i36 != 0) {
                                        defaultFillType = nbh.getDefaultFillType();
                                    } else {
                                        defaultFillType = i2;
                                    }
                                    if (i9 != 0) {
                                        str2 = "";
                                    } else {
                                        str2 = str;
                                    }
                                    if (i11 != 0) {
                                        qc1Var3 = null;
                                    } else {
                                        qc1Var3 = qc1Var;
                                    }
                                    if (i13 != 0) {
                                        f9 = 1.0f;
                                    } else {
                                        f9 = f2;
                                    }
                                    if (i15 != 0) {
                                        qc1Var4 = null;
                                    } else {
                                        qc1Var4 = qc1Var2;
                                    }
                                    if (i17 != 0) {
                                        f10 = 1.0f;
                                    } else {
                                        f10 = f3;
                                    }
                                    if (i19 != 0) {
                                        f11 = 0.0f;
                                    } else {
                                        f11 = f4;
                                    }
                                    if (i21 != 0) {
                                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                    } else {
                                        defaultStrokeLineCap = i3;
                                    }
                                    if (i23 != 0) {
                                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                    } else {
                                        defaultStrokeLineJoin = i4;
                                    }
                                    if (i25 != 0) {
                                        f12 = 4.0f;
                                    } else {
                                        f12 = f5;
                                    }
                                    if (i28 != 0) {
                                        f13 = 0.0f;
                                    } else {
                                        f13 = f6;
                                    }
                                    if (i31 != 0) {
                                        f14 = 1.0f;
                                    } else {
                                        f14 = f7;
                                    }
                                    f15 = i33 == 0 ? f8 : 0.0f;
                                    if (qm2.isTraceInProgress()) {
                                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                    }
                                    lVar = l.a;
                                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                        nl2.invalidApplier();
                                    }
                                    jm2VarStartRestartGroup.startNode();
                                    if (jm2VarStartRestartGroup.getInserting()) {
                                        jm2VarStartRestartGroup.createNode(lVar);
                                    } else {
                                        jm2VarStartRestartGroup.useNode();
                                    }
                                    jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, str2, r.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, list, s.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, c2c.m973boximpl(defaultFillType), t.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, qc1Var3, u.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f9), v.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, qc1Var4, w.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f10), x.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f11), y.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f12), n.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f13), o.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f14), p.a);
                                    j5h.m2427setimpl(jm2VarM2420constructorimpl, Float.valueOf(f15), q.a);
                                    jm2VarStartRestartGroup.endNode();
                                    if (qm2.isTraceInProgress()) {
                                        qm2.traceEventEnd();
                                    }
                                    f16 = f12;
                                    str3 = str2;
                                    f17 = f11;
                                    f18 = f9;
                                    i34 = defaultStrokeLineJoin;
                                    f19 = f13;
                                    qc1Var5 = qc1Var3;
                                    f20 = f10;
                                    f21 = f14;
                                    i35 = defaultStrokeLineCap;
                                }
                                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                                if (i8eVarEndRestartGroup != null) {
                                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                                }
                            }
                            i30 |= gu1.l;
                            if ((i8 & 306783379) != 306783378) {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            } else {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl3 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl3, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            }
                            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                            }
                        }
                        i30 |= 384;
                        i33 = i7 & 8192;
                        if (i33 != 0) {
                            if ((i6 & gu1.l) == 0) {
                                i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                            }
                            if ((i8 & 306783379) != 306783378) {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl4 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl4, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            } else {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl5 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl5, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            }
                            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                            }
                        }
                        i30 |= gu1.l;
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl6 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl7 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i8 |= CpioConstants.C_ISBLK;
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        i8 |= androidx.profileinstaller.d.c.k;
                    } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 64;
                    if (i17 != 0) {
                        i8 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i8 |= i18;
                    }
                    i19 = i7 & 128;
                    if (i19 != 0) {
                        i8 |= RecordingService.f;
                    } else if ((i5 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(f4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    i21 = i7 & 256;
                    if (i21 != 0) {
                        i8 |= 100663296;
                    } else if ((i5 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i8 |= i22;
                    }
                    i23 = i7 & 512;
                    if (i23 != 0) {
                        i8 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(i4)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i8 |= i24;
                    }
                    i25 = i7 & 1024;
                    if (i25 != 0) {
                        i26 = i6 | 6;
                    } else if ((i6 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changed(f5)) {
                            i27 = 4;
                        } else {
                            i27 = 2;
                        }
                        i26 = i6 | i27;
                    } else {
                        i26 = i6;
                    }
                    i28 = i7 & 2048;
                    if (i28 != 0) {
                        i26 |= 48;
                    } else if ((i6 & 48) == 0) {
                        if (jm2VarStartRestartGroup.changed(f6)) {
                            i29 = 32;
                        } else {
                            i29 = 16;
                        }
                        i26 |= i29;
                    }
                    i30 = i26;
                    i31 = i7 & 4096;
                    if (i31 != 0) {
                        if ((i6 & 384) == 0) {
                            if (jm2VarStartRestartGroup.changed(f7)) {
                                i32 = 256;
                            } else {
                                i32 = 128;
                            }
                            i30 |= i32;
                        }
                        i33 = i7 & 8192;
                        if (i33 != 0) {
                            if ((i6 & gu1.l) == 0) {
                                i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                            }
                            if ((i8 & 306783379) != 306783378) {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl8 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl8, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            } else {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl9 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl9, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            }
                            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                            }
                        }
                        i30 |= gu1.l;
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl10 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl11 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= 384;
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl12 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl12, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl13 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl13, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl14 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl15 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl15, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i8 |= gu1.l;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i5 & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        i8 |= androidx.profileinstaller.d.c.k;
                    } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 64;
                    if (i17 != 0) {
                        i8 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i8 |= i18;
                    }
                    i19 = i7 & 128;
                    if (i19 != 0) {
                        i8 |= RecordingService.f;
                    } else if ((i5 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(f4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    i21 = i7 & 256;
                    if (i21 != 0) {
                        i8 |= 100663296;
                    } else if ((i5 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i8 |= i22;
                    }
                    i23 = i7 & 512;
                    if (i23 != 0) {
                        i8 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(i4)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i8 |= i24;
                    }
                    i25 = i7 & 1024;
                    if (i25 != 0) {
                        i26 = i6 | 6;
                    } else if ((i6 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changed(f5)) {
                            i27 = 4;
                        } else {
                            i27 = 2;
                        }
                        i26 = i6 | i27;
                    } else {
                        i26 = i6;
                    }
                    i28 = i7 & 2048;
                    if (i28 != 0) {
                        i26 |= 48;
                    } else if ((i6 & 48) == 0) {
                        if (jm2VarStartRestartGroup.changed(f6)) {
                            i29 = 32;
                        } else {
                            i29 = 16;
                        }
                        i26 |= i29;
                    }
                    i30 = i26;
                    i31 = i7 & 4096;
                    if (i31 != 0) {
                        if ((i6 & 384) == 0) {
                            if (jm2VarStartRestartGroup.changed(f7)) {
                                i32 = 256;
                            } else {
                                i32 = 128;
                            }
                            i30 |= i32;
                        }
                        i33 = i7 & 8192;
                        if (i33 != 0) {
                            if ((i6 & gu1.l) == 0) {
                                i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                            }
                            if ((i8 & 306783379) != 306783378) {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl16 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl16, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            } else {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl17 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl17, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            }
                            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                            }
                        }
                        i30 |= gu1.l;
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl18 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl19 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl19, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= 384;
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl110, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i8 |= CpioConstants.C_ISBLK;
                i15 = i7 & 32;
                if (i15 != 0) {
                    i8 |= androidx.profileinstaller.d.c.k;
                } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 64;
                if (i17 != 0) {
                    i8 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
                i19 = i7 & 128;
                if (i19 != 0) {
                    i8 |= RecordingService.f;
                } else if ((i5 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                i21 = i7 & 256;
                if (i21 != 0) {
                    i8 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i8 |= i22;
                }
                i23 = i7 & 512;
                if (i23 != 0) {
                    i8 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(i4)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i8 |= i24;
                }
                i25 = i7 & 1024;
                if (i25 != 0) {
                    i26 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changed(f5)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i6 | i27;
                } else {
                    i26 = i6;
                }
                i28 = i7 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i6 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i7 & 4096;
                if (i31 != 0) {
                    if ((i6 & 384) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl114, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl115, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl117, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= 384;
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl118, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl119, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i8 |= 384;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i5 & gu1.l) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i5 & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        i8 |= androidx.profileinstaller.d.c.k;
                    } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 64;
                    if (i17 != 0) {
                        i8 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i8 |= i18;
                    }
                    i19 = i7 & 128;
                    if (i19 != 0) {
                        i8 |= RecordingService.f;
                    } else if ((i5 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(f4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    i21 = i7 & 256;
                    if (i21 != 0) {
                        i8 |= 100663296;
                    } else if ((i5 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i8 |= i22;
                    }
                    i23 = i7 & 512;
                    if (i23 != 0) {
                        i8 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(i4)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i8 |= i24;
                    }
                    i25 = i7 & 1024;
                    if (i25 != 0) {
                        i26 = i6 | 6;
                    } else if ((i6 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changed(f5)) {
                            i27 = 4;
                        } else {
                            i27 = 2;
                        }
                        i26 = i6 | i27;
                    } else {
                        i26 = i6;
                    }
                    i28 = i7 & 2048;
                    if (i28 != 0) {
                        i26 |= 48;
                    } else if ((i6 & 48) == 0) {
                        if (jm2VarStartRestartGroup.changed(f6)) {
                            i29 = 32;
                        } else {
                            i29 = 16;
                        }
                        i26 |= i29;
                    }
                    i30 = i26;
                    i31 = i7 & 4096;
                    if (i31 != 0) {
                        if ((i6 & 384) == 0) {
                            if (jm2VarStartRestartGroup.changed(f7)) {
                                i32 = 256;
                            } else {
                                i32 = 128;
                            }
                            i30 |= i32;
                        }
                        i33 = i7 & 8192;
                        if (i33 != 0) {
                            if ((i6 & gu1.l) == 0) {
                                i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                            }
                            if ((i8 & 306783379) != 306783378) {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl1112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1112, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            } else {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl1113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1113, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            }
                            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                            }
                        }
                        i30 |= gu1.l;
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1115, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= 384;
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1116, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1117, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl1118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl1119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i8 |= CpioConstants.C_ISBLK;
                i15 = i7 & 32;
                if (i15 != 0) {
                    i8 |= androidx.profileinstaller.d.c.k;
                } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 64;
                if (i17 != 0) {
                    i8 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
                i19 = i7 & 128;
                if (i19 != 0) {
                    i8 |= RecordingService.f;
                } else if ((i5 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                i21 = i7 & 256;
                if (i21 != 0) {
                    i8 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i8 |= i22;
                }
                i23 = i7 & 512;
                if (i23 != 0) {
                    i8 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(i4)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i8 |= i24;
                }
                i25 = i7 & 1024;
                if (i25 != 0) {
                    i26 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changed(f5)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i6 | i27;
                } else {
                    i26 = i6;
                }
                i28 = i7 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i6 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i7 & 4096;
                if (i31 != 0) {
                    if ((i6 & 384) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl11110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11110, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl11111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11113, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= 384;
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11114, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11115, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11117, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i8 |= gu1.l;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i5 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 32;
                if (i15 != 0) {
                    i8 |= androidx.profileinstaller.d.c.k;
                } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 64;
                if (i17 != 0) {
                    i8 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
                i19 = i7 & 128;
                if (i19 != 0) {
                    i8 |= RecordingService.f;
                } else if ((i5 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                i21 = i7 & 256;
                if (i21 != 0) {
                    i8 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i8 |= i22;
                }
                i23 = i7 & 512;
                if (i23 != 0) {
                    i8 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(i4)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i8 |= i24;
                }
                i25 = i7 & 1024;
                if (i25 != 0) {
                    i26 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changed(f5)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i6 | i27;
                } else {
                    i26 = i6;
                }
                i28 = i7 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i6 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i7 & 4096;
                if (i31 != 0) {
                    if ((i6 & 384) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl11118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11118, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl11119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11119, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= 384;
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111112, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111113, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i8 |= CpioConstants.C_ISBLK;
            i15 = i7 & 32;
            if (i15 != 0) {
                i8 |= androidx.profileinstaller.d.c.k;
            } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i8 |= i16;
            }
            i17 = i7 & 64;
            if (i17 != 0) {
                i8 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i8 |= i18;
            }
            i19 = i7 & 128;
            if (i19 != 0) {
                i8 |= RecordingService.f;
            } else if ((i5 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(f4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            i21 = i7 & 256;
            if (i21 != 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i8 |= i22;
            }
            i23 = i7 & 512;
            if (i23 != 0) {
                i8 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(i4)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i8 |= i24;
            }
            i25 = i7 & 1024;
            if (i25 != 0) {
                i26 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (jm2VarStartRestartGroup.changed(f5)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i6 | i27;
            } else {
                i26 = i6;
            }
            i28 = i7 & 2048;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i6 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(f6)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i7 & 4096;
            if (i31 != 0) {
                if ((i6 & 384) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111116, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111117, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111119, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i30 |= 384;
            i33 = i7 & 8192;
            if (i33 != 0) {
                if ((i6 & gu1.l) == 0) {
                    i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i30 |= gu1.l;
            if ((i8 & 306783379) != 306783378) {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            } else {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111113, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
            }
        }
        i8 |= 48;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i5 & 384) == 0) {
                if (jm2VarStartRestartGroup.changed(str)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i5 & gu1.l) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i5 & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        i8 |= androidx.profileinstaller.d.c.k;
                    } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    i17 = i7 & 64;
                    if (i17 != 0) {
                        i8 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i8 |= i18;
                    }
                    i19 = i7 & 128;
                    if (i19 != 0) {
                        i8 |= RecordingService.f;
                    } else if ((i5 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(f4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    i21 = i7 & 256;
                    if (i21 != 0) {
                        i8 |= 100663296;
                    } else if ((i5 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(i3)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i8 |= i22;
                    }
                    i23 = i7 & 512;
                    if (i23 != 0) {
                        i8 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(i4)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i8 |= i24;
                    }
                    i25 = i7 & 1024;
                    if (i25 != 0) {
                        i26 = i6 | 6;
                    } else if ((i6 & 6) == 0) {
                        if (jm2VarStartRestartGroup.changed(f5)) {
                            i27 = 4;
                        } else {
                            i27 = 2;
                        }
                        i26 = i6 | i27;
                    } else {
                        i26 = i6;
                    }
                    i28 = i7 & 2048;
                    if (i28 != 0) {
                        i26 |= 48;
                    } else if ((i6 & 48) == 0) {
                        if (jm2VarStartRestartGroup.changed(f6)) {
                            i29 = 32;
                        } else {
                            i29 = 16;
                        }
                        i26 |= i29;
                    }
                    i30 = i26;
                    i31 = i7 & 4096;
                    if (i31 != 0) {
                        if ((i6 & 384) == 0) {
                            if (jm2VarStartRestartGroup.changed(f7)) {
                                i32 = 256;
                            } else {
                                i32 = 128;
                            }
                            i30 |= i32;
                        }
                        i33 = i7 & 8192;
                        if (i33 != 0) {
                            if ((i6 & gu1.l) == 0) {
                                i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                            }
                            if ((i8 & 306783379) != 306783378) {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl1111114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111114, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            } else {
                                if (i36 != 0) {
                                    defaultFillType = nbh.getDefaultFillType();
                                } else {
                                    defaultFillType = i2;
                                }
                                if (i9 != 0) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                if (i11 != 0) {
                                    qc1Var3 = null;
                                } else {
                                    qc1Var3 = qc1Var;
                                }
                                if (i13 != 0) {
                                    f9 = 1.0f;
                                } else {
                                    f9 = f2;
                                }
                                if (i15 != 0) {
                                    qc1Var4 = null;
                                } else {
                                    qc1Var4 = qc1Var2;
                                }
                                if (i17 != 0) {
                                    f10 = 1.0f;
                                } else {
                                    f10 = f3;
                                }
                                if (i19 != 0) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = f4;
                                }
                                if (i21 != 0) {
                                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                                } else {
                                    defaultStrokeLineCap = i3;
                                }
                                if (i23 != 0) {
                                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                                } else {
                                    defaultStrokeLineJoin = i4;
                                }
                                if (i25 != 0) {
                                    f12 = 4.0f;
                                } else {
                                    f12 = f5;
                                }
                                if (i28 != 0) {
                                    f13 = 0.0f;
                                } else {
                                    f13 = f6;
                                }
                                if (i31 != 0) {
                                    f14 = 1.0f;
                                } else {
                                    f14 = f7;
                                }
                                if (i33 == 0) {
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                }
                                lVar = l.a;
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(lVar);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl1111115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, str2, r.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, list, s.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, c2c.m973boximpl(defaultFillType), t.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, qc1Var3, u.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, Float.valueOf(f9), v.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, qc1Var4, w.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, Float.valueOf(f10), x.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, Float.valueOf(f11), y.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, Float.valueOf(f12), n.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, Float.valueOf(f13), o.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, Float.valueOf(f14), p.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl1111115, Float.valueOf(f15), q.a);
                                jm2VarStartRestartGroup.endNode();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                f16 = f12;
                                str3 = str2;
                                f17 = f11;
                                f18 = f9;
                                i34 = defaultStrokeLineJoin;
                                f19 = f13;
                                qc1Var5 = qc1Var3;
                                f20 = f10;
                                f21 = f14;
                                i35 = defaultStrokeLineCap;
                            }
                            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                            }
                        }
                        i30 |= gu1.l;
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1111116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111116, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1111117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111117, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= 384;
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1111118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111118, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1111119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111119, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111110, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i8 |= CpioConstants.C_ISBLK;
                i15 = i7 & 32;
                if (i15 != 0) {
                    i8 |= androidx.profileinstaller.d.c.k;
                } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 64;
                if (i17 != 0) {
                    i8 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
                i19 = i7 & 128;
                if (i19 != 0) {
                    i8 |= RecordingService.f;
                } else if ((i5 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                i21 = i7 & 256;
                if (i21 != 0) {
                    i8 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i8 |= i22;
                }
                i23 = i7 & 512;
                if (i23 != 0) {
                    i8 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(i4)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i8 |= i24;
                }
                i25 = i7 & 1024;
                if (i25 != 0) {
                    i26 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changed(f5)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i6 | i27;
                } else {
                    i26 = i6;
                }
                i28 = i7 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i6 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i7 & 4096;
                if (i31 != 0) {
                    if ((i6 & 384) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl11111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111112, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl11111113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl11111113, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111114, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111115, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= 384;
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111116, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111117, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11111118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111118, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11111119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111119, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i8 |= gu1.l;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i5 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 32;
                if (i15 != 0) {
                    i8 |= androidx.profileinstaller.d.c.k;
                } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 64;
                if (i17 != 0) {
                    i8 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
                i19 = i7 & 128;
                if (i19 != 0) {
                    i8 |= RecordingService.f;
                } else if ((i5 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                i21 = i7 & 256;
                if (i21 != 0) {
                    i8 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i8 |= i22;
                }
                i23 = i7 & 512;
                if (i23 != 0) {
                    i8 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(i4)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i8 |= i24;
                }
                i25 = i7 & 1024;
                if (i25 != 0) {
                    i26 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changed(f5)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i6 | i27;
                } else {
                    i26 = i6;
                }
                i28 = i7 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i6 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i7 & 4096;
                if (i31 != 0) {
                    if ((i6 & 384) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl111111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111110, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl111111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl111111111, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111112, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111111113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111113, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= 384;
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111111114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111114, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111111115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111115, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111111116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111116, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111111117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111117, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i8 |= CpioConstants.C_ISBLK;
            i15 = i7 & 32;
            if (i15 != 0) {
                i8 |= androidx.profileinstaller.d.c.k;
            } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i8 |= i16;
            }
            i17 = i7 & 64;
            if (i17 != 0) {
                i8 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i8 |= i18;
            }
            i19 = i7 & 128;
            if (i19 != 0) {
                i8 |= RecordingService.f;
            } else if ((i5 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(f4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            i21 = i7 & 256;
            if (i21 != 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i8 |= i22;
            }
            i23 = i7 & 512;
            if (i23 != 0) {
                i8 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(i4)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i8 |= i24;
            }
            i25 = i7 & 1024;
            if (i25 != 0) {
                i26 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (jm2VarStartRestartGroup.changed(f5)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i6 | i27;
            } else {
                i26 = i6;
            }
            i28 = i7 & 2048;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i6 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(f6)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i7 & 4096;
            if (i31 != 0) {
                if ((i6 & 384) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111111118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111118, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111111119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111119, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1111111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111110, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1111111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i30 |= 384;
            i33 = i7 & 8192;
            if (i33 != 0) {
                if ((i6 & gu1.l) == 0) {
                    i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1111111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111112, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1111111113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111113, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i30 |= gu1.l;
            if ((i8 & 306783379) != 306783378) {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111111114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111114, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            } else {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111111115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111115, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
            }
        }
        i8 |= 384;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i5 & gu1.l) == 0) {
                if (jm2VarStartRestartGroup.changed(qc1Var)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i5 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 32;
                if (i15 != 0) {
                    i8 |= androidx.profileinstaller.d.c.k;
                } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                i17 = i7 & 64;
                if (i17 != 0) {
                    i8 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
                i19 = i7 & 128;
                if (i19 != 0) {
                    i8 |= RecordingService.f;
                } else if ((i5 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(f4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                i21 = i7 & 256;
                if (i21 != 0) {
                    i8 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(i3)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i8 |= i22;
                }
                i23 = i7 & 512;
                if (i23 != 0) {
                    i8 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(i4)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i8 |= i24;
                }
                i25 = i7 & 1024;
                if (i25 != 0) {
                    i26 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (jm2VarStartRestartGroup.changed(f5)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i6 | i27;
                } else {
                    i26 = i6;
                }
                i28 = i7 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i6 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(f6)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i7 & 4096;
                if (i31 != 0) {
                    if ((i6 & 384) == 0) {
                        if (jm2VarStartRestartGroup.changed(f7)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i7 & 8192;
                    if (i33 != 0) {
                        if ((i6 & gu1.l) == 0) {
                            i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1111111116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111116, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        } else {
                            if (i36 != 0) {
                                defaultFillType = nbh.getDefaultFillType();
                            } else {
                                defaultFillType = i2;
                            }
                            if (i9 != 0) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            if (i11 != 0) {
                                qc1Var3 = null;
                            } else {
                                qc1Var3 = qc1Var;
                            }
                            if (i13 != 0) {
                                f9 = 1.0f;
                            } else {
                                f9 = f2;
                            }
                            if (i15 != 0) {
                                qc1Var4 = null;
                            } else {
                                qc1Var4 = qc1Var2;
                            }
                            if (i17 != 0) {
                                f10 = 1.0f;
                            } else {
                                f10 = f3;
                            }
                            if (i19 != 0) {
                                f11 = 0.0f;
                            } else {
                                f11 = f4;
                            }
                            if (i21 != 0) {
                                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                            } else {
                                defaultStrokeLineCap = i3;
                            }
                            if (i23 != 0) {
                                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                            } else {
                                defaultStrokeLineJoin = i4;
                            }
                            if (i25 != 0) {
                                f12 = 4.0f;
                            } else {
                                f12 = f5;
                            }
                            if (i28 != 0) {
                                f13 = 0.0f;
                            } else {
                                f13 = f6;
                            }
                            if (i31 != 0) {
                                f14 = 1.0f;
                            } else {
                                f14 = f7;
                            }
                            if (i33 == 0) {
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                            }
                            lVar = l.a;
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(lVar);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1111111117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, str2, r.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, list, s.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, c2c.m973boximpl(defaultFillType), t.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, qc1Var3, u.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, Float.valueOf(f9), v.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, qc1Var4, w.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, Float.valueOf(f10), x.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, Float.valueOf(f11), y.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, Float.valueOf(f12), n.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, Float.valueOf(f13), o.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, Float.valueOf(f14), p.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111117, Float.valueOf(f15), q.a);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            f16 = f12;
                            str3 = str2;
                            f17 = f11;
                            f18 = f9;
                            i34 = defaultStrokeLineJoin;
                            f19 = f13;
                            qc1Var5 = qc1Var3;
                            f20 = f10;
                            f21 = f14;
                            i35 = defaultStrokeLineCap;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                        }
                    }
                    i30 |= gu1.l;
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl1111111118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111118, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl1111111119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1111111119, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= 384;
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111110, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111111, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11111111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111112, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11111111113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111113, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i8 |= CpioConstants.C_ISBLK;
            i15 = i7 & 32;
            if (i15 != 0) {
                i8 |= androidx.profileinstaller.d.c.k;
            } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i8 |= i16;
            }
            i17 = i7 & 64;
            if (i17 != 0) {
                i8 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i8 |= i18;
            }
            i19 = i7 & 128;
            if (i19 != 0) {
                i8 |= RecordingService.f;
            } else if ((i5 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(f4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            i21 = i7 & 256;
            if (i21 != 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i8 |= i22;
            }
            i23 = i7 & 512;
            if (i23 != 0) {
                i8 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(i4)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i8 |= i24;
            }
            i25 = i7 & 1024;
            if (i25 != 0) {
                i26 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (jm2VarStartRestartGroup.changed(f5)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i6 | i27;
            } else {
                i26 = i6;
            }
            i28 = i7 & 2048;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i6 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(f6)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i7 & 4096;
            if (i31 != 0) {
                if ((i6 & 384) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111111114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111114, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111111115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111111115, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11111111116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111116, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11111111117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111117, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i30 |= 384;
            i33 = i7 & 8192;
            if (i33 != 0) {
                if ((i6 & gu1.l) == 0) {
                    i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11111111118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111118, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11111111119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11111111119, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i30 |= gu1.l;
            if ((i8 & 306783379) != 306783378) {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl111111111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111110, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            } else {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl111111111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111111, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
            }
        }
        i8 |= gu1.l;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i5 & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changed(f2)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            i15 = i7 & 32;
            if (i15 != 0) {
                i8 |= androidx.profileinstaller.d.c.k;
            } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i8 |= i16;
            }
            i17 = i7 & 64;
            if (i17 != 0) {
                i8 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i8 |= i18;
            }
            i19 = i7 & 128;
            if (i19 != 0) {
                i8 |= RecordingService.f;
            } else if ((i5 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(f4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            i21 = i7 & 256;
            if (i21 != 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(i3)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i8 |= i22;
            }
            i23 = i7 & 512;
            if (i23 != 0) {
                i8 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(i4)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i8 |= i24;
            }
            i25 = i7 & 1024;
            if (i25 != 0) {
                i26 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (jm2VarStartRestartGroup.changed(f5)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i6 | i27;
            } else {
                i26 = i6;
            }
            i28 = i7 & 2048;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i6 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(f6)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i7 & 4096;
            if (i31 != 0) {
                if ((i6 & 384) == 0) {
                    if (jm2VarStartRestartGroup.changed(f7)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i7 & 8192;
                if (i33 != 0) {
                    if ((i6 & gu1.l) == 0) {
                        i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111111111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111112, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    } else {
                        if (i36 != 0) {
                            defaultFillType = nbh.getDefaultFillType();
                        } else {
                            defaultFillType = i2;
                        }
                        if (i9 != 0) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (i11 != 0) {
                            qc1Var3 = null;
                        } else {
                            qc1Var3 = qc1Var;
                        }
                        if (i13 != 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = f2;
                        }
                        if (i15 != 0) {
                            qc1Var4 = null;
                        } else {
                            qc1Var4 = qc1Var2;
                        }
                        if (i17 != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f3;
                        }
                        if (i19 != 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = f4;
                        }
                        if (i21 != 0) {
                            defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                        } else {
                            defaultStrokeLineCap = i3;
                        }
                        if (i23 != 0) {
                            defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                        } else {
                            defaultStrokeLineJoin = i4;
                        }
                        if (i25 != 0) {
                            f12 = 4.0f;
                        } else {
                            f12 = f5;
                        }
                        if (i28 != 0) {
                            f13 = 0.0f;
                        } else {
                            f13 = f6;
                        }
                        if (i31 != 0) {
                            f14 = 1.0f;
                        } else {
                            f14 = f7;
                        }
                        if (i33 == 0) {
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                        }
                        lVar = l.a;
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(lVar);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111111111113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, str2, r.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, list, s.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, c2c.m973boximpl(defaultFillType), t.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, qc1Var3, u.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, Float.valueOf(f9), v.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, qc1Var4, w.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, Float.valueOf(f10), x.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, Float.valueOf(f11), y.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, Float.valueOf(f12), n.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, Float.valueOf(f13), o.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, Float.valueOf(f14), p.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111111111113, Float.valueOf(f15), q.a);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        f16 = f12;
                        str3 = str2;
                        f17 = f11;
                        f18 = f9;
                        i34 = defaultStrokeLineJoin;
                        f19 = f13;
                        qc1Var5 = qc1Var3;
                        f20 = f10;
                        f21 = f14;
                        i35 = defaultStrokeLineCap;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                    }
                }
                i30 |= gu1.l;
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111111111114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111114, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111111111115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111115, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i30 |= 384;
            i33 = i7 & 8192;
            if (i33 != 0) {
                if ((i6 & gu1.l) == 0) {
                    i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111111111116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111116, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111111111117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111111117, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i30 |= gu1.l;
            if ((i8 & 306783379) != 306783378) {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl111111111118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111118, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            } else {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl111111111119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111111111119, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
            }
        }
        i8 |= CpioConstants.C_ISBLK;
        i15 = i7 & 32;
        if (i15 != 0) {
            i8 |= androidx.profileinstaller.d.c.k;
        } else if ((i5 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changed(qc1Var2)) {
                i16 = 131072;
            } else {
                i16 = 65536;
            }
            i8 |= i16;
        }
        i17 = i7 & 64;
        if (i17 != 0) {
            i8 |= 1572864;
        } else if ((i5 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changed(f3)) {
                i18 = 1048576;
            } else {
                i18 = 524288;
            }
            i8 |= i18;
        }
        i19 = i7 & 128;
        if (i19 != 0) {
            i8 |= RecordingService.f;
        } else if ((i5 & RecordingService.f) == 0) {
            if (jm2VarStartRestartGroup.changed(f4)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i8 |= i20;
        }
        i21 = i7 & 256;
        if (i21 != 0) {
            i8 |= 100663296;
        } else if ((i5 & 100663296) == 0) {
            if (jm2VarStartRestartGroup.changed(i3)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i8 |= i22;
        }
        i23 = i7 & 512;
        if (i23 != 0) {
            i8 |= 805306368;
        } else if ((i5 & 805306368) == 0) {
            if (jm2VarStartRestartGroup.changed(i4)) {
                i24 = 536870912;
            } else {
                i24 = 268435456;
            }
            i8 |= i24;
        }
        i25 = i7 & 1024;
        if (i25 != 0) {
            i26 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            if (jm2VarStartRestartGroup.changed(f5)) {
                i27 = 4;
            } else {
                i27 = 2;
            }
            i26 = i6 | i27;
        } else {
            i26 = i6;
        }
        i28 = i7 & 2048;
        if (i28 != 0) {
            i26 |= 48;
        } else if ((i6 & 48) == 0) {
            if (jm2VarStartRestartGroup.changed(f6)) {
                i29 = 32;
            } else {
                i29 = 16;
            }
            i26 |= i29;
        }
        i30 = i26;
        i31 = i7 & 4096;
        if (i31 != 0) {
            if ((i6 & 384) == 0) {
                if (jm2VarStartRestartGroup.changed(f7)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i30 |= i32;
            }
            i33 = i7 & 8192;
            if (i33 != 0) {
                if ((i6 & gu1.l) == 0) {
                    i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1111111111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111110, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                } else {
                    if (i36 != 0) {
                        defaultFillType = nbh.getDefaultFillType();
                    } else {
                        defaultFillType = i2;
                    }
                    if (i9 != 0) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (i11 != 0) {
                        qc1Var3 = null;
                    } else {
                        qc1Var3 = qc1Var;
                    }
                    if (i13 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f2;
                    }
                    if (i15 != 0) {
                        qc1Var4 = null;
                    } else {
                        qc1Var4 = qc1Var2;
                    }
                    if (i17 != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f3;
                    }
                    if (i19 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i21 != 0) {
                        defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                    } else {
                        defaultStrokeLineCap = i3;
                    }
                    if (i23 != 0) {
                        defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                    } else {
                        defaultStrokeLineJoin = i4;
                    }
                    if (i25 != 0) {
                        f12 = 4.0f;
                    } else {
                        f12 = f5;
                    }
                    if (i28 != 0) {
                        f13 = 0.0f;
                    } else {
                        f13 = f6;
                    }
                    if (i31 != 0) {
                        f14 = 1.0f;
                    } else {
                        f14 = f7;
                    }
                    if (i33 == 0) {
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                    }
                    lVar = l.a;
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(lVar);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1111111111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, str2, r.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, list, s.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, c2c.m973boximpl(defaultFillType), t.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, qc1Var3, u.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, Float.valueOf(f9), v.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, qc1Var4, w.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, Float.valueOf(f10), x.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, Float.valueOf(f11), y.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, Float.valueOf(f12), n.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, Float.valueOf(f13), o.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, Float.valueOf(f14), p.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111111, Float.valueOf(f15), q.a);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    f16 = f12;
                    str3 = str2;
                    f17 = f11;
                    f18 = f9;
                    i34 = defaultStrokeLineJoin;
                    f19 = f13;
                    qc1Var5 = qc1Var3;
                    f20 = f10;
                    f21 = f14;
                    i35 = defaultStrokeLineCap;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
                }
            }
            i30 |= gu1.l;
            if ((i8 & 306783379) != 306783378) {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111111111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111112, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            } else {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111111111113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111113, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
            }
        }
        i30 |= 384;
        i33 = i7 & 8192;
        if (i33 != 0) {
            if ((i6 & gu1.l) == 0) {
                i30 |= jm2VarStartRestartGroup.changed(f8) ? 2048 : 1024;
            }
            if ((i8 & 306783379) != 306783378) {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111111111114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111114, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            } else {
                if (i36 != 0) {
                    defaultFillType = nbh.getDefaultFillType();
                } else {
                    defaultFillType = i2;
                }
                if (i9 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i11 != 0) {
                    qc1Var3 = null;
                } else {
                    qc1Var3 = qc1Var;
                }
                if (i13 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f2;
                }
                if (i15 != 0) {
                    qc1Var4 = null;
                } else {
                    qc1Var4 = qc1Var2;
                }
                if (i17 != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f3;
                }
                if (i19 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i21 != 0) {
                    defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
                } else {
                    defaultStrokeLineCap = i3;
                }
                if (i23 != 0) {
                    defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
                } else {
                    defaultStrokeLineJoin = i4;
                }
                if (i25 != 0) {
                    f12 = 4.0f;
                } else {
                    f12 = f5;
                }
                if (i28 != 0) {
                    f13 = 0.0f;
                } else {
                    f13 = f6;
                }
                if (i31 != 0) {
                    f14 = 1.0f;
                } else {
                    f14 = f7;
                }
                if (i33 == 0) {
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                }
                lVar = l.a;
                if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(lVar);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111111111115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, str2, r.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, list, s.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, c2c.m973boximpl(defaultFillType), t.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, qc1Var3, u.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, Float.valueOf(f9), v.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, qc1Var4, w.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, Float.valueOf(f10), x.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, Float.valueOf(f11), y.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, smf.m4398boximpl(defaultStrokeLineCap), m.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, Float.valueOf(f12), n.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, Float.valueOf(f13), o.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, Float.valueOf(f14), p.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111115, Float.valueOf(f15), q.a);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                f16 = f12;
                str3 = str2;
                f17 = f11;
                f18 = f9;
                i34 = defaultStrokeLineJoin;
                f19 = f13;
                qc1Var5 = qc1Var3;
                f20 = f10;
                f21 = f14;
                i35 = defaultStrokeLineCap;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
            }
        }
        i30 |= gu1.l;
        if ((i8 & 306783379) != 306783378) {
            if (i36 != 0) {
                defaultFillType = nbh.getDefaultFillType();
            } else {
                defaultFillType = i2;
            }
            if (i9 != 0) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (i11 != 0) {
                qc1Var3 = null;
            } else {
                qc1Var3 = qc1Var;
            }
            if (i13 != 0) {
                f9 = 1.0f;
            } else {
                f9 = f2;
            }
            if (i15 != 0) {
                qc1Var4 = null;
            } else {
                qc1Var4 = qc1Var2;
            }
            if (i17 != 0) {
                f10 = 1.0f;
            } else {
                f10 = f3;
            }
            if (i19 != 0) {
                f11 = 0.0f;
            } else {
                f11 = f4;
            }
            if (i21 != 0) {
                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
            } else {
                defaultStrokeLineCap = i3;
            }
            if (i23 != 0) {
                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
            } else {
                defaultStrokeLineJoin = i4;
            }
            if (i25 != 0) {
                f12 = 4.0f;
            } else {
                f12 = f5;
            }
            if (i28 != 0) {
                f13 = 0.0f;
            } else {
                f13 = f6;
            }
            if (i31 != 0) {
                f14 = 1.0f;
            } else {
                f14 = f7;
            }
            if (i33 == 0) {
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
            }
            lVar = l.a;
            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(lVar);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl1111111111116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, str2, r.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, list, s.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, c2c.m973boximpl(defaultFillType), t.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, qc1Var3, u.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, Float.valueOf(f9), v.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, qc1Var4, w.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, Float.valueOf(f10), x.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, Float.valueOf(f11), y.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, smf.m4398boximpl(defaultStrokeLineCap), m.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, Float.valueOf(f12), n.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, Float.valueOf(f13), o.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, Float.valueOf(f14), p.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111116, Float.valueOf(f15), q.a);
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            f16 = f12;
            str3 = str2;
            f17 = f11;
            f18 = f9;
            i34 = defaultStrokeLineJoin;
            f19 = f13;
            qc1Var5 = qc1Var3;
            f20 = f10;
            f21 = f14;
            i35 = defaultStrokeLineCap;
        } else {
            if (i36 != 0) {
                defaultFillType = nbh.getDefaultFillType();
            } else {
                defaultFillType = i2;
            }
            if (i9 != 0) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (i11 != 0) {
                qc1Var3 = null;
            } else {
                qc1Var3 = qc1Var;
            }
            if (i13 != 0) {
                f9 = 1.0f;
            } else {
                f9 = f2;
            }
            if (i15 != 0) {
                qc1Var4 = null;
            } else {
                qc1Var4 = qc1Var2;
            }
            if (i17 != 0) {
                f10 = 1.0f;
            } else {
                f10 = f3;
            }
            if (i19 != 0) {
                f11 = 0.0f;
            } else {
                f11 = f4;
            }
            if (i21 != 0) {
                defaultStrokeLineCap = nbh.getDefaultStrokeLineCap();
            } else {
                defaultStrokeLineCap = i3;
            }
            if (i23 != 0) {
                defaultStrokeLineJoin = nbh.getDefaultStrokeLineJoin();
            } else {
                defaultStrokeLineJoin = i4;
            }
            if (i25 != 0) {
                f12 = 4.0f;
            } else {
                f12 = f5;
            }
            if (i28 != 0) {
                f13 = 0.0f;
            } else {
                f13 = f6;
            }
            if (i31 != 0) {
                f14 = 1.0f;
            } else {
                f14 = f7;
            }
            if (i33 == 0) {
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1478270750, i8, i30, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
            }
            lVar = l.a;
            if (!(jm2VarStartRestartGroup.getApplier() instanceof dbh)) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(lVar);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl1111111111117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, str2, r.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, list, s.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, c2c.m973boximpl(defaultFillType), t.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, qc1Var3, u.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, Float.valueOf(f9), v.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, qc1Var4, w.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, Float.valueOf(f10), x.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, Float.valueOf(f11), y.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, umf.m4671boximpl(defaultStrokeLineJoin), z.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, smf.m4398boximpl(defaultStrokeLineCap), m.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, Float.valueOf(f12), n.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, Float.valueOf(f13), o.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, Float.valueOf(f14), p.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl1111111111117, Float.valueOf(f15), q.a);
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            f16 = f12;
            str3 = str2;
            f17 = f11;
            f18 = f9;
            i34 = defaultStrokeLineJoin;
            f19 = f13;
            qc1Var5 = qc1Var3;
            f20 = f10;
            f21 = f14;
            i35 = defaultStrokeLineCap;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a0(list, defaultFillType, str3, qc1Var5, f18, qc1Var4, f20, f17, i35, i34, f16, f19, f21, f15, i5, i6, i7));
        }
    }
}
