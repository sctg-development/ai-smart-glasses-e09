package defpackage;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class n7 {
    public static final int b = -1;

    @l1b
    public final Object a;

    public static class a extends AccessibilityNodeProvider {
        public final n7 a;

        public a(n7 n7Var) {
            this.a = n7Var;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            i7 i7VarCreateAccessibilityNodeInfo = this.a.createAccessibilityNodeInfo(i);
            if (i7VarCreateAccessibilityNodeInfo == null) {
                return null;
            }
            return i7VarCreateAccessibilityNodeInfo.unwrap();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<i7> listFindAccessibilityNodeInfosByText = this.a.findAccessibilityNodeInfosByText(str, i);
            if (listFindAccessibilityNodeInfosByText == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listFindAccessibilityNodeInfosByText.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(listFindAccessibilityNodeInfosByText.get(i2).unwrap());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            i7 i7VarFindFocus = this.a.findFocus(i);
            if (i7VarFindFocus == null) {
                return null;
            }
            return i7VarFindFocus.unwrap();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.a.performAction(i, i2, bundle);
        }
    }

    @smd(26)
    public static class b extends a {
        public b(n7 n7Var) {
            super(n7Var);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.a.addExtraDataToAccessibilityNodeInfo(i, i7.wrap(accessibilityNodeInfo), str, bundle);
        }
    }

    public n7() {
        this.a = new b(this);
    }

    public void addExtraDataToAccessibilityNodeInfo(int i, @kya i7 i7Var, @kya String str, @l1b Bundle bundle) {
    }

    @l1b
    public i7 createAccessibilityNodeInfo(int i) {
        return null;
    }

    @l1b
    public List<i7> findAccessibilityNodeInfosByText(@kya String str, int i) {
        return null;
    }

    @l1b
    public i7 findFocus(int i) {
        return null;
    }

    @l1b
    public Object getProvider() {
        return this.a;
    }

    public boolean performAction(int i, int i2, @l1b Bundle bundle) {
        return false;
    }

    public n7(@l1b Object obj) {
        this.a = obj;
    }
}
