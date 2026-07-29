package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@nrf({"UnknownNullness"})
public interface uqc<T> {
    @nrf({"MissingNullability"})
    static <T> uqc<T> isEqual(@nrf({"MissingNullability"}) final Object obj) {
        return obj == null ? new uqc() { // from class: nqc
            @Override // defpackage.uqc
            public final boolean test(Object obj2) {
                return Objects.isNull(obj2);
            }
        } : new uqc() { // from class: oqc
            @Override // defpackage.uqc
            public final boolean test(Object obj2) {
                return obj.equals(obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default boolean lambda$and$0(uqc uqcVar, Object obj) {
        return test(obj) && uqcVar.test(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default boolean lambda$negate$1(Object obj) {
        return !test(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default boolean lambda$or$2(uqc uqcVar, Object obj) {
        return test(obj) || uqcVar.test(obj);
    }

    @nrf({"MissingNullability"})
    static <T> uqc<T> not(@nrf({"MissingNullability"}) uqc<? super T> uqcVar) {
        Objects.requireNonNull(uqcVar);
        return uqcVar.negate();
    }

    @nrf({"MissingNullability"})
    default uqc<T> and(@nrf({"MissingNullability"}) final uqc<? super T> uqcVar) {
        Objects.requireNonNull(uqcVar);
        return new uqc() { // from class: pqc
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return this.a.lambda$and$0(uqcVar, obj);
            }
        };
    }

    @nrf({"MissingNullability"})
    default uqc<T> negate() {
        return new uqc() { // from class: qqc
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return this.a.lambda$negate$1(obj);
            }
        };
    }

    @nrf({"MissingNullability"})
    default uqc<T> or(@nrf({"MissingNullability"}) final uqc<? super T> uqcVar) {
        Objects.requireNonNull(uqcVar);
        return new uqc() { // from class: mqc
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return this.a.lambda$or$2(uqcVar, obj);
            }
        };
    }

    boolean test(T t);
}
