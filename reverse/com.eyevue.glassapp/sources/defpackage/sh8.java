package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLatch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Latch.kt\nandroidx/compose/runtime/Latch\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,91:1\n89#2:92\n89#2:93\n89#2:94\n89#2:104\n314#3,9:95\n323#3,2:105\n*S KotlinDebug\n*F\n+ 1 Latch.kt\nandroidx/compose/runtime/Latch\n*L\n39#1:92\n51#1:93\n57#1:94\n79#1:104\n78#1:95,9\n78#1:105,2\n*E\n"})
public final class sh8 {
    public static final int e = 8;

    @dza
    public final Object a = new Object();

    @dza
    public List<uy2<u1h>> b = new ArrayList();

    @dza
    public List<uy2<u1h>> c = new ArrayList();
    public boolean d = true;

    @p9f({"SMAP\nLatch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Latch.kt\nandroidx/compose/runtime/Latch$await$2$2\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,91:1\n89#2:92\n*S KotlinDebug\n*F\n+ 1 Latch.kt\nandroidx/compose/runtime/Latch$await$2$2\n*L\n84#1:92\n*E\n"})
    public static final class a extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ ko1<u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ko1<? super u1h> ko1Var) {
            super(1);
            this.b = ko1Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            Object obj = sh8.this.a;
            sh8 sh8Var = sh8.this;
            ko1<u1h> ko1Var = this.b;
            synchronized (obj) {
                sh8Var.b.remove(ko1Var);
                u1h u1hVar = u1h.a;
            }
        }
    }

    @k1b
    public final Object await(@dza uy2<? super u1h> uy2Var) {
        if (isOpen()) {
            return u1h.a;
        }
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        synchronized (this.a) {
            this.b.add(mo1Var);
        }
        mo1Var.invokeOnCancellation(new a(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    public final void closeLatch() {
        synchronized (this.a) {
            this.d = false;
            u1h u1hVar = u1h.a;
        }
    }

    public final boolean isOpen() {
        boolean z;
        synchronized (this.a) {
            z = this.d;
        }
        return z;
    }

    public final void openLatch() {
        synchronized (this.a) {
            try {
                if (isOpen()) {
                    return;
                }
                List<uy2<u1h>> list = this.b;
                this.b = this.c;
                this.c = list;
                this.d = true;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    uy2<u1h> uy2Var = list.get(i);
                    lpd.a aVar = lpd.b;
                    uy2Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
                }
                list.clear();
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <R> R withClosed(@dza dm6<? extends R> dm6Var) {
        closeLatch();
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            openLatch();
            wp7.finallyEnd(1);
        }
    }
}
