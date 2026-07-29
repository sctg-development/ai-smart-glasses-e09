package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSharingStarted.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharingStarted.kt\nkotlinx/coroutines/flow/StartedWhileSubscribed\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
public final class uef implements mre {
    public final long b;
    public final long c;

    @si3(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", i = {1, 2, 3}, l = {uq9.D1, 176, 178, 179, 181}, m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, s = {"L$0", "L$0", "L$0"})
    public static final class a extends yrf implements an6<dv5<? super kre>, Integer, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ int c;

        public a(uy2<? super a> uy2Var) {
            super(3, uy2Var);
        }

        public final Object invoke(dv5<? super kre> dv5Var, int i, uy2<? super u1h> uy2Var) {
            a aVar = uef.this.new a(uy2Var);
            aVar.b = dv5Var;
            aVar.c = i;
            return aVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:28:0x007c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x008d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x009b A[RETURN] */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            dv5 dv5Var;
            kre kreVar;
            long j;
            kre kreVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        dv5Var = (dv5) this.b;
                        opd.throwOnFailure(obj);
                        if (uef.this.c > 0) {
                            kreVar = kre.STOP;
                            this.b = dv5Var;
                            this.a = 3;
                            if (dv5Var.emit(kreVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            j = uef.this.c;
                            this.b = dv5Var;
                            this.a = 4;
                            if (qw3.delay(j, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (i == 3) {
                        dv5Var = (dv5) this.b;
                        opd.throwOnFailure(obj);
                        j = uef.this.c;
                        this.b = dv5Var;
                        this.a = 4;
                        if (qw3.delay(j, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i == 4) {
                        dv5Var = (dv5) this.b;
                        opd.throwOnFailure(obj);
                    } else if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kreVar2 = kre.STOP_AND_RESET_REPLAY_CACHE;
                    this.b = null;
                    this.a = 5;
                    if (dv5Var.emit(kreVar2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                opd.throwOnFailure(obj);
            } else {
                opd.throwOnFailure(obj);
                dv5Var = (dv5) this.b;
                if (this.c > 0) {
                    kre kreVar3 = kre.START;
                    this.a = 1;
                    if (dv5Var.emit(kreVar3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    long j2 = uef.this.b;
                    this.b = dv5Var;
                    this.a = 2;
                    if (qw3.delay(j2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (uef.this.c > 0) {
                        kreVar = kre.STOP;
                        this.b = dv5Var;
                        this.a = 3;
                        if (dv5Var.emit(kreVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j = uef.this.c;
                        this.b = dv5Var;
                        this.a = 4;
                        if (qw3.delay(j, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    kreVar2 = kre.STOP_AND_RESET_REPLAY_CACHE;
                    this.b = null;
                    this.a = 5;
                    if (dv5Var.emit(kreVar2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return u1h.a;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(dv5<? super kre> dv5Var, Integer num, uy2<? super u1h> uy2Var) {
            return invoke(dv5Var, num.intValue(), uy2Var);
        }
    }

    @si3(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<kre, uy2<? super Boolean>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            b bVar = new b(uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(kre kreVar, uy2<? super Boolean> uy2Var) {
            return ((b) create(kreVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxBoolean(((kre) this.b) != kre.START);
        }
    }

    public uef(long j, long j2) {
        this.b = j;
        this.c = j2;
        if (j < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j + " ms) cannot be negative").toString());
        }
        if (j2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j2 + " ms) cannot be negative").toString());
    }

    @Override // defpackage.mre
    @dza
    public iu5<kre> command(@dza eff<Integer> effVar) {
        return mv5.distinctUntilChanged(mv5.dropWhile(mv5.transformLatest(effVar, new a(null)), new b(null)));
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof uef) {
            uef uefVar = (uef) obj;
            if (this.b == uefVar.b && this.c == uefVar.c) {
                return true;
            }
        }
        return false;
    }

    @cf7
    public int hashCode() {
        return (Long.hashCode(this.b) * 31) + Long.hashCode(this.c);
    }

    @dza
    public String toString() {
        List listCreateListBuilder = s82.createListBuilder(2);
        if (this.b > 0) {
            listCreateListBuilder.add("stopTimeout=" + this.b + "ms");
        }
        if (this.c < Long.MAX_VALUE) {
            listCreateListBuilder.add("replayExpiration=" + this.c + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + d92.joinToString$default(s82.build(listCreateListBuilder), null, null, null, 0, null, null, 63, null) + ')';
    }
}
