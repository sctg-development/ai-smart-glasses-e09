package defpackage;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class dx2 {

    @dza
    public final Set<dlb> a = new CopyOnWriteArraySet();

    @k1b
    public volatile Context b;

    public final void addOnContextAvailableListener(@dza dlb dlbVar) {
        t08.checkNotNullParameter(dlbVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Context context = this.b;
        if (context != null) {
            dlbVar.onContextAvailable(context);
        }
        this.a.add(dlbVar);
    }

    public final void clearAvailableContext() {
        this.b = null;
    }

    public final void dispatchOnContextAvailable(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        this.b = context;
        Iterator<dlb> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onContextAvailable(context);
        }
    }

    @k1b
    public final Context peekAvailableContext() {
        return this.b;
    }

    public final void removeOnContextAvailableListener(@dza dlb dlbVar) {
        t08.checkNotNullParameter(dlbVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a.remove(dlbVar);
    }
}
