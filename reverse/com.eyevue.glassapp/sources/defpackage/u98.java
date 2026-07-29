package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class u98 {
    public static final int a = 65535;
    public static final int b = 55232;
    public static final int c = 56320;

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 JsonStreams.kt\nkotlinx/serialization/json/internal/JsonStreamsKt\n*L\n1#1,22:1\n129#2:23\n*E\n"})
    public static final class a<T> implements yfe<T> {
        public final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            return this.a;
        }
    }

    @r88
    public static final <T> T decodeByReader(@dza j78 j78Var, @dza t04<? extends T> t04Var, @dza fy7 fy7Var) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(fy7Var, "reader");
        e9d e9dVarReaderJsonLexer$default = f9d.ReaderJsonLexer$default(j78Var, fy7Var, null, 4, null);
        try {
            T t = (T) new ljf(j78Var, dzh.OBJ, e9dVarReaderJsonLexer$default, t04Var.getDescriptor(), null).decodeSerializableValue(t04Var);
            e9dVarReaderJsonLexer$default.expectEof();
            return t;
        } finally {
            e9dVarReaderJsonLexer$default.release();
        }
    }

    @j65
    @dza
    @r88
    public static final <T> yfe<T> decodeToSequenceByReader(@dza j78 j78Var, @dza fy7 fy7Var, @dza t04<? extends T> t04Var, @dza uj3 uj3Var) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(fy7Var, "reader");
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(uj3Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return kge.constrainOnce(new a(v88.JsonIterator(uj3Var, j78Var, f9d.ReaderJsonLexer(j78Var, fy7Var, new char[16384]), t04Var)));
    }

    public static /* synthetic */ yfe decodeToSequenceByReader$default(j78 j78Var, fy7 fy7Var, t04 t04Var, uj3 uj3Var, int i, Object obj) {
        if ((i & 8) != 0) {
            uj3Var = uj3.AUTO_DETECT;
        }
        return decodeToSequenceByReader(j78Var, fy7Var, t04Var, uj3Var);
    }

    @r88
    public static final <T> void encodeByWriter(@dza j78 j78Var, @dza hy7 hy7Var, @dza gie<? super T> gieVar, T t) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(hy7Var, "writer");
        t08.checkNotNullParameter(gieVar, "serializer");
        new njf(hy7Var, j78Var, dzh.OBJ, new m88[dzh.getEntries().size()]).encodeSerializableValue(gieVar, t);
    }

    public static /* synthetic */ yfe decodeToSequenceByReader$default(j78 j78Var, fy7 fy7Var, uj3 uj3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            uj3Var = uj3.AUTO_DETECT;
        }
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(fy7Var, "reader");
        t08.checkNotNullParameter(uj3Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        pje serializersModule = j78Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return decodeToSequenceByReader(j78Var, fy7Var, kje.serializer(serializersModule, (uc8) null), uj3Var);
    }

    @j65
    @r88
    public static final /* synthetic */ <T> yfe<T> decodeToSequenceByReader(j78 j78Var, fy7 fy7Var, uj3 uj3Var) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(fy7Var, "reader");
        t08.checkNotNullParameter(uj3Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        pje serializersModule = j78Var.getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return decodeToSequenceByReader(j78Var, fy7Var, kje.serializer(serializersModule, (uc8) null), uj3Var);
    }
}
