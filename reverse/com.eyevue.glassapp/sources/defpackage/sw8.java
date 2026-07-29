package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sw8 {

    /* JADX INFO: Add missing generic type declarations: [Original] */
    @p9f({"SMAP\nListSaver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListSaver.kt\nandroidx/compose/runtime/saveable/ListSaverKt$listSaver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
    public static final class a<Original> extends ah8 implements wm6<q3e, Original, Object> {
        public final /* synthetic */ wm6<q3e, Original, List<Saveable>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super q3e, ? super Original, ? extends List<? extends Saveable>> wm6Var) {
            super(2);
            this.a = wm6Var;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza q3e q3eVar, Original original) {
            List list = (List) this.a.invoke(q3eVar, original);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj = list.get(i);
                if (obj != null && !q3eVar.canBeSaved(obj)) {
                    throw new IllegalArgumentException("item can't be saved");
                }
            }
            List list2 = list;
            if (list2.isEmpty()) {
                return null;
            }
            return new ArrayList(list2);
        }
    }

    @dza
    public static final <Original, Saveable> o3e<Original, Object> listSaver(@dza wm6<? super q3e, ? super Original, ? extends List<? extends Saveable>> wm6Var, @dza gm6<? super List<? extends Saveable>, ? extends Original> gm6Var) {
        a aVar = new a(wm6Var);
        t08.checkNotNull(gm6Var, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        return p3e.Saver(aVar, (gm6) kug.beforeCheckcastToFunctionOfArity(gm6Var, 1));
    }
}
