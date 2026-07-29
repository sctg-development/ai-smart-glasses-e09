package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nSessionData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionData.kt\ncom/google/firebase/sessions/SessionDataSerializer\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,59:1\n147#2:60\n*S KotlinDebug\n*F\n+ 1 SessionData.kt\ncom/google/firebase/sessions/SessionDataSerializer\n*L\n49#1:60\n*E\n"})
@p3f
public final class ame implements yie<zle> {

    @dza
    public final kme a;

    @ip7
    public ame(@dza kme kmeVar) {
        t08.checkNotNullParameter(kmeVar, "sessionGenerator");
        this.a = kmeVar;
    }

    @Override // defpackage.yie
    @k1b
    public Object readFrom(@dza InputStream inputStream, @dza uy2<? super zle> uy2Var) throws x13 {
        try {
            j78.a aVar = j78.d;
            String strDecodeToString = ulf.decodeToString(ti1.readBytes(inputStream));
            aVar.getSerializersModule();
            return (zle) aVar.decodeFromString(zle.Companion.serializer(), strDecodeToString);
        } catch (Exception e) {
            throw new x13("Cannot parse session data", e);
        }
    }

    @Override // defpackage.yie
    public /* bridge */ /* synthetic */ Object writeTo(zle zleVar, OutputStream outputStream, uy2 uy2Var) {
        return writeTo2(zleVar, outputStream, (uy2<? super u1h>) uy2Var);
    }

    @Override // defpackage.yie
    @dza
    public zle getDefaultValue() {
        return new zle(this.a.generateNewSession(null), (pag) null, (Map) null, 6, (oo3) null);
    }

    @k1b
    /* JADX INFO: renamed from: writeTo, reason: avoid collision after fix types in other method */
    public Object writeTo2(@dza zle zleVar, @dza OutputStream outputStream, @dza uy2<? super u1h> uy2Var) throws IOException {
        outputStream.write(ulf.encodeToByteArray(j78.d.encodeToString(zle.Companion.serializer(), zleVar)));
        return u1h.a;
    }
}
