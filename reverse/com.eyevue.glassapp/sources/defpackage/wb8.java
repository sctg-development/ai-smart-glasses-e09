package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface wb8<T> extends ac8, ub8, zb8 {

    public static final class a {
        @nxe(version = "1.3")
        public static /* synthetic */ void getSealedSubclasses$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void getSupertypes$annotations() {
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
        public static /* synthetic */ void isCompanion$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isData$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isFinal$annotations() {
        }

        @nxe(version = "1.4")
        public static /* synthetic */ void isFun$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isInner$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isOpen$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void isSealed$annotations() {
        }

        @nxe(version = "1.5")
        public static /* synthetic */ void isValue$annotations() {
        }
    }

    boolean equals(@k1b Object obj);

    @dza
    Collection<bc8<T>> getConstructors();

    @Override // defpackage.ac8
    @dza
    Collection<vb8<?>> getMembers();

    @dza
    Collection<wb8<?>> getNestedClasses();

    @k1b
    T getObjectInstance();

    @k1b
    String getQualifiedName();

    @dza
    List<wb8<? extends T>> getSealedSubclasses();

    @k1b
    String getSimpleName();

    @dza
    List<uc8> getSupertypes();

    @dza
    List<wc8> getTypeParameters();

    @k1b
    ad8 getVisibility();

    int hashCode();

    boolean isAbstract();

    boolean isCompanion();

    boolean isData();

    boolean isFinal();

    boolean isFun();

    boolean isInner();

    @nxe(version = "1.1")
    boolean isInstance(@k1b Object obj);

    boolean isOpen();

    boolean isSealed();

    boolean isValue();
}
