package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class jxa {
    public jxa a = null;
    public jxa b = null;
    public jxa c = null;
    public jxa d = null;
    public jxa e = null;

    public void a(jxa jxaVar) {
        this.a = jxaVar;
    }

    public abstract void accept(pkh pkhVar);

    public void appendChild(jxa jxaVar) {
        jxaVar.unlink();
        jxaVar.a(this);
        jxa jxaVar2 = this.c;
        if (jxaVar2 == null) {
            this.b = jxaVar;
            this.c = jxaVar;
        } else {
            jxaVar2.e = jxaVar;
            jxaVar.d = jxaVar2;
            this.c = jxaVar;
        }
    }

    public String b() {
        return "";
    }

    public jxa getFirstChild() {
        return this.b;
    }

    public jxa getLastChild() {
        return this.c;
    }

    public jxa getNext() {
        return this.e;
    }

    public jxa getParent() {
        return this.a;
    }

    public jxa getPrevious() {
        return this.d;
    }

    public void insertAfter(jxa jxaVar) {
        jxaVar.unlink();
        jxa jxaVar2 = this.e;
        jxaVar.e = jxaVar2;
        if (jxaVar2 != null) {
            jxaVar2.d = jxaVar;
        }
        jxaVar.d = this;
        this.e = jxaVar;
        jxa jxaVar3 = this.a;
        jxaVar.a = jxaVar3;
        if (jxaVar.e == null) {
            jxaVar3.c = jxaVar;
        }
    }

    public void insertBefore(jxa jxaVar) {
        jxaVar.unlink();
        jxa jxaVar2 = this.d;
        jxaVar.d = jxaVar2;
        if (jxaVar2 != null) {
            jxaVar2.e = jxaVar;
        }
        jxaVar.e = this;
        this.d = jxaVar;
        jxa jxaVar3 = this.a;
        jxaVar.a = jxaVar3;
        if (jxaVar.d == null) {
            jxaVar3.b = jxaVar;
        }
    }

    public void prependChild(jxa jxaVar) {
        jxaVar.unlink();
        jxaVar.a(this);
        jxa jxaVar2 = this.b;
        if (jxaVar2 == null) {
            this.b = jxaVar;
            this.c = jxaVar;
        } else {
            jxaVar2.d = jxaVar;
            jxaVar.e = jxaVar2;
            this.b = jxaVar;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + b() + qqh.e;
    }

    public void unlink() {
        jxa jxaVar = this.d;
        if (jxaVar != null) {
            jxaVar.e = this.e;
        } else {
            jxa jxaVar2 = this.a;
            if (jxaVar2 != null) {
                jxaVar2.b = this.e;
            }
        }
        jxa jxaVar3 = this.e;
        if (jxaVar3 != null) {
            jxaVar3.d = jxaVar;
        } else {
            jxa jxaVar4 = this.a;
            if (jxaVar4 != null) {
                jxaVar4.c = jxaVar;
            }
        }
        this.a = null;
        this.e = null;
        this.d = null;
    }
}
