package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class qf1 {
    @j65
    public static final /* synthetic */ <T, E extends T> tc8<E[]> ArraySerializer(tc8<E> tc8Var) {
        t08.checkNotNullParameter(tc8Var, "elementSerializer");
        t08.reifiedOperationMarker(4, "T");
        return ArraySerializer(sdd.getOrCreateKotlinClass(Object.class), tc8Var);
    }

    @dza
    public static final tc8<boolean[]> BooleanArraySerializer() {
        return a91.c;
    }

    @dza
    public static final tc8<byte[]> ByteArraySerializer() {
        return lh1.c;
    }

    @dza
    public static final tc8<char[]> CharArraySerializer() {
        return jt1.c;
    }

    @dza
    public static final tc8<double[]> DoubleArraySerializer() {
        return ed4.c;
    }

    @dza
    public static final tc8<float[]> FloatArraySerializer() {
        return ms5.c;
    }

    @dza
    public static final tc8<int[]> IntArraySerializer() {
        return kt7.c;
    }

    @dza
    public static final <T> tc8<List<T>> ListSerializer(@dza tc8<T> tc8Var) {
        t08.checkNotNullParameter(tc8Var, "elementSerializer");
        return new p60(tc8Var);
    }

    @dza
    public static final tc8<long[]> LongArraySerializer() {
        return l79.c;
    }

    @dza
    public static final <K, V> tc8<Map.Entry<K, V>> MapEntrySerializer(@dza tc8<K> tc8Var, @dza tc8<V> tc8Var2) {
        t08.checkNotNullParameter(tc8Var, "keySerializer");
        t08.checkNotNullParameter(tc8Var2, "valueSerializer");
        return new jf9(tc8Var, tc8Var2);
    }

    @dza
    public static final <K, V> tc8<Map<K, V>> MapSerializer(@dza tc8<K> tc8Var, @dza tc8<V> tc8Var2) {
        t08.checkNotNullParameter(tc8Var, "keySerializer");
        t08.checkNotNullParameter(tc8Var2, "valueSerializer");
        return new su8(tc8Var, tc8Var2);
    }

    @j65
    @dza
    public static final tc8 NothingSerializer() {
        return mza.a;
    }

    @dza
    public static final <K, V> tc8<zvb<K, V>> PairSerializer(@dza tc8<K> tc8Var, @dza tc8<V> tc8Var2) {
        t08.checkNotNullParameter(tc8Var, "keySerializer");
        t08.checkNotNullParameter(tc8Var2, "valueSerializer");
        return new dwb(tc8Var, tc8Var2);
    }

    @dza
    public static final <T> tc8<Set<T>> SetSerializer(@dza tc8<T> tc8Var) {
        t08.checkNotNullParameter(tc8Var, "elementSerializer");
        return new xu8(tc8Var);
    }

    @dza
    public static final tc8<short[]> ShortArraySerializer() {
        return vre.c;
    }

    @dza
    public static final <A, B, C> tc8<msg<A, B, C>> TripleSerializer(@dza tc8<A> tc8Var, @dza tc8<B> tc8Var2, @dza tc8<C> tc8Var3) {
        t08.checkNotNullParameter(tc8Var, "aSerializer");
        t08.checkNotNullParameter(tc8Var2, "bSerializer");
        t08.checkNotNullParameter(tc8Var3, "cSerializer");
        return new osg(tc8Var, tc8Var2, tc8Var3);
    }

    @j65
    @s65
    @dza
    public static final tc8<bxg> UByteArraySerializer() {
        return exg.c;
    }

    @j65
    @s65
    @dza
    public static final tc8<zxg> UIntArraySerializer() {
        return cyg.c;
    }

    @j65
    @s65
    @dza
    public static final tc8<jyg> ULongArraySerializer() {
        return myg.c;
    }

    @j65
    @s65
    @dza
    public static final tc8<dzg> UShortArraySerializer() {
        return gzg.c;
    }

    @dza
    public static final <T> tc8<T> getNullable(@dza tc8<T> tc8Var) {
        t08.checkNotNullParameter(tc8Var, "<this>");
        return tc8Var.getDescriptor().isNullable() ? tc8Var : new u1b(tc8Var);
    }

    public static /* synthetic */ void getNullable$annotations(tc8 tc8Var) {
    }

    @dza
    public static final tc8<Character> serializer(@dza nt1 nt1Var) {
        t08.checkNotNullParameter(nt1Var, "<this>");
        return bu1.a;
    }

    @j65
    @dza
    public static final <T, E extends T> tc8<E[]> ArraySerializer(@dza wb8<T> wb8Var, @dza tc8<E> tc8Var) {
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(tc8Var, "elementSerializer");
        return new jdd(wb8Var, tc8Var);
    }

    @dza
    public static final tc8<Byte> serializer(@dza ji1 ji1Var) {
        t08.checkNotNullParameter(ji1Var, "<this>");
        return oi1.a;
    }

    @dza
    public static final tc8<Short> serializer(@dza wre wreVar) {
        t08.checkNotNullParameter(wreVar, "<this>");
        return yre.a;
    }

    @dza
    public static final tc8<Integer> serializer(@dza lt7 lt7Var) {
        t08.checkNotNullParameter(lt7Var, "<this>");
        return uu7.a;
    }

    @dza
    public static final tc8<Long> serializer(@dza n79 n79Var) {
        t08.checkNotNullParameter(n79Var, "<this>");
        return n89.a;
    }

    @dza
    public static final tc8<Float> serializer(@dza ns5 ns5Var) {
        t08.checkNotNullParameter(ns5Var, "<this>");
        return kt5.a;
    }

    @dza
    public static final tc8<Double> serializer(@dza id4 id4Var) {
        t08.checkNotNullParameter(id4Var, "<this>");
        return nd4.a;
    }

    @dza
    public static final tc8<Boolean> serializer(@dza c91 c91Var) {
        t08.checkNotNullParameter(c91Var, "<this>");
        return f91.a;
    }

    @dza
    public static final tc8<u1h> serializer(@dza u1h u1hVar) {
        t08.checkNotNullParameter(u1hVar, "<this>");
        return y1h.b;
    }

    @dza
    public static final tc8<String> serializer(@dza yjf yjfVar) {
        t08.checkNotNullParameter(yjfVar, "<this>");
        return vkf.a;
    }

    @dza
    public static final tc8<qxg> serializer(@dza qxg.a aVar) {
        t08.checkNotNullParameter(aVar, "<this>");
        return hyg.a;
    }

    @dza
    public static final tc8<iyg> serializer(@dza iyg.a aVar) {
        t08.checkNotNullParameter(aVar, "<this>");
        return ryg.a;
    }

    @dza
    public static final tc8<axg> serializer(@dza axg.a aVar) {
        t08.checkNotNullParameter(aVar, "<this>");
        return gxg.a;
    }

    @dza
    public static final tc8<czg> serializer(@dza czg.a aVar) {
        t08.checkNotNullParameter(aVar, "<this>");
        return izg.a;
    }

    @dza
    public static final tc8<dl4> serializer(@dza dl4.a aVar) {
        t08.checkNotNullParameter(aVar, "<this>");
        return ml4.a;
    }

    @t65
    @dza
    public static final tc8<p9h> serializer(@dza p9h.a aVar) {
        t08.checkNotNullParameter(aVar, "<this>");
        return w9h.a;
    }
}
