package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTreeJsonDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 4 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/TreeJsonEncoderKt\n+ 5 WriteMode.kt\nkotlinx/serialization/json/internal/WriteModeKt\n*L\n1#1,334:1\n74#1:359\n74#1:373\n74#1:384\n74#1:394\n75#1:419\n75#1:428\n85#1:437\n75#1:438\n88#1:447\n75#1:448\n89#1,5:457\n88#1:462\n75#1:463\n89#1,5:472\n88#1:477\n75#1:478\n89#1,5:487\n88#1:492\n75#1:493\n89#1,5:502\n88#1:507\n75#1:508\n89#1,5:517\n88#1:522\n75#1:523\n89#1,5:532\n88#1:537\n75#1:538\n89#1,5:547\n88#1:552\n75#1:553\n89#1,5:562\n75#1:567\n85#1:576\n75#1:577\n1#2:335\n76#3,6:336\n82#3,9:350\n271#4,8:342\n271#4,8:360\n271#4,8:374\n271#4,8:385\n271#4,8:395\n271#4,8:403\n271#4,8:411\n271#4,8:420\n271#4,8:429\n271#4,8:439\n271#4,8:449\n271#4,8:464\n271#4,8:479\n271#4,8:494\n271#4,8:509\n271#4,8:524\n271#4,8:539\n271#4,8:554\n271#4,8:568\n271#4,8:578\n36#5,5:368\n41#5,2:382\n44#5:393\n*S KotlinDebug\n*F\n+ 1 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeDecoder\n*L\n64#1:359\n67#1:373\n68#1:384\n70#1:394\n85#1:419\n88#1:428\n105#1:437\n105#1:438\n112#1:447\n112#1:448\n112#1:457,5\n114#1:462\n114#1:463\n114#1:472,5\n120#1:477\n120#1:478\n120#1:487,5\n126#1:492\n126#1:493\n126#1:502,5\n127#1:507\n127#1:508\n127#1:517,5\n130#1:522\n130#1:523\n130#1:532,5\n137#1:537\n137#1:538\n137#1:547,5\n143#1:552\n143#1:553\n143#1:562,5\n146#1:567\n159#1:576\n159#1:577\n56#1:336,6\n56#1:350,9\n56#1:342,8\n64#1:360,8\n67#1:374,8\n68#1:385,8\n70#1:395,8\n74#1:403,8\n75#1:411,8\n85#1:420,8\n88#1:429,8\n105#1:439,8\n112#1:449,8\n114#1:464,8\n120#1:479,8\n126#1:494,8\n127#1:509,8\n130#1:524,8\n137#1:539,8\n143#1:554,8\n146#1:568,8\n159#1:578,8\n65#1:368,5\n65#1:382,2\n65#1:393\n*E\n"})
public abstract class h2 extends osa implements w78 {

    @dza
    public final j78 f;

    @dza
    public final a88 g;

    @k1b
    public final String h;

    @dza
    @cb8
    public final p78 i;

    public /* synthetic */ h2(j78 j78Var, a88 a88Var, String str, oo3 oo3Var) {
        this(j78Var, a88Var, str);
    }

