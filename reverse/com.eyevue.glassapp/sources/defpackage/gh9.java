package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class gh9 extends fh9 {
    public static final String j = "p";
    public final o97 a;
    public final ksg b;
    public final List<x97.b> c = new ArrayList(0);
    public x97.a d = x97.a.c();
    public boolean e;
    public boolean f;

    @mkh
    public static final Set<String> g = Collections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", tqh.r, "bdo", "big", "br", "button", "cite", ax4.e, "dfn", bj7.b, "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", itg.s, "strong", "sub", "sup", "textarea", androidx.appcompat.widget.a.s, itg.n, "var")));
    public static final Set<String> h = Collections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final String k = "li";
    public static final Set<String> i = Collections.unmodifiableSet(new HashSet(Arrays.asList(brb.c, "article", "aside", "blockquote", "canvas", "dd", itg.q, u32.x, "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", k, "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", "video")));

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[beg.i.values().length];
            a = iArr;
            try {
                iArr[beg.i.StartTag.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[beg.i.EndTag.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[beg.i.Character.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public gh9(@kya o97 o97Var, @kya ksg ksgVar) {
        this.a = o97Var;
        this.b = ksgVar;
    }

    public static <T extends Appendable & CharSequence> void c(@kya T t) {
        T t2 = t;
        int length = t2.length();
        if (length <= 0 || '\n' == t2.charAt(length - 1)) {
            return;
        }
        e40.a(t, '\n');
    }

    @kya
    public static gh9 create() {
        return create(o97.create());
    }

    @kya
    public static Map<String, String> e(@kya beg.g gVar) {
        bc0 bc0Var = gVar.j;
        int size = bc0Var.size();
        if (size <= 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(size);
        for (sb0 sb0Var : bc0Var) {
            map.put(sb0Var.getKey().toLowerCase(Locale.US), sb0Var.getValue());
        }
        return Collections.unmodifiableMap(map);
    }

    public static boolean h(@kya String str) {
        return i.contains(str);
    }

    public static <T extends Appendable & CharSequence> boolean i(@kya T t, @kya x97 x97Var) {
        return x97Var.c == t.length();
    }

    public static boolean j(@kya String str) {
        return g.contains(str);
    }

    public static boolean k(@kya String str) {
        return h.contains(str);
    }

    public void a(@kya x97.a aVar, @kya x97.a aVar2) {
        List arrayList = aVar.g;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            aVar.g = arrayList;
        }
        arrayList.add(aVar2);
    }

    public <T extends Appendable & CharSequence> void b(@kya T t, @kya x97 x97Var) {
        String strReplace = this.a.replace(x97Var);
        if (strReplace != null) {
            e40.b(t, strReplace);
        }
    }

    public <T extends Appendable & CharSequence> void d(@kya T t) {
        if (this.f) {
            c(t);
            this.f = false;
        }
    }

    @l1b
    public x97.a f(@kya String str) {
        x97.a aVar = this.d;
        while (aVar != null && !str.equals(aVar.b) && !aVar.isClosed()) {
            aVar = aVar.f;
        }
        return aVar;
    }

    @Override // defpackage.fh9
    public void flushBlockTags(int i2, @kya fh9.a<w97.a> aVar) {
        x97.a aVar2 = this.d;
        while (true) {
            x97.a aVar3 = aVar2.f;
            if (aVar3 == null) {
                break;
            } else {
                aVar2 = aVar3;
            }
        }
        if (i2 > -1) {
            aVar2.a(i2);
        }
        List<w97.a> listChildren = aVar2.children();
        if (listChildren.size() > 0) {
            aVar.apply(listChildren);
        } else {
            aVar.apply(Collections.emptyList());
        }
        this.d = x97.a.c();
    }

    @Override // defpackage.fh9
    public void flushInlineTags(int i2, @kya fh9.a<w97.b> aVar) {
        if (this.c.size() <= 0) {
            aVar.apply(Collections.emptyList());
            return;
        }
        if (i2 > -1) {
            Iterator<x97.b> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().a(i2);
            }
        }
        aVar.apply(Collections.unmodifiableList(this.c));
        this.c.clear();
    }

    @l1b
    public x97.b g(@kya String str) {
        int size = this.c.size();
        while (true) {
            size--;
            if (size <= -1) {
                return null;
            }
            x97.b bVar = this.c.get(size);
            if (str.equals(bVar.b) && bVar.e < 0) {
                return bVar;
            }
        }
    }

    public <T extends Appendable & CharSequence> void l(@kya T t, @kya beg.f fVar) {
        String str = fVar.c;
        x97.a aVarF = f(str);
        if (aVarF != null) {
            if ("pre".equals(str)) {
                this.e = false;
            }
            if (i(t, aVarF)) {
                b(t, aVarF);
            }
            aVarF.a(t.length());
            if (!aVarF.isEmpty()) {
                this.f = h(aVarF.b);
            }
            if ("p".equals(str)) {
                e40.a(t, '\n');
            }
            this.d = aVarF.f;
        }
    }

    public <T extends Appendable & CharSequence> void m(@kya T t, @kya beg.g gVar) {
        String str = gVar.c;
        if ("p".equals(this.d.b)) {
            this.d.a(t.length());
            e40.a(t, '\n');
            this.d = this.d.f;
        } else if (k.equals(str) && k.equals(this.d.b)) {
            this.d.a(t.length());
            this.d = this.d.f;
        }
        if (h(str)) {
            this.e = "pre".equals(str);
            c(t);
        } else {
            d(t);
        }
        T t2 = t;
        x97.a aVarB = x97.a.b(str, t2.length(), e(gVar), this.d);
        boolean z = k(str) || gVar.i;
        if (z) {
            String strReplace = this.a.replace(aVarB);
            if (strReplace != null && strReplace.length() > 0) {
                e40.b(t, strReplace);
            }
            aVarB.a(t2.length());
        }
        a(aVarB.f, aVarB);
        if (z) {
            return;
        }
        this.d = aVarB;
    }

    public <T extends Appendable & CharSequence> void n(@kya T t, @kya beg.b bVar) {
        if (this.e) {
            e40.b(t, bVar.getData());
        } else {
            d(t);
            this.b.a(t, bVar.getData());
        }
    }

    public <T extends Appendable & CharSequence> void o(@kya T t, @kya beg.f fVar) {
        x97.b bVarG = g(fVar.c);
        if (bVarG != null) {
            if (i(t, bVarG)) {
                b(t, bVarG);
            }
            bVarG.a(t.length());
        }
    }

    public <T extends Appendable & CharSequence> void p(@kya T t, @kya beg.g gVar) {
        String str = gVar.c;
        T t2 = t;
        x97.b bVar = new x97.b(str, t2.length(), e(gVar));
        d(t);
        if (k(str) || gVar.i) {
            String strReplace = this.a.replace(bVar);
            if (strReplace != null && strReplace.length() > 0) {
                e40.b(t, strReplace);
            }
            bVar.a(t2.length());
        }
        this.c.add(bVar);
    }

    @Override // defpackage.fh9
    public <T extends Appendable & CharSequence> void processFragment(@kya T t, @kya String str) {
        heg hegVar = new heg(new gu1(str), s0c.noTracking());
        while (true) {
            beg begVar = hegVar.read();
            beg.i iVar = begVar.a;
            if (beg.i.EOF == iVar) {
                return;
            }
            int i2 = a.a[iVar.ordinal()];
            if (i2 == 1) {
                beg.g gVar = (beg.g) begVar;
                if (j(gVar.c)) {
                    p(t, gVar);
                } else {
                    m(t, gVar);
                }
            } else if (i2 == 2) {
                beg.f fVar = (beg.f) begVar;
                if (j(fVar.c)) {
                    o(t, fVar);
                } else {
                    l(t, fVar);
                }
            } else if (i2 == 3) {
                n(t, (beg.b) begVar);
            }
            begVar.reset();
        }
    }

    @Override // defpackage.fh9
    public void reset() {
        this.c.clear();
        this.d = x97.a.c();
    }

    @kya
    public static gh9 create(@kya o97 o97Var) {
        return new gh9(o97Var, ksg.b());
    }
}
