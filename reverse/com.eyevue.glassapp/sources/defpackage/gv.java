package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gv {

    public static final class a extends c3g {
        @Override // defpackage.c3g
        public void update(@dza sng sngVar, @dza n3g n3gVar, @dza h5g h5gVar, boolean z) {
        }
    }

    @dza
    @nrf({"ModifierFactoryExtensionFunction", "ModifierFactoryReturnType"})
    public static final c3g textFieldMagnifierNode(@dza sng sngVar, @dza n3g n3gVar, @dza h5g h5gVar, boolean z) {
        return nd9.isPlatformMagnifierSupported$default(0, 1, null) ? new d3g(sngVar, n3gVar, h5gVar, z) : new a();
    }
}
