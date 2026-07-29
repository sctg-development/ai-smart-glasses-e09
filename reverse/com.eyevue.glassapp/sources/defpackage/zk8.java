package defpackage;

import androidx.compose.foundation.layout.y;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,569:1\n148#2:570\n148#2:571\n1223#3,6:572\n1223#3,6:578\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n66#1:570\n119#1:571\n149#1:572,6\n182#1:578,6\n*E\n"})
public final class zk8 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ cs5 C;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ gm6<vl8, u1h> H;
        public final /* synthetic */ int L;
        public final /* synthetic */ int M;
        public final /* synthetic */ uy6 a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ fm8 c;
        public final /* synthetic */ cub d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e f;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(uy6 uy6Var, androidx.compose.ui.e eVar, fm8 fm8Var, cub cubVar, boolean z, androidx.compose.foundation.layout.c.e eVar2, androidx.compose.foundation.layout.c.m mVar, cs5 cs5Var, boolean z2, gm6<? super vl8, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = uy6Var;
            this.b = eVar;
            this.c = fm8Var;
            this.d = cubVar;
            this.e = z;
            this.f = eVar2;
            this.m = mVar;
            this.C = cs5Var;
            this.F = z2;
            this.H = gm6Var;
            this.L = i;
            this.M = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            zk8.LazyHorizontalGrid(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, jm2Var, oad.updateChangedFlags(this.L | 1), this.M);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ cs5 C;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ gm6<vl8, u1h> H;
        public final /* synthetic */ int L;
        public final /* synthetic */ int M;
        public final /* synthetic */ uy6 a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ fm8 c;
        public final /* synthetic */ cub d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m f;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(uy6 uy6Var, androidx.compose.ui.e eVar, fm8 fm8Var, cub cubVar, boolean z, androidx.compose.foundation.layout.c.m mVar, androidx.compose.foundation.layout.c.e eVar2, cs5 cs5Var, boolean z2, gm6<? super vl8, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = uy6Var;
            this.b = eVar;
            this.c = fm8Var;
            this.d = cubVar;
            this.e = z;
            this.f = mVar;
            this.m = eVar2;
            this.C = cs5Var;
            this.F = z2;
            this.H = gm6Var;
            this.L = i;
            this.M = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            zk8.LazyVerticalGrid(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, jm2Var, oad.updateChangedFlags(this.L | 1), this.M);
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$10\n*L\n1#1,569:1\n*E\n"})
    public static final class c extends ah8 implements en6<gl8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ en6<gl8, T, jm2, Integer, u1h> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(en6<? super gl8, ? super T, ? super jm2, ? super Integer, u1h> en6Var, T[] tArr) {
            super(4);
            this.a = en6Var;
            this.b = tArr;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(gl8 gl8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(gl8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @rk2
        public final void invoke(@dza gl8 gl8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(gl8Var) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= jm2Var.changed(i) ? 32 : 16;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(407562193, i3, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:532)");
            }
            this.a.invoke(gl8Var, this.b[i], jm2Var, Integer.valueOf(i3 & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$1\n*L\n1#1,569:1\n*E\n"})
    public static final class d extends ah8 implements gm6 {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Void invoke(Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$2\n*L\n1#1,569:1\n*E\n"})
    public static final class e extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ gm6<T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(gm6<? super T, ? extends Object> gm6Var, List<? extends T> list) {
            super(1);
            this.a = gm6Var;
            this.b = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @dza
        public final Object invoke(int i) {
            return this.a.invoke((T) this.b.get(i));
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$3\n*L\n1#1,569:1\n*E\n"})
    public static final class f extends ah8 implements wm6<il8, Integer, vy6> {
        public final /* synthetic */ wm6<il8, T, vy6> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(wm6<? super il8, ? super T, vy6> wm6Var, List<? extends T> list) {
            super(2);
            this.a = wm6Var;
            this.b = list;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ vy6 invoke(il8 il8Var, Integer num) {
            return vy6.m4975boximpl(m5624invoke_orMbw(il8Var, num.intValue()));
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m5624invoke_orMbw(@dza il8 il8Var, int i) {
            return this.a.invoke(il8Var, (T) this.b.get(i)).m4982unboximpl();
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$4\n*L\n1#1,569:1\n*E\n"})
    public static final class g extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ gm6<T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(gm6<? super T, ? extends Object> gm6Var, List<? extends T> list) {
            super(1);
            this.a = gm6Var;
            this.b = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @k1b
        public final Object invoke(int i) {
            return this.a.invoke((T) this.b.get(i));
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$5\n*L\n1#1,569:1\n*E\n"})
    public static final class h extends ah8 implements en6<gl8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ en6<gl8, T, jm2, Integer, u1h> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(en6<? super gl8, ? super T, ? super jm2, ? super Integer, u1h> en6Var, List<? extends T> list) {
            super(4);
            this.a = en6Var;
            this.b = list;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(gl8 gl8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(gl8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @rk2
        public final void invoke(@dza gl8 gl8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(gl8Var) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= jm2Var.changed(i) ? 32 : 16;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(699646206, i3, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:464)");
            }
            this.a.invoke(gl8Var, (T) this.b.get(i), jm2Var, Integer.valueOf(i3 & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$6\n*L\n1#1,569:1\n*E\n"})
    public static final class i extends ah8 implements gm6 {
        public static final i a = new i();

        public i() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Void invoke(Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$7\n*L\n1#1,569:1\n*E\n"})
    public static final class j extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ gm6<T, Object> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(gm6<? super T, ? extends Object> gm6Var, T[] tArr) {
            super(1);
            this.a = gm6Var;
            this.b = tArr;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @dza
        public final Object invoke(int i) {
            return this.a.invoke(this.b[i]);
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$8\n*L\n1#1,569:1\n*E\n"})
    public static final class k extends ah8 implements wm6<il8, Integer, vy6> {
        public final /* synthetic */ wm6<il8, T, vy6> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(wm6<? super il8, ? super T, vy6> wm6Var, T[] tArr) {
            super(2);
            this.a = wm6Var;
            this.b = tArr;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ vy6 invoke(il8 il8Var, Integer num) {
            return vy6.m4975boximpl(m5625invoke_orMbw(il8Var, num.intValue()));
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m5625invoke_orMbw(@dza il8 il8Var, int i) {
            return this.a.invoke(il8Var, this.b[i]).m4982unboximpl();
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$9\n*L\n1#1,569:1\n*E\n"})
    public static final class l extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ gm6<T, Object> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(gm6<? super T, ? extends Object> gm6Var, T[] tArr) {
            super(1);
            this.a = gm6Var;
            this.b = tArr;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @k1b
        public final Object invoke(int i) {
            return this.a.invoke(this.b[i]);
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$10\n*L\n1#1,569:1\n*E\n"})
    public static final class m extends ah8 implements en6<gl8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ hn6<gl8, Integer, T, jm2, Integer, u1h> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(hn6<? super gl8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var, T[] tArr) {
            super(4);
            this.a = hn6Var;
            this.b = tArr;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(gl8 gl8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(gl8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @rk2
        public final void invoke(@dza gl8 gl8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(gl8Var) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= jm2Var.changed(i) ? 32 : 16;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-911455938, i3, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:566)");
            }
            this.a.invoke(gl8Var, Integer.valueOf(i), this.b[i], jm2Var, Integer.valueOf(i3 & 126));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$1\n*L\n1#1,569:1\n*E\n"})
    public static final class n extends ah8 implements wm6 {
        public static final n a = new n();

        public n() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), obj2);
        }

        @k1b
        public final Void invoke(int i, Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$2\n*L\n1#1,569:1\n*E\n"})
    public static final class o extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ wm6<Integer, T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(wm6<? super Integer, ? super T, ? extends Object> wm6Var, List<? extends T> list) {
            super(1);
            this.a = wm6Var;
            this.b = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @dza
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), (T) this.b.get(i));
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$3\n*L\n1#1,569:1\n*E\n"})
    public static final class p extends ah8 implements wm6<il8, Integer, vy6> {
        public final /* synthetic */ an6<il8, Integer, T, vy6> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(an6<? super il8, ? super Integer, ? super T, vy6> an6Var, List<? extends T> list) {
            super(2);
            this.a = an6Var;
            this.b = list;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ vy6 invoke(il8 il8Var, Integer num) {
            return vy6.m4975boximpl(m5626invoke_orMbw(il8Var, num.intValue()));
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m5626invoke_orMbw(@dza il8 il8Var, int i) {
            return this.a.invoke(il8Var, Integer.valueOf(i), (T) this.b.get(i)).m4982unboximpl();
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$4\n*L\n1#1,569:1\n*E\n"})
    public static final class q extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ wm6<Integer, T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(wm6<? super Integer, ? super T, ? extends Object> wm6Var, List<? extends T> list) {
            super(1);
            this.a = wm6Var;
            this.b = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @k1b
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), (T) this.b.get(i));
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$5\n*L\n1#1,569:1\n*E\n"})
    public static final class r extends ah8 implements en6<gl8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ hn6<gl8, Integer, T, jm2, Integer, u1h> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(hn6<? super gl8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var, List<? extends T> list) {
            super(4);
            this.a = hn6Var;
            this.b = list;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(gl8 gl8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(gl8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @rk2
        public final void invoke(@dza gl8 gl8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(gl8Var) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= jm2Var.changed(i) ? 32 : 16;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1229287273, i3, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:498)");
            }
            this.a.invoke(gl8Var, Integer.valueOf(i), (T) this.b.get(i), jm2Var, Integer.valueOf(i3 & 126));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$6\n*L\n1#1,569:1\n*E\n"})
    public static final class s extends ah8 implements wm6 {
        public static final s a = new s();

        public s() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), obj2);
        }

        @k1b
        public final Void invoke(int i, Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$7\n*L\n1#1,569:1\n*E\n"})
    public static final class t extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ wm6<Integer, T, Object> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(wm6<? super Integer, ? super T, ? extends Object> wm6Var, T[] tArr) {
            super(1);
            this.a = wm6Var;
            this.b = tArr;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @dza
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), this.b[i]);
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$8\n*L\n1#1,569:1\n*E\n"})
    public static final class u extends ah8 implements wm6<il8, Integer, vy6> {
        public final /* synthetic */ an6<il8, Integer, T, vy6> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(an6<? super il8, ? super Integer, ? super T, vy6> an6Var, T[] tArr) {
            super(2);
            this.a = an6Var;
            this.b = tArr;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ vy6 invoke(il8 il8Var, Integer num) {
            return vy6.m4975boximpl(m5627invoke_orMbw(il8Var, num.intValue()));
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m5627invoke_orMbw(@dza il8 il8Var, int i) {
            return this.a.invoke(il8Var, Integer.valueOf(i), this.b[i]).m4982unboximpl();
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$9\n*L\n1#1,569:1\n*E\n"})
    public static final class v extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ wm6<Integer, T, Object> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public v(wm6<? super Integer, ? super T, ? extends Object> wm6Var, T[] tArr) {
            super(1);
            this.a = wm6Var;
            this.b = tArr;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @k1b
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), this.b[i]);
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$rememberColumnWidthSums$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,569:1\n50#2:570\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$rememberColumnWidthSums$1$1\n*L\n158#1:570\n*E\n"})
    public static final class w extends ah8 implements wm6<cz3, ku2, zl8> {
        public final /* synthetic */ cub a;
        public final /* synthetic */ uy6 b;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(cub cubVar, uy6 uy6Var, androidx.compose.foundation.layout.c.e eVar) {
            super(2);
            this.a = cubVar;
            this.b = uy6Var;
            this.c = eVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ zl8 invoke(cz3 cz3Var, ku2 ku2Var) {
            return m5628invoke0kLqBqw(cz3Var, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final zl8 m5628invoke0kLqBqw(@dza cz3 cz3Var, long j) {
            if (ku2.m2962getMaxWidthimpl(j) == Integer.MAX_VALUE) {
                throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.");
            }
            cub cubVar = this.a;
            ti8 ti8Var = ti8.Ltr;
            int iM2962getMaxWidthimpl = ku2.m2962getMaxWidthimpl(j) - cz3Var.mo642roundToPx0680j_4(yf4.m5426constructorimpl(y.calculateStartPadding(cubVar, ti8Var) + y.calculateEndPadding(this.a, ti8Var)));
            uy6 uy6Var = this.b;
            androidx.compose.foundation.layout.c.e eVar = this.c;
            int[] intArray = d92.toIntArray(uy6Var.calculateCrossAxisCellSizes(cz3Var, iM2962getMaxWidthimpl, cz3Var.mo642roundToPx0680j_4(eVar.mo356getSpacingD9Ej5fM())));
            int[] iArr = new int[intArray.length];
            eVar.arrange(cz3Var, iM2962getMaxWidthimpl, intArray, ti8Var, iArr);
            return new zl8(intArray, iArr);
        }
    }

    @p9f({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$rememberRowHeightSums$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,569:1\n50#2:570\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$rememberRowHeightSums$1$1\n*L\n191#1:570\n*E\n"})
    public static final class x extends ah8 implements wm6<cz3, ku2, zl8> {
        public final /* synthetic */ cub a;
        public final /* synthetic */ uy6 b;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(cub cubVar, uy6 uy6Var, androidx.compose.foundation.layout.c.m mVar) {
            super(2);
            this.a = cubVar;
            this.b = uy6Var;
            this.c = mVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ zl8 invoke(cz3 cz3Var, ku2 ku2Var) {
            return m5629invoke0kLqBqw(cz3Var, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final zl8 m5629invoke0kLqBqw(@dza cz3 cz3Var, long j) {
            if (ku2.m2961getMaxHeightimpl(j) == Integer.MAX_VALUE) {
                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
            }
            int iM2961getMaxHeightimpl = ku2.m2961getMaxHeightimpl(j) - cz3Var.mo642roundToPx0680j_4(yf4.m5426constructorimpl(this.a.mo1098calculateTopPaddingD9Ej5fM() + this.a.mo1095calculateBottomPaddingD9Ej5fM()));
            uy6 uy6Var = this.b;
            androidx.compose.foundation.layout.c.m mVar = this.c;
            int[] intArray = d92.toIntArray(uy6Var.calculateCrossAxisCellSizes(cz3Var, iM2961getMaxHeightimpl, cz3Var.mo642roundToPx0680j_4(mVar.mo356getSpacingD9Ej5fM())));
            int[] iArr = new int[intArray.length];
            mVar.arrange(cz3Var, iM2961getMaxHeightimpl, intArray, iArr);
            return new zl8(intArray, iArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0114  */
    /* JADX WARN: Code duplicated, block: B:105:0x0118  */
    /* JADX WARN: Code duplicated, block: B:107:0x0120  */
    /* JADX WARN: Code duplicated, block: B:108:0x0123  */
    /* JADX WARN: Code duplicated, block: B:112:0x0131  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x0156  */
    /* JADX WARN: Code duplicated, block: B:131:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0181  */
    /* JADX WARN: Code duplicated, block: B:133:0x0184  */
    /* JADX WARN: Code duplicated, block: B:136:0x018b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193  */
    /* JADX WARN: Code duplicated, block: B:139:0x0197  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:153:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01db  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:167:0x0249  */
    /* JADX WARN: Code duplicated, block: B:171:0x0257  */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0102  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void LazyHorizontalGrid(@dza uy6 uy6Var, @k1b androidx.compose.ui.e eVar, @k1b fm8 fm8Var, @k1b cub cubVar, boolean z, @k1b androidx.compose.foundation.layout.c.e eVar2, @k1b androidx.compose.foundation.layout.c.m mVar, @k1b cs5 cs5Var, boolean z2, @dza gm6<? super vl8, u1h> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        int i5;
        cub cubVar2;
        int i6;
        int i7;
        boolean z3;
        int i8;
        androidx.compose.foundation.layout.c.e eVar3;
        int i9;
        androidx.compose.foundation.layout.c.m mVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        androidx.compose.ui.e eVar4;
        fm8 fm8VarRememberLazyGridState;
        cub cubVarM420PaddingValues0680j_4;
        boolean z4;
        androidx.compose.foundation.layout.c.e end;
        androidx.compose.foundation.layout.c.m top;
        cs5 cs5VarFlingBehavior;
        boolean z5;
        androidx.compose.foundation.layout.c cVar;
        fm8 fm8Var2;
        boolean z6;
        androidx.compose.foundation.layout.c.e eVar5;
        cs5 cs5Var2;
        boolean z7;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(2123608858);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(uy6Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 == 0) {
            if ((i2 & 48) == 0) {
                i4 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
            }
            if ((i2 & 384) != 0) {
                i4 |= ((i3 & 4) == 0 || !jm2VarStartRestartGroup.changed(fm8Var)) ? 128 : 256;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    cubVar2 = cubVar;
                    if (jm2VarStartRestartGroup.changed(cubVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        z3 = z;
                        if (jm2VarStartRestartGroup.changed(z3)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if ((i3 & 32) == 0) {
                            eVar3 = eVar2;
                            int i15 = jm2VarStartRestartGroup.changed(eVar3) ? 131072 : 65536;
                            i4 |= i15;
                        } else {
                            eVar3 = eVar2;
                        }
                        i4 |= i15;
                    } else {
                        eVar3 = eVar2;
                    }
                    i9 = i3 & 64;
                    if (i9 != 0) {
                        i4 |= 1572864;
                        mVar2 = mVar;
                    } else {
                        mVar2 = mVar;
                        if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(mVar2)) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                            i4 |= i10;
                        }
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i11 = i3 & 256;
                    if (i11 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i4 |= i12;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i4 |= i13;
                        }
                        if ((i4 & 306783379) == 306783378 || !jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                if (i14 != 0) {
                                    eVar4 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar4 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fm8VarRememberLazyGridState = fm8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                z4 = i7 == 0 ? z3 : false;
                                if ((i3 & 32) != 0) {
                                    cVar = androidx.compose.foundation.layout.c.a;
                                    if (z4) {
                                        end = cVar.getEnd();
                                    } else {
                                        end = cVar.getStart();
                                    }
                                    i4 &= -458753;
                                } else {
                                    end = eVar3;
                                }
                                if (i9 != 0) {
                                    top = androidx.compose.foundation.layout.c.a.getTop();
                                } else {
                                    top = mVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i11 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z2;
                                }
                            } else {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 4) != 0) {
                                    i4 &= -897;
                                }
                                if ((i3 & 32) != 0) {
                                    i4 &= -458753;
                                }
                                if ((i3 & 128) != 0) {
                                    i4 &= -29360129;
                                }
                                eVar4 = eVar;
                                fm8VarRememberLazyGridState = fm8Var;
                                z5 = z2;
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                                z4 = z3;
                                top = mVar2;
                                end = eVar3;
                                cs5VarFlingBehavior = cs5Var;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                            }
                            int i16 = i4 >> 3;
                            jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i16 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i16 & 14) | androidx.profileinstaller.d.c.k | (i16 & 112) | (57344 & i4) | (3670016 & i16) | (29360128 & i16) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fm8Var2 = fm8VarRememberLazyGridState;
                            z6 = z4;
                            eVar5 = end;
                            cs5Var2 = cs5VarFlingBehavior;
                            z7 = z5;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar;
                            fm8Var2 = fm8Var;
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                            z6 = z3;
                            top = mVar2;
                            eVar5 = eVar3;
                            cs5Var2 = cs5Var;
                            z7 = z2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i17 = i4 >> 3;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i17 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i17 & 14) | androidx.profileinstaller.d.c.k | (i17 & 112) | (57344 & i4) | (3670016 & i17) | (29360128 & i17) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        eVar5 = end;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i18 = i4 >> 3;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i18 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i18 & 14) | androidx.profileinstaller.d.c.k | (i18 & 112) | (57344 & i4) | (3670016 & i18) | (29360128 & i18) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        eVar5 = end;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                z3 = z;
                if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if ((i3 & 32) == 0) {
                        eVar3 = eVar2;
                        if (jm2VarStartRestartGroup.changed(eVar3)) {
                        }
                        i4 |= i15;
                    } else {
                        eVar3 = eVar2;
                    }
                    i4 |= i15;
                } else {
                    eVar3 = eVar2;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    mVar2 = mVar;
                } else {
                    mVar2 = mVar;
                    if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i19 = i4 >> 3;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i19 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i19 & 14) | androidx.profileinstaller.d.c.k | (i19 & 112) | (57344 & i4) | (3670016 & i19) | (29360128 & i19) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        eVar5 = end;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i110 = i4 >> 3;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i110 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i110 & 14) | androidx.profileinstaller.d.c.k | (i110 & 112) | (57344 & i4) | (3670016 & i110) | (29360128 & i110) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        eVar5 = end;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i111 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i111 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i111 & 14) | androidx.profileinstaller.d.c.k | (i111 & 112) | (57344 & i4) | (3670016 & i111) | (29360128 & i111) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i112 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i112 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i112 & 14) | androidx.profileinstaller.d.c.k | (i112 & 112) | (57344 & i4) | (3670016 & i112) | (29360128 & i112) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            cubVar2 = cubVar;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if ((i3 & 32) == 0) {
                        eVar3 = eVar2;
                        if (jm2VarStartRestartGroup.changed(eVar3)) {
                        }
                        i4 |= i15;
                    } else {
                        eVar3 = eVar2;
                    }
                    i4 |= i15;
                } else {
                    eVar3 = eVar2;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    mVar2 = mVar;
                } else {
                    mVar2 = mVar;
                    if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i113 = i4 >> 3;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i113 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i113 & 14) | androidx.profileinstaller.d.c.k | (i113 & 112) | (57344 & i4) | (3670016 & i113) | (29360128 & i113) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        eVar5 = end;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i114 = i4 >> 3;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i114 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i114 & 14) | androidx.profileinstaller.d.c.k | (i114 & 112) | (57344 & i4) | (3670016 & i114) | (29360128 & i114) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        eVar5 = end;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i115 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i115 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i115 & 14) | androidx.profileinstaller.d.c.k | (i115 & 112) | (57344 & i4) | (3670016 & i115) | (29360128 & i115) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i116 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i116 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i116 & 14) | androidx.profileinstaller.d.c.k | (i116 & 112) | (57344 & i4) | (3670016 & i116) | (29360128 & i116) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z3 = z;
            if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if ((i3 & 32) == 0) {
                    eVar3 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                    }
                    i4 |= i15;
                } else {
                    eVar3 = eVar2;
                }
                i4 |= i15;
            } else {
                eVar3 = eVar2;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                mVar2 = mVar;
            } else {
                mVar2 = mVar;
                if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i117 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i117 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i117 & 14) | androidx.profileinstaller.d.c.k | (i117 & 112) | (57344 & i4) | (3670016 & i117) | (29360128 & i117) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i118 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i118 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i118 & 14) | androidx.profileinstaller.d.c.k | (i118 & 112) | (57344 & i4) | (3670016 & i118) | (29360128 & i118) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i119 = i4 >> 3;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i119 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i119 & 14) | androidx.profileinstaller.d.c.k | (i119 & 112) | (57344 & i4) | (3670016 & i119) | (29360128 & i119) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                eVar5 = end;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i1110 = i4 >> 3;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1110 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1110 & 14) | androidx.profileinstaller.d.c.k | (i1110 & 112) | (57344 & i4) | (3670016 & i1110) | (29360128 & i1110) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                eVar5 = end;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
            }
        }
        i4 |= 48;
        if ((i2 & 384) != 0) {
            i4 |= ((i3 & 4) == 0 || !jm2VarStartRestartGroup.changed(fm8Var)) ? 128 : 256;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                cubVar2 = cubVar;
                if (jm2VarStartRestartGroup.changed(cubVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if ((i3 & 32) == 0) {
                        eVar3 = eVar2;
                        if (jm2VarStartRestartGroup.changed(eVar3)) {
                        }
                        i4 |= i15;
                    } else {
                        eVar3 = eVar2;
                    }
                    i4 |= i15;
                } else {
                    eVar3 = eVar2;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    mVar2 = mVar;
                } else {
                    mVar2 = mVar;
                    if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i1111 = i4 >> 3;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1111 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1111 & 14) | androidx.profileinstaller.d.c.k | (i1111 & 112) | (57344 & i4) | (3670016 & i1111) | (29360128 & i1111) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        eVar5 = end;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar.getStart();
                                } else {
                                    end = cVar.getEnd();
                                }
                                i4 &= -458753;
                            } else {
                                end = eVar3;
                            }
                            if (i9 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                        }
                        int i1112 = i4 >> 3;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1112 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1112 & 14) | androidx.profileinstaller.d.c.k | (i1112 & 112) | (57344 & i4) | (3670016 & i1112) | (29360128 & i1112) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        eVar5 = end;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i1113 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1113 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1113 & 14) | androidx.profileinstaller.d.c.k | (i1113 & 112) | (57344 & i4) | (3670016 & i1113) | (29360128 & i1113) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i1114 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1114 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1114 & 14) | androidx.profileinstaller.d.c.k | (i1114 & 112) | (57344 & i4) | (3670016 & i1114) | (29360128 & i1114) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z3 = z;
            if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if ((i3 & 32) == 0) {
                    eVar3 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                    }
                    i4 |= i15;
                } else {
                    eVar3 = eVar2;
                }
                i4 |= i15;
            } else {
                eVar3 = eVar2;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                mVar2 = mVar;
            } else {
                mVar2 = mVar;
                if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i1115 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1115 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1115 & 14) | androidx.profileinstaller.d.c.k | (i1115 & 112) | (57344 & i4) | (3670016 & i1115) | (29360128 & i1115) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i1116 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1116 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1116 & 14) | androidx.profileinstaller.d.c.k | (i1116 & 112) | (57344 & i4) | (3670016 & i1116) | (29360128 & i1116) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i1117 = i4 >> 3;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1117 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1117 & 14) | androidx.profileinstaller.d.c.k | (i1117 & 112) | (57344 & i4) | (3670016 & i1117) | (29360128 & i1117) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                eVar5 = end;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i1118 = i4 >> 3;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1118 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1118 & 14) | androidx.profileinstaller.d.c.k | (i1118 & 112) | (57344 & i4) | (3670016 & i1118) | (29360128 & i1118) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                eVar5 = end;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        cubVar2 = cubVar;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                z3 = z;
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if ((i3 & 32) == 0) {
                    eVar3 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                    }
                    i4 |= i15;
                } else {
                    eVar3 = eVar2;
                }
                i4 |= i15;
            } else {
                eVar3 = eVar2;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                mVar2 = mVar;
            } else {
                mVar2 = mVar;
                if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i1119 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1119 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1119 & 14) | androidx.profileinstaller.d.c.k | (i1119 & 112) | (57344 & i4) | (3670016 & i1119) | (29360128 & i1119) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar.getStart();
                            } else {
                                end = cVar.getEnd();
                            }
                            i4 &= -458753;
                        } else {
                            end = eVar3;
                        }
                        if (i9 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                    }
                    int i11110 = i4 >> 3;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11110 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11110 & 14) | androidx.profileinstaller.d.c.k | (i11110 & 112) | (57344 & i4) | (3670016 & i11110) | (29360128 & i11110) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    eVar5 = end;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i11111 = i4 >> 3;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11111 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11111 & 14) | androidx.profileinstaller.d.c.k | (i11111 & 112) | (57344 & i4) | (3670016 & i11111) | (29360128 & i11111) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                eVar5 = end;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i11112 = i4 >> 3;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11112 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11112 & 14) | androidx.profileinstaller.d.c.k | (i11112 & 112) | (57344 & i4) | (3670016 & i11112) | (29360128 & i11112) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                eVar5 = end;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        z3 = z;
        if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            if ((i3 & 32) == 0) {
                eVar3 = eVar2;
                if (jm2VarStartRestartGroup.changed(eVar3)) {
                }
                i4 |= i15;
            } else {
                eVar3 = eVar2;
            }
            i4 |= i15;
        } else {
            eVar3 = eVar2;
        }
        i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 1572864;
            mVar2 = mVar;
        } else {
            mVar2 = mVar;
            if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(mVar2)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
        }
        if ((i2 & RecordingService.f) != 0) {
            i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
        }
        i11 = i3 & 256;
        if (i11 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (jm2VarStartRestartGroup.changed(z2)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i4 |= i12;
        }
        if ((i3 & 512) != 0) {
            if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i11113 = i4 >> 3;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11113 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11113 & 14) | androidx.profileinstaller.d.c.k | (i11113 & 112) | (57344 & i4) | (3670016 & i11113) | (29360128 & i11113) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                eVar5 = end;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar.getStart();
                        } else {
                            end = cVar.getEnd();
                        }
                        i4 &= -458753;
                    } else {
                        end = eVar3;
                    }
                    if (i9 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
                }
                int i11114 = i4 >> 3;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11114 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11114 & 14) | androidx.profileinstaller.d.c.k | (i11114 & 112) | (57344 & i4) | (3670016 & i11114) | (29360128 & i11114) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                eVar5 = end;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
            }
        }
        i4 |= 805306368;
        if ((i4 & 306783379) == 306783378) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fm8VarRememberLazyGridState = fm8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 == 0) {
                }
                if ((i3 & 32) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        end = cVar.getStart();
                    } else {
                        end = cVar.getEnd();
                    }
                    i4 &= -458753;
                } else {
                    end = eVar3;
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            } else {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fm8VarRememberLazyGridState = fm8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 == 0) {
                }
                if ((i3 & 32) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        end = cVar.getStart();
                    } else {
                        end = cVar.getEnd();
                    }
                    i4 &= -458753;
                } else {
                    end = eVar3;
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
            }
            int i11115 = i4 >> 3;
            jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11115 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11115 & 14) | androidx.profileinstaller.d.c.k | (i11115 & 112) | (57344 & i4) | (3670016 & i11115) | (29360128 & i11115) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            fm8Var2 = fm8VarRememberLazyGridState;
            z6 = z4;
            eVar5 = end;
            cs5Var2 = cs5VarFlingBehavior;
            z7 = z5;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fm8VarRememberLazyGridState = fm8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 == 0) {
                }
                if ((i3 & 32) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        end = cVar.getStart();
                    } else {
                        end = cVar.getEnd();
                    }
                    i4 &= -458753;
                } else {
                    end = eVar3;
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            } else {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fm8VarRememberLazyGridState = fm8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 == 0) {
                }
                if ((i3 & 32) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        end = cVar.getStart();
                    } else {
                        end = cVar.getEnd();
                    }
                    i4 &= -458753;
                } else {
                    end = eVar3;
                }
                if (i9 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2123608858, i4, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:126)");
            }
            int i11116 = i4 >> 3;
            jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberRowHeightSums(uy6Var, top, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11116 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11116 & 14) | androidx.profileinstaller.d.c.k | (i11116 & 112) | (57344 & i4) | (3670016 & i11116) | (29360128 & i11116) | ((i4 << 6) & 234881024) | ((i4 << 12) & 1879048192), (i4 >> 27) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            fm8Var2 = fm8VarRememberLazyGridState;
            z6 = z4;
            eVar5 = end;
            cs5Var2 = cs5VarFlingBehavior;
            z7 = z5;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var2, z7, gm6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0114  */
    /* JADX WARN: Code duplicated, block: B:105:0x0118  */
    /* JADX WARN: Code duplicated, block: B:107:0x0120  */
    /* JADX WARN: Code duplicated, block: B:108:0x0123  */
    /* JADX WARN: Code duplicated, block: B:112:0x0131  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x0156  */
    /* JADX WARN: Code duplicated, block: B:131:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0181  */
    /* JADX WARN: Code duplicated, block: B:133:0x0184  */
    /* JADX WARN: Code duplicated, block: B:136:0x018b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193  */
    /* JADX WARN: Code duplicated, block: B:139:0x0197  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:153:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01db  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:167:0x0247  */
    /* JADX WARN: Code duplicated, block: B:171:0x0255  */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0102  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void LazyVerticalGrid(@dza uy6 uy6Var, @k1b androidx.compose.ui.e eVar, @k1b fm8 fm8Var, @k1b cub cubVar, boolean z, @k1b androidx.compose.foundation.layout.c.m mVar, @k1b androidx.compose.foundation.layout.c.e eVar2, @k1b cs5 cs5Var, boolean z2, @dza gm6<? super vl8, u1h> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        int i5;
        cub cubVar2;
        int i6;
        int i7;
        boolean z3;
        int i8;
        androidx.compose.foundation.layout.c.m mVar2;
        int i9;
        androidx.compose.foundation.layout.c.e eVar3;
        int i10;
        int i11;
        int i12;
        int i13;
        androidx.compose.ui.e eVar4;
        fm8 fm8VarRememberLazyGridState;
        cub cubVarM420PaddingValues0680j_4;
        boolean z4;
        androidx.compose.foundation.layout.c.m bottom;
        androidx.compose.foundation.layout.c.e start;
        cs5 cs5VarFlingBehavior;
        boolean z5;
        androidx.compose.foundation.layout.c cVar;
        fm8 fm8Var2;
        boolean z6;
        androidx.compose.foundation.layout.c.m mVar3;
        cs5 cs5Var2;
        boolean z7;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1485410512);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(uy6Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 == 0) {
            if ((i2 & 48) == 0) {
                i4 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
            }
            if ((i2 & 384) != 0) {
                i4 |= ((i3 & 4) == 0 || !jm2VarStartRestartGroup.changed(fm8Var)) ? 128 : 256;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    cubVar2 = cubVar;
                    if (jm2VarStartRestartGroup.changed(cubVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        z3 = z;
                        if (jm2VarStartRestartGroup.changed(z3)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if ((i3 & 32) == 0) {
                            mVar2 = mVar;
                            int i15 = jm2VarStartRestartGroup.changed(mVar2) ? 131072 : 65536;
                            i4 |= i15;
                        } else {
                            mVar2 = mVar;
                        }
                        i4 |= i15;
                    } else {
                        mVar2 = mVar;
                    }
                    i9 = i3 & 64;
                    if (i9 != 0) {
                        i4 |= 1572864;
                        eVar3 = eVar2;
                    } else {
                        eVar3 = eVar2;
                        if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(eVar3)) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                            i4 |= i10;
                        }
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i11 = i3 & 256;
                    if (i11 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i4 |= i12;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i4 |= i13;
                        }
                        if ((i4 & 306783379) == 306783378 || !jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                if (i14 != 0) {
                                    eVar4 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar4 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fm8VarRememberLazyGridState = fm8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                z4 = i7 == 0 ? z3 : false;
                                if ((i3 & 32) != 0) {
                                    cVar = androidx.compose.foundation.layout.c.a;
                                    if (z4) {
                                        bottom = cVar.getBottom();
                                    } else {
                                        bottom = cVar.getTop();
                                    }
                                    i4 &= -458753;
                                } else {
                                    bottom = mVar2;
                                }
                                if (i9 != 0) {
                                    start = androidx.compose.foundation.layout.c.a.getStart();
                                } else {
                                    start = eVar3;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i11 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z2;
                                }
                            } else {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 4) != 0) {
                                    i4 &= -897;
                                }
                                if ((i3 & 32) != 0) {
                                    i4 &= -458753;
                                }
                                if ((i3 & 128) != 0) {
                                    i4 &= -29360129;
                                }
                                eVar4 = eVar;
                                fm8VarRememberLazyGridState = fm8Var;
                                z5 = z2;
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                                z4 = z3;
                                start = eVar3;
                                bottom = mVar2;
                                cs5VarFlingBehavior = cs5Var;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                            }
                            int i16 = i4 >> 3;
                            int i17 = i4 << 9;
                            jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i16 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i16 & 14) | androidx.profileinstaller.d.c.k | (i16 & 112) | (57344 & i4) | (3670016 & i16) | (29360128 & i16) | (234881024 & i17) | (i17 & 1879048192), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fm8Var2 = fm8VarRememberLazyGridState;
                            z6 = z4;
                            mVar3 = bottom;
                            cs5Var2 = cs5VarFlingBehavior;
                            z7 = z5;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar;
                            fm8Var2 = fm8Var;
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                            z6 = z3;
                            start = eVar3;
                            mVar3 = mVar2;
                            cs5Var2 = cs5Var;
                            z7 = z2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i18 = i4 >> 3;
                        int i19 = i4 << 9;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i18 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i18 & 14) | androidx.profileinstaller.d.c.k | (i18 & 112) | (57344 & i4) | (3670016 & i18) | (29360128 & i18) | (234881024 & i19) | (i19 & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i110 = i4 >> 3;
                        int i111 = i4 << 9;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i110 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i110 & 14) | androidx.profileinstaller.d.c.k | (i110 & 112) | (57344 & i4) | (3670016 & i110) | (29360128 & i110) | (234881024 & i111) | (i111 & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                z3 = z;
                if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if ((i3 & 32) == 0) {
                        mVar2 = mVar;
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                        }
                        i4 |= i15;
                    } else {
                        mVar2 = mVar;
                    }
                    i4 |= i15;
                } else {
                    mVar2 = mVar;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    eVar3 = eVar2;
                } else {
                    eVar3 = eVar2;
                    if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar3)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i112 = i4 >> 3;
                        int i113 = i4 << 9;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i112 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i112 & 14) | androidx.profileinstaller.d.c.k | (i112 & 112) | (57344 & i4) | (3670016 & i112) | (29360128 & i112) | (234881024 & i113) | (i113 & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i114 = i4 >> 3;
                        int i115 = i4 << 9;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i114 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i114 & 14) | androidx.profileinstaller.d.c.k | (i114 & 112) | (57344 & i4) | (3670016 & i114) | (29360128 & i114) | (234881024 & i115) | (i115 & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i116 = i4 >> 3;
                    int i117 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i116 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i116 & 14) | androidx.profileinstaller.d.c.k | (i116 & 112) | (57344 & i4) | (3670016 & i116) | (29360128 & i116) | (234881024 & i117) | (i117 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i118 = i4 >> 3;
                    int i119 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i118 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i118 & 14) | androidx.profileinstaller.d.c.k | (i118 & 112) | (57344 & i4) | (3670016 & i118) | (29360128 & i118) | (234881024 & i119) | (i119 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            cubVar2 = cubVar;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if ((i3 & 32) == 0) {
                        mVar2 = mVar;
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                        }
                        i4 |= i15;
                    } else {
                        mVar2 = mVar;
                    }
                    i4 |= i15;
                } else {
                    mVar2 = mVar;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    eVar3 = eVar2;
                } else {
                    eVar3 = eVar2;
                    if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar3)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i1110 = i4 >> 3;
                        int i1111 = i4 << 9;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1110 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1110 & 14) | androidx.profileinstaller.d.c.k | (i1110 & 112) | (57344 & i4) | (3670016 & i1110) | (29360128 & i1110) | (234881024 & i1111) | (i1111 & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i1112 = i4 >> 3;
                        int i1113 = i4 << 9;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1112 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1112 & 14) | androidx.profileinstaller.d.c.k | (i1112 & 112) | (57344 & i4) | (3670016 & i1112) | (29360128 & i1112) | (234881024 & i1113) | (i1113 & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1114 = i4 >> 3;
                    int i1115 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1114 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1114 & 14) | androidx.profileinstaller.d.c.k | (i1114 & 112) | (57344 & i4) | (3670016 & i1114) | (29360128 & i1114) | (234881024 & i1115) | (i1115 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1116 = i4 >> 3;
                    int i1117 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1116 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1116 & 14) | androidx.profileinstaller.d.c.k | (i1116 & 112) | (57344 & i4) | (3670016 & i1116) | (29360128 & i1116) | (234881024 & i1117) | (i1117 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z3 = z;
            if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if ((i3 & 32) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                    }
                    i4 |= i15;
                } else {
                    mVar2 = mVar;
                }
                i4 |= i15;
            } else {
                mVar2 = mVar;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                eVar3 = eVar2;
            } else {
                eVar3 = eVar2;
                if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1118 = i4 >> 3;
                    int i1119 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1118 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1118 & 14) | androidx.profileinstaller.d.c.k | (i1118 & 112) | (57344 & i4) | (3670016 & i1118) | (29360128 & i1118) | (234881024 & i1119) | (i1119 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i11110 = i4 >> 3;
                    int i11111 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11110 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11110 & 14) | androidx.profileinstaller.d.c.k | (i11110 & 112) | (57344 & i4) | (3670016 & i11110) | (29360128 & i11110) | (234881024 & i11111) | (i11111 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i11112 = i4 >> 3;
                int i11113 = i4 << 9;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11112 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11112 & 14) | androidx.profileinstaller.d.c.k | (i11112 & 112) | (57344 & i4) | (3670016 & i11112) | (29360128 & i11112) | (234881024 & i11113) | (i11113 & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                mVar3 = bottom;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i11114 = i4 >> 3;
                int i11115 = i4 << 9;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11114 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11114 & 14) | androidx.profileinstaller.d.c.k | (i11114 & 112) | (57344 & i4) | (3670016 & i11114) | (29360128 & i11114) | (234881024 & i11115) | (i11115 & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                mVar3 = bottom;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
            }
        }
        i4 |= 48;
        if ((i2 & 384) != 0) {
            i4 |= ((i3 & 4) == 0 || !jm2VarStartRestartGroup.changed(fm8Var)) ? 128 : 256;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                cubVar2 = cubVar;
                if (jm2VarStartRestartGroup.changed(cubVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if ((i3 & 32) == 0) {
                        mVar2 = mVar;
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                        }
                        i4 |= i15;
                    } else {
                        mVar2 = mVar;
                    }
                    i4 |= i15;
                } else {
                    mVar2 = mVar;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    eVar3 = eVar2;
                } else {
                    eVar3 = eVar2;
                    if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar3)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i11116 = i4 >> 3;
                        int i11117 = i4 << 9;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11116 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11116 & 14) | androidx.profileinstaller.d.c.k | (i11116 & 112) | (57344 & i4) | (3670016 & i11116) | (29360128 & i11116) | (234881024 & i11117) | (i11117 & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i14 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fm8VarRememberLazyGridState = fm8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -458753;
                            } else {
                                bottom = mVar2;
                            }
                            if (i9 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i11 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                        }
                        int i11118 = i4 >> 3;
                        int i11119 = i4 << 9;
                        jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11118 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11118 & 14) | androidx.profileinstaller.d.c.k | (i11118 & 112) | (57344 & i4) | (3670016 & i11118) | (29360128 & i11118) | (234881024 & i11119) | (i11119 & 1879048192), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fm8Var2 = fm8VarRememberLazyGridState;
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var2 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i111110 = i4 >> 3;
                    int i111111 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i111110 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i111110 & 14) | androidx.profileinstaller.d.c.k | (i111110 & 112) | (57344 & i4) | (3670016 & i111110) | (29360128 & i111110) | (234881024 & i111111) | (i111111 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i111112 = i4 >> 3;
                    int i111113 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i111112 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i111112 & 14) | androidx.profileinstaller.d.c.k | (i111112 & 112) | (57344 & i4) | (3670016 & i111112) | (29360128 & i111112) | (234881024 & i111113) | (i111113 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z3 = z;
            if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if ((i3 & 32) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                    }
                    i4 |= i15;
                } else {
                    mVar2 = mVar;
                }
                i4 |= i15;
            } else {
                mVar2 = mVar;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                eVar3 = eVar2;
            } else {
                eVar3 = eVar2;
                if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i111114 = i4 >> 3;
                    int i111115 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i111114 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i111114 & 14) | androidx.profileinstaller.d.c.k | (i111114 & 112) | (57344 & i4) | (3670016 & i111114) | (29360128 & i111114) | (234881024 & i111115) | (i111115 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i111116 = i4 >> 3;
                    int i111117 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i111116 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i111116 & 14) | androidx.profileinstaller.d.c.k | (i111116 & 112) | (57344 & i4) | (3670016 & i111116) | (29360128 & i111116) | (234881024 & i111117) | (i111117 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i111118 = i4 >> 3;
                int i111119 = i4 << 9;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i111118 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i111118 & 14) | androidx.profileinstaller.d.c.k | (i111118 & 112) | (57344 & i4) | (3670016 & i111118) | (29360128 & i111118) | (234881024 & i111119) | (i111119 & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                mVar3 = bottom;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i1111110 = i4 >> 3;
                int i1111111 = i4 << 9;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1111110 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1111110 & 14) | androidx.profileinstaller.d.c.k | (i1111110 & 112) | (57344 & i4) | (3670016 & i1111110) | (29360128 & i1111110) | (234881024 & i1111111) | (i1111111 & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                mVar3 = bottom;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        cubVar2 = cubVar;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                z3 = z;
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if ((i3 & 32) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                    }
                    i4 |= i15;
                } else {
                    mVar2 = mVar;
                }
                i4 |= i15;
            } else {
                mVar2 = mVar;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                eVar3 = eVar2;
            } else {
                eVar3 = eVar2;
                if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1111112 = i4 >> 3;
                    int i1111113 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1111112 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1111112 & 14) | androidx.profileinstaller.d.c.k | (i1111112 & 112) | (57344 & i4) | (3670016 & i1111112) | (29360128 & i1111112) | (234881024 & i1111113) | (i1111113 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fm8VarRememberLazyGridState = fm8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 == 0) {
                        }
                        if ((i3 & 32) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -458753;
                        } else {
                            bottom = mVar2;
                        }
                        if (i9 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                    }
                    int i1111114 = i4 >> 3;
                    int i1111115 = i4 << 9;
                    jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1111114 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1111114 & 14) | androidx.profileinstaller.d.c.k | (i1111114 & 112) | (57344 & i4) | (3670016 & i1111114) | (29360128 & i1111114) | (234881024 & i1111115) | (i1111115 & 1879048192), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fm8Var2 = fm8VarRememberLazyGridState;
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var2 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i1111116 = i4 >> 3;
                int i1111117 = i4 << 9;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1111116 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1111116 & 14) | androidx.profileinstaller.d.c.k | (i1111116 & 112) | (57344 & i4) | (3670016 & i1111116) | (29360128 & i1111116) | (234881024 & i1111117) | (i1111117 & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                mVar3 = bottom;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i1111118 = i4 >> 3;
                int i1111119 = i4 << 9;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i1111118 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i1111118 & 14) | androidx.profileinstaller.d.c.k | (i1111118 & 112) | (57344 & i4) | (3670016 & i1111118) | (29360128 & i1111118) | (234881024 & i1111119) | (i1111119 & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                mVar3 = bottom;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        z3 = z;
        if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            if ((i3 & 32) == 0) {
                mVar2 = mVar;
                if (jm2VarStartRestartGroup.changed(mVar2)) {
                }
                i4 |= i15;
            } else {
                mVar2 = mVar;
            }
            i4 |= i15;
        } else {
            mVar2 = mVar;
        }
        i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 1572864;
            eVar3 = eVar2;
        } else {
            eVar3 = eVar2;
            if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(eVar3)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
        }
        if ((i2 & RecordingService.f) != 0) {
            i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
        }
        i11 = i3 & 256;
        if (i11 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (jm2VarStartRestartGroup.changed(z2)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i4 |= i12;
        }
        if ((i3 & 512) != 0) {
            if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i11111110 = i4 >> 3;
                int i11111111 = i4 << 9;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11111110 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11111110 & 14) | androidx.profileinstaller.d.c.k | (i11111110 & 112) | (57344 & i4) | (3670016 & i11111110) | (29360128 & i11111110) | (234881024 & i11111111) | (i11111111 & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                mVar3 = bottom;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fm8VarRememberLazyGridState = fm8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 32) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -458753;
                    } else {
                        bottom = mVar2;
                    }
                    if (i9 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
                }
                int i11111112 = i4 >> 3;
                int i11111113 = i4 << 9;
                jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11111112 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11111112 & 14) | androidx.profileinstaller.d.c.k | (i11111112 & 112) | (57344 & i4) | (3670016 & i11111112) | (29360128 & i11111112) | (234881024 & i11111113) | (i11111113 & 1879048192), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fm8Var2 = fm8VarRememberLazyGridState;
                z6 = z4;
                mVar3 = bottom;
                cs5Var2 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
            }
        }
        i4 |= 805306368;
        if ((i4 & 306783379) == 306783378) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fm8VarRememberLazyGridState = fm8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 == 0) {
                }
                if ((i3 & 32) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    i4 &= -458753;
                } else {
                    bottom = mVar2;
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            } else {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fm8VarRememberLazyGridState = fm8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 == 0) {
                }
                if ((i3 & 32) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    i4 &= -458753;
                } else {
                    bottom = mVar2;
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
            }
            int i11111114 = i4 >> 3;
            int i11111115 = i4 << 9;
            jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11111114 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11111114 & 14) | androidx.profileinstaller.d.c.k | (i11111114 & 112) | (57344 & i4) | (3670016 & i11111114) | (29360128 & i11111114) | (234881024 & i11111115) | (i11111115 & 1879048192), (i4 >> 27) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            fm8Var2 = fm8VarRememberLazyGridState;
            z6 = z4;
            mVar3 = bottom;
            cs5Var2 = cs5VarFlingBehavior;
            z7 = z5;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fm8VarRememberLazyGridState = fm8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 == 0) {
                }
                if ((i3 & 32) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    i4 &= -458753;
                } else {
                    bottom = mVar2;
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            } else {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fm8VarRememberLazyGridState = gm8.rememberLazyGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fm8VarRememberLazyGridState = fm8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 == 0) {
                }
                if ((i3 & 32) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    i4 &= -458753;
                } else {
                    bottom = mVar2;
                }
                if (i9 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1485410512, i4, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:73)");
            }
            int i11111116 = i4 >> 3;
            int i11111117 = i4 << 9;
            jl8.LazyGrid(eVar4, fm8VarRememberLazyGridState, rememberColumnWidthSums(uy6Var, start, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i4 & 14) | ((i4 >> 15) & 112) | (i11111116 & androidx.mediarouter.media.j.b)), cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, bottom, start, gm6Var, jm2VarStartRestartGroup, (i4 & 7168) | (i11111116 & 14) | androidx.profileinstaller.d.c.k | (i11111116 & 112) | (57344 & i4) | (3670016 & i11111116) | (29360128 & i11111116) | (234881024 & i11111117) | (i11111117 & 1879048192), (i4 >> 27) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            fm8Var2 = fm8VarRememberLazyGridState;
            z6 = z4;
            mVar3 = bottom;
            cs5Var2 = cs5VarFlingBehavior;
            z7 = z5;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(uy6Var, eVar4, fm8Var2, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var2, z7, gm6Var, i2, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> calculateCellsCrossAxisSizeImpl(int i2, int i3, int i4) {
        int i5 = i2 - (i4 * (i3 - 1));
        int i6 = i5 / i3;
        int i7 = i5 % i3;
        ArrayList arrayList = new ArrayList(i3);
        int i8 = 0;
        while (i8 < i3) {
            arrayList.add(Integer.valueOf((i8 < i7 ? 1 : 0) + i6));
            i8++;
        }
        return arrayList;
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void items(@dza vl8 vl8Var, @dza List<? extends T> list, @k1b gm6<? super T, ? extends Object> gm6Var, @k1b wm6<? super il8, ? super T, vy6> wm6Var, @dza gm6<? super T, ? extends Object> gm6Var2, @dza en6<? super gl8, ? super T, ? super jm2, ? super Integer, u1h> en6Var) {
        vl8Var.items(list.size(), gm6Var != null ? new e(gm6Var, list) : null, wm6Var != null ? new f(wm6Var, list) : null, new g(gm6Var2, list), wk2.composableLambdaInstance(699646206, true, new h(en6Var, list)));
    }

    public static /* synthetic */ void items$default(vl8 vl8Var, List list, gm6 gm6Var, wm6 wm6Var, gm6 gm6Var2, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        if ((i2 & 4) != 0) {
            wm6Var = null;
        }
        if ((i2 & 8) != 0) {
            gm6Var2 = d.a;
        }
        vl8Var.items(list.size(), gm6Var != null ? new e(gm6Var, list) : null, wm6Var != null ? new f(wm6Var, list) : null, new g(gm6Var2, list), wk2.composableLambdaInstance(699646206, true, new h(en6Var, list)));
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void itemsIndexed(@dza vl8 vl8Var, @dza List<? extends T> list, @k1b wm6<? super Integer, ? super T, ? extends Object> wm6Var, @k1b an6<? super il8, ? super Integer, ? super T, vy6> an6Var, @dza wm6<? super Integer, ? super T, ? extends Object> wm6Var2, @dza hn6<? super gl8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var) {
        vl8Var.items(list.size(), wm6Var != null ? new o(wm6Var, list) : null, an6Var != null ? new p(an6Var, list) : null, new q(wm6Var2, list), wk2.composableLambdaInstance(1229287273, true, new r(hn6Var, list)));
    }

    public static /* synthetic */ void itemsIndexed$default(vl8 vl8Var, List list, wm6 wm6Var, an6 an6Var, wm6 wm6Var2, hn6 hn6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = null;
        }
        if ((i2 & 4) != 0) {
            an6Var = null;
        }
        if ((i2 & 8) != 0) {
            wm6Var2 = n.a;
        }
        vl8Var.items(list.size(), wm6Var != null ? new o(wm6Var, list) : null, an6Var != null ? new p(an6Var, list) : null, new q(wm6Var2, list), wk2.composableLambdaInstance(1229287273, true, new r(hn6Var, list)));
    }

    @rk2
    private static final am8 rememberColumnWidthSums(uy6 uy6Var, androidx.compose.foundation.layout.c.e eVar, cub cubVar, jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1632454918, i2, -1, "androidx.compose.foundation.lazy.grid.rememberColumnWidthSums (LazyGridDsl.kt:148)");
        }
        boolean z = ((((i2 & 14) ^ 6) > 4 && jm2Var.changed(uy6Var)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && jm2Var.changed(eVar)) || (i2 & 48) == 32) | ((((i2 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(cubVar)) || (i2 & 384) == 256);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new wy6(new w(cubVar, uy6Var, eVar));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        am8 am8Var = (am8) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return am8Var;
    }

    @rk2
    private static final am8 rememberRowHeightSums(uy6 uy6Var, androidx.compose.foundation.layout.c.m mVar, cub cubVar, jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-741512409, i2, -1, "androidx.compose.foundation.lazy.grid.rememberRowHeightSums (LazyGridDsl.kt:181)");
        }
        boolean z = ((((i2 & 14) ^ 6) > 4 && jm2Var.changed(uy6Var)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && jm2Var.changed(mVar)) || (i2 & 48) == 32) | ((((i2 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(cubVar)) || (i2 & 384) == 256);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new wy6(new x(cubVar, uy6Var, mVar));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        am8 am8Var = (am8) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return am8Var;
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void items(@dza vl8 vl8Var, @dza T[] tArr, @k1b gm6<? super T, ? extends Object> gm6Var, @k1b wm6<? super il8, ? super T, vy6> wm6Var, @dza gm6<? super T, ? extends Object> gm6Var2, @dza en6<? super gl8, ? super T, ? super jm2, ? super Integer, u1h> en6Var) {
        vl8Var.items(tArr.length, gm6Var != null ? new j(gm6Var, tArr) : null, wm6Var != null ? new k(wm6Var, tArr) : null, new l(gm6Var2, tArr), wk2.composableLambdaInstance(407562193, true, new c(en6Var, tArr)));
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void itemsIndexed(@dza vl8 vl8Var, @dza T[] tArr, @k1b wm6<? super Integer, ? super T, ? extends Object> wm6Var, @k1b an6<? super il8, ? super Integer, ? super T, vy6> an6Var, @dza wm6<? super Integer, ? super T, ? extends Object> wm6Var2, @dza hn6<? super gl8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var) {
        vl8Var.items(tArr.length, wm6Var != null ? new t(wm6Var, tArr) : null, an6Var != null ? new u(an6Var, tArr) : null, new v(wm6Var2, tArr), wk2.composableLambdaInstance(-911455938, true, new m(hn6Var, tArr)));
    }

    public static /* synthetic */ void items$default(vl8 vl8Var, Object[] objArr, gm6 gm6Var, wm6 wm6Var, gm6 gm6Var2, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        if ((i2 & 4) != 0) {
            wm6Var = null;
        }
        if ((i2 & 8) != 0) {
            gm6Var2 = i.a;
        }
        vl8Var.items(objArr.length, gm6Var != null ? new j(gm6Var, objArr) : null, wm6Var != null ? new k(wm6Var, objArr) : null, new l(gm6Var2, objArr), wk2.composableLambdaInstance(407562193, true, new c(en6Var, objArr)));
    }

    public static /* synthetic */ void itemsIndexed$default(vl8 vl8Var, Object[] objArr, wm6 wm6Var, an6 an6Var, wm6 wm6Var2, hn6 hn6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = null;
        }
        if ((i2 & 4) != 0) {
            an6Var = null;
        }
        if ((i2 & 8) != 0) {
            wm6Var2 = s.a;
        }
        vl8Var.items(objArr.length, wm6Var != null ? new t(wm6Var, objArr) : null, an6Var != null ? new u(an6Var, objArr) : null, new v(wm6Var2, objArr), wk2.composableLambdaInstance(-911455938, true, new m(hn6Var, objArr)));
    }
}
