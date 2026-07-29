package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
@ye7
public final class ria {
    public static final Collector<Object, ?, Optional<Object>> a;
    public static final Object b;
    public static final Collector<Object, ?, Object> c;

    public static final class a {
        public static final int c = 4;

        @tv1
        public Object a = null;
        public List<Object> b = Collections.emptyList();

        public void a(Object o) {
            bqc.checkNotNull(o);
            if (this.a == null) {
                this.a = o;
                return;
            }
            if (this.b.isEmpty()) {
                ArrayList arrayList = new ArrayList(4);
                this.b = arrayList;
                arrayList.add(o);
            } else {
                if (this.b.size() >= 4) {
                    throw e(true);
                }
                this.b.add(o);
            }
        }

        public a b(a other) {
            if (this.a == null) {
                return other;
            }
            if (other.a == null) {
                return this;
            }
            if (this.b.isEmpty()) {
                this.b = new ArrayList();
            }
            this.b.add(other.a);
            this.b.addAll(other.b);
            if (this.b.size() <= 4) {
                return this;
            }
            List<Object> list = this.b;
            list.subList(4, list.size()).clear();
            throw e(true);
        }

        public Object c() {
            if (this.a == null) {
                throw new NoSuchElementException();
            }
            if (this.b.isEmpty()) {
                return this.a;
            }
            throw e(false);
        }

        @ye7
        public Optional<Object> d() {
            if (this.b.isEmpty()) {
                return Optional.ofNullable(this.a);
            }
            throw e(false);
        }

        public IllegalArgumentException e(boolean overflow) {
            StringBuilder sb = new StringBuilder();
            sb.append("expected one element but was: <");
            sb.append(this.a);
            for (Object obj : this.b) {
                sb.append(", ");
                sb.append(obj);
            }
            if (overflow) {
                sb.append(", ...");
            }
            sb.append('>');
            throw new IllegalArgumentException(sb.toString());
        }
    }

    static {
        Supplier supplier = new Supplier() { // from class: lia
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ria.a();
            }
        };
        BiConsumer biConsumer = new BiConsumer() { // from class: mia
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ria.a) obj).a(obj2);
            }
        };
        BinaryOperator binaryOperator = new BinaryOperator() { // from class: nia
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ria.a) obj).b((ria.a) obj2);
            }
        };
        Function function = new Function() { // from class: oia
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ria.a) obj).d();
            }
        };
        Collector.Characteristics characteristics = Collector.Characteristics.UNORDERED;
        a = Collector.of(supplier, biConsumer, binaryOperator, function, characteristics);
        b = new Object();
        c = Collector.of(new Supplier() { // from class: lia
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ria.a();
            }
        }, new BiConsumer() { // from class: pia
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ria.lambda$static$0((ria.a) obj, obj2);
            }
        }, new BinaryOperator() { // from class: nia
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ria.a) obj).b((ria.a) obj2);
            }
        }, new Function() { // from class: qia
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ria.lambda$static$1((ria.a) obj);
            }
        }, characteristics);
    }

    private ria() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(a aVar, Object obj) {
        if (obj == null) {
            obj = b;
        }
        aVar.a(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$1(a aVar) {
        Object objC = aVar.c();
        if (objC == b) {
            return null;
        }
        return objC;
    }

    public static <T> Collector<T, ?, T> onlyElement() {
        return (Collector<T, ?, T>) c;
    }

    public static <T> Collector<T, ?, Optional<T>> toOptional() {
        return (Collector<T, ?, Optional<T>>) a;
    }
}
