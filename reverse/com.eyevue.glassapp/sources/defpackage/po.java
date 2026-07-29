package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidAutofill.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,143:1\n26#2:144\n26#2:145\n26#2:146\n26#2:147\n*S KotlinDebug\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill\n*L\n56#1:144\n57#1:145\n58#1:146\n59#1:147\n*E\n"})
@smd(26)
@o55
@ddf(parameters = 0)
public final class po implements pk0 {
    public static final int d = 8;

    @dza
    public final View a;

    @dza
    public final wk0 b;

    @dza
    public final AutofillManager c;

    public po(@dza View view, @dza wk0 wk0Var) {
        this.a = view;
        this.b = wk0Var;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.c = autofillManager;
        view.setImportantForAutofill(1);
    }

    @Override // defpackage.pk0
    public void cancelAutofillForNode(@dza vk0 vk0Var) {
        this.c.notifyViewExited(this.a, vk0Var.getId());
    }

    @dza
    public final AutofillManager getAutofillManager() {
        return this.c;
    }

    @dza
    public final wk0 getAutofillTree() {
        return this.b;
    }

    @dza
    public final View getView() {
        return this.a;
    }

    @Override // defpackage.pk0
    public void requestAutofillForNode(@dza vk0 vk0Var) {
        ocd boundingBox = vk0Var.getBoundingBox();
        if (boundingBox == null) {
            throw new IllegalStateException("requestAutofill called before onChildPositioned()");
        }
        this.c.notifyViewEntered(this.a, vk0Var.getId(), new Rect(Math.round(boundingBox.getLeft()), Math.round(boundingBox.getTop()), Math.round(boundingBox.getRight()), Math.round(boundingBox.getBottom())));
    }
}
