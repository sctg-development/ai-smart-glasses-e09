package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class wsh implements vsh {
    public static final int c = 0;

    @dza
    public final jqa<Boolean> a = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    @dza
    public static final a b = new a(null);

    @dza
    public static final jqa<elc> d = o7f.mutableStateOf$default(elc.m1698boximpl(fkc.EmptyPointerKeyboardModifiers()), null, 2, null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final jqa<elc> getGlobalKeyboardModifiers$ui_release() {
            return wsh.d;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: getKeyboardModifiers-k7X9c1A$annotations, reason: not valid java name */
    public static /* synthetic */ void m5143getKeyboardModifiersk7X9c1A$annotations() {
    }

    @Override // defpackage.vsh
    @o55
    /* JADX INFO: renamed from: getKeyboardModifiers-k7X9c1A */
    public int mo4948getKeyboardModifiersk7X9c1A() {
        return d.getValue().m1704unboximpl();
    }

    @Override // defpackage.vsh
    public boolean isWindowFocused() {
        return this.a.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: setKeyboardModifiers-5xRPYO0, reason: not valid java name */
    public void m5144setKeyboardModifiers5xRPYO0(int i) {
        d.setValue(elc.m1698boximpl(i));
    }

    public void setWindowFocused(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }
}
