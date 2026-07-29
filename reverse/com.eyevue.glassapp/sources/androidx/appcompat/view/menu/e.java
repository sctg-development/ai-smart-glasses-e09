package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import defpackage.egh;
import defpackage.fpd;
import defpackage.gx2;
import defpackage.kya;
import defpackage.xqf;
import defpackage.y8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class e implements xqf {
    public static final String L = "MenuBuilder";
    public static final String M = "android:menu:presenters";
    public static final String N = "android:menu:actionviewstates";
    public static final String O = "android:menu:expandedactionview";
    public static final int[] P = {1, 4, 5, 3, 2, 0};
    public View A;
    public h I;
    public boolean K;
    public final Context l;
    public final Resources m;
    public boolean n;
    public boolean o;
    public a p;
    public ContextMenu.ContextMenuInfo x;
    public CharSequence y;
    public Drawable z;
    public int w = 0;
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public ArrayList<h> G = new ArrayList<>();
    public CopyOnWriteArrayList<WeakReference<j>> H = new CopyOnWriteArrayList<>();
    public boolean J = false;
    public ArrayList<h> q = new ArrayList<>();
    public ArrayList<h> r = new ArrayList<>();
    public boolean s = true;
    public ArrayList<h> t = new ArrayList<>();
    public ArrayList<h> u = new ArrayList<>();
    public boolean v = true;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public interface a {
        boolean onMenuItemSelected(@kya e eVar, @kya MenuItem menuItem);

        void onMenuModeChange(@kya e eVar);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public interface b {
        boolean invokeItem(h hVar);
    }

    public e(Context context) {
        this.l = context;
        this.m = context.getResources();
        setShortcutsVisibleInner(true);
    }

    private h createNewMenuItem(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new h(this, i, i2, i3, i4, charSequence, i5);
    }

    private void dispatchPresenterUpdate(boolean z) {
        if (this.H.isEmpty()) {
            return;
        }
        stopDispatchingItemsChanged();
        for (WeakReference<j> weakReference : this.H) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.H.remove(weakReference);
            } else {
                jVar.updateMenuView(z);
            }
        }
        startDispatchingItemsChanged();
    }

    private void dispatchRestoreInstanceState(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(M);
        if (sparseParcelableArray == null || this.H.isEmpty()) {
            return;
        }
        for (WeakReference<j> weakReference : this.H) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.H.remove(weakReference);
            } else {
                int id = jVar.getId();
                if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    jVar.onRestoreInstanceState(parcelable);
                }
            }
        }
    }

    private void dispatchSaveInstanceState(Bundle bundle) {
        Parcelable parcelableOnSaveInstanceState;
        if (this.H.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<j> weakReference : this.H) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.H.remove(weakReference);
            } else {
                int id = jVar.getId();
                if (id > 0 && (parcelableOnSaveInstanceState = jVar.onSaveInstanceState()) != null) {
                    sparseArray.put(id, parcelableOnSaveInstanceState);
                }
            }
        }
        bundle.putSparseParcelableArray(M, sparseArray);
    }

    private boolean dispatchSubMenuSelected(m mVar, j jVar) {
        if (this.H.isEmpty()) {
            return false;
        }
        boolean zOnSubMenuSelected = jVar != null ? jVar.onSubMenuSelected(mVar) : false;
        for (WeakReference<j> weakReference : this.H) {
            j jVar2 = weakReference.get();
            if (jVar2 == null) {
                this.H.remove(weakReference);
            } else if (!zOnSubMenuSelected) {
                zOnSubMenuSelected = jVar2.onSubMenuSelected(mVar);
            }
        }
        return zOnSubMenuSelected;
    }

    private static int findInsertIndex(ArrayList<h> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).getOrdering() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    private static int getOrdering(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = P;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void removeItemAtInt(int i, boolean z) {
        if (i < 0 || i >= this.q.size()) {
            return;
        }
        this.q.remove(i);
        if (z) {
            onItemsChanged(true);
        }
    }

    private void setHeaderInternal(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resourcesF = f();
        if (view != null) {
            this.A = view;
            this.y = null;
            this.z = null;
        } else {
            if (i > 0) {
                this.y = resourcesF.getText(i);
            } else if (charSequence != null) {
                this.y = charSequence;
            }
            if (i2 > 0) {
                this.z = gx2.getDrawable(getContext(), i2);
            } else if (drawable != null) {
                this.z = drawable;
            }
            this.A = null;
        }
        onItemsChanged(false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    private void setShortcutsVisibleInner(boolean z) {
        boolean z2;
        if (z) {
            z2 = this.m.getConfiguration().keyboard != 1 && egh.shouldShowMenuShortcutsWhenKeyboardPresent(ViewConfiguration.get(this.l), this.l);
        }
        this.o = z2;
    }

    public MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        int ordering = getOrdering(i3);
        h hVarCreateNewMenuItem = createNewMenuItem(i, i2, i3, ordering, charSequence, this.w);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.x;
        if (contextMenuInfo != null) {
            hVarCreateNewMenuItem.f(contextMenuInfo);
        }
        ArrayList<h> arrayList = this.q;
        arrayList.add(findInsertIndex(arrayList, ordering), hVarCreateNewMenuItem);
        onItemsChanged(true);
        return hVarCreateNewMenuItem;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.l.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent3;
            }
        }
        return size;
    }

    public void addMenuPresenter(j jVar) {
        addMenuPresenter(jVar, this.l);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public boolean b(@kya e eVar, @kya MenuItem menuItem) {
        a aVar = this.p;
        return aVar != null && aVar.onMenuItemSelected(eVar, menuItem);
    }

    public h c(int i, KeyEvent keyEvent) {
        ArrayList<h> arrayList = this.G;
        arrayList.clear();
        d(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zIsQwertyMode = isQwertyMode();
        for (int i2 = 0; i2 < size; i2++) {
            h hVar = arrayList.get(i2);
            char alphabeticShortcut = zIsQwertyMode ? hVar.getAlphabeticShortcut() : hVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zIsQwertyMode && alphabeticShortcut == '\b' && i == 67))) {
                return hVar;
            }
        }
        return null;
    }

    public void changeMenuMode() {
        a aVar = this.p;
        if (aVar != null) {
            aVar.onMenuModeChange(this);
        }
    }

    @Override // android.view.Menu
    public void clear() {
        h hVar = this.I;
        if (hVar != null) {
            collapseItemActionView(hVar);
        }
        this.q.clear();
        onItemsChanged(true);
    }

    public void clearAll() {
        this.B = true;
        clear();
        clearHeader();
        this.H.clear();
        this.B = false;
        this.C = false;
        this.D = false;
        onItemsChanged(true);
    }

    public void clearHeader() {
        this.z = null;
        this.y = null;
        this.A = null;
        onItemsChanged(false);
    }

    public final void close(boolean z) {
        if (this.F) {
            return;
        }
        this.F = true;
        for (WeakReference<j> weakReference : this.H) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.H.remove(weakReference);
            } else {
                jVar.onCloseMenu(this, z);
            }
        }
        this.F = false;
    }

    public boolean collapseItemActionView(h hVar) {
        boolean zCollapseItemActionView = false;
        if (!this.H.isEmpty() && this.I == hVar) {
            stopDispatchingItemsChanged();
            for (WeakReference<j> weakReference : this.H) {
                j jVar = weakReference.get();
                if (jVar != null) {
                    zCollapseItemActionView = jVar.collapseItemActionView(this, hVar);
                    if (zCollapseItemActionView) {
                        break;
                    }
                } else {
                    this.H.remove(weakReference);
                }
            }
            startDispatchingItemsChanged();
            if (zCollapseItemActionView) {
                this.I = null;
            }
        }
        return zCollapseItemActionView;
    }

    public void d(List<h> list, int i, KeyEvent keyEvent) {
        boolean zIsQwertyMode = isQwertyMode();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.q.size();
            for (int i2 = 0; i2 < size; i2++) {
                h hVar = this.q.get(i2);
                if (hVar.hasSubMenu()) {
                    ((e) hVar.getSubMenu()).d(list, i, keyEvent);
                }
                char alphabeticShortcut = zIsQwertyMode ? hVar.getAlphabeticShortcut() : hVar.getNumericShortcut();
                if ((modifiers & xqf.e) == ((zIsQwertyMode ? hVar.getAlphabeticModifiers() : hVar.getNumericModifiers()) & xqf.e) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zIsQwertyMode && alphabeticShortcut == '\b' && i == 67)) && hVar.isEnabled()) {
                        list.add(hVar);
                    }
                }
            }
        }
    }

    public boolean e() {
        return this.E;
    }

    public boolean expandItemActionView(h hVar) {
        boolean zExpandItemActionView = false;
        if (this.H.isEmpty()) {
            return false;
        }
        stopDispatchingItemsChanged();
        for (WeakReference<j> weakReference : this.H) {
            j jVar = weakReference.get();
            if (jVar != null) {
                zExpandItemActionView = jVar.expandItemActionView(this, hVar);
                if (zExpandItemActionView) {
                    break;
                }
            } else {
                this.H.remove(weakReference);
            }
        }
        startDispatchingItemsChanged();
        if (zExpandItemActionView) {
            this.I = hVar;
        }
        return zExpandItemActionView;
    }

    public Resources f() {
        return this.m;
    }

    public int findGroupIndex(int i) {
        return findGroupIndex(i, 0);
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            h hVar = this.q.get(i2);
            if (hVar.getItemId() == i) {
                return hVar;
            }
            if (hVar.hasSubMenu() && (menuItemFindItem = hVar.getSubMenu().findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public int findItemIndex(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.q.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    public void flagActionItems() {
        ArrayList<h> visibleItems = getVisibleItems();
        if (this.v) {
            boolean zFlagActionItems = false;
            for (WeakReference<j> weakReference : this.H) {
                j jVar = weakReference.get();
                if (jVar == null) {
                    this.H.remove(weakReference);
                } else {
                    zFlagActionItems |= jVar.flagActionItems();
                }
            }
            if (zFlagActionItems) {
                this.t.clear();
                this.u.clear();
                int size = visibleItems.size();
                for (int i = 0; i < size; i++) {
                    h hVar = visibleItems.get(i);
                    if (hVar.isActionButton()) {
                        this.t.add(hVar);
                    } else {
                        this.u.add(hVar);
                    }
                }
            } else {
                this.t.clear();
                this.u.clear();
                this.u.addAll(getVisibleItems());
            }
            this.v = false;
        }
    }

    public void g(h hVar) {
        this.v = true;
        onItemsChanged(true);
    }

    public ArrayList<h> getActionItems() {
        flagActionItems();
        return this.t;
    }

    public String getActionViewStatesKey() {
        return N;
    }

    public Context getContext() {
        return this.l;
    }

    public h getExpandedItem() {
        return this.I;
    }

    public Drawable getHeaderIcon() {
        return this.z;
    }

    public CharSequence getHeaderTitle() {
        return this.y;
    }

    public View getHeaderView() {
        return this.A;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.q.get(i);
    }

    public ArrayList<h> getNonActionItems() {
        flagActionItems();
        return this.u;
    }

    public e getRootMenu() {
        return this;
    }

    @kya
    public ArrayList<h> getVisibleItems() {
        if (!this.s) {
            return this.r;
        }
        this.r.clear();
        int size = this.q.size();
        for (int i = 0; i < size; i++) {
            h hVar = this.q.get(i);
            if (hVar.isVisible()) {
                this.r.add(hVar);
            }
        }
        this.s = false;
        this.v = true;
        return this.r;
    }

    public void h(h hVar) {
        this.s = true;
        onItemsChanged(true);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.K) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.q.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void i(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.q.size();
        stopDispatchingItemsChanged();
        for (int i = 0; i < size; i++) {
            h hVar = this.q.get(i);
            if (hVar.getGroupId() == groupId && hVar.isExclusiveCheckable() && hVar.isCheckable()) {
                hVar.e(hVar == menuItem);
            }
        }
        startDispatchingItemsChanged();
    }

    public boolean isGroupDividerEnabled() {
        return this.J;
    }

    public boolean isQwertyMode() {
        return this.n;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return c(i, keyEvent) != null;
    }

    public boolean isShortcutsVisible() {
        return this.o;
    }

    public e j(int i) {
        setHeaderInternal(0, null, i, null, null);
        return this;
    }

    public e k(Drawable drawable) {
        setHeaderInternal(0, null, 0, drawable, null);
        return this;
    }

    public e l(int i) {
        setHeaderInternal(i, null, 0, null, null);
        return this;
    }

    public e m(CharSequence charSequence) {
        setHeaderInternal(0, charSequence, 0, null, null);
        return this;
    }

    public e n(View view) {
        setHeaderInternal(0, null, 0, null, view);
        return this;
    }

    public void onItemsChanged(boolean z) {
        if (this.B) {
            this.C = true;
            if (z) {
                this.D = true;
                return;
            }
            return;
        }
        if (z) {
            this.s = true;
            this.v = true;
        }
        dispatchPresenterUpdate(z);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return performItemAction(findItem(i), i2);
    }

    public boolean performItemAction(MenuItem menuItem, int i) {
        return performItemAction(menuItem, null, i);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        h hVarC = c(i, keyEvent);
        boolean zPerformItemAction = hVarC != null ? performItemAction(hVarC, i2) : false;
        if ((i2 & 2) != 0) {
            close(true);
        }
        return zPerformItemAction;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int iFindGroupIndex = findGroupIndex(i);
        if (iFindGroupIndex >= 0) {
            int size = this.q.size() - iFindGroupIndex;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || this.q.get(iFindGroupIndex).getGroupId() != i) {
                    break;
                }
                removeItemAtInt(iFindGroupIndex, false);
                i2 = i3;
            }
            onItemsChanged(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        removeItemAtInt(findItemIndex(i), true);
    }

    public void removeItemAt(int i) {
        removeItemAtInt(i, true);
    }

    public void removeMenuPresenter(j jVar) {
        for (WeakReference<j> weakReference : this.H) {
            j jVar2 = weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.H.remove(weakReference);
            }
        }
    }

    public void restoreActionViewStates(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(getActionViewStatesKey());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).restoreActionViewStates(bundle);
            }
        }
        int i2 = bundle.getInt(O);
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void restorePresenterStates(Bundle bundle) {
        dispatchRestoreInstanceState(bundle);
    }

    public void saveActionViewStates(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt(O, item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).saveActionViewStates(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(getActionViewStatesKey(), sparseArray);
        }
    }

    public void savePresenterStates(Bundle bundle) {
        dispatchSaveInstanceState(bundle);
    }

    public void setCallback(a aVar) {
        this.p = aVar;
    }

    public void setCurrentMenuInfo(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.x = contextMenuInfo;
    }

    public e setDefaultShowAsAction(int i) {
        this.w = i;
        return this;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.q.size();
        for (int i2 = 0; i2 < size; i2++) {
            h hVar = this.q.get(i2);
            if (hVar.getGroupId() == i) {
                hVar.setExclusiveCheckable(z2);
                hVar.setCheckable(z);
            }
        }
    }

    @Override // defpackage.xqf, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.J = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.q.size();
        for (int i2 = 0; i2 < size; i2++) {
            h hVar = this.q.get(i2);
            if (hVar.getGroupId() == i) {
                hVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.q.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            h hVar = this.q.get(i2);
            if (hVar.getGroupId() == i && hVar.g(z)) {
                z2 = true;
            }
        }
        if (z2) {
            onItemsChanged(true);
        }
    }

    public void setOptionalIconsVisible(boolean z) {
        this.E = z;
    }

    public void setOverrideVisibleItems(boolean z) {
        this.K = z;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.n = z;
        onItemsChanged(false);
    }

    public void setShortcutsVisible(boolean z) {
        if (this.o == z) {
            return;
        }
        setShortcutsVisibleInner(z);
        onItemsChanged(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.q.size();
    }

    public void startDispatchingItemsChanged() {
        this.B = false;
        if (this.C) {
            this.C = false;
            onItemsChanged(this.D);
        }
    }

    public void stopDispatchingItemsChanged() {
        if (this.B) {
            return;
        }
        this.B = true;
        this.C = false;
        this.D = false;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return a(0, 0, 0, this.m.getString(i));
    }

    public void addMenuPresenter(j jVar, Context context) {
        this.H.add(new WeakReference<>(jVar));
        jVar.initForMenu(context, this);
        this.v = true;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.m.getString(i));
    }

    public int findGroupIndex(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.q.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public boolean performItemAction(MenuItem menuItem, j jVar, int i) {
        h hVar = (h) menuItem;
        if (hVar == null || !hVar.isEnabled()) {
            return false;
        }
        boolean zInvoke = hVar.invoke();
        y8 supportActionProvider = hVar.getSupportActionProvider();
        boolean z = supportActionProvider != null && supportActionProvider.hasSubMenu();
        if (hVar.hasCollapsibleActionView()) {
            zInvoke |= hVar.expandActionView();
            if (zInvoke) {
                close(true);
            }
        } else if (hVar.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                close(false);
            }
            if (!hVar.hasSubMenu()) {
                hVar.setSubMenu(new m(getContext(), this, hVar));
            }
            m mVar = (m) hVar.getSubMenu();
            if (z) {
                supportActionProvider.onPrepareSubMenu(mVar);
            }
            zInvoke |= dispatchSubMenuSelected(mVar, jVar);
            if (!zInvoke) {
                close(true);
            }
        } else if ((i & 1) == 0) {
            close(true);
        }
        return zInvoke;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        h hVar = (h) a(i, i2, i3, charSequence);
        m mVar = new m(this.l, this, hVar);
        hVar.setSubMenu(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.m.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.m.getString(i4));
    }

    @Override // android.view.Menu
    public void close() {
        close(true);
    }
}
