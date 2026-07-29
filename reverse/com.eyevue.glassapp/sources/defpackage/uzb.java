package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface uzb<T> {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: get-gIAlu-s$default, reason: not valid java name */
        public static /* synthetic */ Object m4799getgIAlus$default(uzb uzbVar, wb8 wb8Var, List list, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get-gIAlu-s");
            }
            if ((i & 2) != 0) {
                list = t82.emptyList();
            }
            return uzbVar.mo2401getgIAlus(wb8Var, list);
        }
    }

    @dza
    /* JADX INFO: renamed from: get-gIAlu-s */
    Object mo2401getgIAlus(@dza wb8<Object> wb8Var, @dza List<? extends uc8> list);
}
