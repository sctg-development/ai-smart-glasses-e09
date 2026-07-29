package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPolymorphic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/TreeJsonEncoderKt\n*L\n1#1,107:1\n1#2:108\n271#3,8:109\n*S KotlinDebug\n*F\n+ 1 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n*L\n81#1:109,8\n*E\n"})
public final class emc {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qy1.values().length];
            try {
                iArr[qy1.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[qy1.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[qy1.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final void checkKind(@dza whe wheVar) {
        t08.checkNotNullParameter(wheVar, "kind");
        if (wheVar instanceof whe.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (wheVar instanceof ptc) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (wheVar instanceof dmc) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    @dza
    public static final String classDiscriminator(@dza hhe hheVar, @dza j78 j78Var) {
        t08.checkNotNullParameter(hheVar, "<this>");
        t08.checkNotNullParameter(j78Var, "json");
        for (Annotation annotation : hheVar.getAnnotations()) {
            if (annotation instanceof o78) {
                return ((o78) annotation).discriminator();
            }
        }
        return j78Var.getConfiguration().getClassDiscriminator();
    }

    public static final <T> T decodeSerializableValuePolymorphic(@dza w78 w78Var, @dza t04<? extends T> t04Var, @dza dm6<String> dm6Var) {
        n98 jsonPrimitive;
        t08.checkNotNullParameter(w78Var, "<this>");
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(dm6Var, "path");
        if (!(t04Var instanceof c4) || w78Var.getJson().getConfiguration().getUseArrayPolymorphism()) {
            return t04Var.deserialize(w78Var);
        }
        c4 c4Var = (c4) t04Var;
        String strClassDiscriminator = classDiscriminator(c4Var.getDescriptor(), w78Var.getJson());
        a88 a88VarDecodeJsonElement = w78Var.decodeJsonElement();
        String serialName = c4Var.getDescriptor().getSerialName();
        if (a88VarDecodeJsonElement instanceof i98) {
            i98 i98Var = (i98) a88VarDecodeJsonElement;
            a88 a88Var = (a88) i98Var.get((Object) strClassDiscriminator);
            try {
                t04 t04VarFindPolymorphicSerializer = lmc.findPolymorphicSerializer((c4) t04Var, w78Var, (a88Var == null || (jsonPrimitive = c88.getJsonPrimitive(a88Var)) == null) ? null : c88.getContentOrNull(jsonPrimitive));
                t08.checkNotNull(t04VarFindPolymorphicSerializer, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                return (T) krg.readPolymorphicJson(w78Var.getJson(), strClassDiscriminator, i98Var, t04VarFindPolymorphicSerializer);
            } catch (fie e) {
                String message = e.getMessage();
                t08.checkNotNull(message);
                throw q88.JsonDecodingException(-1, message, i98Var.toString());
            }
        }
        throw q88.JsonDecodingException(-1, "Expected " + sdd.getOrCreateKotlinClass(i98.class).getSimpleName() + ", but had " + sdd.getOrCreateKotlinClass(a88VarDecodeJsonElement.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + dm6Var.invoke(), a88VarDecodeJsonElement.toString());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void encodePolymorphically(@dza m88 m88Var, @dza gie<? super T> gieVar, T t, @dza wm6<? super String, ? super String, u1h> wm6Var) {
        String strClassDiscriminator;
        t08.checkNotNullParameter(m88Var, "<this>");
        t08.checkNotNullParameter(gieVar, "serializer");
        t08.checkNotNullParameter(wm6Var, "ifPolymorphic");
        if (m88Var.getJson().getConfiguration().getUseArrayPolymorphism()) {
            gieVar.serialize(m88Var, t);
            return;
        }
        boolean z = gieVar instanceof c4;
        if (!z) {
            int i = a.a[m88Var.getJson().getConfiguration().getClassDiscriminatorMode().ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new ixa();
                }
                whe kind = gieVar.getDescriptor().getKind();
                strClassDiscriminator = (t08.areEqual(kind, knf.a.a) || t08.areEqual(kind, knf.d.a)) ? classDiscriminator(gieVar.getDescriptor(), m88Var.getJson()) : null;
            }
        } else if (m88Var.getJson().getConfiguration().getClassDiscriminatorMode() != qy1.NONE) {
        }
        if (z) {
            c4 c4Var = (c4) gieVar;
            if (t == 0) {
                throw new IllegalArgumentException(("Value for serializer " + c4Var.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            gie<? super T> gieVarFindPolymorphicSerializer = lmc.findPolymorphicSerializer(c4Var, m88Var, t);
            if (strClassDiscriminator != null) {
                validateIfSealed(gieVar, gieVarFindPolymorphicSerializer, strClassDiscriminator);
            }
            checkKind(gieVarFindPolymorphicSerializer.getDescriptor().getKind());
            t08.checkNotNull(gieVarFindPolymorphicSerializer, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>");
            gieVar = gieVarFindPolymorphicSerializer;
        }
        if (strClassDiscriminator != null) {
            wm6Var.invoke(strClassDiscriminator, gieVar.getDescriptor().getSerialName());
        }
        gieVar.serialize(m88Var, t);
    }

    @dza
    public static final Void throwJsonElementPolymorphicException(@k1b String str, @dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "element");
        throw new n88("Class with serial name " + str + " cannot be serialized polymorphically because it is represented as " + sdd.getOrCreateKotlinClass(a88Var.getClass()).getSimpleName() + ". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validateIfSealed(gie<?> gieVar, gie<?> gieVar2, String str) {
        if ((gieVar instanceof u9e) && t88.jsonCachedSerialNames(gieVar2.getDescriptor()).contains(str)) {
            String serialName = ((u9e) gieVar).getDescriptor().getSerialName();
            throw new IllegalStateException(("Sealed class '" + gieVar2.getDescriptor().getSerialName() + "' cannot be serialized as base class '" + serialName + "' because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }
}
