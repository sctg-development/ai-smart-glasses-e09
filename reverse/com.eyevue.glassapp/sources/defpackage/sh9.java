package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class sh9 implements qh9 {
    public final eh9 a;
    public final jjd b;
    public final jaf c;
    public final Map<Class<? extends jxa>, qh9.c<? extends jxa>> d;
    public final qh9.a e;

    public static class a implements qh9.b {
        public final Map<Class<? extends jxa>, qh9.c<? extends jxa>> a = new HashMap();
        public qh9.a b;

        @Override // qh9.b
        @kya
        public qh9.b blockHandler(@kya qh9.a aVar) {
            this.b = aVar;
            return this;
        }

        @Override // qh9.b
        @kya
        public qh9 build(@kya eh9 eh9Var, @kya jjd jjdVar) {
            qh9.a k41Var = this.b;
            if (k41Var == null) {
                k41Var = new k41();
            }
            return new sh9(eh9Var, jjdVar, new jaf(), Collections.unmodifiableMap(this.a), k41Var);
        }

        @Override // qh9.b
        @kya
        public <N extends jxa> qh9.b on(@kya Class<N> cls, @l1b qh9.c<? super N> cVar) {
            if (cVar == null) {
                this.a.remove(cls);
            } else {
                this.a.put(cls, cVar);
            }
            return this;
        }
    }

    public sh9(@kya eh9 eh9Var, @kya jjd jjdVar, @kya jaf jafVar, @kya Map<Class<? extends jxa>, qh9.c<? extends jxa>> map, @kya qh9.a aVar) {
        this.a = eh9Var;
        this.b = jjdVar;
        this.c = jafVar;
        this.d = map;
        this.e = aVar;
    }

    @Override // defpackage.qh9
    public void blockEnd(@kya jxa jxaVar) {
        this.e.blockEnd(this, jxaVar);
    }

    @Override // defpackage.qh9
    public void blockStart(@kya jxa jxaVar) {
        this.e.blockStart(this, jxaVar);
    }

    @Override // defpackage.qh9
    @kya
    public jaf builder() {
        return this.c;
    }

    @Override // defpackage.qh9
    public void clear() {
        this.b.clearAll();
        this.c.clear();
    }

    @Override // defpackage.qh9
    @kya
    public eh9 configuration() {
        return this.a;
    }

    @Override // defpackage.qh9
    public void ensureNewLine() {
        if (this.c.length() <= 0 || '\n' == this.c.lastChar()) {
            return;
        }
        this.c.append('\n');
    }

    @Override // defpackage.qh9
    public void forceNewLine() {
        this.c.append('\n');
    }

    @Override // defpackage.qh9
    public boolean hasNext(@kya jxa jxaVar) {
        return jxaVar.getNext() != null;
    }

    @Override // defpackage.qh9
    public int length() {
        return this.c.length();
    }

    @Override // defpackage.qh9
    @kya
    public jjd renderProps() {
        return this.b;
    }

    @Override // defpackage.qh9
    public void setSpans(int i, @l1b Object obj) {
        jaf jafVar = this.c;
        jaf.setSpans(jafVar, obj, i, jafVar.length());
    }

    @Override // defpackage.qh9
    public <N extends jxa> void setSpansForNode(@kya N n, int i) {
        setSpansForNode(n.getClass(), i);
    }

    @Override // defpackage.qh9
    public <N extends jxa> void setSpansForNodeOptional(@kya N n, int i) {
        setSpansForNodeOptional(n.getClass(), i);
    }

    @Override // defpackage.pkh
    public void visit(s41 s41Var) {
        visit((jxa) s41Var);
    }

    @Override // defpackage.qh9
    public void visitChildren(@kya jxa jxaVar) {
        jxa firstChild = jxaVar.getFirstChild();
        while (firstChild != null) {
            jxa next = firstChild.getNext();
            firstChild.accept(this);
            firstChild = next;
        }
    }

    @Override // defpackage.qh9
    public <N extends jxa> void setSpansForNode(@kya Class<N> cls, int i) {
        setSpans(i, this.a.spansFactory().require(cls).getSpans(this.a, this.b));
    }

    @Override // defpackage.qh9
    public <N extends jxa> void setSpansForNodeOptional(@kya Class<N> cls, int i) {
        caf cafVar = this.a.spansFactory().get(cls);
        if (cafVar != null) {
            setSpans(i, cafVar.getSpans(this.a, this.b));
        }
    }

    @Override // defpackage.pkh
    public void visit(rf1 rf1Var) {
        visit((jxa) rf1Var);
    }

    @Override // defpackage.pkh
    public void visit(a42 a42Var) {
        visit((jxa) a42Var);
    }

    @Override // defpackage.pkh
    public void visit(ra4 ra4Var) {
        visit((jxa) ra4Var);
    }

    @Override // defpackage.pkh
    public void visit(dr4 dr4Var) {
        visit((jxa) dr4Var);
    }

    @Override // defpackage.pkh
    public void visit(ff5 ff5Var) {
        visit((jxa) ff5Var);
    }

    @Override // defpackage.pkh
    public void visit(g47 g47Var) {
        visit((jxa) g47Var);
    }

    @Override // defpackage.pkh
    public void visit(f67 f67Var) {
        visit((jxa) f67Var);
    }

    @Override // defpackage.pkh
    public void visit(p7g p7gVar) {
        visit((jxa) p7gVar);
    }

    @Override // defpackage.pkh
    public void visit(q97 q97Var) {
        visit((jxa) q97Var);
    }

    @Override // defpackage.pkh
    public void visit(l97 l97Var) {
        visit((jxa) l97Var);
    }

    @Override // defpackage.pkh
    public void visit(rf7 rf7Var) {
        visit((jxa) rf7Var);
    }

    @Override // defpackage.pkh
    public void visit(an7 an7Var) {
        visit((jxa) an7Var);
    }

    @Override // defpackage.pkh
    public void visit(cu8 cu8Var) {
        visit((jxa) cu8Var);
    }

    @Override // defpackage.pkh
    public void visit(hw8 hw8Var) {
        visit((jxa) hw8Var);
    }

    @Override // defpackage.pkh
    public void visit(tqb tqbVar) {
        visit((jxa) tqbVar);
    }

    @Override // defpackage.pkh
    public void visit(jwb jwbVar) {
        visit((jxa) jwbVar);
    }

    @Override // defpackage.pkh
    public void visit(f8f f8fVar) {
        visit((jxa) f8fVar);
    }

    @Override // defpackage.pkh
    public void visit(vmf vmfVar) {
        visit((jxa) vmfVar);
    }

    @Override // defpackage.pkh
    public void visit(y0g y0gVar) {
        visit((jxa) y0gVar);
    }

    @Override // defpackage.pkh
    public void visit(ju8 ju8Var) {
        visit((jxa) ju8Var);
    }

    @Override // defpackage.pkh
    public void visit(zb3 zb3Var) {
        visit((jxa) zb3Var);
    }

    @Override // defpackage.pkh
    public void visit(rc3 rc3Var) {
        visit((jxa) rc3Var);
    }

    private void visit(@kya jxa jxaVar) {
        qh9.c<? extends jxa> cVar = this.d.get(jxaVar.getClass());
        if (cVar != null) {
            cVar.visit(this, jxaVar);
        } else {
            visitChildren(jxaVar);
        }
    }
}
