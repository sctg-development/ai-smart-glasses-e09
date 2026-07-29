package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTuples.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tuples.kt\nkotlinx/serialization/internal/KeyValueSerializer\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,168:1\n570#2,4:169\n*S KotlinDebug\n*F\n+ 1 Tuples.kt\nkotlinx/serialization/internal/KeyValueSerializer\n*L\n35#1:169,4\n*E\n"})
@o1d
public abstract class we8<K, V, R> implements tc8<R> {

    @dza
    public final tc8<K> a;

    @dza
    public final tc8<V> b;

    public /* synthetic */ we8(tc8 tc8Var, tc8 tc8Var2, oo3 oo3Var) {
        this(tc8Var, tc8Var2);
    }

    @dza
    public final tc8<K> a() {
        return this.a;
    }

    @dza
    public final tc8<V> b() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t04
    public R deserialize(@dza vj3 vj3Var) {
        R r;
        t08.checkNotNullParameter(vj3Var, "decoder");
        hhe descriptor = getDescriptor();
        vm2 vm2VarBeginStructure = vj3Var.beginStructure(descriptor);
        if (vm2VarBeginStructure.decodeSequentially()) {
            r = (R) toResult(vm2.b.decodeSerializableElement$default(vm2VarBeginStructure, getDescriptor(), 0, a(), null, 8, null), vm2.b.decodeSerializableElement$default(vm2VarBeginStructure, getDescriptor(), 1, b(), null, 8, null));
        } else {
            Object objDecodeSerializableElement$default = qtg.a;
            Object objDecodeSerializableElement$default2 = qtg.a;
            while (true) {
                int iDecodeElementIndex = vm2VarBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex == -1) {
                    if (objDecodeSerializableElement$default == qtg.a) {
                        throw new fie("Element 'key' is missing");
                    }
                    if (objDecodeSerializableElement$default2 == qtg.a) {
                        throw new fie("Element 'value' is missing");
                    }
                    r = (R) toResult(objDecodeSerializableElement$default, objDecodeSerializableElement$default2);
                    break;
                }
                if (iDecodeElementIndex == 0) {
                    objDecodeSerializableElement$default = vm2.b.decodeSerializableElement$default(vm2VarBeginStructure, getDescriptor(), 0, a(), null, 8, null);
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new fie("Invalid index: " + iDecodeElementIndex);
                    }
                    objDecodeSerializableElement$default2 = vm2.b.decodeSerializableElement$default(vm2VarBeginStructure, getDescriptor(), 1, b(), null, 8, null);
                }
            }
        }
        vm2VarBeginStructure.endStructure(descriptor);
        return r;
    }

    public abstract K getKey(R r);

    public abstract V getValue(R r);

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, R r) {
        t08.checkNotNullParameter(et4Var, "encoder");
        ym2 ym2VarBeginStructure = et4Var.beginStructure(getDescriptor());
        ym2VarBeginStructure.encodeSerializableElement(getDescriptor(), 0, this.a, getKey(r));
        ym2VarBeginStructure.encodeSerializableElement(getDescriptor(), 1, this.b, getValue(r));
        ym2VarBeginStructure.endStructure(getDescriptor());
    }

    public abstract R toResult(K k, V v);

    private we8(tc8<K> tc8Var, tc8<V> tc8Var2) {
        this.a = tc8Var;
        this.b = tc8Var2;
    }
}
