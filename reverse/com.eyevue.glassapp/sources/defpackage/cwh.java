package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@px7
public interface cwh {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final cwh b = new cwh() { // from class: bwh
            @Override // defpackage.cwh
            public final rad createRecomposer(View view) {
                return cwh.a.LifecycleAware$lambda$0(view);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final rad LifecycleAware$lambda$0(View view) {
            return ewh.createLifecycleAwareWindowRecomposer$default(view, null, null, 3, null);
        }

        public static /* synthetic */ void getLifecycleAware$annotations() {
        }

        @dza
        public final cwh getLifecycleAware() {
            return b;
        }
    }

    @dza
    rad createRecomposer(@dza View view);
}
