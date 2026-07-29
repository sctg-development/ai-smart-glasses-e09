package defpackage;

import androidx.emoji2.text.c;

/* JADX INFO: loaded from: classes.dex */
public final class mq3 implements oq4 {

    @k1b
    public bff<Boolean> a;

    public static final class a extends c.g {
        public final /* synthetic */ jqa<Boolean> a;
        public final /* synthetic */ mq3 b;

        public a(jqa<Boolean> jqaVar, mq3 mq3Var) {
            this.a = jqaVar;
            this.b = mq3Var;
        }

        @Override // androidx.emoji2.text.c.g
        public void onFailed(@k1b Throwable th) {
            this.b.a = pq4.a;
        }

        @Override // androidx.emoji2.text.c.g
        public void onInitialized() {
            this.a.setValue(Boolean.TRUE);
            this.b.a = new ek7(true);
        }
    }

    public mq3() {
        this.a = c.isConfigured() ? getFontLoadState() : null;
    }

    private final bff<Boolean> getFontLoadState() {
        c cVar = c.get();
        if (cVar.getLoadState() == 1) {
            return new ek7(true);
        }
        jqa jqaVarMutableStateOf$default = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        cVar.registerInitCallback(new a(jqaVarMutableStateOf$default, this));
        return jqaVarMutableStateOf$default;
    }

    @Override // defpackage.oq4
    @dza
    public bff<Boolean> getFontLoaded() {
        bff<Boolean> bffVar = this.a;
        if (bffVar != null) {
            t08.checkNotNull(bffVar);
            return bffVar;
        }
        if (!c.isConfigured()) {
            return pq4.a;
        }
        bff<Boolean> fontLoadState = getFontLoadState();
        this.a = fontLoadState;
        t08.checkNotNull(fontLoadState);
        return fontLoadState;
    }
}
