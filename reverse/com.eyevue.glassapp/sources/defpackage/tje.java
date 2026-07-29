package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@j65
public interface tje {

    public static final class a {
        public static <T> void contextual(@dza tje tjeVar, @dza wb8<T> wb8Var, @dza final tc8<T> tc8Var) {
            t08.checkNotNullParameter(wb8Var, "kClass");
            t08.checkNotNullParameter(tc8Var, "serializer");
            tjeVar.contextual(wb8Var, new gm6() { // from class: sje
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return tje.a.contextual$lambda$0(tc8Var, (List) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static tc8 contextual$lambda$0(tc8 tc8Var, List list) {
            t08.checkNotNullParameter(list, "it");
            return tc8Var;
        }

        @qz3(level = uz3.WARNING, message = "Deprecated in favor of function with more precise name: polymorphicDefaultDeserializer", replaceWith = @bkd(expression = "polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider)", imports = {}))
        public static <Base> void polymorphicDefault(@dza tje tjeVar, @dza wb8<Base> wb8Var, @dza gm6<? super String, ? extends t04<? extends Base>> gm6Var) {
            t08.checkNotNullParameter(wb8Var, "baseClass");
            t08.checkNotNullParameter(gm6Var, "defaultDeserializerProvider");
            tjeVar.polymorphicDefaultDeserializer(wb8Var, gm6Var);
        }
    }

    <T> void contextual(@dza wb8<T> wb8Var, @dza gm6<? super List<? extends tc8<?>>, ? extends tc8<?>> gm6Var);

    <T> void contextual(@dza wb8<T> wb8Var, @dza tc8<T> tc8Var);

    <Base, Sub extends Base> void polymorphic(@dza wb8<Base> wb8Var, @dza wb8<Sub> wb8Var2, @dza tc8<Sub> tc8Var);

    @qz3(level = uz3.WARNING, message = "Deprecated in favor of function with more precise name: polymorphicDefaultDeserializer", replaceWith = @bkd(expression = "polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider)", imports = {}))
    <Base> void polymorphicDefault(@dza wb8<Base> wb8Var, @dza gm6<? super String, ? extends t04<? extends Base>> gm6Var);

    <Base> void polymorphicDefaultDeserializer(@dza wb8<Base> wb8Var, @dza gm6<? super String, ? extends t04<? extends Base>> gm6Var);

    <Base> void polymorphicDefaultSerializer(@dza wb8<Base> wb8Var, @dza gm6<? super Base, ? extends gie<? super Base>> gm6Var);
}
