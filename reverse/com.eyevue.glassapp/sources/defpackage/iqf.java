package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class iqf extends l0c<ivd> {
    public final List<ivd> f;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        Class<?>[] value();
    }

    public iqf(Class<?> cls, jvd jvdVar) throws wo7 {
        this(jvdVar, cls, getAnnotatedClasses(cls));
    }

    public static ivd emptySuite() {
        try {
            return new iqf((Class<?>) null, (Class<?>[]) new Class[0]);
        } catch (wo7 unused) {
            throw new RuntimeException("This shouldn't be possible");
        }
    }

    private static Class<?>[] getAnnotatedClasses(Class<?> cls) throws wo7 {
        a aVar = (a) cls.getAnnotation(a.class);
        if (aVar != null) {
            return aVar.value();
        }
        throw new wo7(String.format("class '%s' must have a SuiteClasses annotation", cls.getName()));
    }

    @Override // defpackage.l0c
    public List<ivd> h() {
        return this.f;
    }

    @Override // defpackage.l0c
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public j04 g(ivd ivdVar) {
        return ivdVar.getDescription();
    }

    @Override // defpackage.l0c
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void l(ivd ivdVar, rud rudVar) {
        ivdVar.run(rudVar);
    }

    public iqf(jvd jvdVar, Class<?>[] clsArr) throws wo7 {
        this((Class<?>) null, jvdVar.runners((Class<?>) null, clsArr));
    }

    public iqf(Class<?> cls, Class<?>[] clsArr) throws wo7 {
        this(new ym(true), cls, clsArr);
    }

    public iqf(jvd jvdVar, Class<?> cls, Class<?>[] clsArr) throws wo7 {
        this(cls, jvdVar.runners(cls, clsArr));
    }

    public iqf(Class<?> cls, List<ivd> list) throws wo7 {
        super(cls);
        this.f = Collections.unmodifiableList(list);
    }
}
