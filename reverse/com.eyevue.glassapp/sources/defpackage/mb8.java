package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class mb8 {
    @j65
    public static final <T> T decodeFromStream(@dza j78 j78Var, @dza t04<? extends T> t04Var, @dza InputStream inputStream) {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(inputStream, "stream");
        h68 h68Var = new h68(inputStream);
        try {
            return (T) u98.decodeByReader(j78Var, t04Var, h68Var);
        } finally {
            h68Var.release();
        }
    }

    @j65
    @dza
    public static final <T> yfe<T> decodeToSequence(@dza j78 j78Var, @dza InputStream inputStream, @dza t04<? extends T> t04Var, @dza uj3 uj3Var) {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(inputStream, "stream");
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(uj3Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return u98.decodeToSequenceByReader(j78Var, new h68(inputStream), t04Var, uj3Var);
    }

    public static /* synthetic */ yfe decodeToSequence$default(j78 j78Var, InputStream inputStream, t04 t04Var, uj3 uj3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            uj3Var = uj3.AUTO_DETECT;
        }
        return decodeToSequence(j78Var, inputStream, t04Var, uj3Var);
    }

    @j65
    public static final <T> void encodeToStream(@dza j78 j78Var, @dza gie<? super T> gieVar, T t, @dza OutputStream outputStream) throws IOException {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(gieVar, "serializer");
        t08.checkNotNullParameter(outputStream, "stream");
        v98 v98Var = new v98(outputStream);
        try {
            u98.encodeByWriter(j78Var, v98Var, gieVar, t);
        } finally {
            v98Var.release();
        }
    }

    @j65
    public static final /* synthetic */ <T> yfe<T> decodeToSequence(j78 j78Var, InputStream inputStream, uj3 uj3Var) {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(inputStream, "stream");
        t08.checkNotNullParameter(uj3Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        pje serializersModule = j78Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return decodeToSequence(j78Var, inputStream, kje.serializer(serializersModule, (uc8) null), uj3Var);
    }

    public static /* synthetic */ yfe decodeToSequence$default(j78 j78Var, InputStream inputStream, uj3 uj3Var, int i, Object obj) {
        if ((i & 2) != 0) {
            uj3Var = uj3.AUTO_DETECT;
        }
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(inputStream, "stream");
        t08.checkNotNullParameter(uj3Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        pje serializersModule = j78Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return decodeToSequence(j78Var, inputStream, kje.serializer(serializersModule, (uc8) null), uj3Var);
    }

    @j65
    public static final /* synthetic */ <T> T decodeFromStream(j78 j78Var, InputStream inputStream) {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(inputStream, "stream");
        pje serializersModule = j78Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (T) decodeFromStream(j78Var, kje.serializer(serializersModule, (uc8) null), inputStream);
    }

    @j65
    public static final /* synthetic */ <T> void encodeToStream(j78 j78Var, T t, OutputStream outputStream) throws IOException {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(outputStream, "stream");
        pje serializersModule = j78Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        encodeToStream(j78Var, kje.serializer(serializersModule, (uc8) null), t, outputStream);
    }
}
