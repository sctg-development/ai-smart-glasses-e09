package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "StreamsKt")
public final class qjf {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,22:1\n31#2:23\n*E\n"})
    public static final class a<T> implements yfe<T> {
        public final /* synthetic */ Stream a;

        public a(Stream stream) {
            this.a = stream;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            Iterator<T> it = this.a.iterator();
            t08.checkNotNullExpressionValue(it, "iterator(...)");
            return it;
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,22:1\n39#2:23\n*E\n"})
    public static final class b implements yfe<Integer> {
        public final /* synthetic */ IntStream a;

        public b(IntStream intStream) {
            this.a = intStream;
        }

        @Override // defpackage.yfe
        public Iterator<Integer> iterator() {
            Iterator<Integer> it = this.a.iterator();
            t08.checkNotNullExpressionValue(it, "iterator(...)");
            return it;
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,22:1\n47#2:23\n*E\n"})
    public static final class c implements yfe<Long> {
        public final /* synthetic */ LongStream a;

        public c(LongStream longStream) {
            this.a = longStream;
        }

        @Override // defpackage.yfe
        public Iterator<Long> iterator() {
            Iterator<Long> it = this.a.iterator();
            t08.checkNotNullExpressionValue(it, "iterator(...)");
            return it;
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,22:1\n55#2:23\n*E\n"})
    public static final class d implements yfe<Double> {
        public final /* synthetic */ DoubleStream a;

        public d(DoubleStream doubleStream) {
            this.a = doubleStream;
        }

        @Override // defpackage.yfe
        public Iterator<Double> iterator() {
            Iterator<Double> it = this.a.iterator();
            t08.checkNotNullExpressionValue(it, "iterator(...)");
            return it;
        }
    }

    @dza
    @nxe(version = "1.2")
    public static final <T> yfe<T> asSequence(@dza Stream<T> stream) {
        t08.checkNotNullParameter(stream, "<this>");
        return new a(stream);
    }

    @dza
    @nxe(version = "1.2")
    public static final <T> Stream<T> asStream(@dza final yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Stream<T> stream = StreamSupport.stream(new Supplier() { // from class: pjf
            @Override // java.util.function.Supplier
            public final Object get() {
                return qjf.asStream$lambda$4(yfeVar);
            }
        }, 16, false);
        t08.checkNotNullExpressionValue(stream, "stream(...)");
        return stream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Spliterator asStream$lambda$4(yfe yfeVar) {
        return Spliterators.spliteratorUnknownSize(yfeVar.iterator(), 16);
    }

    @dza
    @nxe(version = "1.2")
    public static final <T> List<T> toList(@dza Stream<T> stream) {
        t08.checkNotNullParameter(stream, "<this>");
        Object objCollect = stream.collect(Collectors.toList());
        t08.checkNotNullExpressionValue(objCollect, "collect(...)");
        return (List) objCollect;
    }

    @dza
    @nxe(version = "1.2")
    public static final yfe<Integer> asSequence(@dza IntStream intStream) {
        t08.checkNotNullParameter(intStream, "<this>");
        return new b(intStream);
    }

    @dza
    @nxe(version = "1.2")
    public static final List<Integer> toList(@dza IntStream intStream) {
        t08.checkNotNullParameter(intStream, "<this>");
        int[] array = intStream.toArray();
        t08.checkNotNullExpressionValue(array, "toArray(...)");
        return q70.asList(array);
    }

    @dza
    @nxe(version = "1.2")
    public static final yfe<Long> asSequence(@dza LongStream longStream) {
        t08.checkNotNullParameter(longStream, "<this>");
        return new c(longStream);
    }

    @dza
    @nxe(version = "1.2")
    public static final List<Long> toList(@dza LongStream longStream) {
        t08.checkNotNullParameter(longStream, "<this>");
        long[] array = longStream.toArray();
        t08.checkNotNullExpressionValue(array, "toArray(...)");
        return q70.asList(array);
    }

    @dza
    @nxe(version = "1.2")
    public static final yfe<Double> asSequence(@dza DoubleStream doubleStream) {
        t08.checkNotNullParameter(doubleStream, "<this>");
        return new d(doubleStream);
    }

    @dza
    @nxe(version = "1.2")
    public static final List<Double> toList(@dza DoubleStream doubleStream) {
        t08.checkNotNullParameter(doubleStream, "<this>");
        double[] array = doubleStream.toArray();
        t08.checkNotNullExpressionValue(array, "toArray(...)");
        return q70.asList(array);
    }
}
