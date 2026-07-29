package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class mv5 {

    @dza
    public static final String a = "kotlinx.coroutines.flow.defaultConcurrency";

    @dza
    public static final <T> iu5<T> asFlow(@dza dm6<? extends T> dm6Var) {
        return nv5.asFlow(dm6Var);
    }

    @dza
    public static final <T> tqe<T> asSharedFlow(@dza fqa<T> fqaVar) {
        return gw5.asSharedFlow(fqaVar);
    }

    @dza
    public static final <T> eff<T> asStateFlow(@dza kqa<T> kqaVar) {
        return gw5.asStateFlow(kqaVar);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'cache()' is 'shareIn' with unlimited replay and 'started = SharingStarted.Lazily' argument'", replaceWith = @bkd(expression = "this.shareIn(scope, started = SharingStarted.Lazily, replay = Int.MAX_VALUE)", imports = {}))
    @dza
    public static final <T> iu5<T> cache(@dza iu5<? extends T> iu5Var) {
        return ew5.cache(iu5Var);
    }

    @dza
    public static final <T> iu5<T> callbackFlow(@lf1 @dza wm6<? super yvc<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return nv5.callbackFlow(wm6Var);
    }

    @dza
    public static final <T> iu5<T> cancellable(@dza iu5<? extends T> iu5Var) {
        return rv5.cancellable(iu5Var);
    }

    @dza
    /* JADX INFO: renamed from: catch, reason: not valid java name */
    public static final <T> iu5<T> m3309catch(@dza iu5<? extends T> iu5Var, @dza an6<? super dv5<? super T>, ? super Throwable, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return aw5.m794catch(iu5Var, an6Var);
    }

    @k1b
    public static final <T> Object catchImpl(@dza iu5<? extends T> iu5Var, @dza dv5<? super T> dv5Var, @dza uy2<? super Throwable> uy2Var) throws Throwable {
        return aw5.catchImpl(iu5Var, dv5Var, uy2Var);
    }

    @dza
    public static final <T> iu5<T> channelFlow(@lf1 @dza wm6<? super yvc<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return nv5.channelFlow(wm6Var);
    }

    @q55
    @dza
    public static final <T> iu5<List<T>> chunked(@dza iu5<? extends T> iu5Var, int i) {
        return hw5.chunked(iu5Var, i);
    }

    @k1b
    public static final Object collect(@dza iu5<?> iu5Var, @dza uy2<? super u1h> uy2Var) {
        return pv5.collect(iu5Var, uy2Var);
    }

    @k1b
    public static final <T> Object collectIndexed(@dza iu5<? extends T> iu5Var, @dza an6<? super Integer, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza uy2<? super u1h> uy2Var) {
        return pv5.collectIndexed(iu5Var, an6Var, uy2Var);
    }

    @k1b
    public static final <T> Object collectLatest(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        return pv5.collectLatest(iu5Var, wm6Var, uy2Var);
    }

    @k1b
    public static final <T> Object collectWhile(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        return bw5.collectWhile(iu5Var, wm6Var, uy2Var);
    }

    @dza
    public static final <T1, T2, T3, T4, T5, R> iu5<R> combine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza iu5<? extends T5> iu5Var5, @dza kn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super uy2<? super R>, ? extends Object> kn6Var) {
        return iw5.combine(iu5Var, iu5Var2, iu5Var3, iu5Var4, iu5Var5, kn6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @bkd(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @dza
    public static final <T1, T2, T3, T4, T5, R> iu5<R> combineLatest(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza iu5<? extends T5> iu5Var5, @dza kn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super uy2<? super R>, ? extends Object> kn6Var) {
        return ew5.combineLatest(iu5Var, iu5Var2, iu5Var3, iu5Var4, iu5Var5, kn6Var);
    }

    @dza
    public static final <T1, T2, T3, T4, T5, R> iu5<R> combineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza iu5<? extends T5> iu5Var5, @lf1 @dza nn6<? super dv5<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super uy2<? super u1h>, ? extends Object> nn6Var) {
        return iw5.combineTransform(iu5Var, iu5Var2, iu5Var3, iu5Var4, iu5Var5, nn6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'compose' is 'let'", replaceWith = @bkd(expression = "let(transformer)", imports = {}))
    @dza
    public static final <T, R> iu5<R> compose(@dza iu5<? extends T> iu5Var, @dza gm6<? super iu5<? extends T>, ? extends iu5<? extends R>> gm6Var) {
        return ew5.compose(iu5Var, gm6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith = @bkd(expression = "flatMapConcat(mapper)", imports = {}))
    @dza
    public static final <T, R> iu5<R> concatMap(@dza iu5<? extends T> iu5Var, @dza gm6<? super T, ? extends iu5<? extends R>> gm6Var) {
        return ew5.concatMap(iu5Var, gm6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { if (it == null) emitAll(other) }'", replaceWith = @bkd(expression = "onCompletion { if (it == null) emitAll(other) }", imports = {}))
    @dza
    public static final <T> iu5<T> concatWith(@dza iu5<? extends T> iu5Var, @dza iu5<? extends T> iu5Var2) {
        return ew5.concatWith((iu5) iu5Var, (iu5) iu5Var2);
    }

    @dza
    public static final <T> iu5<T> conflate(@dza iu5<? extends T> iu5Var) {
        return rv5.conflate(iu5Var);
    }

    @dza
    public static final <T> iu5<T> consumeAsFlow(@dza bad<? extends T> badVar) {
        return ov5.consumeAsFlow(badVar);
    }

    @k1b
    public static final <T> Object count(@dza iu5<? extends T> iu5Var, @dza uy2<? super Integer> uy2Var) {
        return sv5.count(iu5Var, uy2Var);
    }

    @nw5
    @dza
    public static final <T> iu5<T> debounce(@dza iu5<? extends T> iu5Var, long j) {
        return vv5.debounce(iu5Var, j);
    }

    @nw5
    @dza
    /* JADX INFO: renamed from: debounce-HG0u8IE, reason: not valid java name */
    public static final <T> iu5<T> m3310debounceHG0u8IE(@dza iu5<? extends T> iu5Var, long j) {
        return vv5.m4966debounceHG0u8IE(iu5Var, j);
    }

    @ysb
    @nw5
    @dza
    @fb8(name = "debounceDuration")
    public static final <T> iu5<T> debounceDuration(@dza iu5<? extends T> iu5Var, @dza gm6<? super T, dl4> gm6Var) {
        return vv5.debounceDuration(iu5Var, gm6Var);
    }

    @qz3(level = uz3.ERROR, message = "Use 'onEach { delay(timeMillis) }'", replaceWith = @bkd(expression = "onEach { delay(timeMillis) }", imports = {}))
    @dza
    public static final <T> iu5<T> delayEach(@dza iu5<? extends T> iu5Var, long j) {
        return ew5.delayEach(iu5Var, j);
    }

    @qz3(level = uz3.ERROR, message = "Use 'onStart { delay(timeMillis) }'", replaceWith = @bkd(expression = "onStart { delay(timeMillis) }", imports = {}))
    @dza
    public static final <T> iu5<T> delayFlow(@dza iu5<? extends T> iu5Var, long j) {
        return ew5.delayFlow(iu5Var, j);
    }

    @dza
    public static final <T> iu5<T> distinctUntilChanged(@dza iu5<? extends T> iu5Var) {
        return yv5.distinctUntilChanged(iu5Var);
    }

    @dza
    public static final <T, K> iu5<T> distinctUntilChangedBy(@dza iu5<? extends T> iu5Var, @dza gm6<? super T, ? extends K> gm6Var) {
        return yv5.distinctUntilChangedBy(iu5Var, gm6Var);
    }

    @dza
    public static final <T> iu5<T> drop(@dza iu5<? extends T> iu5Var, int i) {
        return bw5.drop(iu5Var, i);
    }

    @dza
    public static final <T> iu5<T> dropWhile(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return bw5.dropWhile(iu5Var, wm6Var);
    }

    @k1b
    public static final <T> Object emitAll(@dza dv5<? super T> dv5Var, @dza iu5<? extends T> iu5Var, @dza uy2<? super u1h> uy2Var) {
        return pv5.emitAll(dv5Var, iu5Var, uy2Var);
    }

    @dza
    public static final <T> iu5<T> emptyFlow() {
        return nv5.emptyFlow();
    }

    public static final void ensureActive(@dza dv5<?> dv5Var) {
        zv5.ensureActive(dv5Var);
    }

    @dza
    public static final <T> iu5<T> filter(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return hw5.filter(iu5Var, wm6Var);
    }

    @dza
    public static final <T> iu5<T> filterNot(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return hw5.filterNot(iu5Var, wm6Var);
    }

    @dza
    public static final <T> iu5<T> filterNotNull(@dza iu5<? extends T> iu5Var) {
        return hw5.filterNotNull(iu5Var);
    }

    @k1b
    public static final <T> Object first(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        return fw5.first(iu5Var, uy2Var);
    }

    @k1b
    public static final <T> Object firstOrNull(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        return fw5.firstOrNull(iu5Var, uy2Var);
    }

    @dza
    public static final bad<u1h> fixedPeriodTicker(@dza r13 r13Var, long j) {
        return vv5.fixedPeriodTicker(r13Var, j);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue is 'flatMapConcat'", replaceWith = @bkd(expression = "flatMapConcat(mapper)", imports = {}))
    @dza
    public static final <T, R> iu5<R> flatMap(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        return ew5.flatMap(iu5Var, wm6Var);
    }

    @q55
    @dza
    public static final <T, R> iu5<R> flatMapConcat(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        return cw5.flatMapConcat(iu5Var, wm6Var);
    }

    @q55
    @dza
    public static final <T, R> iu5<R> flatMapLatest(@dza iu5<? extends T> iu5Var, @lf1 @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        return cw5.flatMapLatest(iu5Var, wm6Var);
    }

    @q55
    @dza
    public static final <T, R> iu5<R> flatMapMerge(@dza iu5<? extends T> iu5Var, int i, @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        return cw5.flatMapMerge(iu5Var, i, wm6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'flatten' is 'flattenConcat'", replaceWith = @bkd(expression = "flattenConcat()", imports = {}))
    @dza
    public static final <T> iu5<T> flatten(@dza iu5<? extends iu5<? extends T>> iu5Var) {
        return ew5.flatten(iu5Var);
    }

    @q55
    @dza
    public static final <T> iu5<T> flattenConcat(@dza iu5<? extends iu5<? extends T>> iu5Var) {
        return cw5.flattenConcat(iu5Var);
    }

    @q55
    @dza
    public static final <T> iu5<T> flattenMerge(@dza iu5<? extends iu5<? extends T>> iu5Var, int i) {
        return cw5.flattenMerge(iu5Var, i);
    }

    @dza
    public static final <T> iu5<T> flow(@lf1 @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return nv5.flow(wm6Var);
    }

    @fb8(name = "flowCombine")
    @dza
    public static final <T1, T2, R> iu5<R> flowCombine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var) {
        return iw5.flowCombine(iu5Var, iu5Var2, an6Var);
    }

    @fb8(name = "flowCombineTransform")
    @dza
    public static final <T1, T2, R> iu5<R> flowCombineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @lf1 @dza en6<? super dv5<? super R>, ? super T1, ? super T2, ? super uy2<? super u1h>, ? extends Object> en6Var) {
        return iw5.flowCombineTransform(iu5Var, iu5Var2, en6Var);
    }

    @dza
    public static final <T> iu5<T> flowOf(T t) {
        return nv5.flowOf(t);
    }

    @dza
    public static final <T> iu5<T> flowOn(@dza iu5<? extends T> iu5Var, @dza y03 y03Var) {
        return rv5.flowOn(iu5Var, y03Var);
    }

    @k1b
    public static final <T, R> Object fold(@dza iu5<? extends T> iu5Var, R r, @dza an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var, @dza uy2<? super R> uy2Var) {
        return fw5.fold(iu5Var, r, an6Var, uy2Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'forEach' is 'collect'", replaceWith = @bkd(expression = "collect(action)", imports = {}))
    public static final <T> void forEach(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        ew5.forEach(iu5Var, wm6Var);
    }

    public static final int getDEFAULT_CONCURRENCY() {
        return cw5.getDEFAULT_CONCURRENCY();
    }

    @k1b
    public static final <T> Object last(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        return fw5.last(iu5Var, uy2Var);
    }

    @k1b
    public static final <T> Object lastOrNull(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        return fw5.lastOrNull(iu5Var, uy2Var);
    }

    @dza
    public static final <T> s68 launchIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var) {
        return pv5.launchIn(iu5Var, r13Var);
    }

    @dza
    public static final <T, R> iu5<R> map(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var) {
        return hw5.map(iu5Var, wm6Var);
    }

    @q55
    @dza
    public static final <T, R> iu5<R> mapLatest(@dza iu5<? extends T> iu5Var, @lf1 @dza wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var) {
        return cw5.mapLatest(iu5Var, wm6Var);
    }

    @dza
    public static final <T, R> iu5<R> mapNotNull(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var) {
        return hw5.mapNotNull(iu5Var, wm6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'merge' is 'flattenConcat'", replaceWith = @bkd(expression = "flattenConcat()", imports = {}))
    @dza
    public static final <T> iu5<T> merge(@dza iu5<? extends iu5<? extends T>> iu5Var) {
        return ew5.merge(iu5Var);
    }

    @dza
    public static final Void noImpl() {
        return ew5.noImpl();
    }

    @qz3(level = uz3.ERROR, message = "Collect flow in the desired context instead")
    @dza
    public static final <T> iu5<T> observeOn(@dza iu5<? extends T> iu5Var, @dza y03 y03Var) {
        return ew5.observeOn(iu5Var, y03Var);
    }

    @dza
    public static final <T> iu5<T> onCompletion(@dza iu5<? extends T> iu5Var, @dza an6<? super dv5<? super T>, ? super Throwable, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return zv5.onCompletion(iu5Var, an6Var);
    }

    @dza
    public static final <T> iu5<T> onEach(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return hw5.onEach(iu5Var, wm6Var);
    }

    @dza
    public static final <T> iu5<T> onEmpty(@dza iu5<? extends T> iu5Var, @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return zv5.onEmpty(iu5Var, wm6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @bkd(expression = "catch { emitAll(fallback) }", imports = {}))
    @dza
    public static final <T> iu5<T> onErrorResume(@dza iu5<? extends T> iu5Var, @dza iu5<? extends T> iu5Var2) {
        return ew5.onErrorResume(iu5Var, iu5Var2);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @bkd(expression = "catch { emitAll(fallback) }", imports = {}))
    @dza
    public static final <T> iu5<T> onErrorResumeNext(@dza iu5<? extends T> iu5Var, @dza iu5<? extends T> iu5Var2) {
        return ew5.onErrorResumeNext(iu5Var, iu5Var2);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith = @bkd(expression = "catch { emit(fallback) }", imports = {}))
    @dza
    public static final <T> iu5<T> onErrorReturn(@dza iu5<? extends T> iu5Var, T t) {
        return ew5.onErrorReturn(iu5Var, t);
    }

    @dza
    public static final <T> iu5<T> onStart(@dza iu5<? extends T> iu5Var, @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return zv5.onStart(iu5Var, wm6Var);
    }

    @dza
    public static final <T> tqe<T> onSubscription(@dza tqe<? extends T> tqeVar, @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return gw5.onSubscription(tqeVar, wm6Var);
    }

    @dza
    public static final <T> bad<T> produceIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var) {
        return ov5.produceIn(iu5Var, r13Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'publish()' is 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \npublish().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @bkd(expression = "this.shareIn(scope, 0)", imports = {}))
    @dza
    public static final <T> iu5<T> publish(@dza iu5<? extends T> iu5Var) {
        return ew5.publish(iu5Var);
    }

    @qz3(level = uz3.ERROR, message = "Collect flow in the desired context instead")
    @dza
    public static final <T> iu5<T> publishOn(@dza iu5<? extends T> iu5Var, @dza y03 y03Var) {
        return ew5.publishOn(iu5Var, y03Var);
    }

    @dza
    public static final <T> iu5<T> receiveAsFlow(@dza bad<? extends T> badVar) {
        return ov5.receiveAsFlow(badVar);
    }

    @k1b
    public static final <S, T extends S> Object reduce(@dza iu5<? extends T> iu5Var, @dza an6<? super S, ? super T, ? super uy2<? super S>, ? extends Object> an6Var, @dza uy2<? super S> uy2Var) {
        return fw5.reduce(iu5Var, an6Var, uy2Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'replay()' is 'shareIn' with unlimited replay. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @bkd(expression = "this.shareIn(scope, Int.MAX_VALUE)", imports = {}))
    @dza
    public static final <T> iu5<T> replay(@dza iu5<? extends T> iu5Var) {
        return ew5.replay(iu5Var);
    }

    @dza
    public static final <T> iu5<T> retry(@dza iu5<? extends T> iu5Var, long j, @dza wm6<? super Throwable, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return aw5.retry(iu5Var, j, wm6Var);
    }

    @dza
    public static final <T> iu5<T> retryWhen(@dza iu5<? extends T> iu5Var, @dza en6<? super dv5<? super T>, ? super Throwable, ? super Long, ? super uy2<? super Boolean>, ? extends Object> en6Var) {
        return aw5.retryWhen(iu5Var, en6Var);
    }

    @dza
    public static final <T, R> iu5<R> runningFold(@dza iu5<? extends T> iu5Var, R r, @lf1 @dza an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var) {
        return hw5.runningFold(iu5Var, r, an6Var);
    }

    @dza
    public static final <T> iu5<T> runningReduce(@dza iu5<? extends T> iu5Var, @dza an6<? super T, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        return hw5.runningReduce(iu5Var, an6Var);
    }

    @nw5
    @dza
    public static final <T> iu5<T> sample(@dza iu5<? extends T> iu5Var, long j) {
        return vv5.sample(iu5Var, j);
    }

    @nw5
    @dza
    /* JADX INFO: renamed from: sample-HG0u8IE, reason: not valid java name */
    public static final <T> iu5<T> m3311sampleHG0u8IE(@dza iu5<? extends T> iu5Var, long j) {
        return vv5.m4967sampleHG0u8IE(iu5Var, j);
    }

    @dza
    public static final <T, R> iu5<R> scan(@dza iu5<? extends T> iu5Var, R r, @lf1 @dza an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var) {
        return hw5.scan(iu5Var, r, an6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow has less verbose 'scan' shortcut", replaceWith = @bkd(expression = "scan(initial, operation)", imports = {}))
    @dza
    public static final <T, R> iu5<R> scanFold(@dza iu5<? extends T> iu5Var, R r, @lf1 @dza an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var) {
        return ew5.scanFold(iu5Var, r, an6Var);
    }

    @qz3(level = uz3.ERROR, message = "'scanReduce' was renamed to 'runningReduce' to be consistent with Kotlin standard library", replaceWith = @bkd(expression = "runningReduce(operation)", imports = {}))
    @dza
    public static final <T> iu5<T> scanReduce(@dza iu5<? extends T> iu5Var, @dza an6<? super T, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        return ew5.scanReduce(iu5Var, an6Var);
    }

    @dza
    public static final <T> tqe<T> shareIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var, @dza mre mreVar, int i) {
        return gw5.shareIn(iu5Var, r13Var, mreVar, i);
    }

    @k1b
    public static final <T> Object single(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        return fw5.single(iu5Var, uy2Var);
    }

    @k1b
    public static final <T> Object singleOrNull(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        return fw5.singleOrNull(iu5Var, uy2Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'skip' is 'drop'", replaceWith = @bkd(expression = "drop(count)", imports = {}))
    @dza
    public static final <T> iu5<T> skip(@dza iu5<? extends T> iu5Var, int i) {
        return ew5.skip(iu5Var, i);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith = @bkd(expression = "onStart { emitAll(other) }", imports = {}))
    @dza
    public static final <T> iu5<T> startWith(@dza iu5<? extends T> iu5Var, @dza iu5<? extends T> iu5Var2) {
        return ew5.startWith((iu5) iu5Var, (iu5) iu5Var2);
    }

    @dza
    public static final <T> eff<T> stateIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var, @dza mre mreVar, T t) {
        return gw5.stateIn(iu5Var, r13Var, mreVar, t);
    }

    @qz3(level = uz3.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void subscribe(@dza iu5<? extends T> iu5Var) {
        ew5.subscribe(iu5Var);
    }

    @qz3(level = uz3.ERROR, message = "Use 'flowOn' instead")
    @dza
    public static final <T> iu5<T> subscribeOn(@dza iu5<? extends T> iu5Var, @dza y03 y03Var) {
        return ew5.subscribeOn(iu5Var, y03Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith = @bkd(expression = "this.flatMapLatest(transform)", imports = {}))
    @dza
    public static final <T, R> iu5<R> switchMap(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        return ew5.switchMap(iu5Var, wm6Var);
    }

    @dza
    public static final <T> iu5<T> take(@dza iu5<? extends T> iu5Var, int i) {
        return bw5.take(iu5Var, i);
    }

    @dza
    public static final <T> iu5<T> takeWhile(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return bw5.takeWhile(iu5Var, wm6Var);
    }

    @nw5
    @dza
    /* JADX INFO: renamed from: timeout-HG0u8IE, reason: not valid java name */
    public static final <T> iu5<T> m3312timeoutHG0u8IE(@dza iu5<? extends T> iu5Var, long j) {
        return vv5.m4968timeoutHG0u8IE(iu5Var, j);
    }

    @k1b
    public static final <T, C extends Collection<? super T>> Object toCollection(@dza iu5<? extends T> iu5Var, @dza C c, @dza uy2<? super C> uy2Var) {
        return qv5.toCollection(iu5Var, c, uy2Var);
    }

    @k1b
    public static final <T> Object toList(@dza iu5<? extends T> iu5Var, @dza List<T> list, @dza uy2<? super List<? extends T>> uy2Var) {
        return qv5.toList(iu5Var, list, uy2Var);
    }

    @k1b
    public static final <T> Object toSet(@dza iu5<? extends T> iu5Var, @dza Set<T> set, @dza uy2<? super Set<? extends T>> uy2Var) {
        return qv5.toSet(iu5Var, set, uy2Var);
    }

    @dza
    public static final <T, R> iu5<R> transform(@dza iu5<? extends T> iu5Var, @lf1 @dza an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return zv5.transform(iu5Var, an6Var);
    }

    @q55
    @dza
    public static final <T, R> iu5<R> transformLatest(@dza iu5<? extends T> iu5Var, @lf1 @dza an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return cw5.transformLatest(iu5Var, an6Var);
    }

    @dza
    public static final <T, R> iu5<R> transformWhile(@dza iu5<? extends T> iu5Var, @lf1 @dza an6<? super dv5<? super R>, ? super T, ? super uy2<? super Boolean>, ? extends Object> an6Var) {
        return bw5.transformWhile(iu5Var, an6Var);
    }

    @dza
    @o1d
    public static final <T, R> iu5<R> unsafeTransform(@dza iu5<? extends T> iu5Var, @lf1 @dza an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return zv5.unsafeTransform(iu5Var, an6Var);
    }

    @dza
    public static final <T> iu5<zn7<T>> withIndex(@dza iu5<? extends T> iu5Var) {
        return hw5.withIndex(iu5Var);
    }

    @dza
    public static final <T1, T2, R> iu5<R> zip(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var) {
        return iw5.zip(iu5Var, iu5Var2, an6Var);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var) {
        return nv5.asFlow(gm6Var);
    }

    @dza
    public static final <T> iu5<T> buffer(@dza iu5<? extends T> iu5Var, int i, @dza pe1 pe1Var) {
        return rv5.buffer(iu5Var, i, pe1Var);
    }

    @dza
    public static final <T1, T2, T3, T4, R> iu5<R> combine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza hn6<? super T1, ? super T2, ? super T3, ? super T4, ? super uy2<? super R>, ? extends Object> hn6Var) {
        return iw5.combine(iu5Var, iu5Var2, iu5Var3, iu5Var4, hn6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @bkd(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @dza
    public static final <T1, T2, T3, T4, R> iu5<R> combineLatest(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza hn6<? super T1, ? super T2, ? super T3, ? super T4, ? super uy2<? super R>, ? extends Object> hn6Var) {
        return ew5.combineLatest(iu5Var, iu5Var2, iu5Var3, iu5Var4, hn6Var);
    }

    @dza
    public static final <T1, T2, T3, T4, R> iu5<R> combineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @lf1 @dza kn6<? super dv5<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super uy2<? super u1h>, ? extends Object> kn6Var) {
        return iw5.combineTransform(iu5Var, iu5Var2, iu5Var3, iu5Var4, kn6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith = @bkd(expression = "onCompletion { emit(value) }", imports = {}))
    @dza
    public static final <T> iu5<T> concatWith(@dza iu5<? extends T> iu5Var, T t) {
        return ew5.concatWith(iu5Var, t);
    }

    @k1b
    public static final <T> Object count(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza uy2<? super Integer> uy2Var) {
        return sv5.count(iu5Var, wm6Var, uy2Var);
    }

    @ysb
    @nw5
    @dza
    public static final <T> iu5<T> debounce(@dza iu5<? extends T> iu5Var, @dza gm6<? super T, Long> gm6Var) {
        return vv5.debounce(iu5Var, gm6Var);
    }

    @dza
    public static final <T> iu5<T> distinctUntilChanged(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super T, Boolean> wm6Var) {
        return yv5.distinctUntilChanged(iu5Var, wm6Var);
    }

    @k1b
    public static final <T> Object emitAll(@dza dv5<? super T> dv5Var, @dza bad<? extends T> badVar, @dza uy2<? super u1h> uy2Var) {
        return ov5.emitAll(dv5Var, badVar, uy2Var);
    }

    @dza
    public static final <R> iu5<R> filterIsInstance(@dza iu5<?> iu5Var, @dza wb8<R> wb8Var) {
        return hw5.filterIsInstance(iu5Var, wb8Var);
    }

    @k1b
    public static final <T> Object first(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return fw5.first(iu5Var, wm6Var, uy2Var);
    }

    @k1b
    public static final <T> Object firstOrNull(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return fw5.firstOrNull(iu5Var, wm6Var, uy2Var);
    }

    @dza
    public static final <T> iu5<T> flowOf(@dza T... tArr) {
        return nv5.flowOf((Object[]) tArr);
    }

    @dza
    public static final <T> iu5<T> merge(@dza Iterable<? extends iu5<? extends T>> iterable) {
        return cw5.merge(iterable);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith = @bkd(expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }", imports = {}))
    @dza
    public static final <T> iu5<T> onErrorReturn(@dza iu5<? extends T> iu5Var, T t, @dza gm6<? super Throwable, Boolean> gm6Var) {
        return ew5.onErrorReturn(iu5Var, t, gm6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'publish(bufferSize)' is 'buffer' followed by 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \npublish().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @bkd(expression = "this.buffer(bufferSize).shareIn(scope, 0)", imports = {}))
    @dza
    public static final <T> iu5<T> publish(@dza iu5<? extends T> iu5Var, int i) {
        return ew5.publish(iu5Var, i);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'replay(bufferSize)' is 'shareIn' with the specified replay parameter. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStarted.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStarted.WhileSubscribed()' argument.", replaceWith = @bkd(expression = "this.shareIn(scope, bufferSize)", imports = {}))
    @dza
    public static final <T> iu5<T> replay(@dza iu5<? extends T> iu5Var, int i) {
        return ew5.replay(iu5Var, i);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith = @bkd(expression = "onStart { emit(value) }", imports = {}))
    @dza
    public static final <T> iu5<T> startWith(@dza iu5<? extends T> iu5Var, T t) {
        return ew5.startWith(iu5Var, t);
    }

    @k1b
    public static final <T> Object stateIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var, @dza uy2<? super eff<? extends T>> uy2Var) {
        return gw5.stateIn(iu5Var, r13Var, uy2Var);
    }

    @qz3(level = uz3.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void subscribe(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        ew5.subscribe(iu5Var, wm6Var);
    }

    @dza
    public static final iu5<Integer> asFlow(@dza lu7 lu7Var) {
        return nv5.asFlow(lu7Var);
    }

    @dza
    public static final <T1, T2, T3, R> iu5<R> combine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @lf1 @dza en6<? super T1, ? super T2, ? super T3, ? super uy2<? super R>, ? extends Object> en6Var) {
        return iw5.combine(iu5Var, iu5Var2, iu5Var3, en6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @bkd(expression = "combine(this, other, other2, transform)", imports = {}))
    @dza
    public static final <T1, T2, T3, R> iu5<R> combineLatest(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza en6<? super T1, ? super T2, ? super T3, ? super uy2<? super R>, ? extends Object> en6Var) {
        return ew5.combineLatest(iu5Var, iu5Var2, iu5Var3, en6Var);
    }

    @dza
    public static final <T1, T2, T3, R> iu5<R> combineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @lf1 @dza hn6<? super dv5<? super R>, ? super T1, ? super T2, ? super T3, ? super uy2<? super u1h>, ? extends Object> hn6Var) {
        return iw5.combineTransform(iu5Var, iu5Var2, iu5Var3, hn6Var);
    }

    @dza
    public static final <T> iu5<T> merge(@dza iu5<? extends T>... iu5VarArr) {
        return cw5.merge(iu5VarArr);
    }

    @qz3(level = uz3.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void subscribe(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza wm6<? super Throwable, ? super uy2<? super u1h>, ? extends Object> wm6Var2) {
        ew5.subscribe(iu5Var, wm6Var, wm6Var2);
    }

    @dza
    public static final iu5<Long> asFlow(@dza l89 l89Var) {
        return nv5.asFlow(l89Var);
    }

    @dza
    public static final <T1, T2, R> iu5<R> combine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var) {
        return iw5.combine(iu5Var, iu5Var2, an6Var);
    }

    @qz3(level = uz3.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @bkd(expression = "this.combine(other, transform)", imports = {}))
    @dza
    public static final <T1, T2, R> iu5<R> combineLatest(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var) {
        return ew5.combineLatest(iu5Var, iu5Var2, an6Var);
    }

    @dza
    public static final <T1, T2, R> iu5<R> combineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @lf1 @dza en6<? super dv5<? super R>, ? super T1, ? super T2, ? super uy2<? super u1h>, ? extends Object> en6Var) {
        return iw5.combineTransform(iu5Var, iu5Var2, en6Var);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza yfe<? extends T> yfeVar) {
        return nv5.asFlow(yfeVar);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza Iterable<? extends T> iterable) {
        return nv5.asFlow(iterable);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza Iterator<? extends T> it) {
        return nv5.asFlow(it);
    }

    @dza
    public static final iu5<Integer> asFlow(@dza int[] iArr) {
        return nv5.asFlow(iArr);
    }

    @dza
    public static final iu5<Long> asFlow(@dza long[] jArr) {
        return nv5.asFlow(jArr);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza T[] tArr) {
        return nv5.asFlow(tArr);
    }
}
