package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidClipboardManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidClipboardManager.android.kt\nandroidx/compose/ui/platform/AndroidClipboardManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,609:1\n1#2:610\n*E\n"})
public final class eq implements p22 {
    public static final int b = 8;

    @dza
    public final ClipboardManager a;

    public eq(@dza ClipboardManager clipboardManager) {
        this.a = clipboardManager;
    }

    @Override // defpackage.p22
    @k1b
    public j22 getClip() {
        ClipData primaryClip = this.a.getPrimaryClip();
        if (primaryClip != null) {
            return new j22(primaryClip);
        }
        return null;
    }

    @Override // defpackage.p22
    @dza
    public ClipboardManager getNativeClipboard() {
        return this.a;
    }

    @Override // defpackage.p22
    @k1b
    public iz getText() {
        ClipData primaryClip = this.a.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        return fq.convertToAnnotatedString(itemAt != null ? itemAt.getText() : null);
    }

    @Override // defpackage.p22
    public boolean hasText() {
        ClipDescription primaryClipDescription = this.a.getPrimaryClipDescription();
        if (primaryClipDescription != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    @Override // defpackage.p22
    public void setClip(@k1b j22 j22Var) {
        if (j22Var != null) {
            this.a.setPrimaryClip(j22Var.getClipData());
        } else if (Build.VERSION.SDK_INT >= 28) {
            n00.clearPrimaryClip(this.a);
        } else {
            this.a.setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }

    @Override // defpackage.p22
    public void setText(@dza iz izVar) {
        this.a.setPrimaryClip(ClipData.newPlainText(fq.a, fq.convertToCharSequence(izVar)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public eq(@dza Context context) {
        Object systemService = context.getSystemService("clipboard");
        t08.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this((ClipboardManager) systemService);
    }
}
