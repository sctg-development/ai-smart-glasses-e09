package defpackage;

import android.text.Spanned;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class mvf {
    public final List<d> a;

    public enum a {
        LEFT,
        CENTER,
        RIGHT
    }

    public static class b {
        public final a a;
        public final Spanned b;

        public b(@kya a aVar, @kya Spanned spanned) {
            this.a = aVar;
            this.b = spanned;
        }

        @kya
        public a alignment() {
            return this.a;
        }

        @kya
        public Spanned content() {
            return this.b;
        }

        public String toString() {
            return "Column{alignment=" + this.a + ", content=" + ((Object) this.b) + '}';
        }
    }

    public static class c extends r5 {
        public final ch9 a;
        public List<d> b;
        public List<b> c;
        public boolean d;

        public c(@kya ch9 ch9Var) {
            this.a = ch9Var;
        }

        @kya
        private static a alignment(@kya rvf.a aVar) {
            if (rvf.a.RIGHT == aVar) {
                return a.RIGHT;
            }
            return rvf.a.CENTER == aVar ? a.CENTER : a.LEFT;
        }

        @l1b
        public List<d> rows() {
            return this.b;
        }

        @Override // defpackage.r5, defpackage.pkh
        public void visit(rc3 rc3Var) {
            if (rc3Var instanceof rvf) {
                rvf rvfVar = (rvf) rc3Var;
                if (this.c == null) {
                    this.c = new ArrayList(2);
                }
                this.c.add(new b(alignment(rvfVar.getAlignment()), this.a.render(rvfVar)));
                this.d = rvfVar.isHeader();
                return;
            }
            if (!(rc3Var instanceof ewf) && !(rc3Var instanceof kwf)) {
                visitChildren(rc3Var);
                return;
            }
            visitChildren(rc3Var);
            List<b> list = this.c;
            if (list != null && list.size() > 0) {
                if (this.b == null) {
                    this.b = new ArrayList(2);
                }
                this.b.add(new d(this.d, this.c));
            }
            this.c = null;
            this.d = false;
        }
    }

    public static class d {
        public final boolean a;
        public final List<b> b;

        public d(boolean z, @kya List<b> list) {
            this.a = z;
            this.b = list;
        }

        @kya
        public List<b> columns() {
            return this.b;
        }

        public boolean header() {
            return this.a;
        }

        public String toString() {
            return "Row{isHeader=" + this.a + ", columns=" + this.b + '}';
        }
    }

    public mvf(@kya List<d> list) {
        this.a = list;
    }

    @l1b
    public static mvf parse(@kya ch9 ch9Var, @kya ovf ovfVar) {
        c cVar = new c(ch9Var);
        ovfVar.accept(cVar);
        List<d> listRows = cVar.rows();
        if (listRows == null) {
            return null;
        }
        return new mvf(listRows);
    }

    @kya
    public List<d> rows() {
        return this.a;
    }

    public String toString() {
        return "Table{rows=" + this.a + '}';
    }
}
