package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
@vug
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface tya {

    public static class a implements yug<tya> {
        @Override // defpackage.yug
        public grh forConstantValue(tya tyaVar, Object obj) {
            return obj == null ? grh.NEVER : grh.ALWAYS;
        }
    }

    grh when() default grh.ALWAYS;
}
