package defpackage;

import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes7.dex */
public final class zie extends IllegalArgumentException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zie(@dza String str) {
        super(str);
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zie(@dza wb8<?> wb8Var, @dza wb8<?> wb8Var2) {
        this("Serializer for " + wb8Var2 + " already registered in the scope of " + wb8Var);
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(wb8Var2, "concreteClass");
    }
}
