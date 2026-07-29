package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
@ye7
public final class y72 {
    public static final Collector<Object, ?, qk7<Object>> a = Collector.of(new Supplier() { // from class: j52
        @Override // java.util.function.Supplier
        public final Object get() {
            return qk7.builder();
        }
    }, new BiConsumer() { // from class: n52
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((qk7.a) obj).add(obj2);
        }
    }, new BinaryOperator() { // from class: o52
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((qk7.a) obj).d((qk7.a) obj2);
        }
    }, new Function() { // from class: p52
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((qk7.a) obj).build();
        }
    }, new Collector.Characteristics[0]);
    public static final Collector<Object, ?, ml7<Object>> b = Collector.of(new Supplier() { // from class: q52
        @Override // java.util.function.Supplier
        public final Object get() {
            return ml7.builder();
        }
    }, new BiConsumer() { // from class: r52
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((ml7.a) obj).add(obj2);
        }
    }, new BinaryOperator() { // from class: s52
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ml7.a) obj).c((ml7.a) obj2);
        }
    }, new Function() { // from class: t52
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((ml7.a) obj).build();
        }
    }, new Collector.Characteristics[0]);

    @g17
    public static final Collector<p6d<Comparable<?>>, ?, ll7<Comparable<?>>> c = Collector.of(new Supplier() { // from class: u52
        @Override // java.util.function.Supplier
        public final Object get() {
            return ll7.builder();
        }
    }, new BiConsumer() { // from class: v52
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((ll7.d) obj).add((p6d) obj2);
        }
    }, new BinaryOperator() { // from class: k52
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ll7.d) obj).a((ll7.d) obj2);
        }
    }, new Function() { // from class: l52
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((ll7.d) obj).build();
        }
    }, new Collector.Characteristics[0]);

    @ye7
    public static class b<K extends Enum<K>, V> {
        public final BinaryOperator<V> a;

        @tv1
        public EnumMap<K, V> b = null;

        public b(BinaryOperator<V> mergeFunction) {
            this.a = mergeFunction;
        }

        public b<K, V> a(b<K, V> other) {
            if (this.b == null) {
                return other;
            }
            EnumMap<K, V> enumMap = other.b;
            if (enumMap == null) {
                return this;
            }
            enumMap.forEach(new BiConsumer() { // from class: z72
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.a.b((Enum) obj, obj2);
                }
            });
            return this;
        }

        public void b(K key, V value) {
            EnumMap<K, V> enumMap = this.b;
            if (enumMap == null) {
                this.b = new EnumMap<>(Collections.singletonMap(key, value));
            } else {
                enumMap.merge(key, value, this.a);
            }
        }

        public uk7<K, V> c() {
            EnumMap<K, V> enumMap = this.b;
            return enumMap == null ? uk7.of() : lk7.k(enumMap);
        }
    }

    @ye7
    public static final class c<E extends Enum<E>> {
        public static final Collector<Enum<?>, ?, ml7<? extends Enum<?>>> b = y72.toImmutableEnumSetGeneric();

        @tv1
        public EnumSet<E> a;

        private c() {
        }

        public void a(E e) {
            EnumSet<E> enumSet = this.a;
            if (enumSet == null) {
                this.a = EnumSet.of((Enum) e);
            } else {
                enumSet.add(e);
            }
        }

        public c<E> b(c<E> other) {
            EnumSet<E> enumSet = this.a;
            if (enumSet == null) {
                return other;
            }
            EnumSet<E> enumSet2 = other.a;
            if (enumSet2 == null) {
                return this;
            }
            enumSet.addAll(enumSet2);
            return this;
        }

        public ml7<E> c() {
            EnumSet<E> enumSet = this.a;
            if (enumSet == null) {
                return ml7.of();
            }
            ml7<E> ml7VarJ = mk7.j(enumSet);
            this.a = null;
            return ml7VarJ;
        }
    }

    private y72() {
    }

    public static <T, K, V> Collector<T, ?, sk7<K, V>> D(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends Stream<? extends V>> valuesFunction) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valuesFunction);
        Function function = new Function() { // from class: z52
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return y72.lambda$flatteningToImmutableListMultimap$19(keyFunction, obj);
            }
        };
        Function function2 = new Function() { // from class: a62
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return y72.lambda$flatteningToImmutableListMultimap$20(valuesFunction, obj);
            }
        };
        final fna.j<Object, Object> jVarArrayListValues = fna.linkedHashKeys().arrayListValues();
        Objects.requireNonNull(jVarArrayListValues);
        return Collectors.collectingAndThen(F(function, function2, new Supplier() { // from class: b62
            @Override // java.util.function.Supplier
            public final Object get() {
                return jVarArrayListValues.build();
            }
        }), new Function() { // from class: c62
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return sk7.copyOf((ena) obj);
            }
        });
    }

    public static <T, K, V> Collector<T, ?, pl7<K, V>> E(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends Stream<? extends V>> valuesFunction) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valuesFunction);
        Function function = new Function() { // from class: h62
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return y72.lambda$flatteningToImmutableSetMultimap$22(keyFunction, obj);
            }
        };
        Function function2 = new Function() { // from class: j62
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return y72.lambda$flatteningToImmutableSetMultimap$23(valuesFunction, obj);
            }
        };
        final fna.l<Object, Object> lVarLinkedHashSetValues = fna.linkedHashKeys().linkedHashSetValues();
        Objects.requireNonNull(lVarLinkedHashSetValues);
        return Collectors.collectingAndThen(F(function, function2, new Supplier() { // from class: k62
            @Override // java.util.function.Supplier
            public final Object get() {
                return lVarLinkedHashSetValues.build();
            }
        }), new Function() { // from class: l62
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pl7.copyOf((ena) obj);
            }
        });
    }

    public static <T, K, V, M extends ena<K, V>> Collector<T, ?, M> F(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends Stream<? extends V>> valueFunction, Supplier<M> multimapSupplier) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        bqc.checkNotNull(multimapSupplier);
        return Collector.of(multimapSupplier, new BiConsumer() { // from class: w52
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$flatteningToMultimap$26(keyFunction, valueFunction, (ena) obj, obj2);
            }
        }, new BinaryOperator() { // from class: y52
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return y72.lambda$flatteningToMultimap$27((ena) obj, (ena) obj2);
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, dk7<K, V>> G(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        return Collector.of(new Supplier() { // from class: x72
            @Override // java.util.function.Supplier
            public final Object get() {
                return new dk7.a();
            }
        }, new BiConsumer() { // from class: c52
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toImmutableBiMap$11(keyFunction, valueFunction, (dk7.a) obj, obj2);
            }
        }, new BinaryOperator() { // from class: d52
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((dk7.a) obj).a((dk7.a) obj2);
            }
        }, new Function() { // from class: e52
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dk7.a) obj).buildOrThrow();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K extends Enum<K>, V> Collector<T, ?, uk7<K, V>> H(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        return Collector.of(new Supplier() { // from class: p62
            @Override // java.util.function.Supplier
            public final Object get() {
                return y72.lambda$toImmutableEnumMap$13();
            }
        }, new BiConsumer() { // from class: q62
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toImmutableEnumMap$14(keyFunction, valueFunction, (y72.b) obj, obj2);
            }
        }, new r62(), new s62(), Collector.Characteristics.UNORDERED);
    }

    public static <T, K extends Enum<K>, V> Collector<T, ?, uk7<K, V>> I(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction, final BinaryOperator<V> mergeFunction) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        bqc.checkNotNull(mergeFunction);
        return Collector.of(new Supplier() { // from class: r72
            @Override // java.util.function.Supplier
            public final Object get() {
                return y72.lambda$toImmutableEnumMap$15(mergeFunction);
            }
        }, new BiConsumer() { // from class: s72
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toImmutableEnumMap$16(keyFunction, valueFunction, (y72.b) obj, obj2);
            }
        }, new r62(), new s62(), new Collector.Characteristics[0]);
    }

    public static <E extends Enum<E>> Collector<E, ?, ml7<E>> J() {
        return (Collector<E, ?, ml7<E>>) c.b;
    }

    public static <E> Collector<E, ?, qk7<E>> K() {
        return (Collector<E, ?, qk7<E>>) a;
    }

    public static <T, K, V> Collector<T, ?, sk7<K, V>> L(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        bqc.checkNotNull(keyFunction, "keyFunction");
        bqc.checkNotNull(valueFunction, "valueFunction");
        return Collector.of(new Supplier() { // from class: c72
            @Override // java.util.function.Supplier
            public final Object get() {
                return sk7.builder();
            }
        }, new BiConsumer() { // from class: d72
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toImmutableListMultimap$18(keyFunction, valueFunction, (sk7.a) obj, obj2);
            }
        }, new BinaryOperator() { // from class: f72
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((sk7.a) obj).a((sk7.a) obj2);
            }
        }, new Function() { // from class: g72
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((sk7.a) obj).build();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, uk7<K, V>> M(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        return Collector.of(new Supplier() { // from class: u62
            @Override // java.util.function.Supplier
            public final Object get() {
                return new uk7.d();
            }
        }, new BiConsumer() { // from class: v62
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toImmutableMap$7(keyFunction, valueFunction, (uk7.d) obj, obj2);
            }
        }, new BinaryOperator() { // from class: w62
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((uk7.d) obj).a((uk7.d) obj2);
            }
        }, new Function() { // from class: x62
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((uk7.d) obj).buildOrThrow();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, uk7<K, V>> N(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        bqc.checkNotNull(mergeFunction);
        return Collectors.collectingAndThen(Collectors.toMap(keyFunction, valueFunction, mergeFunction, new Supplier() { // from class: l72
            @Override // java.util.function.Supplier
            public final Object get() {
                return new LinkedHashMap();
            }
        }), new Function() { // from class: m72
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return uk7.copyOf((Map) obj);
            }
        });
    }

    public static <T, E> Collector<T, ?, cl7<E>> O(final Function<? super T, ? extends E> elementFunction, final ToIntFunction<? super T> countFunction) {
        bqc.checkNotNull(elementFunction);
        bqc.checkNotNull(countFunction);
        return Collector.of(new Supplier() { // from class: d62
            @Override // java.util.function.Supplier
            public final Object get() {
                return vu8.create();
            }
        }, new BiConsumer() { // from class: e62
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toImmutableMultiset$2(elementFunction, countFunction, (nna) obj, obj2);
            }
        }, new BinaryOperator() { // from class: f62
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return y72.lambda$toImmutableMultiset$3((nna) obj, (nna) obj2);
            }
        }, new Function() { // from class: g62
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return y72.lambda$toImmutableMultiset$4((nna) obj);
            }
        }, new Collector.Characteristics[0]);
    }

    @g17
    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, kl7<K, V>> P(final Function<? super T, p6d<K>> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        return Collector.of(new Supplier() { // from class: m52
            @Override // java.util.function.Supplier
            public final Object get() {
                return kl7.builder();
            }
        }, new BiConsumer() { // from class: x52
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toImmutableRangeMap$17(keyFunction, valueFunction, (kl7.c) obj, obj2);
            }
        }, new BinaryOperator() { // from class: i62
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((kl7.c) obj).a((kl7.c) obj2);
            }
        }, new Function() { // from class: t62
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((kl7.c) obj).build();
            }
        }, new Collector.Characteristics[0]);
    }

    @g17
    public static <E extends Comparable<? super E>> Collector<p6d<E>, ?, ll7<E>> Q() {
        return (Collector<p6d<E>, ?, ll7<E>>) c;
    }

    public static <E> Collector<E, ?, ml7<E>> R() {
        return (Collector<E, ?, ml7<E>>) b;
    }

    public static <T, K, V> Collector<T, ?, pl7<K, V>> S(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        bqc.checkNotNull(keyFunction, "keyFunction");
        bqc.checkNotNull(valueFunction, "valueFunction");
        return Collector.of(new Supplier() { // from class: h72
            @Override // java.util.function.Supplier
            public final Object get() {
                return pl7.builder();
            }
        }, new BiConsumer() { // from class: i72
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toImmutableSetMultimap$21(keyFunction, valueFunction, (pl7.a) obj, obj2);
            }
        }, new BinaryOperator() { // from class: j72
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((pl7.a) obj).a((pl7.a) obj2);
            }
        }, new Function() { // from class: k72
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((pl7.a) obj).build();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, rl7<K, V>> T(final Comparator<? super K> comparator, final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        bqc.checkNotNull(comparator);
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        return Collector.of(new Supplier() { // from class: e72
            @Override // java.util.function.Supplier
            public final Object get() {
                return y72.lambda$toImmutableSortedMap$8(comparator);
            }
        }, new BiConsumer() { // from class: p72
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toImmutableSortedMap$9(keyFunction, valueFunction, (rl7.b) obj, obj2);
            }
        }, new BinaryOperator() { // from class: v72
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((rl7.b) obj).c((rl7.b) obj2);
            }
        }, new Function() { // from class: w72
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((rl7.b) obj).buildOrThrow();
            }
        }, Collector.Characteristics.UNORDERED);
    }

    public static <T, K, V> Collector<T, ?, rl7<K, V>> U(final Comparator<? super K> comparator, Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        bqc.checkNotNull(comparator);
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        bqc.checkNotNull(mergeFunction);
        return Collectors.collectingAndThen(Collectors.toMap(keyFunction, valueFunction, mergeFunction, new Supplier() { // from class: m62
            @Override // java.util.function.Supplier
            public final Object get() {
                return y72.lambda$toImmutableSortedMap$10(comparator);
            }
        }), new Function() { // from class: n62
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return rl7.copyOfSorted((TreeMap) obj);
            }
        });
    }

    public static <E> Collector<E, ?, bm7<E>> V(final Comparator<? super E> comparator) {
        bqc.checkNotNull(comparator);
        return Collector.of(new Supplier() { // from class: y62
            @Override // java.util.function.Supplier
            public final Object get() {
                return y72.lambda$toImmutableSortedSet$0(comparator);
            }
        }, new BiConsumer() { // from class: z62
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((bm7.a) obj).add(obj2);
            }
        }, new BinaryOperator() { // from class: a72
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((bm7.a) obj).c((bm7.a) obj2);
            }
        }, new Function() { // from class: b72
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bm7.a) obj).build();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K, V, M extends ena<K, V>> Collector<T, ?, M> W(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction, Supplier<M> multimapSupplier) {
        bqc.checkNotNull(keyFunction);
        bqc.checkNotNull(valueFunction);
        bqc.checkNotNull(multimapSupplier);
        return Collector.of(multimapSupplier, new BiConsumer() { // from class: t72
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toMultimap$24(keyFunction, valueFunction, (ena) obj, obj2);
            }
        }, new BinaryOperator() { // from class: u72
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return y72.lambda$toMultimap$25((ena) obj, (ena) obj2);
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, E, M extends nna<E>> Collector<T, ?, M> X(final Function<? super T, E> elementFunction, final ToIntFunction<? super T> countFunction, Supplier<M> multisetSupplier) {
        bqc.checkNotNull(elementFunction);
        bqc.checkNotNull(countFunction);
        bqc.checkNotNull(multisetSupplier);
        return Collector.of(multisetSupplier, new BiConsumer() { // from class: o72
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y72.lambda$toMultiset$5(elementFunction, countFunction, (nna) obj, obj2);
            }
        }, new BinaryOperator() { // from class: q72
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return y72.lambda$toMultiset$6((nna) obj, (nna) obj2);
            }
        }, new Collector.Characteristics[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$flatteningToImmutableListMultimap$19(Function function, Object obj) {
        return bqc.checkNotNull(function.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Stream lambda$flatteningToImmutableListMultimap$20(Function function, Object obj) {
        return ((Stream) function.apply(obj)).peek(new o62());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$flatteningToImmutableSetMultimap$22(Function function, Object obj) {
        return bqc.checkNotNull(function.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Stream lambda$flatteningToImmutableSetMultimap$23(Function function, Object obj) {
        return ((Stream) function.apply(obj)).peek(new o62());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$flatteningToMultimap$26(Function function, Function function2, ena enaVar, Object obj) {
        final Collection collection = enaVar.get(function.apply(obj));
        Stream stream = (Stream) function2.apply(obj);
        Objects.requireNonNull(collection);
        stream.forEachOrdered(new Consumer() { // from class: n72
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                collection.add(obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ena lambda$flatteningToMultimap$27(ena enaVar, ena enaVar2) {
        enaVar.putAll(enaVar2);
        return enaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableBiMap$11(Function function, Function function2, dk7.a aVar, Object obj) {
        aVar.put(function.apply(obj), function2.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$toImmutableEnumMap$12(Object obj, Object obj2) {
        throw new IllegalArgumentException("Multiple values for key: " + obj + ", " + obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b lambda$toImmutableEnumMap$13() {
        return new b(new BinaryOperator() { // from class: b52
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return y72.lambda$toImmutableEnumMap$12(obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableEnumMap$14(Function function, Function function2, b bVar, Object obj) {
        bVar.b((Enum) bqc.checkNotNull((Enum) function.apply(obj), "Null key for input %s", obj), bqc.checkNotNull(function2.apply(obj), "Null value for input %s", obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b lambda$toImmutableEnumMap$15(BinaryOperator binaryOperator) {
        return new b(binaryOperator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableEnumMap$16(Function function, Function function2, b bVar, Object obj) {
        bVar.b((Enum) bqc.checkNotNull((Enum) function.apply(obj), "Null key for input %s", obj), bqc.checkNotNull(function2.apply(obj), "Null value for input %s", obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c lambda$toImmutableEnumSetGeneric$1() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableListMultimap$18(Function function, Function function2, sk7.a aVar, Object obj) {
        aVar.put(function.apply(obj), function2.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableMap$7(Function function, Function function2, uk7.d dVar, Object obj) {
        dVar.put(function.apply(obj), function2.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableMultiset$2(Function function, ToIntFunction toIntFunction, nna nnaVar, Object obj) {
        nnaVar.add(bqc.checkNotNull(function.apply(obj)), toIntFunction.applyAsInt(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nna lambda$toImmutableMultiset$3(nna nnaVar, nna nnaVar2) {
        nnaVar.addAll(nnaVar2);
        return nnaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cl7 lambda$toImmutableMultiset$4(nna nnaVar) {
        return cl7.f(nnaVar.entrySet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableRangeMap$17(Function function, Function function2, kl7.c cVar, Object obj) {
        cVar.put((p6d) function.apply(obj), function2.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableSetMultimap$21(Function function, Function function2, pl7.a aVar, Object obj) {
        aVar.put(function.apply(obj), function2.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TreeMap lambda$toImmutableSortedMap$10(Comparator comparator) {
        return new TreeMap(comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rl7.b lambda$toImmutableSortedMap$8(Comparator comparator) {
        return new rl7.b(comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableSortedMap$9(Function function, Function function2, rl7.b bVar, Object obj) {
        bVar.put(function.apply(obj), function2.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ bm7.a lambda$toImmutableSortedSet$0(Comparator comparator) {
        return new bm7.a(comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toMultimap$24(Function function, Function function2, ena enaVar, Object obj) {
        enaVar.put(function.apply(obj), function2.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ena lambda$toMultimap$25(ena enaVar, ena enaVar2) {
        enaVar.putAll(enaVar2);
        return enaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toMultiset$5(Function function, ToIntFunction toIntFunction, nna nnaVar, Object obj) {
        nnaVar.add(function.apply(obj), toIntFunction.applyAsInt(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nna lambda$toMultiset$6(nna nnaVar, nna nnaVar2) {
        nnaVar.addAll(nnaVar2);
        return nnaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E extends Enum<E>> Collector<E, c<E>, ml7<E>> toImmutableEnumSetGeneric() {
        return Collector.of(new Supplier() { // from class: f52
            @Override // java.util.function.Supplier
            public final Object get() {
                return y72.lambda$toImmutableEnumSetGeneric$1();
            }
        }, new BiConsumer() { // from class: g52
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((y72.c) obj).a((Enum) obj2);
            }
        }, new BinaryOperator() { // from class: h52
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((y72.c) obj).b((y72.c) obj2);
            }
        }, new Function() { // from class: i52
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((y72.c) obj).c();
            }
        }, Collector.Characteristics.UNORDERED);
    }
}
