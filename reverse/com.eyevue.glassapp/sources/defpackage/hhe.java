package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface hhe {

    public static final class a {
        @dza
        public static List<Annotation> getAnnotations(@dza hhe hheVar) {
            return t82.emptyList();
        }

        @j65
        public static /* synthetic */ void getAnnotations$annotations() {
        }

        @j65
        public static /* synthetic */ void getElementsCount$annotations() {
        }

        @j65
        public static /* synthetic */ void getKind$annotations() {
        }

        @j65
        public static /* synthetic */ void getSerialName$annotations() {
        }

        public static boolean isInline(@dza hhe hheVar) {
            return false;
        }

        public static boolean isNullable(@dza hhe hheVar) {
            return false;
        }

        @j65
        public static /* synthetic */ void isNullable$annotations() {
        }
    }

    @dza
    List<Annotation> getAnnotations();

    @j65
    @dza
    List<Annotation> getElementAnnotations(int i);

    @j65
    @dza
    hhe getElementDescriptor(int i);

    @j65
    int getElementIndex(@dza String str);

    @j65
    @dza
    String getElementName(int i);

    int getElementsCount();

    @dza
    whe getKind();

    @dza
    String getSerialName();

    @j65
    boolean isElementOptional(int i);

    boolean isInline();

    boolean isNullable();
}
