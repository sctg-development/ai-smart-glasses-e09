package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R;
import defpackage.r20;
import defpackage.y8;

/* JADX INFO: loaded from: classes.dex */
public class c extends y8 {
    public static final int k = 4;
    public static final String l = "share_history.xml";
    public int e;
    public final MenuItemOnMenuItemClickListenerC0022c f;
    public final Context g;
    public String h;
    public a i;
    public androidx.appcompat.widget.a.f j;

    public interface a {
        boolean onShareTargetSelected(c cVar, Intent intent);
    }

    public class b implements androidx.appcompat.widget.a.f {
        public b() {
        }

        @Override // androidx.appcompat.widget.a.f
        public boolean onChooseActivity(androidx.appcompat.widget.a aVar, Intent intent) {
            c cVar = c.this;
            a aVar2 = cVar.i;
            if (aVar2 == null) {
                return false;
            }
            aVar2.onShareTargetSelected(cVar, intent);
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    public class MenuItemOnMenuItemClickListenerC0022c implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC0022c() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            c cVar = c.this;
            Intent intentChooseActivity = androidx.appcompat.widget.a.get(cVar.g, cVar.h).chooseActivity(menuItem.getItemId());
            if (intentChooseActivity == null) {
                return true;
            }
            String action = intentChooseActivity.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                c.this.a(intentChooseActivity);
            }
            c.this.g.startActivity(intentChooseActivity);
            return true;
        }
    }

    public c(Context context) {
        super(context);
        this.e = 4;
        this.f = new MenuItemOnMenuItemClickListenerC0022c();
        this.h = l;
        this.g = context;
    }

    private void setActivityChooserPolicyIfNeeded() {
        if (this.i == null) {
            return;
        }
        if (this.j == null) {
            this.j = new b();
        }
        androidx.appcompat.widget.a.get(this.g, this.h).setOnChooseActivityListener(this.j);
    }

    public void a(Intent intent) {
        intent.addFlags(134742016);
    }

    @Override // defpackage.y8
    public boolean hasSubMenu() {
        return true;
    }

    @Override // defpackage.y8
    public View onCreateActionView() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.g);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(androidx.appcompat.widget.a.get(this.g, this.h));
        }
        TypedValue typedValue = new TypedValue();
        this.g.getTheme().resolveAttribute(R.attr.actionModeShareDrawable, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(r20.getDrawable(this.g, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(R.string.abc_shareactionprovider_share_with_application);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(R.string.abc_shareactionprovider_share_with);
        return activityChooserView;
    }

    @Override // defpackage.y8
    public void onPrepareSubMenu(SubMenu subMenu) {
        subMenu.clear();
        androidx.appcompat.widget.a aVar = androidx.appcompat.widget.a.get(this.g, this.h);
        PackageManager packageManager = this.g.getPackageManager();
        int activityCount = aVar.getActivityCount();
        int iMin = Math.min(activityCount, this.e);
        for (int i = 0; i < iMin; i++) {
            ResolveInfo activity = aVar.getActivity(i);
            subMenu.add(0, i, i, activity.loadLabel(packageManager)).setIcon(activity.loadIcon(packageManager)).setOnMenuItemClickListener(this.f);
        }
        if (iMin < activityCount) {
            SubMenu subMenuAddSubMenu = subMenu.addSubMenu(0, iMin, iMin, this.g.getString(R.string.abc_activity_chooser_view_see_all));
            for (int i2 = 0; i2 < activityCount; i2++) {
                ResolveInfo activity2 = aVar.getActivity(i2);
                subMenuAddSubMenu.add(0, i2, i2, activity2.loadLabel(packageManager)).setIcon(activity2.loadIcon(packageManager)).setOnMenuItemClickListener(this.f);
            }
        }
    }

    public void setOnShareTargetSelectedListener(a aVar) {
        this.i = aVar;
        setActivityChooserPolicyIfNeeded();
    }

    public void setShareHistoryFileName(String str) {
        this.h = str;
        setActivityChooserPolicyIfNeeded();
    }

    public void setShareIntent(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                a(intent);
            }
        }
        androidx.appcompat.widget.a.get(this.g, this.h).setIntent(intent);
    }
}
