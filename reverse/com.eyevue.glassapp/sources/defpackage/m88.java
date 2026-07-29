package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface m88 extends et4, ym2 {

    public static final class a {
        @dza
        public static ym2 beginCollection(@dza m88 m88Var, @dza hhe hheVar, int i) {
            t08.checkNotNullParameter(hheVar, "descriptor");
            return et4.a.beginCollection(m88Var, hheVar, i);
        }

        @j65
        public static void encodeNotNullMark(@dza m88 m88Var) {
            et4.a.encodeNotNullMark(m88Var);
        }

        @j65
        public static <T> void encodeNullableSerializableValue(@dza m88 m88Var, @dza gie<? super T> gieVar, @k1b T t) {
            t08.checkNotNullParameter(gieVar, "serializer");
            et4.a.encodeNullableSerializableValue(m88Var, gieVar, t);
        }

        public static <T> void encodeSerializableValue(@dza m88 m88Var, @dza gie<? super T> gieVar, T t) {
            t08.checkNotNullParameter(gieVar, "serializer");
            et4.a.encodeSerializableValue(m88Var, gieVar, t);
        }

        @j65
        public static boolean shouldEncodeElementDefault(@dza m88 m88Var, @dza hhe hheVar, int i) {
            t08.checkNotNullParameter(hheVar, "descriptor");
            return ym2.a.shouldEncodeElementDefault(m88Var, hheVar, i);
        }
    }

    void encodeJsonElement(@dza a88 a88Var);

    @dza
    j78 getJson();
}
