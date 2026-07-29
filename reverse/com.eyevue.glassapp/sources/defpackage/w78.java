package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface w78 extends vj3, vm2 {

    public static final class a {
        public static int decodeCollectionSize(@dza w78 w78Var, @dza hhe hheVar) {
            t08.checkNotNullParameter(hheVar, "descriptor");
            return vm2.b.decodeCollectionSize(w78Var, hheVar);
        }

        @j65
        @k1b
        public static <T> T decodeNullableSerializableValue(@dza w78 w78Var, @dza t04<? extends T> t04Var) {
            t08.checkNotNullParameter(t04Var, "deserializer");
            return (T) vj3.a.decodeNullableSerializableValue(w78Var, t04Var);
        }

        @j65
        public static boolean decodeSequentially(@dza w78 w78Var) {
            return vm2.b.decodeSequentially(w78Var);
        }

        public static <T> T decodeSerializableValue(@dza w78 w78Var, @dza t04<? extends T> t04Var) {
            t08.checkNotNullParameter(t04Var, "deserializer");
            return (T) vj3.a.decodeSerializableValue(w78Var, t04Var);
        }
    }

    @dza
    a88 decodeJsonElement();

    @dza
    j78 getJson();
}
