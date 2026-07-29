package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStreamingJsonDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/StreamingJsonDecoder\n+ 2 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 3 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/TreeJsonEncoderKt\n+ 4 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n+ 5 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt\n+ 6 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/StreamingJsonDecoderKt\n*L\n1#1,391:1\n76#2,6:392\n82#2,9:406\n271#3,8:398\n513#4,3:415\n513#4,3:418\n133#5,18:421\n384#6,5:439\n384#6,5:444\n*S KotlinDebug\n*F\n+ 1 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/StreamingJsonDecoder\n*L\n75#1:392,6\n75#1:406,9\n75#1:398,8\n202#1:415,3\n203#1:418,3\n215#1:421,18\n308#1:439,5\n315#1:444,5\n*E\n"})
public class ljf extends z0 implements w78, jx1 {

    @dza
    public final j78 d;

    @dza
    public final dzh e;

    @dza
    @cb8
    public final f2 f;

    @dza
    public final pje g;
    public int h;

    @k1b
    public a i;

    @dza
    public final p78 j;

    @k1b
    public final d88 k;

    public static final class a {

        @cb8
        @k1b
        public String a;

        public a(@k1b String str) {
            this.a = str;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dzh.values().length];
            try {
                iArr[dzh.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[dzh.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[dzh.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[dzh.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public ljf(@dza j78 j78Var, @dza dzh dzhVar, @dza f2 f2Var, @dza hhe hheVar, @k1b a aVar) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(dzhVar, "mode");
        t08.checkNotNullParameter(f2Var, "lexer");
        t08.checkNotNullParameter(hheVar, "descriptor");
        this.d = j78Var;
        this.e = dzhVar;
        this.f = f2Var;
        this.g = j78Var.getSerializersModule();
        this.h = -1;
        this.i = aVar;
        p78 configuration = j78Var.getConfiguration();
        this.j = configuration;
        this.k = configuration.getExplicitNulls() ? null : new d88(hheVar);
    }

    private final void checkLeadingComma() {
        if (this.f.peekNextToken() != 4) {
            return;
        }
        f2.fail$default(this.f, "Unexpected leading comma", 0, null, 6, null);
        throw new bg8();
    }

    private final boolean coerceInputValue(hhe hheVar, int i) {
        String strPeekString;
        j78 j78Var = this.d;
        boolean zIsElementOptional = hheVar.isElementOptional(i);
        hhe elementDescriptor = hheVar.getElementDescriptor(i);
        if (zIsElementOptional && !elementDescriptor.isNullable() && this.f.tryConsumeNull(true)) {
            return true;
        }
        if (t08.areEqual(elementDescriptor.getKind(), whe.b.a) && ((!elementDescriptor.isNullable() || !this.f.tryConsumeNull(false)) && (strPeekString = this.f.peekString(this.j.isLenient())) != null)) {
            int jsonNameIndex = d98.getJsonNameIndex(elementDescriptor, j78Var, strPeekString);
            boolean z = !j78Var.getConfiguration().getExplicitNulls() && elementDescriptor.isNullable();
            if (jsonNameIndex == -3 && (zIsElementOptional || z)) {
                this.f.consumeString();
                return true;
            }
        }
        return false;
    }

    private final int decodeListIndex() {
        boolean zTryConsumeComma = this.f.tryConsumeComma();
        if (!this.f.canConsumeValue()) {
            if (!zTryConsumeComma || this.d.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            q88.invalidTrailingComma(this.f, "array");
            throw new bg8();
        }
        int i = this.h;
        if (i != -1 && !zTryConsumeComma) {
            f2.fail$default(this.f, "Expected end of the array or comma", 0, null, 6, null);
            throw new bg8();
        }
        int i2 = i + 1;
        this.h = i2;
        return i2;
    }

    private final int decodeMapIndex() {
        int i = this.h;
        boolean zTryConsumeComma = false;
        boolean z = i % 2 != 0;
        if (!z) {
            this.f.consumeNextToken(':');
        } else if (i != -1) {
            zTryConsumeComma = this.f.tryConsumeComma();
        }
        if (!this.f.canConsumeValue()) {
            if (!zTryConsumeComma || this.d.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            q88.invalidTrailingComma$default(this.f, null, 1, null);
            throw new bg8();
        }
        if (z) {
            if (this.h == -1) {
                f2 f2Var = this.f;
                int i2 = f2Var.a;
                if (zTryConsumeComma) {
                    f2.fail$default(f2Var, "Unexpected leading comma", i2, null, 4, null);
                    throw new bg8();
                }
            } else {
                f2 f2Var2 = this.f;
                int i3 = f2Var2.a;
                if (!zTryConsumeComma) {
                    f2.fail$default(f2Var2, "Expected comma after the key-value pair", i3, null, 4, null);
                    throw new bg8();
                }
            }
        }
        int i4 = this.h + 1;
        this.h = i4;
        return i4;
    }

    private final int decodeObjectIndex(hhe hheVar) {
        boolean zTryConsumeComma;
        boolean zTryConsumeComma2 = this.f.tryConsumeComma();
        while (true) {
            boolean z = true;
            if (!this.f.canConsumeValue()) {
                if (zTryConsumeComma2 && !this.d.getConfiguration().getAllowTrailingComma()) {
                    q88.invalidTrailingComma$default(this.f, null, 1, null);
                    throw new bg8();
                }
                d88 d88Var = this.k;
                if (d88Var != null) {
                    return d88Var.nextUnmarkedIndex$kotlinx_serialization_json();
                }
                return -1;
            }
            String strDecodeStringKey = decodeStringKey();
            this.f.consumeNextToken(':');
            int jsonNameIndex = d98.getJsonNameIndex(hheVar, this.d, strDecodeStringKey);
            if (jsonNameIndex == -3) {
                zTryConsumeComma = false;
            } else {
                if (!this.j.getCoerceInputValues() || !coerceInputValue(hheVar, jsonNameIndex)) {
                    d88 d88Var2 = this.k;
                    if (d88Var2 != null) {
                        d88Var2.mark$kotlinx_serialization_json(jsonNameIndex);
                    }
                    return jsonNameIndex;
                }
                zTryConsumeComma = this.f.tryConsumeComma();
                z = false;
            }
            zTryConsumeComma2 = z ? handleUnknown(strDecodeStringKey) : zTryConsumeComma;
        }
    }

    private final String decodeStringKey() {
        return this.j.isLenient() ? this.f.consumeStringLenientNotNull() : this.f.consumeKeyString();
    }

    private final boolean handleUnknown(String str) {
        if (this.j.getIgnoreUnknownKeys() || trySkip(this.i, str)) {
            this.f.skipElement(this.j.isLenient());
        } else {
            this.f.failOnUnknownKey(str);
        }
        return this.f.tryConsumeComma();
    }

    private final void skipLeftoverElements(hhe hheVar) {
        while (decodeElementIndex(hheVar) != -1) {
        }
    }

    private final boolean trySkip(a aVar, String str) {
        if (aVar == null || !t08.areEqual(aVar.a, str)) {
            return false;
        }
        aVar.a = null;
        return true;
    }

    @Override // defpackage.z0, defpackage.vj3
    @dza
    public vm2 beginStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        dzh dzhVarSwitchMode = ezh.switchMode(this.d, hheVar);
        this.f.b.pushDescriptor(hheVar);
        this.f.consumeNextToken(dzhVarSwitchMode.a);
        checkLeadingComma();
        int i = b.a[dzhVarSwitchMode.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return new ljf(this.d, dzhVarSwitchMode, this.f, hheVar, this.i);
        }
        return (this.e == dzhVarSwitchMode && this.d.getConfiguration().getExplicitNulls()) ? this : new ljf(this.d, dzhVarSwitchMode, this.f, hheVar, this.i);
    }

    @Override // defpackage.z0, defpackage.vj3
    public boolean decodeBoolean() {
        return this.f.consumeBooleanLenient();
    }

    @Override // defpackage.z0, defpackage.vj3
    public byte decodeByte() {
        long jConsumeNumericLiteral = this.f.consumeNumericLiteral();
        byte b2 = (byte) jConsumeNumericLiteral;
        if (jConsumeNumericLiteral == b2) {
            return b2;
        }
        f2.fail$default(this.f, "Failed to parse byte for input '" + jConsumeNumericLiteral + '\'', 0, null, 6, null);
        throw new bg8();
    }

    @Override // defpackage.z0, defpackage.vj3
    public char decodeChar() {
        String strConsumeStringLenient = this.f.consumeStringLenient();
        if (strConsumeStringLenient.length() == 1) {
            return strConsumeStringLenient.charAt(0);
        }
        f2.fail$default(this.f, "Expected single char, but got '" + strConsumeStringLenient + '\'', 0, null, 6, null);
        throw new bg8();
    }

    @Override // defpackage.z0, defpackage.vj3
    public double decodeDouble() {
        f2 f2Var = this.f;
        String strConsumeStringLenient = f2Var.consumeStringLenient();
        try {
            double d = Double.parseDouble(strConsumeStringLenient);
            if (this.d.getConfiguration().getAllowSpecialFloatingPointValues() || !(Double.isInfinite(d) || Double.isNaN(d))) {
                return d;
            }
            q88.throwInvalidFloatingPointDecoded(this.f, Double.valueOf(d));
            throw new bg8();
        } catch (IllegalArgumentException unused) {
            f2.fail$default(f2Var, "Failed to parse type 'double' for input '" + strConsumeStringLenient + '\'', 0, null, 6, null);
            throw new bg8();
        }
    }

    @Override // defpackage.vm2
    public int decodeElementIndex(@dza hhe hheVar) {
        int iDecodeMapIndex;
        t08.checkNotNullParameter(hheVar, "descriptor");
        int i = b.a[this.e.ordinal()];
        if (i != 2) {
            iDecodeMapIndex = i != 4 ? decodeListIndex() : decodeObjectIndex(hheVar);
        } else {
            iDecodeMapIndex = decodeMapIndex();
        }
        if (this.e != dzh.MAP) {
            this.f.b.updateDescriptorIndex(iDecodeMapIndex);
        }
        return iDecodeMapIndex;
    }

    @Override // defpackage.z0, defpackage.vj3
    public int decodeEnum(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        return d98.getJsonNameIndexOrThrow(hheVar, this.d, decodeString(), " at path " + this.f.b.getPath());
    }

    @Override // defpackage.z0, defpackage.vj3
    public float decodeFloat() {
        f2 f2Var = this.f;
        String strConsumeStringLenient = f2Var.consumeStringLenient();
        try {
            float f = Float.parseFloat(strConsumeStringLenient);
            if (this.d.getConfiguration().getAllowSpecialFloatingPointValues() || !(Float.isInfinite(f) || Float.isNaN(f))) {
                return f;
            }
            q88.throwInvalidFloatingPointDecoded(this.f, Float.valueOf(f));
            throw new bg8();
        } catch (IllegalArgumentException unused) {
            f2.fail$default(f2Var, "Failed to parse type '" + svg.b.c + "' for input '" + strConsumeStringLenient + '\'', 0, null, 6, null);
            throw new bg8();
        }
    }

    @Override // defpackage.z0, defpackage.vj3
    @dza
    public vj3 decodeInline(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return ojf.isUnsignedNumber(hheVar) ? new x78(this.f, this.d) : super.decodeInline(hheVar);
    }

    @Override // defpackage.z0, defpackage.vj3
    public int decodeInt() {
        long jConsumeNumericLiteral = this.f.consumeNumericLiteral();
        int i = (int) jConsumeNumericLiteral;
        if (jConsumeNumericLiteral == i) {
            return i;
        }
        f2.fail$default(this.f, "Failed to parse int for input '" + jConsumeNumericLiteral + '\'', 0, null, 6, null);
        throw new bg8();
    }

    @Override // defpackage.w78
    @dza
    public a88 decodeJsonElement() {
        return new ea8(this.d.getConfiguration(), this.f).read();
    }

    @Override // defpackage.z0, defpackage.vj3
    public long decodeLong() {
        return this.f.consumeNumericLiteral();
    }

    @Override // defpackage.z0, defpackage.vj3
    public boolean decodeNotNullMark() {
        d88 d88Var = this.k;
        return ((d88Var != null ? d88Var.isUnmarkedNull$kotlinx_serialization_json() : false) || f2.tryConsumeNull$default(this.f, false, 1, null)) ? false : true;
    }

    @Override // defpackage.z0, defpackage.vj3
    @k1b
    public Void decodeNull() {
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.z0, defpackage.vm2
    public <T> T decodeSerializableElement(@dza hhe hheVar, int i, @dza t04<? extends T> t04Var, @k1b T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(t04Var, "deserializer");
        boolean z = this.e == dzh.MAP && (i & 1) == 0;
        if (z) {
            this.f.b.resetCurrentMapKey();
        }
        T t2 = (T) super.decodeSerializableElement(hheVar, i, t04Var, t);
        if (z) {
            this.f.b.updateCurrentMapKey(t2);
        }
        return t2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0159  */
    /* JADX WARN: Code duplicated, block: B:46:0x015a  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x015a, please report this as an issue */
    @Override // defpackage.z0, defpackage.vj3
    public <T> T decodeSerializableValue(@dza t04<? extends T> t04Var) {
        String message;
        n98 jsonPrimitive;
        t08.checkNotNullParameter(t04Var, "deserializer");
        try {
            if ((t04Var instanceof c4) && !this.d.getConfiguration().getUseArrayPolymorphism()) {
                String strClassDiscriminator = emc.classDiscriminator(((c4) t04Var).getDescriptor(), this.d);
                String strPeekLeadingMatchingValue = this.f.peekLeadingMatchingValue(strClassDiscriminator, this.j.isLenient());
                if (strPeekLeadingMatchingValue != null) {
                    try {
                        t04 t04VarFindPolymorphicSerializer = lmc.findPolymorphicSerializer((c4) t04Var, this, strPeekLeadingMatchingValue);
                        t08.checkNotNull(t04VarFindPolymorphicSerializer, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeSerializableValue>");
                        this.i = new a(strClassDiscriminator);
                        return (T) t04VarFindPolymorphicSerializer.deserialize(this);
                    } catch (fie e) {
                        String message2 = e.getMessage();
                        t08.checkNotNull(message2);
                        String strRemoveSuffix = zlf.removeSuffix(zlf.substringBefore$default(message2, '\n', (String) null, 2, (Object) null), (CharSequence) ".");
                        String message3 = e.getMessage();
                        t08.checkNotNull(message3);
                        f2.fail$default(this.f, strRemoveSuffix, 0, zlf.substringAfter(message3, '\n', ""), 2, null);
                        throw new bg8();
                    }
                }
                if ((t04Var instanceof c4) && !getJson().getConfiguration().getUseArrayPolymorphism()) {
                    String strClassDiscriminator2 = emc.classDiscriminator(((c4) t04Var).getDescriptor(), getJson());
                    a88 a88VarDecodeJsonElement = decodeJsonElement();
                    String serialName = ((c4) t04Var).getDescriptor().getSerialName();
                    if (a88VarDecodeJsonElement instanceof i98) {
                        i98 i98Var = (i98) a88VarDecodeJsonElement;
                        a88 a88Var = (a88) i98Var.get((Object) strClassDiscriminator2);
                        try {
                            t04 t04VarFindPolymorphicSerializer2 = lmc.findPolymorphicSerializer((c4) t04Var, this, (a88Var == null || (jsonPrimitive = c88.getJsonPrimitive(a88Var)) == null) ? null : c88.getContentOrNull(jsonPrimitive));
                            t08.checkNotNull(t04VarFindPolymorphicSerializer2, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                            return (T) krg.readPolymorphicJson(getJson(), strClassDiscriminator2, i98Var, t04VarFindPolymorphicSerializer2);
                        } catch (fie e2) {
                            String message4 = e2.getMessage();
                            t08.checkNotNull(message4);
                            throw q88.JsonDecodingException(-1, message4, i98Var.toString());
                        }
                    }
                    throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(i98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarDecodeJsonElement.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + this.f.b.getPath(), a88VarDecodeJsonElement.toString());
                }
                return t04Var.deserialize(this);
                message = e.getMessage();
                t08.checkNotNull(message);
                if (zlf.contains$default((CharSequence) message, (CharSequence) "at path", false, 2, (Object) null)) {
                    throw e;
                }
                throw new tfa(e.getMissingFields(), e.getMessage() + " at path: " + this.f.b.getPath(), e);
            }
            return t04Var.deserialize(this);
        } catch (tfa e3) {
            message = e3.getMessage();
            t08.checkNotNull(message);
            if (zlf.contains$default((CharSequence) message, (CharSequence) "at path", false, 2, (Object) null)) {
                throw e3;
            }
            throw new tfa(e3.getMissingFields(), e3.getMessage() + " at path: " + this.f.b.getPath(), e3);
        }
    }

    @Override // defpackage.z0, defpackage.vj3
    public short decodeShort() {
        long jConsumeNumericLiteral = this.f.consumeNumericLiteral();
        short s = (short) jConsumeNumericLiteral;
        if (jConsumeNumericLiteral == s) {
            return s;
        }
        f2.fail$default(this.f, "Failed to parse short for input '" + jConsumeNumericLiteral + '\'', 0, null, 6, null);
        throw new bg8();
    }

    @Override // defpackage.z0, defpackage.vj3
    @dza
    public String decodeString() {
        return this.j.isLenient() ? this.f.consumeStringLenientNotNull() : this.f.consumeString();
    }

    @Override // defpackage.jx1
    public void decodeStringChunked(@dza gm6<? super String, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "consumeChunk");
        this.f.consumeStringChunked(this.j.isLenient(), gm6Var);
    }

    @Override // defpackage.z0, defpackage.vm2
    public void endStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (this.d.getConfiguration().getIgnoreUnknownKeys() && hheVar.getElementsCount() == 0) {
            skipLeftoverElements(hheVar);
        }
        if (this.f.tryConsumeComma() && !this.d.getConfiguration().getAllowTrailingComma()) {
            q88.invalidTrailingComma(this.f, "");
            throw new bg8();
        }
        this.f.consumeNextToken(this.e.b);
        this.f.b.popDescriptor();
    }

    @Override // defpackage.w78
    @dza
    public final j78 getJson() {
        return this.d;
    }

    @Override // defpackage.vj3, defpackage.vm2
    @dza
    public pje getSerializersModule() {
        return this.g;
    }
}
