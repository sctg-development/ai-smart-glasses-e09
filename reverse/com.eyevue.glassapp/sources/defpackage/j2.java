package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTreeJsonEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeEncoder\n+ 2 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 WriteMode.kt\nkotlinx/serialization/json/internal/WriteModeKt\n*L\n1#1,280:1\n21#2,12:281\n35#2,13:294\n1#3:293\n36#4,9:307\n*S KotlinDebug\n*F\n+ 1 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeEncoder\n*L\n84#1:281,12\n84#1:294,13\n84#1:293\n154#1:307,9\n*E\n"})
@j65
public abstract class j2 extends psa implements m88 {

    @dza
    public final j78 b;

    @dza
    public final gm6<a88, u1h> c;

    @dza
    @cb8
    public final p78 d;

    @k1b
    public String e;

    @k1b
    public String f;

    public static final class a extends g1 {
        public final /* synthetic */ String b;
        public final /* synthetic */ hhe c;

        public a(String str, hhe hheVar) {
            this.b = str;
            this.c = hheVar;
        }

        @Override // defpackage.g1, defpackage.et4
        public void encodeString(String str) {
            t08.checkNotNullParameter(str, "value");
            j2.this.putElement(this.b, new y88(str, false, this.c));
        }

        @Override // defpackage.et4, defpackage.ym2
        public pje getSerializersModule() {
            return j2.this.getJson().getSerializersModule();
        }
    }

    public static final class b extends g1 {
        public final pje a;
        public final /* synthetic */ String c;

        public b(String str) {
            this.c = str;
            this.a = j2.this.getJson().getSerializersModule();
        }

        @Override // defpackage.g1, defpackage.et4
        public void encodeByte(byte b) {
            putUnquotedString(axg.m846toStringimpl(axg.m802constructorimpl(b)));
        }

        @Override // defpackage.g1, defpackage.et4
        public void encodeInt(int i) {
            putUnquotedString(Integer.toUnsignedString(qxg.m4029constructorimpl(i)));
        }

        @Override // defpackage.g1, defpackage.et4
        public void encodeLong(long j) {
            putUnquotedString(Long.toUnsignedString(iyg.m2347constructorimpl(j)));
        }

        @Override // defpackage.g1, defpackage.et4
        public void encodeShort(short s) {
            putUnquotedString(czg.m1198toStringimpl(czg.m1154constructorimpl(s)));
        }

        @Override // defpackage.et4, defpackage.ym2
        public pje getSerializersModule() {
            return this.a;
        }

        public final void putUnquotedString(String str) {
            t08.checkNotNullParameter(str, w32.h);
            j2.this.putElement(this.c, new y88(str, false, null, 4, null));
        }
    }

    public /* synthetic */ j2(j78 j78Var, gm6 gm6Var, oo3 oo3Var) {
        this(j78Var, gm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h beginStructure$lambda$2(j2 j2Var, a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "node");
        j2Var.putElement(j2Var.c(), a88Var);
        return u1h.a;
    }

    private final a inlineUnquotedLiteralEncoder(String str, hhe hheVar) {
        return new a(str, hheVar);
    }

    @lrf
    private final b inlineUnsignedNumberEncoder(String str) {
        return new b(str);
    }

    @Override // defpackage.ywf
    public void b(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        this.c.invoke(getCurrent());
    }

    @Override // defpackage.ywf, defpackage.et4
    @dza
    public ym2 beginStructure(@dza hhe hheVar) {
        j2 ba8Var;
        t08.checkNotNullParameter(hheVar, "descriptor");
        gm6<a88, u1h> gm6Var = d() == null ? this.c : new gm6() { // from class: i2
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return j2.beginStructure$lambda$2(this.a, (a88) obj);
            }
        };
        whe kind = hheVar.getKind();
        if (t08.areEqual(kind, knf.b.a) || (kind instanceof dmc)) {
            ba8Var = new ba8(this.b, gm6Var);
        } else if (t08.areEqual(kind, knf.c.a)) {
            j78 j78Var = this.b;
            hhe hheVarCarrierDescriptor = ezh.carrierDescriptor(hheVar.getElementDescriptor(0), j78Var.getSerializersModule());
            whe kind2 = hheVarCarrierDescriptor.getKind();
            if ((kind2 instanceof ptc) || t08.areEqual(kind2, whe.b.a)) {
                ba8Var = new da8(this.b, gm6Var);
            } else {
                if (!j78Var.getConfiguration().getAllowStructuredMapKeys()) {
                    throw q88.InvalidKeyKindException(hheVarCarrierDescriptor);
                }
                ba8Var = new ba8(this.b, gm6Var);
            }
        } else {
            ba8Var = new z98(this.b, gm6Var);
        }
        String str = this.e;
        if (str != null) {
            if (ba8Var instanceof da8) {
                da8 da8Var = (da8) ba8Var;
                da8Var.putElement("key", c88.JsonPrimitive(str));
                String serialName = this.f;
                if (serialName == null) {
                    serialName = hheVar.getSerialName();
                }
                da8Var.putElement("value", c88.JsonPrimitive(serialName));
            } else {
                String serialName2 = this.f;
                if (serialName2 == null) {
                    serialName2 = hheVar.getSerialName();
                }
                ba8Var.putElement(str, c88.JsonPrimitive(serialName2));
            }
            this.e = null;
            this.f = null;
        }
        return ba8Var;
    }

