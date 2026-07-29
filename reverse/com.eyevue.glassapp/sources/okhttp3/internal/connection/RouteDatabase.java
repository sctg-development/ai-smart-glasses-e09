package okhttp3.internal.connection;

import defpackage.dza;
import defpackage.t08;
import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.Route;

/* JADX INFO: loaded from: classes7.dex */
public final class RouteDatabase {

    @dza
    private final Set<Route> failedRoutes = new LinkedHashSet();

    public final synchronized void connected(@dza Route route) {
        t08.checkNotNullParameter(route, "route");
        this.failedRoutes.remove(route);
    }

    public final synchronized void failed(@dza Route route) {
        t08.checkNotNullParameter(route, "failedRoute");
        this.failedRoutes.add(route);
    }

    public final synchronized boolean shouldPostpone(@dza Route route) {
        t08.checkNotNullParameter(route, "route");
        return this.failedRoutes.contains(route);
    }
}
