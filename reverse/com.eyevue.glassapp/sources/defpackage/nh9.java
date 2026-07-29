package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface nh9 {

    public interface a {
        @kya
        @Deprecated
        <N extends jxa> a addFactory(@kya Class<N> cls, @kya caf cafVar);

        @kya
        <N extends jxa> a appendFactory(@kya Class<N> cls, @kya caf cafVar);

        @kya
        nh9 build();

        @l1b
        <N extends jxa> caf getFactory(@kya Class<N> cls);

        @kya
        <N extends jxa> a prependFactory(@kya Class<N> cls, @kya caf cafVar);

        @kya
        <N extends jxa> caf requireFactory(@kya Class<N> cls);

        @kya
        <N extends jxa> a setFactory(@kya Class<N> cls, @l1b caf cafVar);
    }

    @l1b
    <N extends jxa> caf get(@kya Class<N> cls);

    @kya
    <N extends jxa> caf require(@kya Class<N> cls);
}
