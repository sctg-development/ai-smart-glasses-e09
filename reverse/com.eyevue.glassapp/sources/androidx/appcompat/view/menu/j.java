package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import android.view.ViewGroup;
import defpackage.fpd;
import defpackage.kya;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public interface j {

    public interface a {
        void onCloseMenu(@kya e eVar, boolean z);

        boolean onOpenSubMenu(@kya e eVar);
    }

    boolean collapseItemActionView(e eVar, h hVar);

    boolean expandItemActionView(e eVar, h hVar);

    boolean flagActionItems();

    int getId();

    k getMenuView(ViewGroup viewGroup);

    void initForMenu(Context context, e eVar);

    void onCloseMenu(e eVar, boolean z);

    void onRestoreInstanceState(Parcelable parcelable);

    Parcelable onSaveInstanceState();

    boolean onSubMenuSelected(m mVar);

    void setCallback(a aVar);

    void updateMenuView(boolean z);
}
