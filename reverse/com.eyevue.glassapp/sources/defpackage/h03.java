package defpackage;

import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class h03 extends a3 {
    public final List<p> a = new ArrayList(0);
    public boolean b;

    public class a implements qh9.c<p7g> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya p7g p7gVar) {
            qh9Var.blockStart(p7gVar);
            int length = qh9Var.length();
            qh9Var.builder().append(rwg.g);
            qh9Var.setSpansForNodeOptional(p7gVar, length);
            qh9Var.blockEnd(p7gVar);
        }
    }

    public class b implements qh9.c<f67> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya f67 f67Var) {
            qh9Var.blockStart(f67Var);
            int length = qh9Var.length();
            qh9Var.visitChildren(f67Var);
            i03.d.set(qh9Var.renderProps(), Integer.valueOf(f67Var.getLevel()));
            qh9Var.setSpansForNodeOptional(f67Var, length);
            qh9Var.blockEnd(f67Var);
        }
    }

    public class c implements qh9.c<f8f> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya f8f f8fVar) {
            qh9Var.builder().append(' ');
        }
    }

    public class d implements qh9.c<g47> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya g47 g47Var) {
            qh9Var.ensureNewLine();
        }
    }

    public class e implements qh9.c<jwb> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya jwb jwbVar) {
            boolean zIsInTightList = h03.isInTightList(jwbVar);
            if (!zIsInTightList) {
                qh9Var.blockStart(jwbVar);
            }
            int length = qh9Var.length();
            qh9Var.visitChildren(jwbVar);
            i03.f.set(qh9Var.renderProps(), Boolean.valueOf(zIsInTightList));
            qh9Var.setSpansForNodeOptional(jwbVar, length);
            if (zIsInTightList) {
                return;
            }
            qh9Var.blockEnd(jwbVar);
        }
    }

    public class f implements qh9.c<cu8> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya cu8 cu8Var) {
            int length = qh9Var.length();
            qh9Var.visitChildren(cu8Var);
            i03.e.set(qh9Var.renderProps(), cu8Var.getDestination());
            qh9Var.setSpansForNodeOptional(cu8Var, length);
        }
    }

    public class g implements qh9.c<y0g> {
        public g() {
        }

        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya y0g y0gVar) {
            String literal = y0gVar.getLiteral();
            qh9Var.builder().append(literal);
            if (h03.this.a.isEmpty()) {
                return;
            }
            int length = qh9Var.length() - literal.length();
            Iterator it = h03.this.a.iterator();
            while (it.hasNext()) {
                ((p) it.next()).onTextAdded(qh9Var, literal, length);
            }
        }
    }

    public class h implements qh9.c<vmf> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya vmf vmfVar) {
            int length = qh9Var.length();
            qh9Var.visitChildren(vmfVar);
            qh9Var.setSpansForNodeOptional(vmfVar, length);
        }
    }

    public class i implements qh9.c<dr4> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya dr4 dr4Var) {
            int length = qh9Var.length();
            qh9Var.visitChildren(dr4Var);
            qh9Var.setSpansForNodeOptional(dr4Var, length);
        }
    }

    public class j implements qh9.c<s41> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya s41 s41Var) {
            qh9Var.blockStart(s41Var);
            int length = qh9Var.length();
            qh9Var.visitChildren(s41Var);
            qh9Var.setSpansForNodeOptional(s41Var, length);
            qh9Var.blockEnd(s41Var);
        }
    }

    public class k implements qh9.c<a42> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya a42 a42Var) {
            int length = qh9Var.length();
            qh9Var.builder().append(rwg.g).append(a42Var.getLiteral()).append(rwg.g);
            qh9Var.setSpansForNodeOptional(a42Var, length);
        }
    }

    public class l implements qh9.c<ff5> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya ff5 ff5Var) {
            h03.d(qh9Var, ff5Var.getInfo(), ff5Var.getLiteral(), ff5Var);
        }
    }

    public class m implements qh9.c<an7> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya an7 an7Var) {
            h03.d(qh9Var, null, an7Var.getLiteral(), an7Var);
        }
    }

    public class n implements qh9.c<rf7> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya rf7 rf7Var) {
            caf cafVar = qh9Var.configuration().spansFactory().get(rf7.class);
            if (cafVar == null) {
                qh9Var.visitChildren(rf7Var);
                return;
            }
            int length = qh9Var.length();
            qh9Var.visitChildren(rf7Var);
            if (length == qh9Var.length()) {
                qh9Var.builder().append((char) 65532);
            }
            eh9 eh9VarConfiguration = qh9Var.configuration();
            boolean z = rf7Var.getParent() instanceof cu8;
            String strProcess = eh9VarConfiguration.imageDestinationProcessor().process(rf7Var.getDestination());
            jjd jjdVarRenderProps = qh9Var.renderProps();
            ui7.a.set(jjdVarRenderProps, strProcess);
            ui7.b.set(jjdVarRenderProps, Boolean.valueOf(z));
            ui7.c.set(jjdVarRenderProps, null);
            qh9Var.setSpans(length, cafVar.getSpans(eh9VarConfiguration, jjdVarRenderProps));
        }
    }

    public class o implements qh9.c<hw8> {
        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya hw8 hw8Var) {
            int length = qh9Var.length();
            qh9Var.visitChildren(hw8Var);
            f41 parent = hw8Var.getParent();
            if (parent instanceof tqb) {
                tqb tqbVar = (tqb) parent;
                int startNumber = tqbVar.getStartNumber();
                i03.a.set(qh9Var.renderProps(), i03.a.ORDERED);
                i03.c.set(qh9Var.renderProps(), Integer.valueOf(startNumber));
                tqbVar.setStartNumber(tqbVar.getStartNumber() + 1);
            } else {
                i03.a.set(qh9Var.renderProps(), i03.a.BULLET);
                i03.b.set(qh9Var.renderProps(), Integer.valueOf(h03.listLevel(hw8Var)));
            }
            qh9Var.setSpansForNodeOptional(hw8Var, length);
            if (qh9Var.hasNext(hw8Var)) {
                qh9Var.ensureNewLine();
            }
        }
    }

    public interface p {
        void onTextAdded(@kya qh9 qh9Var, @kya String str, int i);
    }

    private static void blockQuote(@kya qh9.b bVar) {
        bVar.on(s41.class, new j());
    }

    private static void bulletList(@kya qh9.b bVar) {
        bVar.on(rf1.class, new kwe());
    }

    private static void code(@kya qh9.b bVar) {
        bVar.on(a42.class, new k());
    }

    @kya
    public static h03 create() {
        return new h03();
    }

    @mkh
    public static void d(@kya qh9 qh9Var, @l1b String str, @kya String str2, @kya jxa jxaVar) {
        qh9Var.blockStart(jxaVar);
        int length = qh9Var.length();
        qh9Var.builder().append(rwg.g).append('\n').append(qh9Var.configuration().syntaxHighlight().highlight(str, str2));
        qh9Var.ensureNewLine();
        qh9Var.builder().append(rwg.g);
        i03.g.set(qh9Var.renderProps(), str);
        qh9Var.setSpansForNodeOptional(jxaVar, length);
        qh9Var.blockEnd(jxaVar);
    }

    private static void emphasis(@kya qh9.b bVar) {
        bVar.on(dr4.class, new i());
    }

    @kya
    public static Set<Class<? extends f41>> enabledBlockTypes() {
        return new HashSet(Arrays.asList(s41.class, f67.class, ff5.class, l97.class, p7g.class, iv8.class, an7.class));
    }

    private static void fencedCodeBlock(@kya qh9.b bVar) {
        bVar.on(ff5.class, new l());
    }

    private static void hardLineBreak(@kya qh9.b bVar) {
        bVar.on(g47.class, new d());
    }

    private static void heading(@kya qh9.b bVar) {
        bVar.on(f67.class, new b());
    }

    private static void image(qh9.b bVar) {
        bVar.on(rf7.class, new n());
    }

    private static void indentedCodeBlock(@kya qh9.b bVar) {
        bVar.on(an7.class, new m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInTightList(@kya jwb jwbVar) {
        f41 parent = jwbVar.getParent();
        if (parent == null) {
            return false;
        }
        jxa parent2 = parent.getParent();
        if (parent2 instanceof iv8) {
            return ((iv8) parent2).isTight();
        }
        return false;
    }

    private static void link(@kya qh9.b bVar) {
        bVar.on(cu8.class, new f());
    }

    private static void listItem(@kya qh9.b bVar) {
        bVar.on(hw8.class, new o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int listLevel(@kya jxa jxaVar) {
        int i2 = 0;
        for (jxa parent = jxaVar.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof hw8) {
                i2++;
            }
        }
        return i2;
    }

    private static void orderedList(@kya qh9.b bVar) {
        bVar.on(tqb.class, new kwe());
    }

    private static void paragraph(@kya qh9.b bVar) {
        bVar.on(jwb.class, new e());
    }

    private static void softLineBreak(@kya qh9.b bVar) {
        bVar.on(f8f.class, new c());
    }

    private static void strongEmphasis(@kya qh9.b bVar) {
        bVar.on(vmf.class, new h());
    }

    private void text(@kya qh9.b bVar) {
        bVar.on(y0g.class, new g());
    }

    private static void thematicBreak(@kya qh9.b bVar) {
        bVar.on(p7g.class, new a());
    }

    @kya
    public h03 addOnTextAddedListener(@kya p pVar) {
        this.a.add(pVar);
        return this;
    }

    @Override // defpackage.a3, defpackage.lh9
    public void afterSetText(@kya TextView textView) {
        if (this.b || textView.getMovementMethod() != null) {
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // defpackage.a3, defpackage.lh9
    public void beforeSetText(@kya TextView textView, @kya Spanned spanned) {
        vqb.measure(textView, spanned);
        if (spanned instanceof Spannable) {
            m7g.applyTo((Spannable) spanned, textView);
        }
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configureSpansFactory(@kya nh9.a aVar) {
        g42 g42Var = new g42();
        aVar.setFactory(vmf.class, new ymf()).setFactory(dr4.class, new hr4()).setFactory(s41.class, new v41()).setFactory(a42.class, new j42()).setFactory(ff5.class, g42Var).setFactory(an7.class, g42Var).setFactory(hw8.class, new jw8()).setFactory(f67.class, new j67()).setFactory(cu8.class, new ou8()).setFactory(p7g.class, new s7g());
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configureVisitor(@kya qh9.b bVar) {
        text(bVar);
        strongEmphasis(bVar);
        emphasis(bVar);
        blockQuote(bVar);
        code(bVar);
        fencedCodeBlock(bVar);
        indentedCodeBlock(bVar);
        image(bVar);
        bulletList(bVar);
        orderedList(bVar);
        listItem(bVar);
        thematicBreak(bVar);
        heading(bVar);
        softLineBreak(bVar);
        hardLineBreak(bVar);
        paragraph(bVar);
        link(bVar);
    }

    @kya
    public h03 hasExplicitMovementMethod(boolean z) {
        this.b = z;
        return this;
    }
}
