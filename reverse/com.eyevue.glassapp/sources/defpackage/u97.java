package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class u97 extends a3 {
    public static final float e = 0.75f;
    public fh9 b;
    public hh9 c;
    public o97 d = new o97();
    public final ih9.c a = new ih9.c();

    public class a implements qh9.c<q97> {
        public a() {
        }

        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya q97 q97Var) {
            u97.this.visitHtml(qh9Var, q97Var.getLiteral());
        }
    }

    public class b implements qh9.c<l97> {
        public b() {
        }

        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya l97 l97Var) {
            u97.this.visitHtml(qh9Var, l97Var.getLiteral());
        }
    }

    public interface c {
        void configureHtml(@kya u97 u97Var);
    }

    @kya
    public static u97 create() {
        return new u97();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void visitHtml(@kya qh9 qh9Var, @l1b String str) {
        if (str != null) {
            this.b.processFragment(qh9Var.builder(), str);
        }
    }

    @kya
    public u97 addHandler(@kya swf swfVar) {
        this.a.b(swfVar);
        return this;
    }

    @Override // defpackage.a3, defpackage.lh9
    public void afterRender(@kya jxa jxaVar, @kya qh9 qh9Var) {
        hh9 hh9Var = this.c;
        if (hh9Var == null) {
            throw new IllegalStateException("Unexpected state, html-renderer is not defined");
        }
        hh9Var.render(qh9Var, this.b);
    }

    @kya
    public u97 allowNonClosedTags(boolean z) {
        this.a.c(z);
        return this;
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configureConfiguration(@kya eh9.b bVar) {
        ih9.c cVar = this.a;
        if (!cVar.d()) {
            cVar.a(mi7.create());
            cVar.a(new gu8());
            cVar.a(new s61());
            cVar.a(new xnf());
            cVar.a(new lqf());
            cVar.a(new wmf());
            cVar.a(new vjf());
            cVar.a(new q0h());
            cVar.a(new ew8());
            cVar.a(new fr4());
            cVar.a(new g67());
        }
        this.b = gh9.create(this.d);
        this.c = cVar.build();
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configureVisitor(@kya qh9.b bVar) {
        bVar.on(l97.class, new b()).on(q97.class, new a());
    }

    @kya
    public u97 emptyTagReplacement(@kya o97 o97Var) {
        this.d = o97Var;
        return this;
    }

    @kya
    public u97 excludeDefaults(boolean z) {
        this.a.excludeDefaults(z);
        return this;
    }

    @l1b
    public swf getHandler(@kya String str) {
        return this.a.e(str);
    }

    @kya
    public static u97 create(@kya c cVar) {
        u97 u97VarCreate = create();
        cVar.configureHtml(u97VarCreate);
        return u97VarCreate;
    }
}
