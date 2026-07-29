package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStreamingJsonEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingJsonEncoder.kt\nkotlinx/serialization/json/internal/StreamingJsonEncoder\n+ 2 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n178#1,2:259\n178#1,2:261\n21#2,12:233\n35#2,13:246\n1#3:245\n1#3:263\n*S KotlinDebug\n*F\n+ 1 StreamingJsonEncoder.kt\nkotlinx/serialization/json/internal/StreamingJsonEncoder\n*L\n168#1:259,2\n169#1:261,2\n68#1:233,12\n68#1:246,13\n68#1:245\n*E\n"})
public final class njf extends g1 implements m88 {

    @dza
    public final km2 a;

    @dza
    public final j78 b;

    @dza
    public final dzh c;

    @k1b
    public final m88[] d;

    @dza
    public final pje e;

    @dza
    public final p78 f;
    public boolean g;

    @k1b
    public String h;

    @k1b
    public String i;

    public /* synthetic */ class a {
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
            a = iArr;
        }
    }

    public njf(@dza km2 km2Var, @dza j78 j78Var, @dza dzh dzhVar, @k1b m88[] m88VarArr) {
        t08.checkNotNullParameter(km2Var, "composer");
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(dzhVar, "mode");
        this.a = km2Var;
        this.b = j78Var;
        this.c = dzhVar;
        this.d = m88VarArr;
        this.e = getJson().getSerializersModule();
        this.f = getJson().getConfiguration();
        int iOrdinal = dzhVar.ordinal();
        if (m88VarArr != null) {
            m88 m88Var = m88VarArr[iOrdinal];
            if (m88Var == null && m88Var == this) {
                return;
            }
            m88VarArr[iOrdinal] = this;
        }
    }

    private final /* synthetic */ <T extends km2> T composerAs(wm6<? super hy7, ? super Boolean, ? extends T> wm6Var) {
        km2 km2Var = this.a;
        t08.reifiedOperationMarker(3, "T");
        return km2Var != null ? (T) this.a : wm6Var.invoke(this.a.a, Boolean.valueOf(this.g));
    }

    private final void encodeTypeInfo(String str, String str2) {
        this.a.nextItem();
        encodeString(str);
        this.a.print(':');
        this.a.space();
        encodeString(str2);
    }

    @Override // defpackage.g1, defpackage.et4
    @dza
    public ym2 beginStructure(@dza hhe hheVar) {
        m88 m88Var;
        t08.checkNotNullParameter(hheVar, "descriptor");
        dzh dzhVarSwitchMode = ezh.switchMode(getJson(), hheVar);
        char c = dzhVarSwitchMode.a;
        if (c != 0) {
            this.a.print(c);
            this.a.indent();
        }
        String str = this.h;
        if (str != null) {
            String serialName = this.i;
            if (serialName == null) {
                serialName = hheVar.getSerialName();
            }
            encodeTypeInfo(str, serialName);
            this.h = null;
            this.i = null;
        }
        if (this.c == dzhVarSwitchMode) {
            return this;
        }
        m88[] m88VarArr = this.d;
        return (m88VarArr == null || (m88Var = m88VarArr[dzhVarSwitchMode.ordinal()]) == null) ? new njf(this.a, getJson(), dzhVarSwitchMode, this.d) : m88Var;
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeBoolean(boolean z) {
        if (this.g) {
            encodeString(String.valueOf(z));
        } else {
            this.a.print(z);
        }
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeByte(byte b) {
        if (this.g) {
            encodeString(String.valueOf((int) b));
        } else {
            this.a.print(b);
        }
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeChar(char c) {
        encodeString(String.valueOf(c));
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeDouble(double d) {
        if (this.g) {
            encodeString(String.valueOf(d));
        } else {
            this.a.print(d);
        }
        if (this.f.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw q88.InvalidFloatingPointEncoded(Double.valueOf(d), this.a.a.toString());
        }
    }

    @Override // defpackage.g1
    public boolean encodeElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        int i2 = a.a[this.c.ordinal()];
        if (i2 != 1) {
            boolean z = false;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (!this.a.getWritingFirst()) {
                        this.a.print(g2.g);
                    }
                    this.a.nextItem();
                    encodeString(d98.getJsonElementName(hheVar, getJson(), i));
                    this.a.print(':');
                    this.a.space();
                } else {
                    if (i == 0) {
                        this.g = true;
                    }
                    if (i == 1) {
                        this.a.print(g2.g);
                        this.a.space();
                        this.g = false;
                    }
                }
            } else if (this.a.getWritingFirst()) {
                this.g = true;
                this.a.nextItem();
            } else {
                if (i % 2 == 0) {
                    this.a.print(g2.g);
                    this.a.nextItem();
                    z = true;
                } else {
                    this.a.print(':');
                    this.a.space();
                }
                this.g = z;
            }
        } else {
            if (!this.a.getWritingFirst()) {
                this.a.print(g2.g);
            }
            this.a.nextItem();
        }
        return true;
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeEnum(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        encodeString(hheVar.getElementName(i));
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeFloat(float f) {
        if (this.g) {
            encodeString(String.valueOf(f));
        } else {
            this.a.print(f);
        }
        if (this.f.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw q88.InvalidFloatingPointEncoded(Float.valueOf(f), this.a.a.toString());
        }
    }

    @Override // defpackage.g1, defpackage.et4
    @dza
    public et4 encodeInline(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (ojf.isUnsignedNumber(hheVar)) {
            km2 nm2Var = this.a;
            if (!(nm2Var instanceof nm2)) {
                nm2Var = new nm2(nm2Var.a, this.g);
            }
            return new njf(nm2Var, getJson(), this.c, (m88[]) null);
        }
        if (ojf.isUnquotedLiteral(hheVar)) {
            km2 mm2Var = this.a;
            if (!(mm2Var instanceof mm2)) {
                mm2Var = new mm2(mm2Var.a, this.g);
            }
            return new njf(mm2Var, getJson(), this.c, (m88[]) null);
        }
        if (this.h == null) {
            return super.encodeInline(hheVar);
        }
        this.i = hheVar.getSerialName();
        return this;
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeInt(int i) {
        if (this.g) {
            encodeString(String.valueOf(i));
        } else {
            this.a.print(i);
        }
    }

    @Override // defpackage.m88
    public void encodeJsonElement(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "element");
        if (this.h == null || (a88Var instanceof i98)) {
            encodeSerializableValue(k88.a, a88Var);
        } else {
            emc.throwJsonElementPolymorphicException(this.i, a88Var);
            throw new bg8();
        }
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeLong(long j) {
        if (this.g) {
            encodeString(String.valueOf(j));
        } else {
            this.a.print(j);
        }
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeNull() {
        this.a.print("null");
    }

    @Override // defpackage.g1, defpackage.ym2
    public <T> void encodeNullableSerializableElement(@dza hhe hheVar, int i, @dza gie<? super T> gieVar, @k1b T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gieVar, "serializer");
        if (t != null || this.f.getExplicitNulls()) {
            super.encodeNullableSerializableElement(hheVar, i, gieVar, t);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.g1, defpackage.et4
    public <T> void encodeSerializableValue(@dza gie<? super T> gieVar, T t) {
        String strClassDiscriminator;
        t08.checkNotNullParameter(gieVar, "serializer");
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
            this.h = strClassDiscriminator;
            this.i = serialName;
        }
        gieVar.serialize(this, t);
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeShort(short s) {
        if (this.g) {
            encodeString(String.valueOf((int) s));
        } else {
            this.a.print(s);
        }
    }

    @Override // defpackage.g1, defpackage.et4
    public void encodeString(@dza String str) {
        t08.checkNotNullParameter(str, "value");
        this.a.printQuoted(str);
    }

    @Override // defpackage.g1, defpackage.ym2
    public void endStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (this.c.b != 0) {
            this.a.unIndent();
            this.a.nextItemIfNotFirst();
            this.a.print(this.c.b);
        }
    }

    @Override // defpackage.m88
    @dza
    public j78 getJson() {
        return this.b;
    }

    @Override // defpackage.et4, defpackage.ym2
    @dza
    public pje getSerializersModule() {
        return this.e;
    }

    @Override // defpackage.g1, defpackage.ym2
    public boolean shouldEncodeElementDefault(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return this.f.getEncodeDefaults();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public njf(@dza hy7 hy7Var, @dza j78 j78Var, @dza dzh dzhVar, @dza m88[] m88VarArr) {
        this(sm2.Composer(hy7Var, j78Var), j78Var, dzhVar, m88VarArr);
        t08.checkNotNullParameter(hy7Var, "output");
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(dzhVar, "mode");
        t08.checkNotNullParameter(m88VarArr, "modeReuseCache");
    }
}
