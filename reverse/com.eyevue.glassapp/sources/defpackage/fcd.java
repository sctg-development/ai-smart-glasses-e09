package defpackage;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nRecordingInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordingInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/RecordingInputConnection\n*L\n1#1,570:1\n109#1,5:571\n109#1,5:576\n109#1,5:581\n109#1,5:586\n109#1,5:591\n109#1,5:596\n109#1,5:601\n109#1,5:606\n109#1,5:611\n109#1,5:616\n109#1,5:621\n109#1,5:626\n109#1,5:631\n109#1,5:636\n109#1,5:641\n109#1,5:646\n109#1,5:651\n*S KotlinDebug\n*F\n+ 1 RecordingInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/RecordingInputConnection\n*L\n166#1:571,5\n201#1:576,5\n206#1:581,5\n212#1:586,5\n220#1:591,5\n231#1:596,5\n237#1:601,5\n243#1:606,5\n249#1:611,5\n284#1:616,5\n367#1:621,5\n393#1:626,5\n451#1:631,5\n461#1:636,5\n473#1:641,5\n493#1:646,5\n502#1:651,5\n*E\n"})
public final class fcd implements InputConnection {
    public static final int l = 8;

    @dza
    public final yq7 a;
    public final boolean b;

    @k1b
    public final dr8 c;

    @k1b
    public final k3g d;

    @k1b
    public final bgh e;
    public int f;

    @dza
    public v3g g;
    public int h;
    public boolean i;

    @dza
    public final List<go4> j;
    public boolean k;

    public static final class a extends ah8 implements gm6<go4, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(go4 go4Var) {
            invoke2(go4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza go4 go4Var) {
            fcd.this.addEditCommandWithBatch(go4Var);
        }
    }

