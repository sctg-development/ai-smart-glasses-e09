package defpackage;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nRecordingInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordingInputConnection.android.kt\nandroidx/compose/ui/text/input/RecordingInputConnection\n*L\n1#1,459:1\n86#1,5:460\n86#1,5:465\n86#1,5:470\n86#1,5:475\n86#1,5:480\n86#1,5:485\n86#1,5:490\n86#1,5:495\n86#1,5:500\n86#1,5:505\n86#1,5:510\n86#1,5:515\n86#1,5:520\n86#1,5:525\n86#1,5:530\n86#1,5:535\n86#1,5:540\n*S KotlinDebug\n*F\n+ 1 RecordingInputConnection.android.kt\nandroidx/compose/ui/text/input/RecordingInputConnection\n*L\n146#1:460,5\n182#1:465,5\n187#1:470,5\n193#1:475,5\n201#1:480,5\n212#1:485,5\n218#1:490,5\n224#1:495,5\n230#1:500,5\n266#1:505,5\n350#1:510,5\n376#1:515,5\n399#1:520,5\n409#1:525,5\n421#1:530,5\n441#1:535,5\n450#1:540,5\n*E\n"})
@qz3(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
public final class gcd implements InputConnection {
    public static final int i = 8;

    @dza
    public final xq7 a;
    public final boolean b;
    public int c;

    @dza
    public v3g d;
    public int e;
    public boolean f;

    @dza
    public final List<go4> g = new ArrayList();
    public boolean h = true;

    public gcd(@dza v3g v3gVar, @dza xq7 xq7Var, boolean z) {
        this.a = xq7Var;
        this.b = z;
        this.d = v3gVar;
    }

    private final void addEditCommandWithBatch(go4 go4Var) {
        beginBatchEditInternal();
        try {
            this.g.add(go4Var);
        } finally {
            endBatchEditInternal();
        }
    }

    private final boolean beginBatchEditInternal() {
        this.c++;
        return true;
    }

    private final boolean endBatchEditInternal() {
        int i2 = this.c - 1;
        this.c = i2;
        if (i2 == 0 && !this.g.isEmpty()) {
            this.a.onEditCommands(d92.toMutableList((Collection) this.g));
            this.g.clear();
        }
        return this.c > 0;
    }

    private final boolean ensureActive(dm6<u1h> dm6Var) {
        boolean z = this.h;
        if (z) {
            dm6Var.invoke();
        }
        return z;
    }

    private final void logDebug(String str) {
    }

    private final void sendSynthesizedKeyEvent(int i2) {
        sendKeyEvent(new KeyEvent(0, i2));
        sendKeyEvent(new KeyEvent(1, i2));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z = this.h;
        return z ? beginBatchEditInternal() : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i2) {
        boolean z = this.h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.g.clear();
        this.c = 0;
        this.h = false;
        this.a.onConnectionClosed(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(@k1b CompletionInfo completionInfo) {
        boolean z = this.h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(@dza InputContentInfo inputContentInfo, int i2, @k1b Bundle bundle) {
        boolean z = this.h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(@k1b CorrectionInfo correctionInfo) {
        boolean z = this.h;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(@k1b CharSequence charSequence, int i2) {
        boolean z = this.h;
        if (z) {
            addEditCommandWithBatch(new ec2(String.valueOf(charSequence), i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i2, int i3) {
        boolean z = this.h;
        if (!z) {
            return z;
        }
        addEditCommandWithBatch(new gy3(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        boolean z = this.h;
        if (!z) {
            return z;
        }
        addEditCommandWithBatch(new hy3(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return endBatchEditInternal();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z = this.h;
        if (!z) {
            return z;
        }
        addEditCommandWithBatch(new cl5());
        return true;
    }

    public final boolean getAutoCorrect() {
        return this.b;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i2) {
        return TextUtils.getCapsMode(this.d.getText(), e6g.m1551getMinimpl(this.d.m4833getSelectiond9O1mEE()), i2);
    }

    @dza
    public final xq7 getEventCallback() {
        return this.a;
    }

    @Override // android.view.inputmethod.InputConnection
    @dza
    public ExtractedText getExtractedText(@k1b ExtractedTextRequest extractedTextRequest, int i2) {
        boolean z = (i2 & 1) != 0;
        this.f = z;
        if (z) {
            this.e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return lr7.toExtractedText(this.d);
    }

    @Override // android.view.inputmethod.InputConnection
    @k1b
    public Handler getHandler() {
        return null;
    }

    @dza
    public final v3g getMTextFieldValue$ui_release() {
        return this.d;
    }

    @Override // android.view.inputmethod.InputConnection
    @k1b
    public CharSequence getSelectedText(int i2) {
        if (e6g.m1547getCollapsedimpl(this.d.m4833getSelectiond9O1mEE())) {
            return null;
        }
        return w3g.getSelectedText(this.d).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @dza
    public CharSequence getTextAfterCursor(int i2, int i3) {
        return w3g.getTextAfterSelection(this.d, i2).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @dza
    public CharSequence getTextBeforeCursor(int i2, int i3) {
        return w3g.getTextBeforeSelection(this.d, i2).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i2) {
        boolean z = this.h;
        if (z) {
            z = false;
            switch (i2) {
                case R.id.selectAll:
                    addEditCommandWithBatch(new rne(0, this.d.getText().length()));
                    break;
                case R.id.cut:
                    sendSynthesizedKeyEvent(MediaPlayer.Event.ESDeleted);
                    break;
                case R.id.copy:
                    sendSynthesizedKeyEvent(MediaPlayer.Event.ESSelected);
                    break;
                case R.id.paste:
                    sendSynthesizedKeyEvent(279);
                    break;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i2) {
        int iM4358getDefaulteUduSuo;
        boolean z = this.h;
        if (!z) {
            return z;
        }
        if (i2 != 0) {
            switch (i2) {
                case 2:
                    iM4358getDefaulteUduSuo = sj7.b.m4360getGoeUduSuo();
                    break;
                case 3:
                    iM4358getDefaulteUduSuo = sj7.b.m4364getSearcheUduSuo();
                    break;
                case 4:
                    iM4358getDefaulteUduSuo = sj7.b.m4365getSendeUduSuo();
                    break;
                case 5:
                    iM4358getDefaulteUduSuo = sj7.b.m4361getNexteUduSuo();
                    break;
                case 6:
                    iM4358getDefaulteUduSuo = sj7.b.m4359getDoneeUduSuo();
                    break;
                case 7:
                    iM4358getDefaulteUduSuo = sj7.b.m4363getPreviouseUduSuo();
                    break;
                default:
                    Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i2);
                    iM4358getDefaulteUduSuo = sj7.b.m4358getDefaulteUduSuo();
                    break;
            }
        } else {
            iM4358getDefaulteUduSuo = sj7.b.m4358getDefaulteUduSuo();
        }
        this.a.mo3909onImeActionKlQnJC8(iM4358getDefaulteUduSuo);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(@k1b String str, @k1b Bundle bundle) {
        boolean z = this.h;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = this.h;
        if (!z5) {
            return z5;
        }
        boolean z6 = false;
        boolean z7 = (i2 & 1) != 0;
        boolean z8 = (i2 & 2) != 0;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            boolean z9 = (i2 & 16) != 0;
            boolean z10 = (i2 & 8) != 0;
            boolean z11 = (i2 & 4) != 0;
            if (i3 >= 34 && (i2 & 32) != 0) {
                z6 = true;
            }
            if (z9 || z10 || z11 || z6) {
                z2 = z6;
                z = z11;
                z4 = z10;
                z3 = z9;
            } else if (i3 >= 34) {
                z3 = true;
                z4 = true;
                z = true;
                z2 = true;
            } else {
                z2 = z6;
                z3 = true;
                z4 = true;
                z = true;
            }
        } else {
            z = false;
            z2 = false;
            z3 = true;
            z4 = true;
        }
        this.a.onRequestCursorAnchorInfo(z7, z8, z3, z4, z, z2);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(@dza KeyEvent keyEvent) {
        boolean z = this.h;
        if (!z) {
            return z;
        }
        this.a.onKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i2, int i3) {
        boolean z = this.h;
        if (z) {
            addEditCommandWithBatch(new ine(i2, i3));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(@k1b CharSequence charSequence, int i2) {
        boolean z = this.h;
        if (z) {
            addEditCommandWithBatch(new jne(String.valueOf(charSequence), i2));
        }
        return z;
    }

    public final void setMTextFieldValue$ui_release(@dza v3g v3gVar) {
        this.d = v3gVar;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i2, int i3) {
        boolean z = this.h;
        if (!z) {
            return z;
        }
        addEditCommandWithBatch(new rne(i2, i3));
        return true;
    }

    public final void updateInputState(@dza v3g v3gVar, @dza cr7 cr7Var) {
        if (this.h) {
            setMTextFieldValue$ui_release(v3gVar);
            if (this.f) {
                cr7Var.updateExtractedText(this.e, lr7.toExtractedText(v3gVar));
            }
            e6g e6gVarM4832getCompositionMzsxiRA = v3gVar.m4832getCompositionMzsxiRA();
            int iM1551getMinimpl = e6gVarM4832getCompositionMzsxiRA != null ? e6g.m1551getMinimpl(e6gVarM4832getCompositionMzsxiRA.m1557unboximpl()) : -1;
            e6g e6gVarM4832getCompositionMzsxiRA2 = v3gVar.m4832getCompositionMzsxiRA();
            cr7Var.updateSelection(e6g.m1551getMinimpl(v3gVar.m4833getSelectiond9O1mEE()), e6g.m1550getMaximpl(v3gVar.m4833getSelectiond9O1mEE()), iM1551getMinimpl, e6gVarM4832getCompositionMzsxiRA2 != null ? e6g.m1550getMaximpl(e6gVarM4832getCompositionMzsxiRA2.m1557unboximpl()) : -1);
        }
    }
}
