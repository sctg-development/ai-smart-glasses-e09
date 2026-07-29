package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class bma extends zga {
    public static final int c = 0;

    @dza
    public final r7f<tga<?>, Object> b;

    public bma(@dza zvb<? extends tga<?>, ? extends Object> zvbVar, @dza zvb<? extends tga<?>, ? extends Object>... zvbVarArr) {
        super(null);
        r7f<tga<?>, Object> r7fVarMutableStateMapOf = j7f.mutableStateMapOf();
        this.b = r7fVarMutableStateMapOf;
        r7fVarMutableStateMapOf.put(zvbVar.getFirst(), zvbVar.getSecond());
        r7fVarMutableStateMapOf.putAll(pg9.toMap(zvbVarArr));
    }

    @Override // defpackage.zga
    public boolean contains$ui_release(@dza tga<?> tgaVar) {
        return this.b.containsKey(tgaVar);
    }

    @Override // defpackage.zga
    @k1b
    public <T> T get$ui_release(@dza tga<T> tgaVar) {
        T t = (T) this.b.get(tgaVar);
        if (t == null) {
            return null;
        }
        return t;
    }

    @Override // defpackage.zga
    /* JADX INFO: renamed from: set$ui_release */
    public <T> void mo1089set$ui_release(@dza tga<T> tgaVar, T t) {
        this.b.put(tgaVar, t);
    }
}
