package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class x88 {

    @dza
    public static final String a = "    ";

    @dza
    public static final String b = "type";

    @dza
    public static final j78 Json(@dza j78 j78Var, @dza gm6<? super n78, u1h> gm6Var) {
        t08.checkNotNullParameter(j78Var, svg.h.c);
        t08.checkNotNullParameter(gm6Var, "builderAction");
        n78 n78Var = new n78(j78Var);
        gm6Var.invoke(n78Var);
        return new s88(n78Var.build$kotlinx_serialization_json(), n78Var.getSerializersModule());
    }

    public static /* synthetic */ j78 Json$default(j78 j78Var, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j78Var = j78.d;
        }
        return Json(j78Var, gm6Var);
    }

    public static final /* synthetic */ <T> T decodeFromJsonElement(j78 j78Var, a88 a88Var) {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(a88Var, "json");
        pje serializersModule = j78Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (T) j78Var.decodeFromJsonElement(kje.serializer(serializersModule, (uc8) null), a88Var);
    }

    public static final /* synthetic */ <T> a88 encodeToJsonElement(j78 j78Var, T t) {
        t08.checkNotNullParameter(j78Var, "<this>");
        pje serializersModule = j78Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return j78Var.encodeToJsonElement(kje.serializer(serializersModule, (uc8) null), t);
    }
}
