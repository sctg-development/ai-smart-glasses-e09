package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
@vug(applicableTo = Number.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface sya {

    public static class a implements yug<sya> {
        @Override // defpackage.yug
        public grh forConstantValue(sya syaVar, Object obj) {
            if (!(obj instanceof Number)) {
                return grh.NEVER;
            }
            Number number = (Number) obj;
            return (!(number instanceof Long) ? !(!(number instanceof Double) ? !(!(number instanceof Float) ? number.intValue() < 0 : number.floatValue() < 0.0f) : number.doubleValue() < 0.0d) : number.longValue() < 0) ? grh.ALWAYS : grh.NEVER;
        }
    }

    grh when() default grh.ALWAYS;
}
