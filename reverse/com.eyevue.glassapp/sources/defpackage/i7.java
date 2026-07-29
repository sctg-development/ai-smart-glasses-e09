package defpackage;

import android.R;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class i7 {
    public static final int A = 1;
    public static final int A0 = 32;
    public static final int B = 2;

    @nrf({"MinMaxConstant"})
    public static final int B0 = 50;
    public static final int C = 4;
    public static int C0 = 0;
    public static final int D = 8;
    public static final int E = 16;
    public static final int F = 32;
    public static final int G = 64;
    public static final int H = 128;
    public static final int I = 256;
    public static final int J = 512;
    public static final int K = 1024;
    public static final int L = 2048;
    public static final int M = 4096;
    public static final int N = 8192;
    public static final int O = 16384;
    public static final int P = 32768;
    public static final int Q = 65536;
    public static final int R = 131072;
    public static final int S = 262144;
    public static final int T = 524288;
    public static final int U = 1048576;
    public static final int V = 2097152;
    public static final String W = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";
    public static final String X = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";
    public static final String Y = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";
    public static final String Z = "ACTION_ARGUMENT_SELECTION_START_INT";
    public static final String a0 = "ACTION_ARGUMENT_SELECTION_END_INT";
    public static final String b0 = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";
    public static final String c0 = "android.view.accessibility.action.ARGUMENT_ROW_INT";
    public static final String d = "AccessibilityNodeInfo.roleDescription";
    public static final String d0 = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";
    public static final String e = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";
    public static final String e0 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";
    public static final String f = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";
    public static final String f0 = "ACTION_ARGUMENT_MOVE_WINDOW_X";
    public static final String g = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";
    public static final String g0 = "ACTION_ARGUMENT_MOVE_WINDOW_Y";
    public static final String h = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";

    @nrf({"ActionValue"})
    public static final String h0 = "android.view.accessibility.action.ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT";
    public static final String i = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";
    public static final String i0 = "androidx.core.view.accessibility.action.ARGUMENT_DIRECTION_INT";
    public static final String j = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
    public static final String j0 = "androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT";
    public static final String k = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";
    public static final int k0 = 1;
    public static final String l = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";
    public static final int l0 = 2;
    public static final String m = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";
    public static final int m0 = 1;
    public static final String n = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY";
    public static final int n0 = 2;
    public static final String o = "androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY";
    public static final int o0 = 4;
    public static final String p = "androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY";
    public static final int p0 = 8;
    public static final String q = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY";
    public static final int q0 = 16;
    public static final String r = "androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY";
    public static final String r0 = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY";
    public static final int s = 1;
    public static final String s0 = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX";
    public static final int t = 2;
    public static final String t0 = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH";
    public static final int u = 4;
    public static final int u0 = 20000;
    public static final int v = 8;
    public static final int v0 = 1;
    public static final int w = 32;
    public static final int w0 = 2;
    public static final int x = 64;
    public static final int x0 = 4;
    public static final int y = 8388608;
    public static final int y0 = 8;
    public static final int z = 67108864;
    public static final int z0 = 16;
    public final AccessibilityNodeInfo a;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public int b = -1;
    public int c = -1;

    public static class a {
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;

        @kya
        public static final a H;

        @kya
        public static final a I;

        @kya
        public static final a J;

        @kya
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;

        @kya
        public static final a Q;

        @kya
        public static final a R;

        @kya
        public static final a S;

        @kya
        public static final a T;

        @kya
        public static final a U;

        @kya
        public static final a V;

        @tpb(markerClass = {we1.b.class})
        @kya
        public static final a W;
        public static final String e = "A11yActionCompat";
        public final Object a;
        public final int b;
        public final Class<? extends q7.a> c;

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public final q7 d;
        public static final a f = new a(1, null);
        public static final a g = new a(2, null);
        public static final a h = new a(4, null);
        public static final a i = new a(8, null);
        public static final a j = new a(16, null);
        public static final a k = new a(32, null);
        public static final a l = new a(64, null);
        public static final a m = new a(128, null);
        public static final a n = new a(256, (CharSequence) null, (Class<? extends q7.a>) q7.b.class);
        public static final a o = new a(512, (CharSequence) null, (Class<? extends q7.a>) q7.b.class);
        public static final a p = new a(1024, (CharSequence) null, (Class<? extends q7.a>) q7.c.class);
        public static final a q = new a(2048, (CharSequence) null, (Class<? extends q7.a>) q7.c.class);
        public static final a r = new a(4096, null);
        public static final a s = new a(8192, null);
        public static final a t = new a(16384, null);
        public static final a u = new a(32768, null);
        public static final a v = new a(65536, null);
        public static final a w = new a(131072, (CharSequence) null, (Class<? extends q7.a>) q7.g.class);
        public static final a x = new a(262144, null);
        public static final a y = new a(524288, null);
        public static final a z = new a(1048576, null);
        public static final a A = new a(2097152, (CharSequence) null, (Class<? extends q7.a>) q7.h.class);

        static {
            int i2 = Build.VERSION.SDK_INT;
            B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, q7.e.class);
            D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            G = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            H = new a(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            I = new a(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            J = new a(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            K = new a(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, q7.f.class);
            N = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, q7.d.class);
            O = new a(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            P = new a(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            Q = new a(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            R = new a(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            S = new a(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            T = new a(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            U = new a(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            V = new a(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            W = new a(i2 >= 34 ? e.getActionScrollInDirection() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i2, CharSequence charSequence) {
            this(null, i2, charSequence, null, null);
        }

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public a createReplacementAction(CharSequence charSequence, q7 q7Var) {
            return new a(null, this.b, charSequence, q7Var, this.c);
        }

        public boolean equals(@l1b Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.a;
            if (obj2 == null) {
                return aVar.a == null;
            }
            return obj2.equals(aVar.a);
        }

        public int getId() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getId();
        }

        public CharSequence getLabel() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getLabel();
        }

        public int hashCode() {
            Object obj = this.a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public boolean perform(View view, Bundle bundle) {
            if (this.d == null) {
                return false;
            }
            Class<? extends q7.a> cls = this.c;
            q7.a aVar = null;
            if (cls != null) {
                try {
                    q7.a aVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    try {
                        aVarNewInstance.setBundle(bundle);
                        aVar = aVarNewInstance;
                    } catch (Exception e2) {
                        e = e2;
                        aVar = aVarNewInstance;
                        Class<? extends q7.a> cls2 = this.c;
                        Log.e(e, "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            return this.d.perform(view, aVar);
        }

        @kya
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strA = i7.a(this.b);
            if (strA.equals("ACTION_UNKNOWN") && getLabel() != null) {
                strA = getLabel().toString();
            }
            sb.append(strA);
            return sb.toString();
        }

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public a(int i2, CharSequence charSequence, q7 q7Var) {
            this(null, i2, charSequence, q7Var, null);
        }

        public a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i2, CharSequence charSequence, Class<? extends q7.a> cls) {
            this(null, i2, charSequence, null, cls);
        }

        public a(Object obj, int i2, CharSequence charSequence, q7 q7Var, Class<? extends q7.a> cls) {
            this.b = i2;
            this.d = q7Var;
            if (obj == null) {
                this.a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
            } else {
                this.a = obj;
            }
            this.c = cls;
        }
    }

    @smd(21)
    public static class b {
        private b() {
        }

        @la4
        public static g createCollectionItemInfo(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
        }
    }

    @smd(30)
    public static class c {
        private c() {
        }

        @la4
        public static Object createRangeInfo(int i, float f, float f2, float f3) {
            return new AccessibilityNodeInfo.RangeInfo(i, f, f2, f3);
        }

        @la4
        public static CharSequence getStateDescription(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        @la4
        public static void setStateDescription(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    @smd(33)
    public static class d {
        private d() {
        }

        @la4
        public static g buildCollectionItemInfoCompat(boolean z, int i, int i2, int i3, int i4, boolean z2, String str, String str2) {
            return new g(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z).setColumnIndex(i).setRowIndex(i2).setColumnSpan(i3).setRowSpan(i4).setSelected(z2).setRowTitle(str).setColumnTitle(str2).build());
        }

        @la4
        public static i7 getChild(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2) {
            return i7.b(accessibilityNodeInfo.getChild(i, i2));
        }

        @la4
        public static String getCollectionItemColumnTitle(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
        }

        @la4
        public static String getCollectionItemRowTitle(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
        }

        @la4
        public static AccessibilityNodeInfo.ExtraRenderingInfo getExtraRenderingInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtraRenderingInfo();
        }

        @la4
        public static i7 getParent(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
            return i7.b(accessibilityNodeInfo.getParent(i));
        }

        @la4
        public static String getUniqueId(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        @la4
        public static boolean isTextSelectable(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        @la4
        public static void setTextSelectable(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
            accessibilityNodeInfo.setTextSelectable(z);
        }

        @la4
        public static void setUniqueId(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
            accessibilityNodeInfo.setUniqueId(str);
        }
    }

    @smd(34)
    public static class e {
        private e() {
        }

        @la4
        public static AccessibilityNodeInfo.AccessibilityAction getActionScrollInDirection() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        @la4
        public static void getBoundsInWindow(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        @la4
        public static CharSequence getContainerTitle(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        @la4
        public static long getMinDurationBetweenContentChangeMillis(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
        }

        @la4
        public static boolean hasRequestInitialAccessibilityFocus(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
        }

        @la4
        public static boolean isAccessibilityDataSensitive(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        @la4
        public static void setAccessibilityDataSensitive(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z);
        }

        @la4
        public static void setBoundsInWindow(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.setBoundsInWindow(rect);
        }

        @la4
        public static void setContainerTitle(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setContainerTitle(charSequence);
        }

        @la4
        public static void setMinDurationBetweenContentChangeMillis(AccessibilityNodeInfo accessibilityNodeInfo, long j) {
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j));
        }

        @la4
        public static void setQueryFromAppProcessEnabled(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z) {
            accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z);
        }

        @la4
        public static void setRequestInitialAccessibilityFocus(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
            accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z);
        }
    }

    public static class f {
        public static final int b = 0;
        public static final int c = 1;
        public static final int d = 2;
        public final Object a;

        public f(Object obj) {
            this.a = obj;
        }

        public static f obtain(int i, int i2, boolean z, int i3) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
        }

        public int getColumnCount() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.a).getColumnCount();
        }

        public int getRowCount() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.a).getRowCount();
        }

        public int getSelectionMode() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.a).getSelectionMode();
        }

        public boolean isHierarchical() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.a).isHierarchical();
        }

        public static f obtain(int i, int i2, boolean z) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
        }
    }

    public static class g {
        public final Object a;

        public static final class a {
            public boolean a;
            public int b;
            public int c;
            public int d;
            public int e;
            public boolean f;
            public String g;
            public String h;

            @kya
            public g build() {
                return Build.VERSION.SDK_INT >= 33 ? d.buildCollectionItemInfoCompat(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h) : b.createCollectionItemInfo(this.c, this.e, this.b, this.d, this.a, this.f);
            }

            @kya
            public a setColumnIndex(int i) {
                this.b = i;
                return this;
            }

            @kya
            public a setColumnSpan(int i) {
                this.d = i;
                return this;
            }

            @kya
            public a setColumnTitle(@l1b String str) {
                this.h = str;
                return this;
            }

            @kya
            public a setHeading(boolean z) {
                this.a = z;
                return this;
            }

            @kya
            public a setRowIndex(int i) {
                this.c = i;
                return this;
            }

            @kya
            public a setRowSpan(int i) {
                this.e = i;
                return this;
            }

            @kya
            public a setRowTitle(@l1b String str) {
                this.g = str;
                return this;
            }

            @kya
            public a setSelected(boolean z) {
                this.f = z;
                return this;
            }
        }

        public g(Object obj) {
            this.a = obj;
        }

        public static g obtain(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
        }

        public int getColumnIndex() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.a).getColumnIndex();
        }

        public int getColumnSpan() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.a).getColumnSpan();
        }

        @l1b
        public String getColumnTitle() {
            if (Build.VERSION.SDK_INT >= 33) {
                return d.getCollectionItemColumnTitle(this.a);
            }
            return null;
        }

        public int getRowIndex() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.a).getRowIndex();
        }

        public int getRowSpan() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.a).getRowSpan();
        }

        @l1b
        public String getRowTitle() {
            if (Build.VERSION.SDK_INT >= 33) {
                return d.getCollectionItemRowTitle(this.a);
            }
            return null;
        }

        @Deprecated
        public boolean isHeading() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.a).isHeading();
        }

        public boolean isSelected() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.a).isSelected();
        }

        public static g obtain(int i, int i2, int i3, int i4, boolean z) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
        }
    }

    @Deprecated
    public i7(Object obj) {
        this.a = (AccessibilityNodeInfo) obj;
    }

    public static String a(int i2) {
        if (i2 == 1) {
            return "ACTION_FOCUS";
        }
        if (i2 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i2) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i2) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i2) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i2) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private void addSpanLocationToExtras(ClickableSpan clickableSpan, Spanned spanned, int i2) {
        extrasIntList(j).add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        extrasIntList(k).add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        extrasIntList(l).add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        extrasIntList(i).add(Integer.valueOf(i2));
    }

    public static i7 b(Object obj) {
        if (obj != null) {
            return new i7(obj);
        }
        return null;
    }

    private void clearExtrasSpans() {
        this.a.getExtras().remove(j);
        this.a.getExtras().remove(k);
        this.a.getExtras().remove(l);
        this.a.getExtras().remove(i);
    }

    private List<Integer> extrasIntList(String str) {
        ArrayList<Integer> integerArrayList = this.a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private boolean getBooleanProperty(int i2) {
        Bundle extras = getExtras();
        return extras != null && (extras.getInt(h, 0) & i2) == i2;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static ClickableSpan[] getClickableSpans(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray<WeakReference<ClickableSpan>> getOrCreateSpansFromViewTags(View view) {
        SparseArray<WeakReference<ClickableSpan>> spansFromViewTags = getSpansFromViewTags(view);
        if (spansFromViewTags != null) {
            return spansFromViewTags;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(androidx.core.R.id.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    private SparseArray<WeakReference<ClickableSpan>> getSpansFromViewTags(View view) {
        return (SparseArray) view.getTag(androidx.core.R.id.tag_accessibility_clickable_spans);
    }

    private boolean hasSpans() {
        return !extrasIntList(j).isEmpty();
    }

    private int idForClickableSpan(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                if (clickableSpan.equals(sparseArray.valueAt(i2).get())) {
                    return sparseArray.keyAt(i2);
                }
            }
        }
        int i3 = C0;
        C0 = i3 + 1;
        return i3;
    }

    public static i7 obtain(View view) {
        return wrap(AccessibilityNodeInfo.obtain(view));
    }

    private void removeCollectedSpans(View view) {
        SparseArray<WeakReference<ClickableSpan>> spansFromViewTags = getSpansFromViewTags(view);
        if (spansFromViewTags != null) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < spansFromViewTags.size(); i2++) {
                if (spansFromViewTags.valueAt(i2).get() == null) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                spansFromViewTags.remove(((Integer) arrayList.get(i3)).intValue());
            }
        }
    }

    private void setBooleanProperty(int i2, boolean z2) {
        Bundle extras = getExtras();
        if (extras != null) {
            int i3 = extras.getInt(h, 0) & (~i2);
            if (!z2) {
                i2 = 0;
            }
            extras.putInt(h, i2 | i3);
        }
    }

    public static i7 wrap(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
        return new i7(accessibilityNodeInfo);
    }

    public void addAction(int i2) {
        this.a.addAction(i2);
    }

    public void addChild(View view) {
        this.a.addChild(view);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void addSpansToExtras(CharSequence charSequence, View view) {
    }

    public boolean canOpenPopup() {
        return this.a.canOpenPopup();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i7)) {
            return false;
        }
        i7 i7Var = (i7) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        if (accessibilityNodeInfo == null) {
            if (i7Var.a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(i7Var.a)) {
            return false;
        }
        return this.c == i7Var.c && this.b == i7Var.b;
    }

    public List<i7> findAccessibilityNodeInfosByText(String str) {
        ArrayList arrayList = new ArrayList();
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = this.a.findAccessibilityNodeInfosByText(str);
        int size = listFindAccessibilityNodeInfosByText.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(wrap(listFindAccessibilityNodeInfosByText.get(i2)));
        }
        return arrayList;
    }

    public List<i7> findAccessibilityNodeInfosByViewId(String str) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = this.a.findAccessibilityNodeInfosByViewId(str);
        ArrayList arrayList = new ArrayList();
        Iterator<AccessibilityNodeInfo> it = listFindAccessibilityNodeInfosByViewId.iterator();
        while (it.hasNext()) {
            arrayList.add(wrap(it.next()));
        }
        return arrayList;
    }

    public i7 findFocus(int i2) {
        return b(this.a.findFocus(i2));
    }

    public i7 focusSearch(int i2) {
        return b(this.a.focusSearch(i2));
    }

    public List<a> getActionList() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.a.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new a(actionList.get(i2)));
        }
        return arrayList;
    }

    @Deprecated
    public int getActions() {
        return this.a.getActions();
    }

    @kya
    public List<String> getAvailableExtraData() {
        return this.a.getAvailableExtraData();
    }

    @Deprecated
    public void getBoundsInParent(Rect rect) {
        this.a.getBoundsInParent(rect);
    }

    public void getBoundsInScreen(Rect rect) {
        this.a.getBoundsInScreen(rect);
    }

    public void getBoundsInWindow(@kya Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.getBoundsInWindow(this.a, rect);
            return;
        }
        Rect rect2 = (Rect) this.a.getExtras().getParcelable(q);
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public i7 getChild(int i2) {
        return b(this.a.getChild(i2));
    }

    public int getChildCount() {
        return this.a.getChildCount();
    }

    public CharSequence getClassName() {
        return this.a.getClassName();
    }

    public f getCollectionInfo() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.a.getCollectionInfo();
        if (collectionInfo != null) {
            return new f(collectionInfo);
        }
        return null;
    }

    public g getCollectionItemInfo() {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = this.a.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            return new g(collectionItemInfo);
        }
        return null;
    }

    @l1b
    public CharSequence getContainerTitle() {
        return Build.VERSION.SDK_INT >= 34 ? e.getContainerTitle(this.a) : this.a.getExtras().getCharSequence(p);
    }

    public CharSequence getContentDescription() {
        return this.a.getContentDescription();
    }

    public int getDrawingOrder() {
        return this.a.getDrawingOrder();
    }

    public CharSequence getError() {
        return this.a.getError();
    }

    @l1b
    public AccessibilityNodeInfo.ExtraRenderingInfo getExtraRenderingInfo() {
        if (Build.VERSION.SDK_INT >= 33) {
            return d.getExtraRenderingInfo(this.a);
        }
        return null;
    }

    public Bundle getExtras() {
        return this.a.getExtras();
    }

    @l1b
    public CharSequence getHintText() {
        return this.a.getHintText();
    }

    @Deprecated
    public Object getInfo() {
        return this.a;
    }

    public int getInputType() {
        return this.a.getInputType();
    }

    public i7 getLabelFor() {
        return b(this.a.getLabelFor());
    }

    public i7 getLabeledBy() {
        return b(this.a.getLabeledBy());
    }

    public int getLiveRegion() {
        return this.a.getLiveRegion();
    }

    public int getMaxTextLength() {
        return this.a.getMaxTextLength();
    }

    public long getMinDurationBetweenContentChangesMillis() {
        return Build.VERSION.SDK_INT >= 34 ? e.getMinDurationBetweenContentChangeMillis(this.a) : this.a.getExtras().getLong(r);
    }

    public int getMovementGranularities() {
        return this.a.getMovementGranularities();
    }

    public CharSequence getPackageName() {
        return this.a.getPackageName();
    }

    @l1b
    public CharSequence getPaneTitle() {
        return Build.VERSION.SDK_INT >= 28 ? this.a.getPaneTitle() : this.a.getExtras().getCharSequence(e);
    }

    public i7 getParent() {
        return b(this.a.getParent());
    }

    public h getRangeInfo() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = this.a.getRangeInfo();
        if (rangeInfo != null) {
            return new h(rangeInfo);
        }
        return null;
    }

    @l1b
    public CharSequence getRoleDescription() {
        return this.a.getExtras().getCharSequence(d);
    }

    @l1b
    public CharSequence getStateDescription() {
        return Build.VERSION.SDK_INT >= 30 ? c.getStateDescription(this.a) : this.a.getExtras().getCharSequence(n);
    }

    public CharSequence getText() {
        if (!hasSpans()) {
            return this.a.getText();
        }
        List<Integer> listExtrasIntList = extrasIntList(j);
        List<Integer> listExtrasIntList2 = extrasIntList(k);
        List<Integer> listExtrasIntList3 = extrasIntList(l);
        List<Integer> listExtrasIntList4 = extrasIntList(i);
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.a.getText(), 0, this.a.getText().length()));
        for (int i2 = 0; i2 < listExtrasIntList.size(); i2++) {
            spannableString.setSpan(new f6(listExtrasIntList4.get(i2).intValue(), this, getExtras().getInt(m)), listExtrasIntList.get(i2).intValue(), listExtrasIntList2.get(i2).intValue(), listExtrasIntList3.get(i2).intValue());
        }
        return spannableString;
    }

    public int getTextSelectionEnd() {
        return this.a.getTextSelectionEnd();
    }

    public int getTextSelectionStart() {
        return this.a.getTextSelectionStart();
    }

    @l1b
    public CharSequence getTooltipText() {
        return Build.VERSION.SDK_INT >= 28 ? this.a.getTooltipText() : this.a.getExtras().getCharSequence(f);
    }

    @l1b
    public i getTouchDelegateInfo() {
        AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo;
        if (Build.VERSION.SDK_INT < 29 || (touchDelegateInfo = this.a.getTouchDelegateInfo()) == null) {
            return null;
        }
        return new i(touchDelegateInfo);
    }

    public i7 getTraversalAfter() {
        return b(this.a.getTraversalAfter());
    }

    public i7 getTraversalBefore() {
        return b(this.a.getTraversalBefore());
    }

    @l1b
    public String getUniqueId() {
        return Build.VERSION.SDK_INT >= 33 ? d.getUniqueId(this.a) : this.a.getExtras().getString(o);
    }

    public String getViewIdResourceName() {
        return this.a.getViewIdResourceName();
    }

    public r7 getWindow() {
        return r7.a(this.a.getWindow());
    }

    public int getWindowId() {
        return this.a.getWindowId();
    }

    @nrf({"KotlinPropertyAccess"})
    public boolean hasRequestInitialAccessibilityFocus() {
        return Build.VERSION.SDK_INT >= 34 ? e.hasRequestInitialAccessibilityFocus(this.a) : getBooleanProperty(32);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public boolean isAccessibilityDataSensitive() {
        return Build.VERSION.SDK_INT >= 34 ? e.isAccessibilityDataSensitive(this.a) : getBooleanProperty(64);
    }

    public boolean isAccessibilityFocused() {
        return this.a.isAccessibilityFocused();
    }

    public boolean isCheckable() {
        return this.a.isCheckable();
    }

    public boolean isChecked() {
        return this.a.isChecked();
    }

    public boolean isClickable() {
        return this.a.isClickable();
    }

    public boolean isContentInvalid() {
        return this.a.isContentInvalid();
    }

    public boolean isContextClickable() {
        return this.a.isContextClickable();
    }

    public boolean isDismissable() {
        return this.a.isDismissable();
    }

    public boolean isEditable() {
        return this.a.isEditable();
    }

    public boolean isEnabled() {
        return this.a.isEnabled();
    }

    public boolean isFocusable() {
        return this.a.isFocusable();
    }

    public boolean isFocused() {
        return this.a.isFocused();
    }

    public boolean isGranularScrollingSupported() {
        return getBooleanProperty(67108864);
    }

    public boolean isHeading() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.a.isHeading();
        }
        if (getBooleanProperty(2)) {
            return true;
        }
        g collectionItemInfo = getCollectionItemInfo();
        return collectionItemInfo != null && collectionItemInfo.isHeading();
    }

    public boolean isImportantForAccessibility() {
        return this.a.isImportantForAccessibility();
    }

    public boolean isLongClickable() {
        return this.a.isLongClickable();
    }

    public boolean isMultiLine() {
        return this.a.isMultiLine();
    }

    public boolean isPassword() {
        return this.a.isPassword();
    }

    public boolean isScreenReaderFocusable() {
        return Build.VERSION.SDK_INT >= 28 ? this.a.isScreenReaderFocusable() : getBooleanProperty(1);
    }

    public boolean isScrollable() {
        return this.a.isScrollable();
    }

    public boolean isSelected() {
        return this.a.isSelected();
    }

    public boolean isShowingHintText() {
        return this.a.isShowingHintText();
    }

    public boolean isTextEntryKey() {
        return Build.VERSION.SDK_INT >= 29 ? this.a.isTextEntryKey() : getBooleanProperty(8);
    }

    public boolean isTextSelectable() {
        return Build.VERSION.SDK_INT >= 33 ? d.isTextSelectable(this.a) : getBooleanProperty(8388608);
    }

    public boolean isVisibleToUser() {
        return this.a.isVisibleToUser();
    }

    public boolean performAction(int i2) {
        return this.a.performAction(i2);
    }

    @Deprecated
    public void recycle() {
    }

    public boolean refresh() {
        return this.a.refresh();
    }

    public boolean removeAction(a aVar) {
        return this.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.a);
    }

    public boolean removeChild(View view) {
        return this.a.removeChild(view);
    }

    public void setAccessibilityDataSensitive(boolean z2) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.setAccessibilityDataSensitive(this.a, z2);
        } else {
            setBooleanProperty(64, z2);
        }
    }

    public void setAccessibilityFocused(boolean z2) {
        this.a.setAccessibilityFocused(z2);
    }

    public void setAvailableExtraData(@kya List<String> list) {
        this.a.setAvailableExtraData(list);
    }

    @Deprecated
    public void setBoundsInParent(Rect rect) {
        this.a.setBoundsInParent(rect);
    }

    public void setBoundsInScreen(Rect rect) {
        this.a.setBoundsInScreen(rect);
    }

    public void setBoundsInWindow(@kya Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.setBoundsInWindow(this.a, rect);
        } else {
            this.a.getExtras().putParcelable(q, rect);
        }
    }

    public void setCanOpenPopup(boolean z2) {
        this.a.setCanOpenPopup(z2);
    }

    public void setCheckable(boolean z2) {
        this.a.setCheckable(z2);
    }

    public void setChecked(boolean z2) {
        this.a.setChecked(z2);
    }

    public void setClassName(CharSequence charSequence) {
        this.a.setClassName(charSequence);
    }

    public void setClickable(boolean z2) {
        this.a.setClickable(z2);
    }

    public void setCollectionInfo(Object obj) {
        this.a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((f) obj).a);
    }

    public void setCollectionItemInfo(Object obj) {
        this.a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((g) obj).a);
    }

    public void setContainerTitle(@l1b CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.setContainerTitle(this.a, charSequence);
        } else {
            this.a.getExtras().putCharSequence(p, charSequence);
        }
    }

    public void setContentDescription(CharSequence charSequence) {
        this.a.setContentDescription(charSequence);
    }

    public void setContentInvalid(boolean z2) {
        this.a.setContentInvalid(z2);
    }

    public void setContextClickable(boolean z2) {
        this.a.setContextClickable(z2);
    }

    public void setDismissable(boolean z2) {
        this.a.setDismissable(z2);
    }

    public void setDrawingOrder(int i2) {
        this.a.setDrawingOrder(i2);
    }

    public void setEditable(boolean z2) {
        this.a.setEditable(z2);
    }

    public void setEnabled(boolean z2) {
        this.a.setEnabled(z2);
    }

    public void setError(CharSequence charSequence) {
        this.a.setError(charSequence);
    }

    public void setFocusable(boolean z2) {
        this.a.setFocusable(z2);
    }

    public void setFocused(boolean z2) {
        this.a.setFocused(z2);
    }

    public void setGranularScrollingSupported(boolean z2) {
        setBooleanProperty(67108864, z2);
    }

    public void setHeading(boolean z2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.a.setHeading(z2);
        } else {
            setBooleanProperty(2, z2);
        }
    }

    public void setHintText(@l1b CharSequence charSequence) {
        this.a.setHintText(charSequence);
    }

    public void setImportantForAccessibility(boolean z2) {
        this.a.setImportantForAccessibility(z2);
    }

    public void setInputType(int i2) {
        this.a.setInputType(i2);
    }

    public void setLabelFor(View view) {
        this.a.setLabelFor(view);
    }

    public void setLabeledBy(View view) {
        this.a.setLabeledBy(view);
    }

    public void setLiveRegion(int i2) {
        this.a.setLiveRegion(i2);
    }

    public void setLongClickable(boolean z2) {
        this.a.setLongClickable(z2);
    }

    public void setMaxTextLength(int i2) {
        this.a.setMaxTextLength(i2);
    }

    public void setMinDurationBetweenContentChangesMillis(long j2) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.setMinDurationBetweenContentChangeMillis(this.a, j2);
        } else {
            this.a.getExtras().putLong(r, j2);
        }
    }

    public void setMovementGranularities(int i2) {
        this.a.setMovementGranularities(i2);
    }

    public void setMultiLine(boolean z2) {
        this.a.setMultiLine(z2);
    }

    public void setPackageName(CharSequence charSequence) {
        this.a.setPackageName(charSequence);
    }

    public void setPaneTitle(@l1b CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.a.setPaneTitle(charSequence);
        } else {
            this.a.getExtras().putCharSequence(e, charSequence);
        }
    }

    public void setParent(View view) {
        this.b = -1;
        this.a.setParent(view);
    }

    public void setPassword(boolean z2) {
        this.a.setPassword(z2);
    }

    public void setQueryFromAppProcessEnabled(@kya View view, boolean z2) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.setQueryFromAppProcessEnabled(this.a, view, z2);
        }
    }

    public void setRangeInfo(h hVar) {
        this.a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) hVar.a);
    }

    @nrf({"GetterSetterNames"})
    public void setRequestInitialAccessibilityFocus(boolean z2) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.setRequestInitialAccessibilityFocus(this.a, z2);
        } else {
            setBooleanProperty(32, z2);
        }
    }

    public void setRoleDescription(@l1b CharSequence charSequence) {
        this.a.getExtras().putCharSequence(d, charSequence);
    }

    public void setScreenReaderFocusable(boolean z2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.a.setScreenReaderFocusable(z2);
        } else {
            setBooleanProperty(1, z2);
        }
    }

    public void setScrollable(boolean z2) {
        this.a.setScrollable(z2);
    }

    public void setSelected(boolean z2) {
        this.a.setSelected(z2);
    }

    public void setShowingHintText(boolean z2) {
        this.a.setShowingHintText(z2);
    }

    public void setSource(View view) {
        this.c = -1;
        this.a.setSource(view);
    }

    public void setStateDescription(@l1b CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.setStateDescription(this.a, charSequence);
        } else {
            this.a.getExtras().putCharSequence(n, charSequence);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextEntryKey(boolean z2) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.a.setTextEntryKey(z2);
        } else {
            setBooleanProperty(8, z2);
        }
    }

    public void setTextSelectable(boolean z2) {
        if (Build.VERSION.SDK_INT >= 33) {
            d.setTextSelectable(this.a, z2);
        } else {
            setBooleanProperty(8388608, z2);
        }
    }

    public void setTextSelection(int i2, int i3) {
        this.a.setTextSelection(i2, i3);
    }

    public void setTooltipText(@l1b CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.a.setTooltipText(charSequence);
        } else {
            this.a.getExtras().putCharSequence(f, charSequence);
        }
    }

    public void setTouchDelegateInfo(@kya i iVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.a.setTouchDelegateInfo(iVar.a);
        }
    }

    public void setTraversalAfter(View view) {
        this.a.setTraversalAfter(view);
    }

    public void setTraversalBefore(View view) {
        this.a.setTraversalBefore(view);
    }

    public void setUniqueId(@l1b String str) {
        if (Build.VERSION.SDK_INT >= 33) {
            d.setUniqueId(this.a, str);
        } else {
            this.a.getExtras().putString(o, str);
        }
    }

    public void setViewIdResourceName(String str) {
        this.a.setViewIdResourceName(str);
    }

    public void setVisibleToUser(boolean z2) {
        this.a.setVisibleToUser(z2);
    }

    @kya
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        getBoundsInParent(rect);
        sb.append("; boundsInParent: " + rect);
        getBoundsInScreen(rect);
        sb.append("; boundsInScreen: " + rect);
        getBoundsInWindow(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(getPackageName());
        sb.append("; className: ");
        sb.append(getClassName());
        sb.append("; text: ");
        sb.append(getText());
        sb.append("; error: ");
        sb.append(getError());
        sb.append("; maxTextLength: ");
        sb.append(getMaxTextLength());
        sb.append("; stateDescription: ");
        sb.append(getStateDescription());
        sb.append("; contentDescription: ");
        sb.append(getContentDescription());
        sb.append("; tooltipText: ");
        sb.append(getTooltipText());
        sb.append("; viewIdResName: ");
        sb.append(getViewIdResourceName());
        sb.append("; uniqueId: ");
        sb.append(getUniqueId());
        sb.append("; checkable: ");
        sb.append(isCheckable());
        sb.append("; checked: ");
        sb.append(isChecked());
        sb.append("; focusable: ");
        sb.append(isFocusable());
        sb.append("; focused: ");
        sb.append(isFocused());
        sb.append("; selected: ");
        sb.append(isSelected());
        sb.append("; clickable: ");
        sb.append(isClickable());
        sb.append("; longClickable: ");
        sb.append(isLongClickable());
        sb.append("; contextClickable: ");
        sb.append(isContextClickable());
        sb.append("; enabled: ");
        sb.append(isEnabled());
        sb.append("; password: ");
        sb.append(isPassword());
        sb.append("; scrollable: " + isScrollable());
        sb.append("; containerTitle: ");
        sb.append(getContainerTitle());
        sb.append("; granularScrollingSupported: ");
        sb.append(isGranularScrollingSupported());
        sb.append("; importantForAccessibility: ");
        sb.append(isImportantForAccessibility());
        sb.append("; visible: ");
        sb.append(isVisibleToUser());
        sb.append("; isTextSelectable: ");
        sb.append(isTextSelectable());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(isAccessibilityDataSensitive());
        sb.append("; [");
        List<a> actionList = getActionList();
        for (int i2 = 0; i2 < actionList.size(); i2++) {
            a aVar = actionList.get(i2);
            String strA = a(aVar.getId());
            if (strA.equals("ACTION_UNKNOWN") && aVar.getLabel() != null) {
                strA = aVar.getLabel().toString();
            }
            sb.append(strA);
            if (i2 != actionList.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public AccessibilityNodeInfo unwrap() {
        return this.a;
    }

    public static class h {
        public static final int b = 0;
        public static final int c = 1;
        public static final int d = 2;
        public final Object a;

        public h(Object obj) {
            this.a = obj;
        }

        public static h obtain(int i, float f, float f2, float f3) {
            return new h(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3));
        }

        public float getCurrent() {
            return ((AccessibilityNodeInfo.RangeInfo) this.a).getCurrent();
        }

        public float getMax() {
            return ((AccessibilityNodeInfo.RangeInfo) this.a).getMax();
        }

        public float getMin() {
            return ((AccessibilityNodeInfo.RangeInfo) this.a).getMin();
        }

        public int getType() {
            return ((AccessibilityNodeInfo.RangeInfo) this.a).getType();
        }

        public h(int i, float f, float f2, float f3) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.a = c.createRangeInfo(i, f, f2, f3);
            } else {
                this.a = AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3);
            }
        }
    }

    public static i7 obtain(View view, int i2) {
        return b(AccessibilityNodeInfo.obtain(view, i2));
    }

    public void addAction(a aVar) {
        this.a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.a);
    }

    public void addChild(View view, int i2) {
        this.a.addChild(view, i2);
    }

    @l1b
    public i7 getChild(int i2, int i3) {
        return Build.VERSION.SDK_INT >= 33 ? d.getChild(this.a, i2, i3) : getChild(i2);
    }

    @l1b
    public i7 getParent(int i2) {
        return Build.VERSION.SDK_INT >= 33 ? d.getParent(this.a, i2) : getParent();
    }

    public boolean performAction(int i2, Bundle bundle) {
        return this.a.performAction(i2, bundle);
    }

    public boolean removeChild(View view, int i2) {
        return this.a.removeChild(view, i2);
    }

    public void setLabelFor(View view, int i2) {
        this.a.setLabelFor(view, i2);
    }

    public void setLabeledBy(View view, int i2) {
        this.a.setLabeledBy(view, i2);
    }

    public void setTraversalAfter(View view, int i2) {
        this.a.setTraversalAfter(view, i2);
    }

    public void setTraversalBefore(View view, int i2) {
        this.a.setTraversalBefore(view, i2);
    }

    public void setParent(View view, int i2) {
        this.b = i2;
        this.a.setParent(view, i2);
    }

    public void setSource(View view, int i2) {
        this.c = i2;
        this.a.setSource(view, i2);
    }

    public static final class i {
        public final AccessibilityNodeInfo.TouchDelegateInfo a;

        public i(@kya Map<Region, View> map) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.a = m7.a(map);
            } else {
                this.a = null;
            }
        }

        @l1b
        public Region getRegionAt(@nu7(from = 0) int i) {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.a.getRegionAt(i);
            }
            return null;
        }

        @nu7(from = 0)
        public int getRegionCount() {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.a.getRegionCount();
            }
            return 0;
        }

        @l1b
        public i7 getTargetForRegion(@kya Region region) {
            AccessibilityNodeInfo targetForRegion;
            if (Build.VERSION.SDK_INT < 29 || (targetForRegion = this.a.getTargetForRegion(region)) == null) {
                return null;
            }
            return i7.wrap(targetForRegion);
        }

        public i(@kya AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo) {
            this.a = touchDelegateInfo;
        }
    }

    public static i7 obtain() {
        return wrap(AccessibilityNodeInfo.obtain());
    }

    private i7(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.a = accessibilityNodeInfo;
    }

    public static i7 obtain(i7 i7Var) {
        return wrap(AccessibilityNodeInfo.obtain(i7Var.a));
    }
}