    private final <T> T getPrimitiveValue(String str, String str2, gm6<? super n98, ? extends T> gm6Var) {
        a88 a88VarO = o(str);
        if (a88VarO instanceof n98) {
            n98 n98Var = (n98) a88VarO;
            try {
                T tInvoke = gm6Var.invoke(n98Var);
                if (tInvoke != null) {
                    return tInvoke;
                }
                unparsedPrimitive(n98Var, str2, str);
                throw new bg8();
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(n98Var, str2, str);
                throw new bg8();
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of " + str2 + " at element: " + renderTagStack(str), a88VarO.toString());
    }

    private final Void unparsedPrimitive(n98 n98Var, String str, String str2) {
        StringBuilder sb;
        String str3;
        if (ulf.startsWith$default(str, "i", false, 2, null)) {
            sb = new StringBuilder();
            str3 = "an ";
        } else {
            sb = new StringBuilder();
            str3 = "a ";
        }
        sb.append(str3);
        sb.append(str);
        throw q88.JsonDecodingException(-1, "Failed to parse literal '" + n98Var + "' as " + sb.toString() + " value at element: " + renderTagStack(str2), p().toString());
    }

    @Override // defpackage.xwf
    @k1b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Void decodeTaggedNull(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        return null;
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public short decodeTaggedShort(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        a88 a88VarO = o(str);
        if (a88VarO instanceof n98) {
            n98 n98Var = (n98) a88VarO;
            try {
                int i = c88.getInt(n98Var);
                Short shValueOf = (-32768 > i || i > 32767) ? null : Short.valueOf((short) i);
                if (shValueOf != null) {
                    return shValueOf.shortValue();
                }
                unparsedPrimitive(n98Var, "short", str);
                throw new bg8();
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(n98Var, "short", str);
                throw new bg8();
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of short at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf
    @dza
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public String decodeTaggedString(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        a88 a88VarO = o(str);
        if (!(a88VarO instanceof n98)) {
            throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of " + svg.b.e + " at element: " + renderTagStack(str), a88VarO.toString());
        }
        n98 n98Var = (n98) a88VarO;
        if (!(n98Var instanceof y88)) {
            throw q88.JsonDecodingException(-1, "Expected string value for a non-null key '" + str + "', got null literal instead at element: " + renderTagStack(str), p().toString());
        }
        y88 y88Var = (y88) n98Var;
        if (y88Var.isString() || getJson().getConfiguration().isLenient()) {
            return y88Var.getContent();
        }
        throw q88.JsonDecodingException(-1, "String literal for key '" + str + "' should be quoted at element: " + renderTagStack(str) + ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", p().toString());
    }

    @k1b
    public final String D() {
        return this.h;
    }

    @dza
    public final n98 E(@dza String str, @dza hhe hheVar) {
        t08.checkNotNullParameter(str, "tag");
        t08.checkNotNullParameter(hheVar, "descriptor");
        a88 a88VarO = o(str);
        String serialName = hheVar.getSerialName();
        if (a88VarO instanceof n98) {
            return (n98) a88VarO;
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf, defpackage.vj3
    @dza
    public vm2 beginStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        a88 a88VarP = p();
        whe kind = hheVar.getKind();
        if (t08.areEqual(kind, knf.b.a) || (kind instanceof dmc)) {
            j78 json = getJson();
            String serialName = hheVar.getSerialName();
            if (a88VarP instanceof k78) {
                return new aa8(json, (k78) a88VarP);
            }
            throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(k78.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarP.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + n(), a88VarP.toString());
        }
        if (!t08.areEqual(kind, knf.c.a)) {
            j78 json2 = getJson();
            String serialName2 = hheVar.getSerialName();
            if (a88VarP instanceof i98) {
                return new y98(json2, (i98) a88VarP, this.h, null, 8, null);
            }
            throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(i98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarP.getClass()).getSimpleName() + " as the serialized body of " + serialName2 + " at element: " + n(), a88VarP.toString());
        }
        j78 json3 = getJson();
        hhe hheVarCarrierDescriptor = ezh.carrierDescriptor(hheVar.getElementDescriptor(0), json3.getSerializersModule());
        whe kind2 = hheVarCarrierDescriptor.getKind();
        if ((kind2 instanceof ptc) || t08.areEqual(kind2, whe.b.a)) {
            j78 json4 = getJson();
            String serialName3 = hheVar.getSerialName();
            if (a88VarP instanceof i98) {
                return new ca8(json4, (i98) a88VarP);
            }
            throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(i98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarP.getClass()).getSimpleName() + " as the serialized body of " + serialName3 + " at element: " + n(), a88VarP.toString());
        }
        if (!json3.getConfiguration().getAllowStructuredMapKeys()) {
            throw q88.InvalidKeyKindException(hheVarCarrierDescriptor);
        }
        j78 json5 = getJson();
        String serialName4 = hheVar.getSerialName();
        if (a88VarP instanceof k78) {
            return new aa8(json5, (k78) a88VarP);
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(k78.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarP.getClass()).getSimpleName() + " as the serialized body of " + serialName4 + " at element: " + n(), a88VarP.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T extends a88> T cast(a88 a88Var, hhe hheVar) {
        t08.checkNotNullParameter(a88Var, "value");
        t08.checkNotNullParameter(hheVar, "descriptor");
        String serialName = hheVar.getSerialName();
        t08.reifiedOperationMarker(3, "T");
        if (a88Var != 0) {
            return a88Var;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Expected ");
        t08.reifiedOperationMarker(4, "T");
        sb.append(sdd.getOrCreateKotlinClass(a88.class).getSimpleName());
        sb.append(", but had ");
        sb.append(sdd.getOrCreateKotlinClass(a88Var.getClass()).getSimpleName());
        sb.append(" as the serialized body of ");
        sb.append(serialName);
        sb.append(" at element: ");
        sb.append(n());
        throw q88.JsonDecodingException(-1, sb.toString(), a88Var.toString());
    }

    @Override // defpackage.xwf, defpackage.vj3
    @dza
    public vj3 decodeInline(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return g() != null ? super.decodeInline(hheVar) : new o98(getJson(), getValue(), this.h).decodeInline(hheVar);
    }

    @Override // defpackage.w78
    @dza
    public a88 decodeJsonElement() {
        return p();
    }

    @Override // defpackage.xwf, defpackage.vj3
    public boolean decodeNotNullMark() {
        return !(p() instanceof f98);
    }

    @Override // defpackage.xwf, defpackage.vj3
    public <T> T decodeSerializableValue(@dza t04<? extends T> t04Var) {
        n98 jsonPrimitive;
        t08.checkNotNullParameter(t04Var, "deserializer");
        if (!(t04Var instanceof c4) || getJson().getConfiguration().getUseArrayPolymorphism()) {
            return t04Var.deserialize(this);
        }
        c4 c4Var = (c4) t04Var;
        String strClassDiscriminator = emc.classDiscriminator(c4Var.getDescriptor(), getJson());
        a88 a88VarDecodeJsonElement = decodeJsonElement();
        String serialName = c4Var.getDescriptor().getSerialName();
        if (a88VarDecodeJsonElement instanceof i98) {
            i98 i98Var = (i98) a88VarDecodeJsonElement;
            a88 a88Var = (a88) i98Var.get((Object) strClassDiscriminator);
            try {
                t04 t04VarFindPolymorphicSerializer = lmc.findPolymorphicSerializer((c4) t04Var, this, (a88Var == null || (jsonPrimitive = c88.getJsonPrimitive(a88Var)) == null) ? null : c88.getContentOrNull(jsonPrimitive));
                t08.checkNotNull(t04VarFindPolymorphicSerializer, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                return (T) krg.readPolymorphicJson(getJson(), strClassDiscriminator, i98Var, t04VarFindPolymorphicSerializer);
            } catch (fie e) {
                String message = e.getMessage();
                t08.checkNotNull(message);
                throw q88.JsonDecodingException(-1, message, i98Var.toString());
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(i98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarDecodeJsonElement.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + n(), a88VarDecodeJsonElement.toString());
    }

    @Override // defpackage.xwf, defpackage.vm2
    public void endStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
    }

    @Override // defpackage.w78
    @dza
    public j78 getJson() {
        return this.f;
    }

    @Override // defpackage.xwf, defpackage.vj3, defpackage.vm2
    @dza
    public pje getSerializersModule() {
        return getJson().getSerializersModule();
    }

    @dza
    public a88 getValue() {
        return this.g;
    }

    @Override // defpackage.osa
    @dza
    public String j(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "parentName");
        t08.checkNotNullParameter(str2, "childName");
        return str2;
    }

    @dza
    public abstract a88 o(@dza String str);

    @dza
    public final a88 p() {
        a88 a88VarO;
        String strG = g();
        return (strG == null || (a88VarO = o(strG)) == null) ? getValue() : a88VarO;
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public boolean decodeTaggedBoolean(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        a88 a88VarO = o(str);
        if (a88VarO instanceof n98) {
            n98 n98Var = (n98) a88VarO;
            try {
                Boolean booleanOrNull = c88.getBooleanOrNull(n98Var);
                if (booleanOrNull != null) {
                    return booleanOrNull.booleanValue();
                }
                unparsedPrimitive(n98Var, svg.b.f, str);
                throw new bg8();
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(n98Var, svg.b.f, str);
                throw new bg8();
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of " + svg.b.f + " at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public byte decodeTaggedByte(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        a88 a88VarO = o(str);
        if (a88VarO instanceof n98) {
            n98 n98Var = (n98) a88VarO;
            try {
                int i = c88.getInt(n98Var);
                Byte bValueOf = (-128 > i || i > 127) ? null : Byte.valueOf((byte) i);
                if (bValueOf != null) {
                    return bValueOf.byteValue();
                }
                unparsedPrimitive(n98Var, "byte", str);
                throw new bg8();
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(n98Var, "byte", str);
                throw new bg8();
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of byte at element: " + renderTagStack(str), a88VarO.toString());
    }

    @dza
    public final String renderTagStack(@dza String str) {
        t08.checkNotNullParameter(str, "currentTag");
        return n() + jo7.c + str;
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public char decodeTaggedChar(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        a88 a88VarO = o(str);
        if (a88VarO instanceof n98) {
            n98 n98Var = (n98) a88VarO;
            try {
                return gmf.single(n98Var.getContent());
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(n98Var, "char", str);
                throw new bg8();
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of char at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public double decodeTaggedDouble(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        a88 a88VarO = o(str);
        if (a88VarO instanceof n98) {
            n98 n98Var = (n98) a88VarO;
            try {
                double d = c88.getDouble(n98Var);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || !(Double.isInfinite(d) || Double.isNaN(d))) {
                    return d;
                }
                throw q88.InvalidFloatingPointDecoded(Double.valueOf(d), str, p().toString());
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(n98Var, "double", str);
                throw new bg8();
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of double at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public int decodeTaggedEnum(@dza String str, @dza hhe hheVar) {
        t08.checkNotNullParameter(str, "tag");
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        j78 json = getJson();
        a88 a88VarO = o(str);
        String serialName = hheVar.getSerialName();
        if (a88VarO instanceof n98) {
            return d98.getJsonNameIndexOrThrow$default(hheVar, json, ((n98) a88VarO).getContent(), null, 4, null);
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public float decodeTaggedFloat(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        a88 a88VarO = o(str);
        if (a88VarO instanceof n98) {
            n98 n98Var = (n98) a88VarO;
            try {
                float f = c88.getFloat(n98Var);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || !(Float.isInfinite(f) || Float.isNaN(f))) {
                    return f;
                }
                throw q88.InvalidFloatingPointDecoded(Float.valueOf(f), str, p().toString());
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(n98Var, svg.b.c, str);
                throw new bg8();
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of " + svg.b.c + " at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf
    @dza
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public vj3 decodeTaggedInline(@dza String str, @dza hhe hheVar) {
        t08.checkNotNullParameter(str, "tag");
        t08.checkNotNullParameter(hheVar, "inlineDescriptor");
        if (!ojf.isUnsignedNumber(hheVar)) {
            return super.decodeTaggedInline(str, hheVar);
        }
        j78 json = getJson();
        a88 a88VarO = o(str);
        String serialName = hheVar.getSerialName();
        if (a88VarO instanceof n98) {
            return new x78(kkf.StringJsonLexer(json, ((n98) a88VarO).getContent()), getJson());
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int decodeTaggedInt(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        a88 a88VarO = o(str);
        if (a88VarO instanceof n98) {
            n98 n98Var = (n98) a88VarO;
            try {
                return c88.getInt(n98Var);
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(n98Var, "int", str);
                throw new bg8();
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of int at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public long decodeTaggedLong(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        a88 a88VarO = o(str);
        if (a88VarO instanceof n98) {
            n98 n98Var = (n98) a88VarO;
            try {
                return c88.getLong(n98Var);
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(n98Var, "long", str);
                throw new bg8();
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(n98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarO.getClass()).getSimpleName() + " as the serialized body of long at element: " + renderTagStack(str), a88VarO.toString());
    }

    @Override // defpackage.xwf
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public boolean decodeTaggedNotNullMark(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        return o(str) != f98.INSTANCE;
    }

    public /* synthetic */ h2(j78 j78Var, a88 a88Var, String str, int i, oo3 oo3Var) {
        this(j78Var, a88Var, (i & 4) != 0 ? null : str, null);
    }

    private h2(j78 j78Var, a88 a88Var, String str) {
        this.f = j78Var;
        this.g = a88Var;
        this.h = str;
        this.i = getJson().getConfiguration();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T extends a88> T cast(a88 a88Var, String str, String str2) {
        t08.checkNotNullParameter(a88Var, "value");
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(str2, "tag");
        t08.reifiedOperationMarker(3, "T");
        if (a88Var != 0) {
            return a88Var;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Expected ");
        t08.reifiedOperationMarker(4, "T");
        sb.append(sdd.getOrCreateKotlinClass(a88.class).getSimpleName());
        sb.append(", but had ");
        sb.append(sdd.getOrCreateKotlinClass(a88Var.getClass()).getSimpleName());
        sb.append(" as the serialized body of ");
        sb.append(str);
        sb.append(" at element: ");
        sb.append(renderTagStack(str2));
        throw q88.JsonDecodingException(-1, sb.toString(), a88Var.toString());
    }
}
