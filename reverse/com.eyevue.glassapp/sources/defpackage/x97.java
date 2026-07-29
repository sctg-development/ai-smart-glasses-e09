package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class x97 implements w97 {
    public final String b;
    public final int c;
    public final Map<String, String> d;
    public int e = -1;

    public static class a extends x97 implements w97.a {
        public final a f;
        public List<a> g;

        public a(@kya String str, int i, @kya Map<String, String> map, @l1b a aVar) {
            super(str, i, map);
            this.f = aVar;
        }

        @kya
        public static a b(@kya String str, int i, @kya Map<String, String> map, @l1b a aVar) {
            return new a(str, i, map, aVar);
        }

        @kya
        public static a c() {
            return new a("", 0, Collections.emptyMap(), null);
        }

        @Override // defpackage.x97
        public void a(int i) {
            if (isClosed()) {
                return;
            }
            this.e = i;
            List<a> list = this.g;
            if (list != null) {
                Iterator<a> it = list.iterator();
                while (it.hasNext()) {
                    it.next().a(i);
                }
            }
        }

        @Override // defpackage.x97, defpackage.w97
        @kya
        public Map<String, String> attributes() {
            return this.d;
        }

        @Override // w97.a
        @kya
        public List<w97.a> children() {
            List<a> list = this.g;
            return list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        }

        @Override // defpackage.w97
        @kya
        public w97.a getAsBlock() {
            return this;
        }

        @Override // defpackage.w97
        @kya
        public w97.b getAsInline() {
            throw new ClassCastException("Cannot cast Block instance to Inline");
        }

        @Override // defpackage.w97
        public boolean isBlock() {
            return true;
        }

        @Override // defpackage.w97
        public boolean isInline() {
            return false;
        }

        @Override // w97.a
        public boolean isRoot() {
            return this.f == null;
        }

        @Override // w97.a
        @l1b
        public w97.a parent() {
            return this.f;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("BlockImpl{name='");
            sb.append(this.b);
            sb.append('\'');
            sb.append(", start=");
            sb.append(this.c);
            sb.append(", end=");
            sb.append(this.e);
            sb.append(", attributes=");
            sb.append(this.d);
            sb.append(", parent=");
            a aVar = this.f;
            sb.append(aVar != null ? aVar.b : null);
            sb.append(", children=");
            sb.append(this.g);
            sb.append('}');
            return sb.toString();
        }
    }

    public static class b extends x97 implements w97.b {
        public b(@kya String str, int i, @kya Map<String, String> map) {
            super(str, i, map);
        }

        @Override // defpackage.x97
        public void a(int i) {
            if (isClosed()) {
                return;
            }
            this.e = i;
        }

        @Override // defpackage.w97
        @kya
        public w97.a getAsBlock() {
            throw new ClassCastException("Cannot cast Inline instance to Block");
        }

        @Override // defpackage.w97
        @kya
        public w97.b getAsInline() {
            return this;
        }

        @Override // defpackage.w97
        public boolean isBlock() {
            return false;
        }

        @Override // defpackage.w97
        public boolean isInline() {
            return true;
        }

        public String toString() {
            return "InlineImpl{name='" + this.b + "', start=" + this.c + ", end=" + this.e + ", attributes=" + this.d + '}';
        }
    }

    public x97(@kya String str, int i, @kya Map<String, String> map) {
        this.b = str;
        this.c = i;
        this.d = map;
    }

    public abstract void a(int i);

    @Override // defpackage.w97
    @kya
    public Map<String, String> attributes() {
        return this.d;
    }

    @Override // defpackage.w97
    public int end() {
        return this.e;
    }

    @Override // defpackage.w97
    public boolean isClosed() {
        return this.e > -1;
    }

    @Override // defpackage.w97
    public boolean isEmpty() {
        return this.c == this.e;
    }

    @Override // defpackage.w97
    @kya
    public String name() {
        return this.b;
    }

    @Override // defpackage.w97
    public int start() {
        return this.c;
    }
}
