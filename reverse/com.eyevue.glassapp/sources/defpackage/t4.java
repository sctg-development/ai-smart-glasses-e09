package defpackage;

import defpackage.v4;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nAbstractSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,130:1\n27#2:131\n27#2:133\n27#2:136\n16#3:132\n16#3:134\n16#3:137\n1#4:135\n13346#5,2:138\n*S KotlinDebug\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n*L\n27#1:131\n42#1:133\n73#1:136\n27#1:132\n42#1:134\n73#1:137\n92#1:138,2\n*E\n"})
public abstract class t4<S extends v4<?>> {

    @k1b
    public S[] a;
    public int b;
    public int c;

    @k1b
    public yof d;

    @dza
    public final S a() {
        S s;
        yof yofVar;
        synchronized (this) {
            try {
                S[] sArr = this.a;
                if (sArr == null) {
                    sArr = (S[]) createSlotArray(2);
                    this.a = sArr;
                } else if (this.b >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.a = (S[]) ((v4[]) objArrCopyOf);
                    sArr = (S[]) ((v4[]) objArrCopyOf);
                }
                int i = this.c;
                do {
                    s = sArr[i];
                    if (s == null) {
                        s = (S) createSlot();
                        sArr[i] = s;
                    }
                    i++;
                    if (i >= sArr.length) {
                        i = 0;
                    }
                    t08.checkNotNull(s, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!s.allocateLocked(this));
                this.c = i;
                this.b++;
                yofVar = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (yofVar != null) {
            yofVar.increment(1);
        }
        return s;
    }

    public final void b(@dza gm6<? super S, u1h> gm6Var) {
        v4[] v4VarArr;
        if (this.b == 0 || (v4VarArr = this.a) == null) {
            return;
        }
        for (v4 v4Var : v4VarArr) {
            if (v4Var != null) {
                gm6Var.invoke(v4Var);
            }
        }
    }

    public final void c(@dza S s) {
        yof yofVar;
        int i;
        uy2<u1h>[] uy2VarArrFreeLocked;
        synchronized (this) {
            try {
                int i2 = this.b - 1;
                this.b = i2;
                yofVar = this.d;
                if (i2 == 0) {
                    this.c = 0;
                }
                t08.checkNotNull(s, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                uy2VarArrFreeLocked = s.freeLocked(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (uy2<u1h> uy2Var : uy2VarArrFreeLocked) {
            if (uy2Var != null) {
                lpd.a aVar = lpd.b;
                uy2Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
            }
        }
        if (yofVar != null) {
            yofVar.increment(-1);
        }
    }

    @dza
    public abstract S createSlot();

    @dza
    public abstract S[] createSlotArray(int i);

    public final int d() {
        return this.b;
    }

    @k1b
    public final S[] e() {
        return this.a;
    }

    @dza
    public final eff<Integer> getSubscriptionCount() {
        yof yofVar;
        synchronized (this) {
            yofVar = this.d;
            if (yofVar == null) {
                yofVar = new yof(this.b);
                this.d = yofVar;
            }
        }
        return yofVar;
    }
}
