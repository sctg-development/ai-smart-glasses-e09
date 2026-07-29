package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public abstract class ns7 implements is7 {
    public static final int c = 8;

    @dza
    public final gm6<ms7, u1h> a;

    @k1b
    public ms7 b;

    /* JADX WARN: Multi-variable type inference failed */
    public ns7(@dza gm6<? super ms7, u1h> gm6Var) {
        this.a = gm6Var;
    }

    private final ms7 getValues() {
        ms7 ms7Var = this.b;
        if (ms7Var == null) {
            ms7Var = new ms7();
            this.a.invoke(ms7Var);
        }
        this.b = ms7Var;
        return ms7Var;
    }

    @Override // defpackage.is7
    @dza
    public yfe<iah> getInspectableElements() {
        return getValues().getProperties();
    }

    @Override // defpackage.is7
    @k1b
    public String getNameFallback() {
        return getValues().getName();
    }

    @Override // defpackage.is7
    @k1b
    public Object getValueOverride() {
        return getValues().getValue();
    }
}
