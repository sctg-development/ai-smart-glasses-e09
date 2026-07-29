package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMigration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Migration.kt\nkotlinx/coroutines/flow/FlowKt__MigrationKt\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,492:1\n189#2:493\n*S KotlinDebug\n*F\n+ 1 Migration.kt\nkotlinx/coroutines/flow/FlowKt__MigrationKt\n*L\n431#1:493\n*E\n"})
public final /* synthetic */ class ew5 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$delayEach$1", f = "Migration.kt", i = {}, l = {svg.c.u}, m = "invokeSuspend", n = {}, s = {})
    public static final class a<T> extends yrf implements wm6<T, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = j;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new a(this.b, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(T t, uy2<? super u1h> uy2Var) {
            return ((a) create(t, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                long j = this.b;
                this.a = 1;
                if (qw3.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$delayFlow$1", f = "Migration.kt", i = {}, l = {411}, m = "invokeSuspend", n = {}, s = {})
    public static final class b<T> extends yrf implements wm6<dv5<? super T>, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.b = j;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new b(this.b, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            return ((b) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                long j = this.b;
                this.a = 1;
                if (qw3.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$onErrorReturn$2", f = "Migration.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
    public static final class c<T> extends yrf implements an6<dv5<? super T>, Throwable, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ gm6<Throwable, Boolean> d;
        public final /* synthetic */ T e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(gm6<? super Throwable, Boolean> gm6Var, T t, uy2<? super c> uy2Var) {
            super(3, uy2Var);
            this.d = gm6Var;
            this.e = t;
        }

        @Override // defpackage.an6
        public final Object invoke(dv5<? super T> dv5Var, Throwable th, uy2<? super u1h> uy2Var) {
            c cVar = new c(this.d, this.e, uy2Var);
            cVar.b = dv5Var;
            cVar.c = th;
            return cVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                Throwable th = (Throwable) this.c;
                if (!this.d.invoke(th).booleanValue()) {
                    throw th;
                }
                T t = this.e;
                this.b = null;
                this.a = 1;
                if (dv5Var.emit(t, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$switchMap$$inlined$flatMapLatest$1", f = "Migration.kt", i = {}, l = {u0d.w, u0d.w}, m = "invokeSuspend", n = {}, s = {})
    public static final class d<R, T> extends yrf implements an6<dv5<? super R>, T, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ wm6 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(wm6 wm6Var, uy2 uy2Var) {
            super(3, uy2Var);
            this.d = wm6Var;
        }

        @Override // defpackage.an6
        public final Object invoke(dv5<? super R> dv5Var, T t, uy2<? super u1h> uy2Var) {
            d dVar = new d(this.d, uy2Var);
            dVar.b = dv5Var;
            dVar.c = t;
            return dVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            dv5 dv5Var;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    dv5Var = (dv5) this.b;
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            dv5Var = (dv5) this.b;
            Object obj2 = this.c;
            wm6 wm6Var = this.d;
            this.b = dv5Var;
            this.a = 1;
            obj = wm6Var.invoke(obj2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.b = null;
            this.a = 2;
            if (mv5.emitAll(dv5Var, (iu5) obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'cache()' is 'shareIn' with unlimited replay and 'started = SharingStarted.Lazily' argument'", replaceWith = @bkd(expression = "this.shareIn(scope, started = SharingStarted.Lazily, replay = Int.MAX_VALUE)", imports = {}))
    @dza
    public static final <T> iu5<T> cache(@dza iu5<? extends T> iu5Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @bkd(expression = "this.combine(other, transform)", imports = {}))
    @dza
    public static final <T1, T2, R> iu5<R> combineLatest(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var) {
        return mv5.combine(iu5Var, iu5Var2, an6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'compose' is 'let'", replaceWith = @bkd(expression = "let(transformer)", imports = {}))
    @dza
    public static final <T, R> iu5<R> compose(@dza iu5<? extends T> iu5Var, @dza gm6<? super iu5<? extends T>, ? extends iu5<? extends R>> gm6Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith = @bkd(expression = "flatMapConcat(mapper)", imports = {}))
    @dza
    public static final <T, R> iu5<R> concatMap(@dza iu5<? extends T> iu5Var, @dza gm6<? super T, ? extends iu5<? extends R>> gm6Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith = @bkd(expression = "onCompletion { emit(value) }", imports = {}))
    @dza
    public static final <T> iu5<T> concatWith(@dza iu5<? extends T> iu5Var, T t) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Use 'onEach { delay(timeMillis) }'", replaceWith = @bkd(expression = "onEach { delay(timeMillis) }", imports = {}))
    @dza
    public static final <T> iu5<T> delayEach(@dza iu5<? extends T> iu5Var, long j) {
        return mv5.onEach(iu5Var, new a(j, null));
    }

    @qz3(level = uz3.ERROR, message = "Use 'onStart { delay(timeMillis) }'", replaceWith = @bkd(expression = "onStart { delay(timeMillis) }", imports = {}))
    @dza
    public static final <T> iu5<T> delayFlow(@dza iu5<? extends T> iu5Var, long j) {
        return mv5.onStart(iu5Var, new b(j, null));
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue is 'flatMapConcat'", replaceWith = @bkd(expression = "flatMapConcat(mapper)", imports = {}))
    @dza
    public static final <T, R> iu5<R> flatMap(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'flatten' is 'flattenConcat'", replaceWith = @bkd(expression = "flattenConcat()", imports = {}))
    @dza
    public static final <T> iu5<T> flatten(@dza iu5<? extends iu5<? extends T>> iu5Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'forEach' is 'collect'", replaceWith = @bkd(expression = "collect(action)", imports = {}))
    public static final <T> void forEach(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'merge' is 'flattenConcat'", replaceWith = @bkd(expression = "flattenConcat()", imports = {}))
    @dza
    public static final <T> iu5<T> merge(@dza iu5<? extends iu5<? extends T>> iu5Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @dza
    public static final Void noImpl() {
        throw new UnsupportedOperationException("Not implemented, should not be called");
    }

    @qz3(level = uz3.ERROR, message = "Collect flow in the desired context instead")
    @dza
    public static final <T> iu5<T> observeOn(@dza iu5<? extends T> iu5Var, @dza y03 y03Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @bkd(expression = "catch { emitAll(fallback) }", imports = {}))
    @dza
    public static final <T> iu5<T> onErrorResume(@dza iu5<? extends T> iu5Var, @dza iu5<? extends T> iu5Var2) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @bkd(expression = "catch { emitAll(fallback) }", imports = {}))
    @dza
    public static final <T> iu5<T> onErrorResumeNext(@dza iu5<? extends T> iu5Var, @dza iu5<? extends T> iu5Var2) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith = @bkd(expression = "catch { emit(fallback) }", imports = {}))
    @dza
    public static final <T> iu5<T> onErrorReturn(@dza iu5<? extends T> iu5Var, T t) {
        mv5.noImpl();
        throw new bg8();
    }

    public static /* synthetic */ iu5 onErrorReturn$default(iu5 iu5Var, Object obj, gm6 gm6Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            gm6Var = new gm6() { // from class: dw5
                @Override // defpackage.gm6
                public final Object invoke(Object obj3) {
                    return Boolean.valueOf(ew5.onErrorReturn$lambda$0$FlowKt__MigrationKt((Throwable) obj3));
                }
            };
        }
        return mv5.onErrorReturn(iu5Var, obj, gm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onErrorReturn$lambda$0$FlowKt__MigrationKt(Throwable th) {
        return true;
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'publish()' is 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \npublish().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @bkd(expression = "this.shareIn(scope, 0)", imports = {}))
    @dza
    public static final <T> iu5<T> publish(@dza iu5<? extends T> iu5Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Collect flow in the desired context instead")
    @dza
    public static final <T> iu5<T> publishOn(@dza iu5<? extends T> iu5Var, @dza y03 y03Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'replay()' is 'shareIn' with unlimited replay. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @bkd(expression = "this.shareIn(scope, Int.MAX_VALUE)", imports = {}))
    @dza
    public static final <T> iu5<T> replay(@dza iu5<? extends T> iu5Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow has less verbose 'scan' shortcut", replaceWith = @bkd(expression = "scan(initial, operation)", imports = {}))
    @dza
    public static final <T, R> iu5<R> scanFold(@dza iu5<? extends T> iu5Var, R r, @lf1 @dza an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "'scanReduce' was renamed to 'runningReduce' to be consistent with Kotlin standard library", replaceWith = @bkd(expression = "runningReduce(operation)", imports = {}))
    @dza
    public static final <T> iu5<T> scanReduce(@dza iu5<? extends T> iu5Var, @dza an6<? super T, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        return mv5.runningReduce(iu5Var, an6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'skip' is 'drop'", replaceWith = @bkd(expression = "drop(count)", imports = {}))
    @dza
    public static final <T> iu5<T> skip(@dza iu5<? extends T> iu5Var, int i) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith = @bkd(expression = "onStart { emit(value) }", imports = {}))
    @dza
    public static final <T> iu5<T> startWith(@dza iu5<? extends T> iu5Var, T t) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void subscribe(@dza iu5<? extends T> iu5Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Use 'flowOn' instead")
    @dza
    public static final <T> iu5<T> subscribeOn(@dza iu5<? extends T> iu5Var, @dza y03 y03Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith = @bkd(expression = "this.flatMapLatest(transform)", imports = {}))
    @dza
    public static final <T, R> iu5<R> switchMap(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        return mv5.transformLatest(iu5Var, new d(wm6Var, null));
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @bkd(expression = "combine(this, other, other2, transform)", imports = {}))
    @dza
    public static final <T1, T2, T3, R> iu5<R> combineLatest(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza en6<? super T1, ? super T2, ? super T3, ? super uy2<? super R>, ? extends Object> en6Var) {
        return mv5.combine(iu5Var, iu5Var2, iu5Var3, en6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { if (it == null) emitAll(other) }'", replaceWith = @bkd(expression = "onCompletion { if (it == null) emitAll(other) }", imports = {}))
    @dza
    public static final <T> iu5<T> concatWith(@dza iu5<? extends T> iu5Var, @dza iu5<? extends T> iu5Var2) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith = @bkd(expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }", imports = {}))
    @dza
    public static final <T> iu5<T> onErrorReturn(@dza iu5<? extends T> iu5Var, T t, @dza gm6<? super Throwable, Boolean> gm6Var) {
        return mv5.m3309catch(iu5Var, new c(gm6Var, t, null));
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'publish(bufferSize)' is 'buffer' followed by 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \npublish().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @bkd(expression = "this.buffer(bufferSize).shareIn(scope, 0)", imports = {}))
    @dza
    public static final <T> iu5<T> publish(@dza iu5<? extends T> iu5Var, int i) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'replay(bufferSize)' is 'shareIn' with the specified replay parameter. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @bkd(expression = "this.shareIn(scope, bufferSize)", imports = {}))
    @dza
    public static final <T> iu5<T> replay(@dza iu5<? extends T> iu5Var, int i) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith = @bkd(expression = "onStart { emitAll(other) }", imports = {}))
    @dza
    public static final <T> iu5<T> startWith(@dza iu5<? extends T> iu5Var, @dza iu5<? extends T> iu5Var2) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void subscribe(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @bkd(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @dza
    public static final <T1, T2, T3, T4, R> iu5<R> combineLatest(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza hn6<? super T1, ? super T2, ? super T3, ? super T4, ? super uy2<? super R>, ? extends Object> hn6Var) {
        return mv5.combine(iu5Var, iu5Var2, iu5Var3, iu5Var4, hn6Var);
    }

    @qz3(level = uz3.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void subscribe(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza wm6<? super Throwable, ? super uy2<? super u1h>, ? extends Object> wm6Var2) {
        mv5.noImpl();
        throw new bg8();
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @bkd(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @dza
    public static final <T1, T2, T3, T4, T5, R> iu5<R> combineLatest(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza iu5<? extends T5> iu5Var5, @dza kn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super uy2<? super R>, ? extends Object> kn6Var) {
        return mv5.combine(iu5Var, iu5Var2, iu5Var3, iu5Var4, iu5Var5, kn6Var);
    }
}
