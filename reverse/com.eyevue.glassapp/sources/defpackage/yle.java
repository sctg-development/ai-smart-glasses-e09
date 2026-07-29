package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nSessionConfigs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionConfigs.kt\ncom/google/firebase/sessions/settings/SessionConfigsSerializer\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,59:1\n147#2:60\n*S KotlinDebug\n*F\n+ 1 SessionConfigs.kt\ncom/google/firebase/sessions/settings/SessionConfigsSerializer\n*L\n49#1:60\n*E\n"})
public final class yle implements yie<xle> {

    @dza
    public static final yle a = new yle();

    @dza
    public static final xle b = new xle(null, null, null, null, null);

    private yle() {
    }

    @Override // defpackage.yie
    @k1b
    public Object readFrom(@dza InputStream inputStream, @dza uy2<? super xle> uy2Var) throws x13 {
        try {
            j78.a aVar = j78.d;
            String strDecodeToString = ulf.decodeToString(ti1.readBytes(inputStream));
            aVar.getSerializersModule();
            return (xle) aVar.decodeFromString(xle.Companion.serializer(), strDecodeToString);
        } catch (Exception e) {
            throw new x13("Cannot parse session configs", e);
        }
    }

    @Override // defpackage.yie
    public /* bridge */ /* synthetic */ Object writeTo(xle xleVar, OutputStream outputStream, uy2 uy2Var) {
        return writeTo2(xleVar, outputStream, (uy2<? super u1h>) uy2Var);
    }

    @Override // defpackage.yie
    @dza
    public xle getDefaultValue() {
        return b;
    }

    @k1b
    /* JADX INFO: renamed from: writeTo, reason: avoid collision after fix types in other method */
    public Object writeTo2(@dza xle xleVar, @dza OutputStream outputStream, @dza uy2<? super u1h> uy2Var) throws IOException {
        outputStream.write(ulf.encodeToByteArray(j78.d.encodeToString(xle.Companion.serializer(), xleVar)));
        return u1h.a;
    }
}
