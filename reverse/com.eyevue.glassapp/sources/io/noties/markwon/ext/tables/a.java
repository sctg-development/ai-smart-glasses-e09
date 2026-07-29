package io.noties.markwon.ext.tables;

import android.content.Context;
import android.text.Spanned;
import android.widget.TextView;
import defpackage.a3;
import defpackage.ewf;
import defpackage.jaf;
import defpackage.jxa;
import defpackage.kwf;
import defpackage.kya;
import defpackage.lwf;
import defpackage.ovf;
import defpackage.qh9;
import defpackage.qvf;
import defpackage.qwf;
import defpackage.rvf;
import defpackage.rwg;
import defpackage.x0c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a extends a3 {
    public final d a;
    public final b b;

    /* JADX INFO: renamed from: io.noties.markwon.ext.tables.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0425a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[rvf.a.values().length];
            a = iArr;
            try {
                iArr[rvf.a.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[rvf.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class b {
        public final io.noties.markwon.ext.tables.d a;
        public List<io.noties.markwon.ext.tables.b.e> b;
        public boolean c;
        public int d;

        /* JADX INFO: renamed from: io.noties.markwon.ext.tables.a$b$a, reason: collision with other inner class name */
        public class C0426a implements qh9.c<rvf> {
            public C0426a() {
            }

            @Override // qh9.c
            public void visit(@kya qh9 qh9Var, @kya rvf rvfVar) {
                int length = qh9Var.length();
                qh9Var.visitChildren(rvfVar);
                if (b.this.b == null) {
                    b.this.b = new ArrayList(2);
                }
                b.this.b.add(new io.noties.markwon.ext.tables.b.e(b.tableCellAlignment(rvfVar.getAlignment()), qh9Var.builder().removeFromEnd(length)));
                b.this.c = rvfVar.isHeader();
            }
        }

        /* JADX INFO: renamed from: io.noties.markwon.ext.tables.a$b$b, reason: collision with other inner class name */
        public class C0427b implements qh9.c<ewf> {
            public C0427b() {
            }

            @Override // qh9.c
            public void visit(@kya qh9 qh9Var, @kya ewf ewfVar) {
                b.this.visitRow(qh9Var, ewfVar);
            }
        }

        public class c implements qh9.c<kwf> {
            public c() {
            }

            @Override // qh9.c
            public void visit(@kya qh9 qh9Var, @kya kwf kwfVar) {
                b.this.visitRow(qh9Var, kwfVar);
            }
        }

        public class d implements qh9.c<qvf> {
            public d() {
            }

            @Override // qh9.c
            public void visit(@kya qh9 qh9Var, @kya qvf qvfVar) {
                qh9Var.visitChildren(qvfVar);
                b.this.d = 0;
            }
        }

        public class e implements qh9.c<ovf> {
            public e() {
            }

            @Override // qh9.c
            public void visit(@kya qh9 qh9Var, @kya ovf ovfVar) {
                qh9Var.blockStart(ovfVar);
                int length = qh9Var.length();
                qh9Var.visitChildren(ovfVar);
                qh9Var.setSpans(length, new lwf());
                qh9Var.blockEnd(ovfVar);
            }
        }

        public b(@kya io.noties.markwon.ext.tables.d dVar) {
            this.a = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int tableCellAlignment(rvf.a aVar) {
            if (aVar == null) {
                return 0;
            }
            int i = C0425a.a[aVar.ordinal()];
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    return 0;
                }
            }
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void visitRow(@kya qh9 qh9Var, @kya jxa jxaVar) {
            int length = qh9Var.length();
            qh9Var.visitChildren(jxaVar);
            if (this.b != null) {
                jaf jafVarBuilder = qh9Var.builder();
                int length2 = jafVarBuilder.length();
                boolean z = length2 > 0 && '\n' != jafVarBuilder.charAt(length2 - 1);
                if (z) {
                    qh9Var.forceNewLine();
                }
                jafVarBuilder.append(rwg.g);
                io.noties.markwon.ext.tables.b bVar = new io.noties.markwon.ext.tables.b(this.a, this.b, this.c, this.d % 2 == 1);
                this.d = this.c ? 0 : this.d + 1;
                if (z) {
                    length++;
                }
                qh9Var.setSpans(length, bVar);
                this.b = null;
            }
        }

        public void g() {
            this.b = null;
            this.c = false;
            this.d = 0;
        }

        public void h(@kya qh9.b bVar) {
            bVar.on(ovf.class, new e()).on(qvf.class, new d()).on(kwf.class, new c()).on(ewf.class, new C0427b()).on(rvf.class, new C0426a());
        }
    }

    public interface c {
        void configureTheme(@kya d.a aVar);
    }

    public a(@kya d dVar) {
        this.a = dVar;
        this.b = new b(dVar);
    }

    @kya
    public static a create(@kya Context context) {
        return new a(d.create(context));
    }

    @Override // defpackage.a3, defpackage.lh9
    public void afterSetText(@kya TextView textView) {
        io.noties.markwon.ext.tables.c.a(textView);
    }

    @Override // defpackage.a3, defpackage.lh9
    public void beforeRender(@kya jxa jxaVar) {
        this.b.g();
    }

    @Override // defpackage.a3, defpackage.lh9
    public void beforeSetText(@kya TextView textView, @kya Spanned spanned) {
        io.noties.markwon.ext.tables.c.b(textView);
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configureParser(@kya x0c.a aVar) {
        aVar.extensions(Collections.singleton(qwf.create()));
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configureVisitor(@kya qh9.b bVar) {
        this.b.h(bVar);
    }

    @kya
    public d theme() {
        return this.a;
    }

    @kya
    public static a create(@kya d dVar) {
        return new a(dVar);
    }

    @kya
    public static a create(@kya c cVar) {
        d.a aVar = new d.a();
        cVar.configureTheme(aVar);
        return new a(aVar.build());
    }
}
