package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
@ye7
public final class dwf {

    public static final class b<R, C, V> {
        public final List<c<R, C, V>> a;
        public final lvf<R, C, c<R, C, V>> b;

        private b() {
            this.a = new ArrayList();
            this.b = z47.create();
        }

        public b<R, C, V> a(b<R, C, V> other, BinaryOperator<V> merger) {
            for (c<R, C, V> cVar : other.a) {
                b(cVar.getRowKey(), cVar.getColumnKey(), cVar.getValue(), merger);
            }
            return this;
        }

        public void b(R row, C column, V value, BinaryOperator<V> merger) {
            c<R, C, V> cVar = this.b.get(row, column);
            if (cVar != null) {
                cVar.a(value, merger);
                return;
            }
            c<R, C, V> cVar2 = new c<>(row, column, value);
            this.a.add(cVar2);
            this.b.put(row, column, cVar2);
        }

        public em7<R, C, V> c() {
            return em7.g(this.a);
        }
    }

    @ye7
    public static final class c<R, C, V> extends owf.b<R, C, V> {
        public final R a;
        public final C b;
        public V c;

        public c(R r, C c, V v) {
            this.a = (R) bqc.checkNotNull(r, "row");
            this.b = (C) bqc.checkNotNull(c, "column");
            this.c = (V) bqc.checkNotNull(v, "value");
        }

        public void a(V v, BinaryOperator<V> binaryOperator) {
            bqc.checkNotNull(v, "value");
            this.c = (V) bqc.checkNotNull(binaryOperator.apply(this.c, v), "mergeFunction.apply");
        }

        @Override // lvf.a
        public C getColumnKey() {
            return this.b;
        }

        @Override // lvf.a
        public R getRowKey() {
            return this.a;
        }

        @Override // lvf.a
        public V getValue() {
            return this.c;
        }
    }

    private dwf() {
    }

    public static <T, R, C, V> Collector<T, ?, em7<R, C, V>> i(final Function<? super T, ? extends R> rowFunction, final Function<? super T, ? extends C> columnFunction, final Function<? super T, ? extends V> valueFunction) {
        bqc.checkNotNull(rowFunction, "rowFunction");
        bqc.checkNotNull(columnFunction, "columnFunction");
        bqc.checkNotNull(valueFunction, "valueFunction");
        return Collector.of(new Supplier() { // from class: awf
            @Override // java.util.function.Supplier
            public final Object get() {
                return new em7.a();
            }
        }, new BiConsumer() { // from class: bwf
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                dwf.lambda$toImmutableTable$0(rowFunction, columnFunction, valueFunction, (em7.a) obj, obj2);
            }
        }, new BinaryOperator() { // from class: cwf
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((em7.a) obj).a((em7.a) obj2);
            }
        }, new Function() { // from class: tvf
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((em7.a) obj).build();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, R, C, V> Collector<T, ?, em7<R, C, V>> j(final Function<? super T, ? extends R> rowFunction, final Function<? super T, ? extends C> columnFunction, final Function<? super T, ? extends V> valueFunction, final BinaryOperator<V> mergeFunction) {
        bqc.checkNotNull(rowFunction, "rowFunction");
        bqc.checkNotNull(columnFunction, "columnFunction");
        bqc.checkNotNull(valueFunction, "valueFunction");
        bqc.checkNotNull(mergeFunction, "mergeFunction");
        return Collector.of(new Supplier() { // from class: wvf
            @Override // java.util.function.Supplier
            public final Object get() {
                return dwf.lambda$toImmutableTable$1();
            }
        }, new BiConsumer() { // from class: xvf
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                dwf.lambda$toImmutableTable$2(rowFunction, columnFunction, valueFunction, mergeFunction, (dwf.b) obj, obj2);
            }
        }, new BinaryOperator() { // from class: yvf
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return dwf.lambda$toImmutableTable$3(mergeFunction, (dwf.b) obj, (dwf.b) obj2);
            }
        }, new Function() { // from class: zvf
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dwf.b) obj).c();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, R, C, V, I extends lvf<R, C, V>> Collector<T, ?, I> k(final Function<? super T, ? extends R> rowFunction, final Function<? super T, ? extends C> columnFunction, final Function<? super T, ? extends V> valueFunction, final BinaryOperator<V> mergeFunction, Supplier<I> tableSupplier) {
        bqc.checkNotNull(rowFunction);
        bqc.checkNotNull(columnFunction);
        bqc.checkNotNull(valueFunction);
        bqc.checkNotNull(mergeFunction);
        bqc.checkNotNull(tableSupplier);
        return Collector.of(tableSupplier, new BiConsumer() { // from class: uvf
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                dwf.lambda$toTable$6(rowFunction, columnFunction, valueFunction, mergeFunction, (lvf) obj, obj2);
            }
        }, new BinaryOperator() { // from class: vvf
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return dwf.lambda$toTable$7(mergeFunction, (lvf) obj, (lvf) obj2);
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, R, C, V, I extends lvf<R, C, V>> Collector<T, ?, I> l(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction, Supplier<I> tableSupplier) {
        return k(rowFunction, columnFunction, valueFunction, new BinaryOperator() { // from class: svf
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return dwf.lambda$toTable$5(obj, obj2);
            }
        }, tableSupplier);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableTable$0(Function function, Function function2, Function function3, em7.a aVar, Object obj) {
        aVar.put(function.apply(obj), function2.apply(obj), function3.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b lambda$toImmutableTable$1() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableTable$2(Function function, Function function2, Function function3, BinaryOperator binaryOperator, b bVar, Object obj) {
        bVar.b(function.apply(obj), function2.apply(obj), function3.apply(obj), binaryOperator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b lambda$toImmutableTable$3(BinaryOperator binaryOperator, b bVar, b bVar2) {
        return bVar.a(bVar2, binaryOperator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$toTable$5(Object obj, Object obj2) {
        throw new IllegalStateException("Conflicting values " + obj + " and " + obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toTable$6(Function function, Function function2, Function function3, BinaryOperator binaryOperator, lvf lvfVar, Object obj) {
        mergeTables(lvfVar, function.apply(obj), function2.apply(obj), function3.apply(obj), binaryOperator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lvf lambda$toTable$7(BinaryOperator binaryOperator, lvf lvfVar, lvf lvfVar2) {
        for (lvf.a aVar : lvfVar2.cellSet()) {
            mergeTables(lvfVar, aVar.getRowKey(), aVar.getColumnKey(), aVar.getValue(), binaryOperator);
        }
        return lvfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <R, C, V> void mergeTables(lvf<R, C, V> table, @kzb R row, @kzb C column, V value, BinaryOperator<V> mergeFunction) {
        bqc.checkNotNull(value);
        V v = table.get(row, column);
        if (v == null) {
            table.put(row, column, value);
            return;
        }
        Object objApply = mergeFunction.apply(v, value);
        if (objApply == null) {
            table.remove(row, column);
        } else {
            table.put(row, column, objApply);
        }
    }
}
