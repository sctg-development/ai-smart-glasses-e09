package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public interface qh9 extends pkh {

    public interface a {
        void blockEnd(@kya qh9 qh9Var, @kya jxa jxaVar);

        void blockStart(@kya qh9 qh9Var, @kya jxa jxaVar);
    }

    public interface b {
        @kya
        b blockHandler(@kya a aVar);

        @kya
        qh9 build(@kya eh9 eh9Var, @kya jjd jjdVar);

        @kya
        <N extends jxa> b on(@kya Class<N> cls, @l1b c<? super N> cVar);
    }

    public interface c<N extends jxa> {
        void visit(@kya qh9 qh9Var, @kya N n);
    }

    void blockEnd(@kya jxa jxaVar);

    void blockStart(@kya jxa jxaVar);

    @kya
    jaf builder();

    void clear();

    @kya
    eh9 configuration();

    void ensureNewLine();

    void forceNewLine();

    boolean hasNext(@kya jxa jxaVar);

    int length();

    @kya
    jjd renderProps();

    void setSpans(int i, @l1b Object obj);

    <N extends jxa> void setSpansForNode(@kya Class<N> cls, int i);

    <N extends jxa> void setSpansForNode(@kya N n, int i);

    <N extends jxa> void setSpansForNodeOptional(@kya Class<N> cls, int i);

    <N extends jxa> void setSpansForNodeOptional(@kya N n, int i);

    void visitChildren(@kya jxa jxaVar);
}