    public fcd(@dza v3g v3gVar, @dza yq7 yq7Var, boolean z, @k1b dr8 dr8Var, @k1b k3g k3gVar, @k1b bgh bghVar) {
        this.a = yq7Var;
        this.b = z;
        this.c = dr8Var;
        this.d = k3gVar;
        this.e = bghVar;
        this.g = v3gVar;
        this.j = new ArrayList();
        this.k = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addEditCommandWithBatch(go4 go4Var) {
        beginBatchEditInternal();
        try {
            this.j.add(go4Var);
        } finally {
            endBatchEditInternal();
        }
    }

    private final boolean beginBatchEditInternal() {
        this.f++;
        return true;
    }

    private final boolean endBatchEditInternal() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0 && !this.j.isEmpty()) {
            this.a.onEditCommands(d92.toMutableList((Collection) this.j));
            this.j.clear();
        }
        return this.f > 0;
    }

    private final boolean ensureActive(dm6<u1h> dm6Var) {
        boolean z = this.k;
        if (z) {
            dm6Var.invoke();
        }
        return z;
    }

    private final void logDebug(String str) {
    }

    private final void sendSynthesizedKeyEvent(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z = this.k;
        return z ? beginBatchEditInternal() : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.j.clear();
        this.f = 0;
        this.k = false;
        this.a.onConnectionClosed(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(@k1b CompletionInfo completionInfo) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(@dza InputContentInfo inputContentInfo, int i, @k1b Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(@k1b CorrectionInfo correctionInfo) {
        boolean z = this.k;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(@k1b CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            addEditCommandWithBatch(new ec2(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        addEditCommandWithBatch(new gy3(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        addEditCommandWithBatch(new hy3(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return endBatchEditInternal();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z = this.k;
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
    public int getCursorCapsMode(int i) {
        return TextUtils.getCapsMode(this.g.getText(), e6g.m1551getMinimpl(this.g.m4833getSelectiond9O1mEE()), i);
    }

    @dza
    public final yq7 getEventCallback() {
        return this.a;
    }

    @Override // android.view.inputmethod.InputConnection
    @dza
    public ExtractedText getExtractedText(@k1b ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.i = z;
        if (z) {
            this.h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return icd.toExtractedText(this.g);
    }

    @Override // android.view.inputmethod.InputConnection
    @k1b
    public Handler getHandler() {
        return null;
    }

    @k1b
    public final dr8 getLegacyTextFieldState() {
        return this.c;
    }

    @Override // android.view.inputmethod.InputConnection
    @k1b
    public CharSequence getSelectedText(int i) {
        if (e6g.m1547getCollapsedimpl(this.g.m4833getSelectiond9O1mEE())) {
            return null;
        }
        return w3g.getSelectedText(this.g).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @dza
    public CharSequence getTextAfterCursor(int i, int i2) {
        return w3g.getTextAfterSelection(this.g, i).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @dza
    public CharSequence getTextBeforeCursor(int i, int i2) {
        return w3g.getTextBeforeSelection(this.g, i).toString();
    }

    @k1b
    public final k3g getTextFieldSelectionManager() {
        return this.d;
    }

    @dza
    public final v3g getTextFieldValue$foundation_release() {
        return this.g;
    }

    @k1b
    public final bgh getViewConfiguration() {
        return this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i) {
        boolean z = this.k;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    addEditCommandWithBatch(new rne(0, this.g.getText().length()));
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
    public boolean performEditorAction(int i) {
        int iM4358getDefaulteUduSuo;
        boolean z = this.k;
        if (!z) {
            return z;
        }
        if (i != 0) {
            switch (i) {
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
                    Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                    iM4358getDefaulteUduSuo = sj7.b.m4358getDefaulteUduSuo();
                    break;
            }
        } else {
            iM4358getDefaulteUduSuo = sj7.b.m4358getDefaulteUduSuo();
        }
        this.a.mo1725onImeActionKlQnJC8(iM4358getDefaulteUduSuo);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(@dza HandwritingGesture handwritingGesture, @k1b Executor executor, @k1b IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            v00.a.performHandwritingGesture(this.c, this.d, handwritingGesture, this.e, executor, intConsumer, new a());
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(@k1b String str, @k1b Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(@dza PreviewableHandwritingGesture previewableHandwritingGesture, @k1b CancellationSignal cancellationSignal) {
        if (Build.VERSION.SDK_INT >= 34) {
            return v00.a.previewHandwritingGesture(this.c, this.d, previewableHandwritingGesture, cancellationSignal);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = this.k;
        if (!z5) {
            return z5;
        }
        boolean z6 = false;
        boolean z7 = (i & 1) != 0;
        boolean z8 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            boolean z9 = (i & 16) != 0;
            boolean z10 = (i & 8) != 0;
            boolean z11 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z6 = true;
            }
            if (z9 || z10 || z11 || z6) {
                z2 = z6;
                z = z11;
                z4 = z10;
                z3 = z9;
            } else if (i2 >= 34) {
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
        boolean z = this.k;
        if (!z) {
            return z;
        }
        this.a.onKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i, int i2) {
        boolean z = this.k;
        if (z) {
            addEditCommandWithBatch(new ine(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(@k1b CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            addEditCommandWithBatch(new jne(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        addEditCommandWithBatch(new rne(i, i2));
        return true;
    }

    public final void setTextFieldValue$foundation_release(@dza v3g v3gVar) {
        this.g = v3gVar;
    }

    public final void updateInputState(@dza v3g v3gVar, @dza dr7 dr7Var) {
        if (this.k) {
            setTextFieldValue$foundation_release(v3gVar);
            if (this.i) {
                dr7Var.updateExtractedText(this.h, icd.toExtractedText(v3gVar));
            }
            e6g e6gVarM4832getCompositionMzsxiRA = v3gVar.m4832getCompositionMzsxiRA();
            int iM1551getMinimpl = e6gVarM4832getCompositionMzsxiRA != null ? e6g.m1551getMinimpl(e6gVarM4832getCompositionMzsxiRA.m1557unboximpl()) : -1;
            e6g e6gVarM4832getCompositionMzsxiRA2 = v3gVar.m4832getCompositionMzsxiRA();
            dr7Var.updateSelection(e6g.m1551getMinimpl(v3gVar.m4833getSelectiond9O1mEE()), e6g.m1550getMaximpl(v3gVar.m4833getSelectiond9O1mEE()), iM1551getMinimpl, e6gVarM4832getCompositionMzsxiRA2 != null ? e6g.m1550getMaximpl(e6gVarM4832getCompositionMzsxiRA2.m1557unboximpl()) : -1);
        }
    }

    public /* synthetic */ fcd(v3g v3gVar, yq7 yq7Var, boolean z, dr8 dr8Var, k3g k3gVar, bgh bghVar, int i, oo3 oo3Var) {
        this(v3gVar, yq7Var, z, (i & 8) != 0 ? null : dr8Var, (i & 16) != 0 ? null : k3gVar, (i & 32) != 0 ? null : bghVar);
    }
}
