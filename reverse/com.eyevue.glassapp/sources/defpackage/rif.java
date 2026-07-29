package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class rif implements cl0 {
    public final String a;

    private rif(String str) {
        this.a = str;
    }

    public static rif parseFrom(o0c o0cVar) {
        return new rif(o0cVar.readString(o0cVar.bytesLeft()));
    }

    @Override // defpackage.cl0
    public int getType() {
        return dl0.E;
    }
}