    @Override // defpackage.ywf, defpackage.et4
    @dza
    public et4 encodeInline(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (d() == null) {
            return new p98(this.b, this.c).encodeInline(hheVar);
        }
        if (this.e != null) {
            this.f = hheVar.getSerialName();
        }
        return super.encodeInline(hheVar);
    }

    @Override // defpackage.m88
    public void encodeJsonElement(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "element");
        if (this.e == null || (a88Var instanceof i98)) {
            encodeSerializableValue(k88.a, a88Var);
        } else {
            emc.throwJsonElementPolymorphicException(this.f, a88Var);
            throw new bg8();
        }
    }

    @Override // defpackage.ywf, defpackage.et4
    public void encodeNotNullMark() {
    }

    @Override // defpackage.ywf, defpackage.et4
    public void encodeNull() {
        String strD = d();
        if (strD == null) {
            this.c.invoke(f98.INSTANCE);
        } else {
            encodeTaggedNull(strD);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ywf, defpackage.et4
    public <T> void encodeSerializableValue(@dza gie<? super T> gieVar, T t) {
        String strClassDiscriminator;
        t08.checkNotNullParameter(gieVar, "serializer");
        if (d() == null && mrg.getRequiresTopLevelTag(ezh.carrierDescriptor(gieVar.getDescriptor(), getSerializersModule()))) {
            new p98(this.b, this.c).encodeSerializableValue(gieVar, t);
            return;
        }
        if (getJson().getConfiguration().getUseArrayPolymorphism()) {
            gieVar.serialize(this, t);
            return;
        }
        boolean z = gieVar instanceof c4;
        if (!z) {
            int i = emc.a.a[getJson().getConfiguration().getClassDiscriminatorMode().ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new ixa();
                }
                whe kind = gieVar.getDescriptor().getKind();
                strClassDiscriminator = (t08.areEqual(kind, knf.a.a) || t08.areEqual(kind, knf.d.a)) ? emc.classDiscriminator(gieVar.getDescriptor(), getJson()) : null;
            }
        } else if (getJson().getConfiguration().getClassDiscriminatorMode() != qy1.NONE) {
        }
        if (z) {
            c4 c4Var = (c4) gieVar;
            if (t == 0) {
                throw new IllegalArgumentException(("Value for serializer " + c4Var.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            gie<? super T> gieVarFindPolymorphicSerializer = lmc.findPolymorphicSerializer(c4Var, this, t);
            if (strClassDiscriminator != null) {
                emc.validateIfSealed(gieVar, gieVarFindPolymorphicSerializer, strClassDiscriminator);
            }
            emc.checkKind(gieVarFindPolymorphicSerializer.getDescriptor().getKind());
            t08.checkNotNull(gieVarFindPolymorphicSerializer, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>");
            gieVar = gieVarFindPolymorphicSerializer;
        }
        if (strClassDiscriminator != null) {
            String serialName = gieVar.getDescriptor().getSerialName();
            this.e = strClassDiscriminator;
            this.f = serialName;
        }
        gieVar.serialize(this, t);
    }

    @Override // defpackage.psa
    @dza
    public String g(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "parentName");
        t08.checkNotNullParameter(str2, "childName");
        return str2;
    }

    @dza
    public abstract a88 getCurrent();

    @Override // defpackage.m88
    @dza
    public final j78 getJson() {
        return this.b;
    }

    @Override // defpackage.ywf, defpackage.et4, defpackage.ym2
    @dza
    public final pje getSerializersModule() {
        return this.b.getSerializersModule();
    }

    @Override // defpackage.psa
    @dza
    public String h(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return d98.getJsonElementName(hheVar, this.b, i);
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedBoolean(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "tag");
        putElement(str, c88.JsonPrimitive(Boolean.valueOf(z)));
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedByte(@dza String str, byte b2) {
        t08.checkNotNullParameter(str, "tag");
        putElement(str, c88.JsonPrimitive(Byte.valueOf(b2)));
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedChar(@dza String str, char c) {
        t08.checkNotNullParameter(str, "tag");
        putElement(str, c88.JsonPrimitive(String.valueOf(c)));
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedDouble(@dza String str, double d) {
        t08.checkNotNullParameter(str, "tag");
        putElement(str, c88.JsonPrimitive(Double.valueOf(d)));
        if (this.d.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw q88.InvalidFloatingPointEncoded(Double.valueOf(d), str, getCurrent().toString());
        }
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedEnum(@dza String str, @dza hhe hheVar, int i) {
        t08.checkNotNullParameter(str, "tag");
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        putElement(str, c88.JsonPrimitive(hheVar.getElementName(i)));
    }

    public abstract void putElement(@dza String str, @dza a88 a88Var);

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedFloat(@dza String str, float f) {
        t08.checkNotNullParameter(str, "tag");
        putElement(str, c88.JsonPrimitive(Float.valueOf(f)));
        if (this.d.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw q88.InvalidFloatingPointEncoded(Float.valueOf(f), str, getCurrent().toString());
        }
    }

    @Override // defpackage.ywf
    @dza
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public et4 encodeTaggedInline(@dza String str, @dza hhe hheVar) {
        t08.checkNotNullParameter(str, "tag");
        t08.checkNotNullParameter(hheVar, "inlineDescriptor");
        if (ojf.isUnsignedNumber(hheVar)) {
            return inlineUnsignedNumberEncoder(str);
        }
        return ojf.isUnquotedLiteral(hheVar) ? inlineUnquotedLiteralEncoder(str, hheVar) : super.encodeTaggedInline(str, hheVar);
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedInt(@dza String str, int i) {
        t08.checkNotNullParameter(str, "tag");
        putElement(str, c88.JsonPrimitive(Integer.valueOf(i)));
    }

    @Override // defpackage.ywf, defpackage.ym2
    public boolean shouldEncodeElementDefault(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return this.d.getEncodeDefaults();
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedLong(@dza String str, long j) {
        t08.checkNotNullParameter(str, "tag");
        putElement(str, c88.JsonPrimitive(Long.valueOf(j)));
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedNull(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        putElement(str, f98.INSTANCE);
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedShort(@dza String str, short s) {
        t08.checkNotNullParameter(str, "tag");
        putElement(str, c88.JsonPrimitive(Short.valueOf(s)));
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedString(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "tag");
        t08.checkNotNullParameter(str2, "value");
        putElement(str, c88.JsonPrimitive(str2));
    }

    @Override // defpackage.ywf
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedValue(@dza String str, @dza Object obj) {
        t08.checkNotNullParameter(str, "tag");
        t08.checkNotNullParameter(obj, "value");
        putElement(str, c88.JsonPrimitive(obj.toString()));
    }

    @dza
    public final gm6<a88, u1h> y() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private j2(j78 j78Var, gm6<? super a88, u1h> gm6Var) {
        this.b = j78Var;
        this.c = gm6Var;
        this.d = j78Var.getConfiguration();
    }
}
