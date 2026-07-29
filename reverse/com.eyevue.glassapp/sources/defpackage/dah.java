package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes7.dex */
public class dah extends Exception {
    public dah(dk6<?> dk6Var, Class<? extends Annotation> cls, String str) {
        super(String.format("The @%s '%s' %s", cls.getSimpleName(), dk6Var.getName(), str));
    }
}
