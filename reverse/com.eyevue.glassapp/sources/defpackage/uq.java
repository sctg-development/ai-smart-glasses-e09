package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uq {

    public static final class a extends ah8 implements gm6<qj8, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001a  */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza qj8 qj8Var) {
            boolean z;
            mee collapsedSemantics$ui_release = qj8Var.getCollapsedSemantics$ui_release();
            if (collapsedSemantics$ui_release != null) {
                z = collapsedSemantics$ui_release.isMergingSemanticsOfDescendants() && collapsedSemantics$ui_release.contains(yee.a.getEditableText());
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean accessibilityEquals(e6<?> e6Var, Object obj) {
        if (e6Var == obj) {
            return true;
        }
        if (!(obj instanceof e6)) {
            return false;
        }
        e6 e6Var2 = (e6) obj;
        if (!t08.areEqual(e6Var.getLabel(), e6Var2.getLabel())) {
            return false;
        }
        if (e6Var.getAction() != null || e6Var2.getAction() == null) {
            return e6Var.getAction() == null || e6Var2.getAction() != null;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enabled(see seeVar) {
        return !seeVar.getConfig().contains(yee.a.getDisabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean excludeLineAndPageGranularities(see seeVar) {
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        if (unmergedConfig$ui_release.contains(yeeVar.getEditableText()) && !t08.areEqual(nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getFocused()), Boolean.TRUE)) {
            return true;
        }
        qj8 qj8VarFindClosestParentNode = findClosestParentNode(seeVar.getLayoutNode$ui_release(), a.a);
        if (qj8VarFindClosestParentNode != null) {
            mee collapsedSemantics$ui_release = qj8VarFindClosestParentNode.getCollapsedSemantics$ui_release();
            if (!(collapsedSemantics$ui_release != null ? t08.areEqual(nee.getOrNull(collapsedSemantics$ui_release, yeeVar.getFocused()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qj8 findClosestParentNode(qj8 qj8Var, gm6<? super qj8, Boolean> gm6Var) {
        for (qj8 parent$ui_release = qj8Var.getParent$ui_release(); parent$ui_release != null; parent$ui_release = parent$ui_release.getParent$ui_release()) {
            if (gm6Var.invoke(parent$ui_release).booleanValue()) {
                return parent$ui_release;
            }
        }
        return null;
    }

    @o55
    public static final boolean getDisableContentCapture() {
        return fv2.r.isEnabled();
    }

    @qz3(level = uz3.WARNING, message = "Use ContentCapture.isEnabled instead", replaceWith = @bkd(expression = "!ContentCaptureManager.isEnabled", imports = {"androidx.compose.ui.contentcapture.ContentCaptureManager.Companion.isEnabled"}))
    @o55
    public static /* synthetic */ void getDisableContentCapture$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isRtl(see seeVar) {
        return seeVar.getLayoutInfo().getLayoutDirection() == ti8.Rtl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isVisible(see seeVar) {
        return (seeVar.isTransparent$ui_release() || seeVar.getUnmergedConfig$ui_release().contains(yee.a.getInvisibleToUser())) ? false : true;
    }

    private static /* synthetic */ void isVisible$annotations(see seeVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean propertiesDeleted(see seeVar, mee meeVar) {
        Iterator<Map.Entry<? extends cfe<?>, ? extends Object>> it = meeVar.iterator();
        while (it.hasNext()) {
            if (!seeVar.getConfig().contains(it.next().getKey())) {
                return true;
            }
        }
        return false;
    }

    @o55
    public static final void setDisableContentCapture(boolean z) {
        fv2.r.setEnabled(z);
    }
}
