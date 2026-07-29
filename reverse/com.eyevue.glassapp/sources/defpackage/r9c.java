package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface r9c extends rac<qn2<Object>, pah<Object>>, wn2, rn2 {

    public interface a extends rac.a<qn2<Object>, pah<Object>> {
        @Override // 
        @dza
        r9c build();
    }

    @Override // 
    @dza
    a builder();

    @Override // defpackage.rn2
    default <T> T getCurrentValue(@dza qn2<T> qn2Var) {
        return (T) xn2.read(this, qn2Var);
    }

    @dza
    r9c putValue(@dza qn2<Object> qn2Var, @dza pah<Object> pahVar);
}
