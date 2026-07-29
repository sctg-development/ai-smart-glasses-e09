package defpackage;

import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes7.dex */
public class gz extends jvd {
    public static final String c = "Custom runner class %s should have a public constructor with signature %s(Class testClass)";
    public final jvd b;

    public gz(jvd jvdVar) {
        this.b = jvdVar;
    }

    private Class<?> getEnclosingClassForNonStaticMemberClass(Class<?> cls) {
        if (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return null;
        }
        return cls.getEnclosingClass();
    }

    public ivd buildRunner(Class<? extends ivd> cls, Class<?> cls2) throws Exception {
        try {
            try {
                return cls.getConstructor(Class.class).newInstance(cls2);
            } catch (NoSuchMethodException unused) {
                String simpleName = cls.getSimpleName();
                throw new wo7(String.format(c, simpleName, simpleName));
            }
        } catch (NoSuchMethodException unused2) {
            return cls.getConstructor(Class.class, jvd.class).newInstance(cls2, this.b);
        }
    }

    @Override // defpackage.jvd
    public ivd runnerForClass(Class<?> cls) throws Exception {
        Class<?> enclosingClassForNonStaticMemberClass = cls;
        while (enclosingClassForNonStaticMemberClass != null) {
            avd avdVar = (avd) enclosingClassForNonStaticMemberClass.getAnnotation(avd.class);
            if (avdVar != null) {
                return buildRunner(avdVar.value(), cls);
            }
            enclosingClassForNonStaticMemberClass = getEnclosingClassForNonStaticMemberClass(enclosingClassForNonStaticMemberClass);
        }
        return null;
    }
}
