package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nInputTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/AllCapsTransformation\n+ 2 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBufferKt\n*L\n1#1,254:1\n461#2,7:255\n*S KotlinDebug\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/AllCapsTransformation\n*L\n217#1:255,7\n*E\n"})
public final class wm implements nr7 {

    @dza
    public final p19 b;

    @dza
    public final ef8 c = new ef8(df8.b.m1316getCharactersIUNYP9k(), (Boolean) null, 0, 0, (zfc) null, (Boolean) null, (r19) null, 126, (oo3) null);

    public wm(@dza p19 p19Var) {
        this.b = p19Var;
    }

    private final p19 component1() {
        return this.b;
    }

    public static /* synthetic */ wm copy$default(wm wmVar, p19 p19Var, int i, Object obj) {
        if ((i & 1) != 0) {
            p19Var = wmVar.b;
        }
        return wmVar.copy(p19Var);
    }

    @dza
    public final wm copy(@dza p19 p19Var) {
        return new wm(p19Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wm) && t08.areEqual(this.b, ((wm) obj).b);
    }

    @Override // defpackage.nr7
    @dza
    public ef8 getKeyboardOptions() {
        return this.c;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @dza
    public String toString() {
        return "InputTransformation.allCaps(locale=" + this.b + ')';
    }

    @Override // defpackage.nr7
    public void transformInput(@dza d2g d2gVar) {
        d2g.a changes = d2gVar.getChanges();
        for (int i = 0; i < changes.getChangeCount(); i++) {
            long jMo1212getRangejx7JFs = changes.mo1212getRangejx7JFs(i);
            changes.mo1211getOriginalRangejx7JFs(i);
            if (!e6g.m1547getCollapsedimpl(jMo1212getRangejx7JFs)) {
                d2gVar.replace(e6g.m1551getMinimpl(jMo1212getRangejx7JFs), e6g.m1550getMaximpl(jMo1212getRangejx7JFs), okf.toUpperCase(f6g.m1769substringFDrldGo(d2gVar.asCharSequence(), jMo1212getRangejx7JFs), this.b));
            }
        }
    }
}
