package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1704")
@e9g
public final class no2 {
    public static final no2 b = new no2(new l42.a(), l42.b.a);
    public final ConcurrentMap<String, mo2> a = new ConcurrentHashMap();

    @nkh
    public no2(mo2... mo2VarArr) {
        for (mo2 mo2Var : mo2VarArr) {
            this.a.put(mo2Var.getMessageEncoding(), mo2Var);
        }
    }

    public static no2 getDefaultInstance() {
        return b;
    }

    public static no2 newEmptyInstance() {
        return new no2(new mo2[0]);
    }

    @i1b
    public mo2 lookupCompressor(String str) {
        return this.a.get(str);
    }

    public void register(mo2 mo2Var) {
        String messageEncoding = mo2Var.getMessageEncoding();
        bqc.checkArgument(!messageEncoding.contains(","), "Comma is currently not allowed in message encoding");
        this.a.put(messageEncoding, mo2Var);
    }
}
