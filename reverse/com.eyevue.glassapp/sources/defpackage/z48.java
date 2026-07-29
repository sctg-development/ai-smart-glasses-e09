package defpackage;

import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public class z48 {
    public final hie a;
    public final kie b;
    public List<jv0> c;
    public List<oi> d;
    public List<vxc> e;
    public List<mah> f;
    public List<xra> g;
    public List<dyc> h;
    public int i;
    public String j;
    public DateFormat k;
    public IdentityHashMap<Object, ghe> l;
    public ghe m;
    public TimeZone n;
    public Locale o;

    public z48() {
        this(new kie(null, p48.f, cje.n1), hie.d);
    }

    public static Object processValue(z48 z48Var, Object obj, Object obj2, Object obj3) {
        List<mah> list = z48Var.f;
        if (list != null) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = p48.toJSONString(obj2);
            }
            Iterator<mah> it = list.iterator();
            while (it.hasNext()) {
                obj3 = it.next().process(obj, (String) obj2, obj3);
            }
        }
        return obj3;
    }

    public static final void write(Writer writer, Object obj) {
        kie kieVar = new kie(null, p48.f, cje.n1);
        try {
            try {
                new z48(kieVar, hie.d).write(obj);
                kieVar.writeTo(writer);
                kieVar.close();
            } catch (IOException e) {
                throw new t48(e.getMessage(), e);
            }
        } catch (Throwable th) {
            kieVar.close();
            throw th;
        }
    }

    public final void a(char c, String str, Object obj) {
        if (c != 0) {
            this.b.write(c);
        }
        this.b.writeFieldName(str, true);
        write(obj);
    }

    public boolean apply(Object obj, Object obj2, Object obj3) {
        List<vxc> list = this.e;
        if (list == null) {
            return true;
        }
        if (obj2 != null && !(obj2 instanceof String)) {
            obj2 = p48.toJSONString(obj2);
        }
        Iterator<vxc> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().apply(obj, (String) obj2, obj3)) {
                return false;
            }
        }
        return true;
    }

    public boolean applyName(Object obj, Object obj2) {
        List<dyc> list = this.h;
        if (list == null) {
            return true;
        }
        for (dyc dycVar : list) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = p48.toJSONString(obj2);
            }
            if (!dycVar.apply(this, obj, (String) obj2)) {
                return false;
            }
        }
        return true;
    }

    public void close() {
        this.b.close();
    }

    public void config(cje cjeVar, boolean z) {
        this.b.config(cjeVar, z);
    }

    public void decrementIdent() {
        this.i--;
    }

    public List<oi> getAfterFilters() {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        return this.d;
    }

    public List<jv0> getBeforeFilters() {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        return this.c;
    }

    public ghe getContext() {
        return this.m;
    }

    public DateFormat getDateFormat() {
        if (this.k == null && this.j != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.j, this.o);
            this.k = simpleDateFormat;
            simpleDateFormat.setTimeZone(this.n);
        }
        return this.k;
    }

    public String getDateFormatPattern() {
        DateFormat dateFormat = this.k;
        return dateFormat instanceof SimpleDateFormat ? ((SimpleDateFormat) dateFormat).toPattern() : this.j;
    }

    public List<xra> getNameFilters() {
        if (this.g == null) {
            this.g = new ArrayList();
        }
        return this.g;
    }

    public List<vxc> getPropertyFilters() {
        if (this.e == null) {
            this.e = new ArrayList();
        }
        return this.e;
    }

    public List<dyc> getPropertyPreFilters() {
        if (this.h == null) {
            this.h = new ArrayList();
        }
        return this.h;
    }

    public List<mah> getValueFilters() {
        if (this.f == null) {
            this.f = new ArrayList();
        }
        return this.f;
    }

    public kie getWriter() {
        return this.b;
    }

    public void incrementIndent() {
        this.i++;
    }

    public void println() {
        this.b.write(10);
        for (int i = 0; i < this.i; i++) {
            this.b.write(9);
        }
    }

    public Object processKey(Object obj, Object obj2, Object obj3) {
        List<xra> list = this.g;
        if (list != null) {
            if (obj2 != null && !(obj2 instanceof String)) {
                obj2 = p48.toJSONString(obj2);
            }
            Iterator<xra> it = list.iterator();
            while (it.hasNext()) {
                obj2 = it.next().process(obj, (String) obj2, obj3);
            }
        }
        return obj2;
    }

    public void setContext(ghe gheVar, Object obj, Object obj2, int i) {
        if ((this.b.c & cje.DisableCircularReferenceDetect.a) == 0) {
            this.m = new ghe(gheVar, obj, obj2, i);
            if (this.l == null) {
                this.l = new IdentityHashMap<>();
            }
            this.l.put(obj, this.m);
        }
    }

    public void setDateFormat(DateFormat dateFormat) {
        this.k = dateFormat;
        if (this.j != null) {
            this.j = null;
        }
    }

    public String toString() {
        return this.b.toString();
    }

    public void writeReference(Object obj) {
        ghe gheVar = this.m;
        if (obj == gheVar.b) {
            this.b.write("{\"$ref\":\"@\"}");
            return;
        }
        ghe gheVar2 = gheVar.a;
        if (gheVar2 != null && obj == gheVar2.b) {
            this.b.write("{\"$ref\":\"..\"}");
            return;
        }
        while (true) {
            ghe gheVar3 = gheVar.a;
            if (gheVar3 == null) {
                break;
            } else {
                gheVar = gheVar3;
            }
        }
        if (obj == gheVar.b) {
            this.b.write("{\"$ref\":\"$\"}");
            return;
        }
        String string = this.l.get(obj).toString();
        this.b.write("{\"$ref\":\"");
        this.b.write(string);
        this.b.write("\"}");
    }

    public final void writeWithFieldName(Object obj, Object obj2) {
        writeWithFieldName(obj, obj2, null, 0);
    }

    public final void writeWithFormat(Object obj, String str) {
        if (!(obj instanceof Date)) {
            write(obj);
            return;
        }
        DateFormat dateFormat = getDateFormat();
        if (dateFormat == null) {
            dateFormat = new SimpleDateFormat(str, this.o);
            dateFormat.setTimeZone(this.n);
        }
        this.b.writeString(dateFormat.format((Date) obj));
    }

    public z48(kie kieVar) {
        this(kieVar, hie.d);
    }

    public final void writeWithFieldName(Object obj, Object obj2, Type type, int i) {
        try {
            if (obj == null) {
                this.b.writeNull();
            } else {
                this.a.get(obj.getClass()).write(this, obj, obj2, type);
            }
        } catch (IOException e) {
            throw new t48(e.getMessage(), e);
        }
    }

    public z48(hie hieVar) {
        this(new kie(null, p48.f, cje.n1), hieVar);
    }

    public z48(kie kieVar, hie hieVar) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = 0;
        this.l = null;
        this.n = p48.a;
        this.o = p48.b;
        this.b = kieVar;
        this.a = hieVar;
        this.n = p48.a;
    }

    public void setDateFormat(String str) {
        this.j = str;
        if (this.k != null) {
            this.k = null;
        }
    }

    public static final void write(kie kieVar, Object obj) {
        new z48(kieVar, hie.d).write(obj);
    }

    public final void write(Object obj) {
        if (obj == null) {
            this.b.writeNull();
            return;
        }
        try {
            this.a.get(obj.getClass()).write(this, obj, null, null);
        } catch (IOException e) {
            throw new t48(e.getMessage(), e);
        }
    }

    public final void write(String str) {
        if (str == null) {
            kie kieVar = this.b;
            if ((kieVar.c & cje.WriteNullStringAsEmpty.a) != 0) {
                kieVar.writeString("");
                return;
            } else {
                kieVar.writeNull();
                return;
            }
        }
        kie kieVar2 = this.b;
        if ((kieVar2.c & cje.UseSingleQuotes.a) != 0) {
            kieVar2.d(str);
        } else {
            kieVar2.c(str, (char) 0, true);
        }
    }
}
