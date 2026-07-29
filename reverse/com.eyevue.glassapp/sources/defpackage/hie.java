package defpackage;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class hie {
    public static final hie d = new hie();
    public final se7<r3b> a;
    public String b = p48.c;
    public byc c;

    public hie() {
        se7<r3b> se7Var = new se7<>(1024);
        this.a = se7Var;
        se7Var.put(Boolean.class, b91.a);
        ofa ofaVar = ofa.a;
        se7Var.put(Character.class, ofaVar);
        se7Var.put(Byte.class, hv7.a);
        se7Var.put(Short.class, hv7.a);
        se7Var.put(Integer.class, hv7.a);
        se7Var.put(Long.class, hv7.a);
        b2b b2bVar = b2b.b;
        se7Var.put(Float.class, b2bVar);
        se7Var.put(Double.class, b2bVar);
        se7Var.put(Number.class, b2bVar);
        mz0 mz0Var = mz0.a;
        se7Var.put(BigDecimal.class, mz0Var);
        se7Var.put(BigInteger.class, mz0Var);
        se7Var.put(String.class, xjf.a);
        se7Var.put(Object[].class, q50.a);
        se7Var.put(Class.class, ofaVar);
        se7Var.put(SimpleDateFormat.class, ofaVar);
        se7Var.put(Locale.class, ofaVar);
        se7Var.put(Currency.class, ofaVar);
        se7Var.put(TimeZone.class, ofaVar);
        se7Var.put(UUID.class, ofaVar);
        se7Var.put(URI.class, ofaVar);
        se7Var.put(URL.class, ofaVar);
        se7Var.put(Pattern.class, ofaVar);
        se7Var.put(Charset.class, ofaVar);
    }

    public static final hie getGlobalInstance() {
        return d;
    }

    public r3b get(Class<?> cls) {
        Class<? super Object> superclass;
        boolean z = true;
        r3b r3bVar = this.a.get(cls);
        if (r3bVar != null) {
            return r3bVar;
        }
        if (Map.class.isAssignableFrom(cls)) {
            this.a.put(cls, new dg9());
        } else if (List.class.isAssignableFrom(cls)) {
            this.a.put(cls, new tw8());
        } else if (Collection.class.isAssignableFrom(cls)) {
            this.a.put(cls, b82.a);
        } else if (Date.class.isAssignableFrom(cls)) {
            this.a.put(cls, sh3.a);
        } else if (r48.class.isAssignableFrom(cls) || y48.class.isAssignableFrom(cls) || a58.class.isAssignableFrom(cls)) {
            this.a.put(cls, ofa.a);
        } else if (cls.isEnum() || !((superclass = cls.getSuperclass()) == null || superclass == Object.class || !superclass.isEnum())) {
            this.a.put(cls, new bw4());
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            this.a.put(cls, new b70(componentType, get(componentType)));
        } else if (Throwable.class.isAssignableFrom(cls)) {
            z58 z58Var = new z58(cls, this.c);
            z58Var.c |= cje.WriteClassName.a;
            this.a.put(cls, z58Var);
        } else if (TimeZone.class.isAssignableFrom(cls) || Charset.class.isAssignableFrom(cls) || Enumeration.class.isAssignableFrom(cls)) {
            this.a.put(cls, ofa.a);
        } else if (Calendar.class.isAssignableFrom(cls)) {
            this.a.put(cls, sh3.a);
        } else {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            boolean z2 = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                Class<?> cls2 = interfaces[i];
                if (cls2.getName().equals("net.sf.cglib.proxy.Factory") || cls2.getName().equals("org.springframework.cglib.proxy.Factory")) {
                    break;
                }
                if (cls2.getName().equals("javassist.util.proxy.ProxyObject")) {
                    z2 = true;
                    z = false;
                    break;
                }
                i++;
            }
            if (z || z2) {
                r3b r3bVar2 = get(cls.getSuperclass());
                this.a.put(cls, r3bVar2);
                return r3bVar2;
            }
            this.a.put(cls, new z58(cls, this.c));
        }
        return this.a.get(cls);
    }

    public String getTypeKey() {
        return this.b;
    }

    public boolean put(Type type, r3b r3bVar) {
        return this.a.put(type, r3bVar);
    }

    public r3b registerIfNotExists(Class<?> cls) {
        return registerIfNotExists(cls, cls.getModifiers(), false, true, true, true);
    }

    public void setTypeKey(String str) {
        this.b = str;
    }

    public r3b registerIfNotExists(Class<?> cls, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        r3b r3bVar = this.a.get(cls);
        if (r3bVar != null) {
            return r3bVar;
        }
        z58 z58Var = new z58(cls, i, null, z, z2, z3, z4, this.c);
        this.a.put(cls, z58Var);
        return z58Var;
    }
}
