package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class k94 implements d3e {
    public static final int c = 8;

    @dza
    public final dm6<u1h> a;
    public final /* synthetic */ d3e b;

    public k94(@dza d3e d3eVar, @dza dm6<u1h> dm6Var) {
        this.a = dm6Var;
        this.b = d3eVar;
    }

    @Override // defpackage.d3e
    public boolean canBeSaved(@dza Object obj) {
        return this.b.canBeSaved(obj);
    }

    @Override // defpackage.d3e
    @k1b
    public Object consumeRestored(@dza String str) {
        return this.b.consumeRestored(str);
    }

    public final void dispose() {
        this.a.invoke();
    }

    @Override // defpackage.d3e
    @dza
    public Map<String, List<Object>> performSave() {
        return this.b.performSave();
    }

    @Override // defpackage.d3e
    @dza
    public d3e.a registerProvider(@dza String str, @dza dm6<? extends Object> dm6Var) {
        return this.b.registerProvider(str, dm6Var);
    }
}
