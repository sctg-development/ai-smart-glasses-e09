package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface vm2 {

    @dza
    public static final a a = a.a;
    public static final int b = -1;
    public static final int c = -3;

    public static final class a {
        public static final /* synthetic */ a a = new a();
        public static final int b = -1;
        public static final int c = -3;

        private a() {
        }
    }

    public static final class b {
        public static int decodeCollectionSize(@dza vm2 vm2Var, @dza hhe hheVar) {
            t08.checkNotNullParameter(hheVar, "descriptor");
            return -1;
        }

        public static /* synthetic */ Object decodeNullableSerializableElement$default(vm2 vm2Var, hhe hheVar, int i, t04 t04Var, Object obj, int i2, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeNullableSerializableElement");
            }
            if ((i2 & 8) != 0) {
                obj = null;
            }
            return vm2Var.decodeNullableSerializableElement(hheVar, i, t04Var, obj);
        }

        @j65
        public static boolean decodeSequentially(@dza vm2 vm2Var) {
            return false;
        }

        public static /* synthetic */ Object decodeSerializableElement$default(vm2 vm2Var, hhe hheVar, int i, t04 t04Var, Object obj, int i2, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            }
            if ((i2 & 8) != 0) {
                obj = null;
            }
            return vm2Var.decodeSerializableElement(hheVar, i, t04Var, obj);
        }
    }

    boolean decodeBooleanElement(@dza hhe hheVar, int i);

    byte decodeByteElement(@dza hhe hheVar, int i);

    char decodeCharElement(@dza hhe hheVar, int i);

    int decodeCollectionSize(@dza hhe hheVar);

    double decodeDoubleElement(@dza hhe hheVar, int i);

    int decodeElementIndex(@dza hhe hheVar);

    float decodeFloatElement(@dza hhe hheVar, int i);

    @dza
    vj3 decodeInlineElement(@dza hhe hheVar, int i);

    int decodeIntElement(@dza hhe hheVar, int i);

    long decodeLongElement(@dza hhe hheVar, int i);

    @j65
    @k1b
    <T> T decodeNullableSerializableElement(@dza hhe hheVar, int i, @dza t04<? extends T> t04Var, @k1b T t);

    @j65
    boolean decodeSequentially();

    <T> T decodeSerializableElement(@dza hhe hheVar, int i, @dza t04<? extends T> t04Var, @k1b T t);

    short decodeShortElement(@dza hhe hheVar, int i);

    @dza
    String decodeStringElement(@dza hhe hheVar, int i);

    void endStructure(@dza hhe hheVar);

    @dza
    pje getSerializersModule();
}
