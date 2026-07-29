package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ead {

    @dza
    public static final vzc<cad> a = xga.modifierLocalOf(a.a);

    public static final class a extends ah8 implements dm6<cad> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final cad invoke() {
            return null;
        }
    }

    @dza
    public static final vzc<cad> getModifierLocalReceiveContent() {
        return a;
    }

    @k1b
    public static final cad getReceiveContentConfiguration(@dza aha ahaVar) {
        if (ahaVar.getNode().isAttached()) {
            return (cad) ahaVar.getCurrent(a);
        }
        return null;
    }
}
