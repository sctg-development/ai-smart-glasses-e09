package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class k88 implements tc8<a88> {

    @dza
    public static final k88 a = new k88();

    @dza
    public static final hhe b = phe.buildSerialDescriptor("kotlinx.serialization.json.JsonElement", dmc.b.a, new hhe[0], new gm6() { // from class: e88
        @Override // defpackage.gm6
        public final Object invoke(Object obj) {
            return k88.descriptor$lambda$5((az1) obj);
        }
    });

    private k88() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h descriptor$lambda$5(az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "$this$buildSerialDescriptor");
        az1.element$default(az1Var, "JsonPrimitive", l88.defer(new dm6() { // from class: f88
            @Override // defpackage.dm6
            public final Object invoke() {
                return k88.descriptor$lambda$5$lambda$0();
            }
        }), null, false, 12, null);
        az1.element$default(az1Var, "JsonNull", l88.defer(new dm6() { // from class: g88
            @Override // defpackage.dm6
            public final Object invoke() {
                return k88.descriptor$lambda$5$lambda$1();
            }
        }), null, false, 12, null);
        az1.element$default(az1Var, "JsonLiteral", l88.defer(new dm6() { // from class: h88
            @Override // defpackage.dm6
            public final Object invoke() {
                return k88.descriptor$lambda$5$lambda$2();
            }
        }), null, false, 12, null);
        az1.element$default(az1Var, "JsonObject", l88.defer(new dm6() { // from class: i88
            @Override // defpackage.dm6
            public final Object invoke() {
                return k88.descriptor$lambda$5$lambda$3();
            }
        }), null, false, 12, null);
        az1.element$default(az1Var, "JsonArray", l88.defer(new dm6() { // from class: j88
            @Override // defpackage.dm6
            public final Object invoke() {
                return k88.descriptor$lambda$5$lambda$4();
            }
        }), null, false, 12, null);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe descriptor$lambda$5$lambda$0() {
        return q98.a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe descriptor$lambda$5$lambda$1() {
        return g98.a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe descriptor$lambda$5$lambda$2() {
        return z88.a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe descriptor$lambda$5$lambda$3() {
        return k98.a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe descriptor$lambda$5$lambda$4() {
        return m78.a.getDescriptor();
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.t04
    @dza
    public a88 deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return l88.asJsonDecoder(vj3Var).decodeJsonElement();
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza a88 a88Var) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(a88Var, "value");
        l88.verify(et4Var);
        if (a88Var instanceof n98) {
            et4Var.encodeSerializableValue(q98.a, a88Var);
        } else if (a88Var instanceof i98) {
            et4Var.encodeSerializableValue(k98.a, a88Var);
        } else {
            if (!(a88Var instanceof k78)) {
                throw new ixa();
            }
            et4Var.encodeSerializableValue(m78.a, a88Var);
        }
    }
}
