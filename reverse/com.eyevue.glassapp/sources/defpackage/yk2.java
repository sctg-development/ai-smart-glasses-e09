package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComposableLambdaN.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambdaN.jvm.kt\nandroidx/compose/runtime/internal/ComposableLambdaNImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,193:1\n37#2,2:194\n*S KotlinDebug\n*F\n+ 1 ComposableLambdaN.jvm.kt\nandroidx/compose/runtime/internal/ComposableLambdaNImpl\n*L\n113#1:194,2\n*E\n"})
@edf
public final class yk2 implements xk2 {
    public static final int m = 0;
    public final int a;
    public final boolean b;
    public final int c;

    @k1b
    public Object d;

    @k1b
    public mad e;

    @k1b
    public List<mad> f;

    @p9f({"SMAP\nComposableLambdaN.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambdaN.jvm.kt\nandroidx/compose/runtime/internal/ComposableLambdaNImpl$invoke$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,193:1\n37#2,2:194\n*S KotlinDebug\n*F\n+ 1 ComposableLambdaN.jvm.kt\nandroidx/compose/runtime/internal/ComposableLambdaNImpl$invoke$1\n*L\n124#1:194,2\n*E\n"})
    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object[] a;
        public final /* synthetic */ int b;
        public final /* synthetic */ yk2 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object[] objArr, int i, yk2 yk2Var) {
            super(2);
            this.a = objArr;
            this.b = i;
            this.c = yk2Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@dza jm2 jm2Var, int i) {
            Object[] array = a80.slice(this.a, y6d.until(0, this.b)).toArray(new Object[0]);
            Object obj = this.a[this.b + 1];
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iUpdateChangedFlags = oad.updateChangedFlags(((Integer) obj).intValue());
            int length = (this.a.length - this.b) - 2;
            Object[] objArr = new Object[length];
            for (int i2 = 0; i2 < length; i2++) {
                Object obj2 = this.a[this.b + 2 + i2];
                t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                objArr[i2] = Integer.valueOf(oad.updateChangedFlags(((Integer) obj2).intValue()));
            }
            yk2 yk2Var = this.c;
            icf icfVar = new icf(4);
            icfVar.addSpread(array);
            icfVar.add(jm2Var);
            icfVar.add(Integer.valueOf(iUpdateChangedFlags | 1));
            icfVar.addSpread(objArr);
            yk2Var.invoke(icfVar.toArray(new Object[icfVar.size()]));
        }
    }

    public yk2(int i, boolean z, int i2) {
        this.a = i;
        this.b = z;
        this.c = i2;
    }

    private final int realParamCount(int i) {
        int i2 = i - 2;
        for (int i3 = 1; i3 * 10 < i2; i3++) {
            i2--;
        }
        return i2;
    }

    private final void trackRead(jm2 jm2Var) {
        mad recomposeScope;
        if (!this.b || (recomposeScope = jm2Var.getRecomposeScope()) == null) {
            return;
        }
        jm2Var.recordUsed(recomposeScope);
        if (wk2.replacableWith(this.e, recomposeScope)) {
            this.e = recomposeScope;
            return;
        }
        List<mad> list = this.f;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add(recomposeScope);
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (wk2.replacableWith(list.get(i), recomposeScope)) {
                list.set(i, recomposeScope);
                return;
            }
        }
        list.add(recomposeScope);
    }

    private final void trackWrite() {
        if (this.b) {
            mad madVar = this.e;
            if (madVar != null) {
                madVar.invalidate();
                this.e = null;
            }
            List<mad> list = this.f;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).invalidate();
                }
                list.clear();
            }
        }
    }

    @Override // defpackage.co6, defpackage.xn6
    public int getArity() {
        return this.c;
    }

    public final int getKey() {
        return this.a;
    }

    @Override // defpackage.co6
    @k1b
    public Object invoke(@dza Object... objArr) {
        int iRealParamCount = realParamCount(objArr.length);
        Object obj = objArr[iRealParamCount];
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.Composer");
        Object[] array = a80.slice(objArr, y6d.until(0, objArr.length - 1)).toArray(new Object[0]);
        Object obj2 = objArr[objArr.length - 1];
        t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        jm2 jm2VarStartRestartGroup = ((jm2) obj).startRestartGroup(this.a);
        trackRead(jm2VarStartRestartGroup);
        int iDifferentBits = iIntValue | (jm2VarStartRestartGroup.changed(this) ? wk2.differentBits(iRealParamCount) : wk2.sameBits(iRealParamCount));
        Object obj3 = this.d;
        t08.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>");
        icf icfVar = new icf(2);
        icfVar.addSpread(array);
        icfVar.add(Integer.valueOf(iDifferentBits));
        Object objInvoke = ((co6) obj3).invoke(icfVar.toArray(new Object[icfVar.size()]));
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(objArr, iRealParamCount, this));
        }
        return objInvoke;
    }

    public final void update(@dza Object obj) {
        if (t08.areEqual(obj, this.d)) {
            return;
        }
        boolean z = this.d == null;
        t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>");
        this.d = (co6) obj;
        if (z) {
            return;
        }
        trackWrite();
    }
}
