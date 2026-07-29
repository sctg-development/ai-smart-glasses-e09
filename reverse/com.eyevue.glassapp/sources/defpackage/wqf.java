package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class wqf extends ActionMode {
    public final Context a;
    public final x8 b;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static class a implements x8.a {
        public final ActionMode.Callback a;
        public final Context b;
        public final ArrayList<wqf> c = new ArrayList<>();
        public final rte<Menu, Menu> d = new rte<>();

        public a(Context context, ActionMode.Callback callback) {
            this.b = context;
            this.a = callback;
        }

        private Menu getMenuWrapper(Menu menu) {
            Menu menu2 = this.d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            kba kbaVar = new kba(this.b, (xqf) menu);
            this.d.put(menu, kbaVar);
            return kbaVar;
        }

        public ActionMode getActionModeWrapper(x8 x8Var) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                wqf wqfVar = this.c.get(i);
                if (wqfVar != null && wqfVar.b == x8Var) {
                    return wqfVar;
                }
            }
            wqf wqfVar2 = new wqf(this.b, x8Var);
            this.c.add(wqfVar2);
            return wqfVar2;
        }

        @Override // x8.a
        public boolean onActionItemClicked(x8 x8Var, MenuItem menuItem) {
            return this.a.onActionItemClicked(getActionModeWrapper(x8Var), new fba(this.b, (zqf) menuItem));
        }

        @Override // x8.a
        public boolean onCreateActionMode(x8 x8Var, Menu menu) {
            return this.a.onCreateActionMode(getActionModeWrapper(x8Var), getMenuWrapper(menu));
        }

        @Override // x8.a
        public void onDestroyActionMode(x8 x8Var) {
            this.a.onDestroyActionMode(getActionModeWrapper(x8Var));
        }

        @Override // x8.a
        public boolean onPrepareActionMode(x8 x8Var, Menu menu) {
            return this.a.onPrepareActionMode(getActionModeWrapper(x8Var), getMenuWrapper(menu));
        }
    }

    public wqf(Context context, x8 x8Var) {
        this.a = context;
        this.b = x8Var;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.b.finish();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.b.getCustomView();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new kba(this.a, (xqf) this.b.getMenu());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.b.getMenuInflater();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.b.getSubtitle();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.b.getTag();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.b.getTitle();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.b.getTitleOptionalHint();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.b.invalidate();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.b.isTitleOptional();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.b.setCustomView(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.b.setSubtitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.b.setTag(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.b.setTitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.b.setTitleOptionalHint(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.b.setSubtitle(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.b.setTitle(i);
    }
}
