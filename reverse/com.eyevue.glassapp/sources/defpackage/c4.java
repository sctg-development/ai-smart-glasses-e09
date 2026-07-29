package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nAbstractPolymorphicSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 4 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n475#2,2:116\n477#2,2:119\n82#3:118\n570#4,2:121\n572#4,2:124\n1#5:123\n*S KotlinDebug\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n*L\n33#1:116,2\n33#1:119,2\n35#1:118\n39#1:121,2\n39#1:124,2\n*E\n"})
@uy7
public abstract class c4<T> implements tc8<T> {
    /* JADX INFO: Access modifiers changed from: private */
    public final T decodeSequentially(vm2 vm2Var) {
        return (T) vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), 1, lmc.findPolymorphicSerializer(this, vm2Var, vm2Var.decodeStringElement(getDescriptor(), 0)), null, 8, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t04
    @dza
    public final T deserialize(@dza vj3 vj3Var) {
        T t;
        t08.checkNotNullParameter(vj3Var, "decoder");
        hhe descriptor = getDescriptor();
        vm2 vm2VarBeginStructure = vj3Var.beginStructure(descriptor);
        gdd.h hVar = new gdd.h();
        if (vm2VarBeginStructure.decodeSequentially()) {
            t = (T) decodeSequentially(vm2VarBeginStructure);
        } else {
            t = null;
            while (true) {
                int iDecodeElementIndex = vm2VarBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex == -1) {
                    if (t != null) {
                        t08.checkNotNull(t, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer");
                        break;
                    }
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) hVar.a)).toString());
                }
                if (iDecodeElementIndex == 0) {
                    hVar.a = (T) vm2VarBeginStructure.decodeStringElement(getDescriptor(), iDecodeElementIndex);
                } else {
                    if (iDecodeElementIndex != 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid index in polymorphic deserialization of ");
                        String str = (String) hVar.a;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb.append(str);
                        sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb.append(iDecodeElementIndex);
                        throw new fie(sb.toString());
                    }
                    T t2 = hVar.a;
                    if (t2 == 0) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    hVar.a = t2;
                    t = (T) vm2.b.decodeSerializableElement$default(vm2VarBeginStructure, getDescriptor(), iDecodeElementIndex, lmc.findPolymorphicSerializer(this, vm2VarBeginStructure, (String) t2), null, 8, null);
                }
            }
        }
        vm2VarBeginStructure.endStructure(descriptor);
        return t;
    }

    @uy7
    @k1b
    public t04<T> findPolymorphicSerializerOrNull(@dza vm2 vm2Var, @k1b String str) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        return vm2Var.getSerializersModule().getPolymorphic((wb8) getBaseClass(), str);
    }

    @dza
    public abstract wb8<T> getBaseClass();

    @Override // defpackage.gie
    public final void serialize(@dza et4 et4Var, @dza T t) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(t, "value");
        gie<? super T> gieVarFindPolymorphicSerializer = lmc.findPolymorphicSerializer(this, et4Var, t);
        hhe descriptor = getDescriptor();
        ym2 ym2VarBeginStructure = et4Var.beginStructure(descriptor);
        ym2VarBeginStructure.encodeStringElement(getDescriptor(), 0, gieVarFindPolymorphicSerializer.getDescriptor().getSerialName());
        hhe descriptor2 = getDescriptor();
        t08.checkNotNull(gieVarFindPolymorphicSerializer, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        ym2VarBeginStructure.encodeSerializableElement(descriptor2, 1, gieVarFindPolymorphicSerializer, t);
        ym2VarBeginStructure.endStructure(descriptor);
    }

    @uy7
    @k1b
    public gie<T> findPolymorphicSerializerOrNull(@dza et4 et4Var, @dza T t) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(t, "value");
        return et4Var.getSerializersModule().getPolymorphic(getBaseClass(), t);
    }
}
