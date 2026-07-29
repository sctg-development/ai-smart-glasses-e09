package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJsonElementSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonElementSerializers.kt\nkotlinx/serialization/json/JsonLiteralSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
public final class z88 implements tc8<y88> {

    @dza
    public static final z88 a = new z88();

    @dza
    public static final hhe b = phe.PrimitiveSerialDescriptor("kotlinx.serialization.json.JsonLiteral", ptc.i.a);

    private z88() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.t04
    @dza
    public y88 deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        a88 a88VarDecodeJsonElement = l88.asJsonDecoder(vj3Var).decodeJsonElement();
        if (a88VarDecodeJsonElement instanceof y88) {
            return (y88) a88VarDecodeJsonElement;
        }
        throw q88.JsonDecodingException(-1, "Unexpected JSON element, expected JsonLiteral, had " + sdd.getOrCreateKotlinClass(a88VarDecodeJsonElement.getClass()), a88VarDecodeJsonElement.toString());
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza y88 y88Var) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(y88Var, "value");
        l88.verify(et4Var);
        if (y88Var.isString()) {
            et4Var.encodeString(y88Var.getContent());
            return;
        }
        if (y88Var.getCoerceToInlineType$kotlinx_serialization_json() != null) {
            et4Var.encodeInline(y88Var.getCoerceToInlineType$kotlinx_serialization_json()).encodeString(y88Var.getContent());
            return;
        }
        Long longOrNull = tlf.toLongOrNull(y88Var.getContent());
        if (longOrNull != null) {
            et4Var.encodeLong(longOrNull.longValue());
            return;
        }
        iyg uLongOrNull = jzg.toULongOrNull(y88Var.getContent());
        if (uLongOrNull != null) {
            et4Var.encodeInline(qf1.serializer(iyg.b).getDescriptor()).encodeLong(uLongOrNull.m2399unboximpl());
            return;
        }
        Double doubleOrNull = slf.toDoubleOrNull(y88Var.getContent());
        if (doubleOrNull != null) {
            et4Var.encodeDouble(doubleOrNull.doubleValue());
            return;
        }
        Boolean booleanStrictOrNull = zlf.toBooleanStrictOrNull(y88Var.getContent());
        if (booleanStrictOrNull != null) {
            et4Var.encodeBoolean(booleanStrictOrNull.booleanValue());
        } else {
            et4Var.encodeString(y88Var.getContent());
        }
    }
}
