package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class uhe {
    public static final /* synthetic */ <T> T decodeFromByteArray(wz0 wz0Var, byte[] bArr) {
        t08.checkNotNullParameter(wz0Var, "<this>");
        t08.checkNotNullParameter(bArr, "bytes");
        pje serializersModule = wz0Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (T) wz0Var.decodeFromByteArray(kje.serializer(serializersModule, (uc8) null), bArr);
    }

    public static final <T> T decodeFromHexString(@dza wz0 wz0Var, @dza t04<? extends T> t04Var, @dza String str) {
        t08.checkNotNullParameter(wz0Var, "<this>");
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(str, "hex");
        return (T) wz0Var.decodeFromByteArray(t04Var, dy7.a.parseHexBinary(str));
    }

    public static final /* synthetic */ <T> T decodeFromString(ekf ekfVar, String str) {
        t08.checkNotNullParameter(ekfVar, "<this>");
        t08.checkNotNullParameter(str, svg.b.e);
        pje serializersModule = ekfVar.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (T) ekfVar.decodeFromString(kje.serializer(serializersModule, (uc8) null), str);
    }

    public static final /* synthetic */ <T> byte[] encodeToByteArray(wz0 wz0Var, T t) {
        t08.checkNotNullParameter(wz0Var, "<this>");
        pje serializersModule = wz0Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return wz0Var.encodeToByteArray(kje.serializer(serializersModule, (uc8) null), t);
    }

    @dza
    public static final <T> String encodeToHexString(@dza wz0 wz0Var, @dza gie<? super T> gieVar, T t) {
        t08.checkNotNullParameter(wz0Var, "<this>");
        t08.checkNotNullParameter(gieVar, "serializer");
        return dy7.a.printHexBinary(wz0Var.encodeToByteArray(gieVar, t), true);
    }

    public static final /* synthetic */ <T> String encodeToString(ekf ekfVar, T t) {
        t08.checkNotNullParameter(ekfVar, "<this>");
        pje serializersModule = ekfVar.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return ekfVar.encodeToString(kje.serializer(serializersModule, (uc8) null), t);
    }

    public static final /* synthetic */ <T> T decodeFromHexString(wz0 wz0Var, String str) {
        t08.checkNotNullParameter(wz0Var, "<this>");
        t08.checkNotNullParameter(str, "hex");
        pje serializersModule = wz0Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (T) decodeFromHexString(wz0Var, kje.serializer(serializersModule, (uc8) null), str);
    }

    public static final /* synthetic */ <T> String encodeToHexString(wz0 wz0Var, T t) {
        t08.checkNotNullParameter(wz0Var, "<this>");
        pje serializersModule = wz0Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return encodeToHexString(wz0Var, kje.serializer(serializersModule, (uc8) null), t);
    }
}
