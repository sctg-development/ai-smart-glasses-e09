package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface vb8<R> extends ub8 {

    public static final class a {
        @j08
        public static /* synthetic */ void getName$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void getTypeParameters$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void getVisibility$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isAbstract$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isFinal$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isOpen$annotations() {
        }

        @nxe(version = "1.3")
        public static /* synthetic */ void isSuspend$annotations() {
        }
    }

    R call(@dza Object... objArr);

    R callBy(@dza Map<oc8, ? extends Object> map);

    @dza
    String getName();

    @dza
    List<oc8> getParameters();

    @dza
    uc8 getReturnType();

    @dza
    List<wc8> getTypeParameters();

    @k1b
    ad8 getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
