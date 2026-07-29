package defpackage;

import androidx.lifecycle.x;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nEnums.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,148:1\n13474#2,2:149\n13409#2,2:151\n13476#2:153\n13409#2,2:154\n13474#2,2:156\n13409#2,2:158\n13476#2:160\n*S KotlinDebug\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumsKt\n*L\n68#1:149,2\n71#1:151,2\n68#1:153\n88#1:154,2\n91#1:156,2\n94#1:158,2\n91#1:160\n*E\n"})
public final class jw4 {
    @dza
    @o1d
    public static final <T extends Enum<T>> tc8<T> createAnnotatedEnumSerializer(@dza String str, @dza T[] tArr, @dza String[] strArr, @dza Annotation[][] annotationArr, @k1b Annotation[] annotationArr2) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(tArr, x.g);
        t08.checkNotNullParameter(strArr, "names");
        t08.checkNotNullParameter(annotationArr, "entryAnnotations");
        ov4 ov4Var = new ov4(str, tArr.length);
        if (annotationArr2 != null) {
            for (Annotation annotation : annotationArr2) {
                ov4Var.pushClassAnnotation(annotation);
            }
        }
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            T t = tArr[i];
            int i3 = i2 + 1;
            String strName = (String) a80.getOrNull(strArr, i2);
            if (strName == null) {
                strName = t.name();
            }
            ojc.addElement$default(ov4Var, strName, false, 2, null);
            Annotation[] annotationArr3 = (Annotation[]) a80.getOrNull(annotationArr, i2);
            if (annotationArr3 != null) {
                for (Annotation annotation2 : annotationArr3) {
                    ov4Var.pushAnnotation(annotation2);
                }
            }
            i++;
            i2 = i3;
        }
        return new aw4(str, tArr, ov4Var);
    }

    @dza
    @o1d
    public static final <T extends Enum<T>> tc8<T> createMarkedEnumSerializer(@dza String str, @dza T[] tArr, @dza String[] strArr, @dza Annotation[][] annotationArr) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(tArr, x.g);
        t08.checkNotNullParameter(strArr, "names");
        t08.checkNotNullParameter(annotationArr, "annotations");
        ov4 ov4Var = new ov4(str, tArr.length);
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            T t = tArr[i];
            int i3 = i2 + 1;
            String strName = (String) a80.getOrNull(strArr, i2);
            if (strName == null) {
                strName = t.name();
            }
            ojc.addElement$default(ov4Var, strName, false, 2, null);
            Annotation[] annotationArr2 = (Annotation[]) a80.getOrNull(annotationArr, i2);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    ov4Var.pushAnnotation(annotation);
                }
            }
            i++;
            i2 = i3;
        }
        return new aw4(str, tArr, ov4Var);
    }

    @dza
    @o1d
    public static final <T extends Enum<T>> tc8<T> createSimpleEnumSerializer(@dza String str, @dza T[] tArr) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(tArr, x.g);
        return new aw4(str, tArr);
    }
}
