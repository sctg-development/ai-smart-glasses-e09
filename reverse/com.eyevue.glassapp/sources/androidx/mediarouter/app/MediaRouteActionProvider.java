package androidx.mediarouter.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.mediarouter.media.f;
import androidx.mediarouter.media.g;
import defpackage.b7a;
import defpackage.i8a;
import defpackage.kya;
import defpackage.l1b;
import defpackage.y8;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class MediaRouteActionProvider extends y8 {
    public static final String k = "MRActionProvider";
    public final g e;
    public final a f;
    public f g;
    public b7a h;
    public MediaRouteButton i;
    public boolean j;

    public static final class a extends g.b {
        public final WeakReference<MediaRouteActionProvider> a;

        public a(MediaRouteActionProvider mediaRouteActionProvider) {
            this.a = new WeakReference<>(mediaRouteActionProvider);
        }

        private void refreshRoute(g gVar) {
            MediaRouteActionProvider mediaRouteActionProvider = this.a.get();
            if (mediaRouteActionProvider != null) {
                mediaRouteActionProvider.a();
            } else {
                gVar.removeCallback(this);
            }
        }

        @Override // androidx.mediarouter.media.g.b
        public void onProviderAdded(g gVar, g.h hVar) {
            refreshRoute(gVar);
        }

        @Override // androidx.mediarouter.media.g.b
        public void onProviderChanged(g gVar, g.h hVar) {
            refreshRoute(gVar);
        }

        @Override // androidx.mediarouter.media.g.b
        public void onProviderRemoved(g gVar, g.h hVar) {
            refreshRoute(gVar);
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteAdded(g gVar, g.i iVar) {
            refreshRoute(gVar);
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteChanged(g gVar, g.i iVar) {
            refreshRoute(gVar);
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteRemoved(g gVar, g.i iVar) {
            refreshRoute(gVar);
        }
    }

    public MediaRouteActionProvider(Context context) {
        super(context);
        this.g = f.d;
        this.h = b7a.getDefault();
        this.e = g.getInstance(context);
        this.f = new a(this);
    }

    public void a() {
        refreshVisibility();
    }

    @Deprecated
    public void enableDynamicGroup() {
        i8a routerParams = this.e.getRouterParams();
        i8a.a aVar = routerParams == null ? new i8a.a() : new i8a.a(routerParams);
        aVar.setDialogType(2);
        this.e.setRouterParams(aVar.build());
    }

    @kya
    public b7a getDialogFactory() {
        return this.h;
    }

    @l1b
    public MediaRouteButton getMediaRouteButton() {
        return this.i;
    }

    @kya
    public f getRouteSelector() {
        return this.g;
    }

    @Override // defpackage.y8
    public boolean isVisible() {
        return this.j || this.e.isRouteAvailable(this.g, 1);
    }

    @Override // defpackage.y8
    public View onCreateActionView() {
        if (this.i != null) {
            Log.e(k, "onCreateActionView: this ActionProvider is already associated with a menu item. Don't reuse MediaRouteActionProvider instances! Abandoning the old menu item...");
        }
        MediaRouteButton mediaRouteButtonOnCreateMediaRouteButton = onCreateMediaRouteButton();
        this.i = mediaRouteButtonOnCreateMediaRouteButton;
        mediaRouteButtonOnCreateMediaRouteButton.setCheatSheetEnabled(true);
        this.i.setRouteSelector(this.g);
        this.i.setAlwaysVisible(this.j);
        this.i.setDialogFactory(this.h);
        this.i.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        return this.i;
    }

    public MediaRouteButton onCreateMediaRouteButton() {
        return new MediaRouteButton(getContext());
    }

    @Override // defpackage.y8
    public boolean onPerformDefaultAction() {
        MediaRouteButton mediaRouteButton = this.i;
        if (mediaRouteButton != null) {
            return mediaRouteButton.showDialog();
        }
        return false;
    }

    @Override // defpackage.y8
    public boolean overridesItemVisibility() {
        return true;
    }

    public void setAlwaysVisible(boolean z) {
        if (this.j != z) {
            this.j = z;
            refreshVisibility();
            MediaRouteButton mediaRouteButton = this.i;
            if (mediaRouteButton != null) {
                mediaRouteButton.setAlwaysVisible(this.j);
            }
        }
    }

    public void setDialogFactory(@kya b7a b7aVar) {
        if (b7aVar == null) {
            throw new IllegalArgumentException("factory must not be null");
        }
        if (this.h != b7aVar) {
            this.h = b7aVar;
            MediaRouteButton mediaRouteButton = this.i;
            if (mediaRouteButton != null) {
                mediaRouteButton.setDialogFactory(b7aVar);
            }
        }
    }

    public void setRouteSelector(@kya f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.g.equals(fVar)) {
            return;
        }
        if (!this.g.isEmpty()) {
            this.e.removeCallback(this.f);
        }
        if (!fVar.isEmpty()) {
            this.e.addCallback(fVar, this.f);
        }
        this.g = fVar;
        a();
        MediaRouteButton mediaRouteButton = this.i;
        if (mediaRouteButton != null) {
            mediaRouteButton.setRouteSelector(fVar);
        }
    }
}
