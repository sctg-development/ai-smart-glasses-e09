package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import defpackage.ak4;
import defpackage.fpd;
import defpackage.gnc;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.mg6;
import defpackage.o20;
import defpackage.qb0;
import defpackage.qnf;
import defpackage.smd;
import defpackage.tse;
import defpackage.vfh;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ListPopupWindow implements tse {
    public static Method A1 = null;
    public static final int B1 = 0;
    public static final int C1 = 1;
    public static final int D1 = -1;
    public static final int E1 = -2;
    public static final int F1 = 0;
    public static final int G1 = 1;
    public static final int H1 = 2;
    public static final String v1 = "ListPopupWindow";
    public static final boolean w1 = false;
    public static final int x1 = 250;
    public static Method y1;
    public static Method z1;
    public int C;
    public boolean F;
    public boolean H;
    public boolean L;
    public int M;
    public boolean N;
    public boolean Q;
    public int X;
    public View Y;
    public int Z;
    public Context a;
    public ListAdapter b;
    public ak4 c;
    public int d;
    public int e;
    public int f;
    public DataSetObserver g1;
    public View h1;
    public Drawable i1;
    public AdapterView.OnItemClickListener j1;
    public AdapterView.OnItemSelectedListener k1;
    public final j l1;
    public int m;
    public final i m1;
    public final h n1;
    public final f o1;
    public Runnable p1;
    public final Handler q1;
    public final Rect r1;
    public Rect s1;
    public boolean t1;
    public PopupWindow u1;

    public class a extends mg6 {
        public a(View view) {
            super(view);
        }

        @Override // defpackage.mg6
        public ListPopupWindow getPopup() {
            return ListPopupWindow.this;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View anchorView = ListPopupWindow.this.getAnchorView();
            if (anchorView == null || anchorView.getWindowToken() == null) {
                return;
            }
            ListPopupWindow.this.show();
        }
    }

    public class c implements AdapterView.OnItemSelectedListener {
        public c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            ak4 ak4Var;
            if (i == -1 || (ak4Var = ListPopupWindow.this.c) == null) {
                return;
            }
            ak4Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @smd(24)
    public static class d {
        private d() {
        }

        @la4
        public static int a(PopupWindow popupWindow, View view, int i, boolean z) {
            return popupWindow.getMaxAvailableHeight(view, i, z);
        }
    }

    @smd(29)
    public static class e {
        private e() {
        }

        @la4
        public static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        @la4
        public static void b(PopupWindow popupWindow, boolean z) {
            popupWindow.setIsClippedToScreen(z);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.clearListSelection();
        }
    }

    public class g extends DataSetObserver {
        public g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.isShowing()) {
                ListPopupWindow.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    public class h implements AbsListView.OnScrollListener {
        public h() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || ListPopupWindow.this.isInputMethodNotNeeded() || ListPopupWindow.this.u1.getContentView() == null) {
                return;
            }
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            listPopupWindow.q1.removeCallbacks(listPopupWindow.l1);
            ListPopupWindow.this.l1.run();
        }
    }

    public class i implements View.OnTouchListener {
        public i() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.u1) != null && popupWindow.isShowing() && x >= 0 && x < ListPopupWindow.this.u1.getWidth() && y >= 0 && y < ListPopupWindow.this.u1.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.q1.postDelayed(listPopupWindow.l1, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
            listPopupWindow2.q1.removeCallbacks(listPopupWindow2.l1);
            return false;
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ak4 ak4Var = ListPopupWindow.this.c;
            if (ak4Var == null || !vfh.isAttachedToWindow(ak4Var) || ListPopupWindow.this.c.getCount() <= ListPopupWindow.this.c.getChildCount()) {
                return;
            }
            int childCount = ListPopupWindow.this.c.getChildCount();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (childCount <= listPopupWindow.X) {
                listPopupWindow.u1.setInputMethodMode(2);
                ListPopupWindow.this.show();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                y1 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i(v1, "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                A1 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i(v1, "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(@kya Context context) {
        this(context, null, R.attr.listPopupWindowStyle);
    }

    private int buildDropDown() {
        int measuredHeight;
        int i2;
        int iMakeMeasureSpec;
        View view;
        int i3;
        if (this.c == null) {
            Context context = this.a;
            this.p1 = new b();
            ak4 ak4VarA = a(context, !this.t1);
            this.c = ak4VarA;
            Drawable drawable = this.i1;
            if (drawable != null) {
                ak4VarA.setSelector(drawable);
            }
            this.c.setAdapter(this.b);
            this.c.setOnItemClickListener(this.j1);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new c());
            this.c.setOnScrollListener(this.n1);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.k1;
            if (onItemSelectedListener != null) {
                this.c.setOnItemSelectedListener(onItemSelectedListener);
            }
            ak4 ak4Var = this.c;
            View view2 = this.Y;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i4 = this.Z;
                if (i4 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(ak4Var, layoutParams);
                } else if (i4 != 1) {
                    Log.e(v1, "Invalid hint position " + this.Z);
                } else {
                    linearLayout.addView(ak4Var, layoutParams);
                    linearLayout.addView(view2);
                }
                int i5 = this.e;
                if (i5 >= 0) {
                    i3 = Integer.MIN_VALUE;
                } else {
                    i5 = 0;
                    i3 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i5, i3), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = ak4Var;
            }
            this.u1.setContentView(view);
        } else {
            View view3 = this.Y;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.u1.getBackground();
        if (background != null) {
            background.getPadding(this.r1);
            Rect rect = this.r1;
            int i6 = rect.top;
            i2 = rect.bottom + i6;
            if (!this.F) {
                this.m = -i6;
            }
        } else {
            this.r1.setEmpty();
            i2 = 0;
        }
        int maxAvailableHeight = getMaxAvailableHeight(getAnchorView(), this.m, this.u1.getInputMethodMode() == 2);
        if (this.N || this.d == -1) {
            return maxAvailableHeight + i2;
        }
        int i7 = this.e;
        if (i7 == -2) {
            int i8 = this.a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.r1;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i7 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        } else {
            int i9 = this.a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.r1;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - (rect3.left + rect3.right), 1073741824);
        }
        int iMeasureHeightOfChildrenCompat = this.c.measureHeightOfChildrenCompat(iMakeMeasureSpec, 0, -1, maxAvailableHeight - measuredHeight, -1);
        if (iMeasureHeightOfChildrenCompat > 0) {
            measuredHeight += i2 + this.c.getPaddingTop() + this.c.getPaddingBottom();
        }
        return iMeasureHeightOfChildrenCompat + measuredHeight;
    }

    private int getMaxAvailableHeight(View view, int i2, boolean z) {
        return d.a(this.u1, view, i2, z);
    }

    private static boolean isConfirmKey(int i2) {
        return i2 == 66 || i2 == 23;
    }

    private void removePromptView() {
        View view = this.Y;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.Y);
            }
        }
    }

    private void setPopupClipToScreenEnabled(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            e.b(this.u1, z);
            return;
        }
        Method method = y1;
        if (method != null) {
            try {
                method.invoke(this.u1, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i(v1, "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    @kya
    public ak4 a(Context context, boolean z) {
        return new ak4(context, z);
    }

    public void b(int i2) {
        this.X = i2;
    }

    public void clearListSelection() {
        ak4 ak4Var = this.c;
        if (ak4Var != null) {
            ak4Var.setListSelectionHidden(true);
            ak4Var.requestLayout();
        }
    }

    public View.OnTouchListener createDragToOpenListener(View view) {
        return new a(view);
    }

    @Override // defpackage.tse
    public void dismiss() {
        this.u1.dismiss();
        removePromptView();
        this.u1.setContentView(null);
        this.c = null;
        this.q1.removeCallbacks(this.l1);
    }

    @l1b
    public View getAnchorView() {
        return this.h1;
    }

    @qnf
    public int getAnimationStyle() {
        return this.u1.getAnimationStyle();
    }

    @l1b
    public Drawable getBackground() {
        return this.u1.getBackground();
    }

    @l1b
    public Rect getEpicenterBounds() {
        if (this.s1 != null) {
            return new Rect(this.s1);
        }
        return null;
    }

    public int getHeight() {
        return this.d;
    }

    public int getHorizontalOffset() {
        return this.f;
    }

    public int getInputMethodMode() {
        return this.u1.getInputMethodMode();
    }

    @Override // defpackage.tse
    @l1b
    public ListView getListView() {
        return this.c;
    }

    public int getPromptPosition() {
        return this.Z;
    }

    @l1b
    public Object getSelectedItem() {
        if (isShowing()) {
            return this.c.getSelectedItem();
        }
        return null;
    }

    public long getSelectedItemId() {
        if (isShowing()) {
            return this.c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int getSelectedItemPosition() {
        if (isShowing()) {
            return this.c.getSelectedItemPosition();
        }
        return -1;
    }

    @l1b
    public View getSelectedView() {
        if (isShowing()) {
            return this.c.getSelectedView();
        }
        return null;
    }

    public int getSoftInputMode() {
        return this.u1.getSoftInputMode();
    }

    public int getVerticalOffset() {
        if (this.F) {
            return this.m;
        }
        return 0;
    }

    public int getWidth() {
        return this.e;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean isDropDownAlwaysVisible() {
        return this.N;
    }

    public boolean isInputMethodNotNeeded() {
        return this.u1.getInputMethodMode() == 2;
    }

    public boolean isModal() {
        return this.t1;
    }

    @Override // defpackage.tse
    public boolean isShowing() {
        return this.u1.isShowing();
    }

    public boolean onKeyDown(int i2, @kya KeyEvent keyEvent) {
        int iLookForSelectablePosition;
        int count;
        if (isShowing() && i2 != 62 && (this.c.getSelectedItemPosition() >= 0 || !isConfirmKey(i2))) {
            int selectedItemPosition = this.c.getSelectedItemPosition();
            boolean zIsAboveAnchor = this.u1.isAboveAnchor();
            ListAdapter listAdapter = this.b;
            if (listAdapter != null) {
                boolean zAreAllItemsEnabled = listAdapter.areAllItemsEnabled();
                iLookForSelectablePosition = zAreAllItemsEnabled ? 0 : this.c.lookForSelectablePosition(0, true);
                count = zAreAllItemsEnabled ? listAdapter.getCount() - 1 : this.c.lookForSelectablePosition(listAdapter.getCount() - 1, false);
            } else {
                iLookForSelectablePosition = Integer.MAX_VALUE;
                count = Integer.MIN_VALUE;
            }
            if ((!zIsAboveAnchor && i2 == 19 && selectedItemPosition <= iLookForSelectablePosition) || (zIsAboveAnchor && i2 == 20 && selectedItemPosition >= count)) {
                clearListSelection();
                this.u1.setInputMethodMode(1);
                show();
                return true;
            }
            this.c.setListSelectionHidden(false);
            if (this.c.onKeyDown(i2, keyEvent)) {
                this.u1.setInputMethodMode(2);
                this.c.requestFocusFromTouch();
                show();
                if (i2 == 19 || i2 == 20 || i2 == 23 || i2 == 66) {
                    return true;
                }
            } else if (zIsAboveAnchor || i2 != 20) {
                if (zIsAboveAnchor && i2 == 19 && selectedItemPosition == iLookForSelectablePosition) {
                    return true;
                }
            } else if (selectedItemPosition == count) {
                return true;
            }
        }
        return false;
    }

    public boolean onKeyPreIme(int i2, @kya KeyEvent keyEvent) {
        if (i2 != 4 || !isShowing()) {
            return false;
        }
        View view = this.h1;
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState = view.getKeyDispatcherState();
            if (keyDispatcherState != null) {
                keyDispatcherState.startTracking(keyEvent, this);
            }
            return true;
        }
        if (keyEvent.getAction() != 1) {
            return false;
        }
        KeyEvent.DispatcherState keyDispatcherState2 = view.getKeyDispatcherState();
        if (keyDispatcherState2 != null) {
            keyDispatcherState2.handleUpEvent(keyEvent);
        }
        if (!keyEvent.isTracking() || keyEvent.isCanceled()) {
            return false;
        }
        dismiss();
        return true;
    }

    public boolean onKeyUp(int i2, @kya KeyEvent keyEvent) {
        if (!isShowing() || this.c.getSelectedItemPosition() < 0) {
            return false;
        }
        boolean zOnKeyUp = this.c.onKeyUp(i2, keyEvent);
        if (zOnKeyUp && isConfirmKey(i2)) {
            dismiss();
        }
        return zOnKeyUp;
    }

    public boolean performItemClick(int i2) {
        if (!isShowing()) {
            return false;
        }
        if (this.j1 == null) {
            return true;
        }
        ak4 ak4Var = this.c;
        this.j1.onItemClick(ak4Var, ak4Var.getChildAt(i2 - ak4Var.getFirstVisiblePosition()), i2, ak4Var.getAdapter().getItemId(i2));
        return true;
    }

    public void postShow() {
        this.q1.post(this.p1);
    }

    public void setAdapter(@l1b ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.g1;
        if (dataSetObserver == null) {
            this.g1 = new g();
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.g1);
        }
        ak4 ak4Var = this.c;
        if (ak4Var != null) {
            ak4Var.setAdapter(this.b);
        }
    }

    public void setAnchorView(@l1b View view) {
        this.h1 = view;
    }

    public void setAnimationStyle(@qnf int i2) {
        this.u1.setAnimationStyle(i2);
    }

    public void setBackgroundDrawable(@l1b Drawable drawable) {
        this.u1.setBackgroundDrawable(drawable);
    }

    public void setContentWidth(int i2) {
        Drawable background = this.u1.getBackground();
        if (background == null) {
            setWidth(i2);
            return;
        }
        background.getPadding(this.r1);
        Rect rect = this.r1;
        this.e = rect.left + rect.right + i2;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setDropDownAlwaysVisible(boolean z) {
        this.N = z;
    }

    public void setDropDownGravity(int i2) {
        this.M = i2;
    }

    public void setEpicenterBounds(@l1b Rect rect) {
        this.s1 = rect != null ? new Rect(rect) : null;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setForceIgnoreOutsideTouch(boolean z) {
        this.Q = z;
    }

    public void setHeight(int i2) {
        if (i2 < 0 && -2 != i2 && -1 != i2) {
            throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
        }
        this.d = i2;
    }

    public void setHorizontalOffset(int i2) {
        this.f = i2;
    }

    public void setInputMethodMode(int i2) {
        this.u1.setInputMethodMode(i2);
    }

    public void setListSelector(Drawable drawable) {
        this.i1 = drawable;
    }

    public void setModal(boolean z) {
        this.t1 = z;
        this.u1.setFocusable(z);
    }

    public void setOnDismissListener(@l1b PopupWindow.OnDismissListener onDismissListener) {
        this.u1.setOnDismissListener(onDismissListener);
    }

    public void setOnItemClickListener(@l1b AdapterView.OnItemClickListener onItemClickListener) {
        this.j1 = onItemClickListener;
    }

    public void setOnItemSelectedListener(@l1b AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.k1 = onItemSelectedListener;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setOverlapAnchor(boolean z) {
        this.L = true;
        this.H = z;
    }

    public void setPromptPosition(int i2) {
        this.Z = i2;
    }

    public void setPromptView(@l1b View view) {
        boolean zIsShowing = isShowing();
        if (zIsShowing) {
            removePromptView();
        }
        this.Y = view;
        if (zIsShowing) {
            show();
        }
    }

    public void setSelection(int i2) {
        ak4 ak4Var = this.c;
        if (!isShowing() || ak4Var == null) {
            return;
        }
        ak4Var.setListSelectionHidden(false);
        ak4Var.setSelection(i2);
        if (ak4Var.getChoiceMode() != 0) {
            ak4Var.setItemChecked(i2, true);
        }
    }

    public void setSoftInputMode(int i2) {
        this.u1.setSoftInputMode(i2);
    }

    public void setVerticalOffset(int i2) {
        this.m = i2;
        this.F = true;
    }

    public void setWidth(int i2) {
        this.e = i2;
    }

    public void setWindowLayoutType(int i2) {
        this.C = i2;
    }

    @Override // defpackage.tse
    public void show() {
        int iBuildDropDown = buildDropDown();
        boolean zIsInputMethodNotNeeded = isInputMethodNotNeeded();
        gnc.setWindowLayoutType(this.u1, this.C);
        if (this.u1.isShowing()) {
            if (vfh.isAttachedToWindow(getAnchorView())) {
                int width = this.e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = getAnchorView().getWidth();
                }
                int i2 = this.d;
                if (i2 == -1) {
                    if (!zIsInputMethodNotNeeded) {
                        iBuildDropDown = -1;
                    }
                    if (zIsInputMethodNotNeeded) {
                        this.u1.setWidth(this.e == -1 ? -1 : 0);
                        this.u1.setHeight(0);
                    } else {
                        this.u1.setWidth(this.e == -1 ? -1 : 0);
                        this.u1.setHeight(-1);
                    }
                } else if (i2 != -2) {
                    iBuildDropDown = i2;
                }
                this.u1.setOutsideTouchable((this.Q || this.N) ? false : true);
                this.u1.update(getAnchorView(), this.f, this.m, width < 0 ? -1 : width, iBuildDropDown < 0 ? -1 : iBuildDropDown);
                return;
            }
            return;
        }
        int width2 = this.e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = getAnchorView().getWidth();
        }
        int i3 = this.d;
        if (i3 == -1) {
            iBuildDropDown = -1;
        } else if (i3 != -2) {
            iBuildDropDown = i3;
        }
        this.u1.setWidth(width2);
        this.u1.setHeight(iBuildDropDown);
        setPopupClipToScreenEnabled(true);
        this.u1.setOutsideTouchable((this.Q || this.N) ? false : true);
        this.u1.setTouchInterceptor(this.m1);
        if (this.L) {
            gnc.setOverlapAnchor(this.u1, this.H);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = A1;
            if (method != null) {
                try {
                    method.invoke(this.u1, this.s1);
                } catch (Exception e2) {
                    Log.e(v1, "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            e.a(this.u1, this.s1);
        }
        gnc.showAsDropDown(this.u1, getAnchorView(), this.f, this.m, this.M);
        this.c.setSelection(-1);
        if (!this.t1 || this.c.isInTouchMode()) {
            clearListSelection();
        }
        if (this.t1) {
            return;
        }
        this.q1.post(this.o1);
    }

    public ListPopupWindow(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listPopupWindowStyle);
    }

    public ListPopupWindow(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i2) {
        this(context, attributeSet, i2, 0);
    }

    public ListPopupWindow(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i2, @qnf int i3) {
        this.d = -2;
        this.e = -2;
        this.C = 1002;
        this.M = 0;
        this.N = false;
        this.Q = false;
        this.X = Integer.MAX_VALUE;
        this.Z = 0;
        this.l1 = new j();
        this.m1 = new i();
        this.n1 = new h();
        this.o1 = new f();
        this.r1 = new Rect();
        this.a = context;
        this.q1 = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ListPopupWindow, i2, i3);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.m = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.F = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        o20 o20Var = new o20(context, attributeSet, i2, i3);
        this.u1 = o20Var;
        o20Var.setInputMethodMode(1);
    }
}
