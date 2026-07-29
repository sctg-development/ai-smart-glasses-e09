package defpackage;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nStatelessInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,583:1\n1208#2:584\n1187#2,2:585\n*S KotlinDebug\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection\n*L\n100#1:584\n100#1:585,2\n*E\n"})
public final class wff implements InputConnection {
    public static final int f = 8;

    @dza
    public final v4g a;
    public int b;

    @dza
    public final pqa<gm6<lo4, u1h>> c = new pqa<>(new gm6[16], 0);

    @dza
    public final k d;

    @dza
    public final InputConnection e;

    public static final class a implements tq7.d {
        public a() {
        }

        @Override // tq7.d
        public boolean onCommitContent(@dza uq7 uq7Var, int i, @k1b Bundle bundle) {
            if ((i & 1) != 0) {
                try {
                    uq7Var.requestPermission();
                    Object objUnwrap = uq7Var.unwrap();
                    t08.checkNotNull(objUnwrap, "null cannot be cast to non-null type android.os.Parcelable");
                    Parcelable parcelable = (Parcelable) objUnwrap;
                    bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                    bundle.putParcelable(xff.d, parcelable);
                } catch (Exception e) {
                    wff.this.logDebug("Can't insert content from IME; requestPermission() failed, " + e);
                    return false;
                }
            }
            return wff.this.a.onCommitContent(xff.toTransferableContent(uq7Var, bundle));
        }
    }

    public static final class b extends ah8 implements gm6<lo4, u1h> {
        public final /* synthetic */ CharSequence a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CharSequence charSequence, int i) {
            super(1);
            this.a = charSequence;
            this.b = i;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lo4 lo4Var) {
            invoke2(lo4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lo4 lo4Var) {
            io4.commitText(lo4Var, String.valueOf(this.a), this.b);
        }
    }

    public static final class c extends ah8 implements gm6<lo4, u1h> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2) {
            super(1);
            this.a = i;
            this.b = i2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lo4 lo4Var) {
            invoke2(lo4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lo4 lo4Var) {
            io4.deleteSurroundingText(lo4Var, this.a, this.b);
        }
    }

    public static final class d extends ah8 implements gm6<lo4, u1h> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2) {
            super(1);
            this.a = i;
            this.b = i2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lo4 lo4Var) {
            invoke2(lo4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lo4 lo4Var) {
            io4.deleteSurroundingTextInCodePoints(lo4Var, this.a, this.b);
        }
    }

    @p9f({"SMAP\nStatelessInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection$endBatchEditInternal$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,583:1\n460#2,11:584\n*S KotlinDebug\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection$endBatchEditInternal$1\n*L\n227#1:584,11\n*E\n"})
    public static final class e extends ah8 implements gm6<lo4, u1h> {
        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lo4 lo4Var) {
            invoke2(lo4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lo4 lo4Var) {
            pqa pqaVar = wff.this.c;
            int size = pqaVar.getSize();
            if (size > 0) {
                Object[] content = pqaVar.getContent();
                int i = 0;
                do {
                    ((gm6) content[i]).invoke(lo4Var);
                    i++;
                } while (i < size);
            }
        }
    }

    public static final class f extends ah8 implements gm6<lo4, u1h> {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lo4 lo4Var) {
            invoke2(lo4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lo4 lo4Var) {
            io4.finishComposingText(lo4Var);
        }
    }

    public static final class g extends ah8 implements gm6<lo4, u1h> {
        public g() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lo4 lo4Var) {
            invoke2(lo4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lo4 lo4Var) {
            lo4Var.setSelection(0, wff.this.getText().length());
        }
    }

    public static final class h extends ah8 implements gm6<lo4, u1h> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, int i2) {
            super(1);
            this.a = i;
            this.b = i2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lo4 lo4Var) {
            invoke2(lo4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lo4 lo4Var) {
            io4.setComposingRegion(lo4Var, this.a, this.b);
        }
    }

    public static final class i extends ah8 implements gm6<lo4, u1h> {
        public final /* synthetic */ CharSequence a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(CharSequence charSequence, int i) {
            super(1);
            this.a = charSequence;
            this.b = i;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lo4 lo4Var) {
            invoke2(lo4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lo4 lo4Var) {
            io4.setComposingText(lo4Var, String.valueOf(this.a), this.b);
        }
    }

    public static final class j extends ah8 implements gm6<lo4, u1h> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i, int i2) {
            super(1);
            this.a = i;
            this.b = i2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lo4 lo4Var) {
            invoke2(lo4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lo4 lo4Var) {
            lo4Var.setSelection(this.a, this.b);
        }
    }

    public static final class k extends InputConnectionWrapper {
        public k(wff wffVar) {
            super(wffVar, false);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(@dza InputContentInfo inputContentInfo, int i, @k1b Bundle bundle) {
            return false;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(@k1b String str, @k1b Bundle bundle) {
            return true;
        }
    }

    public wff(@dza v4g v4gVar, @dza EditorInfo editorInfo) {
        this.a = v4gVar;
        k kVar = new k(this);
        this.d = kVar;
        this.e = tq7.createWrapper(kVar, editorInfo, new a());
    }

    private final void addEditCommandWithBatch(gm6<? super lo4, u1h> gm6Var) {
        beginBatchEditInternal();
        try {
            this.c.add(gm6Var);
        } finally {
            endBatchEditInternal();
        }
    }

    private final boolean beginBatchEditInternal() {
        this.b++;
        return true;
    }

    private final boolean endBatchEditInternal() {
        int i2 = this.b - 1;
        this.b = i2;
        if (i2 == 0 && this.c.isNotEmpty()) {
            this.a.requestEdit(new e());
            this.c.clear();
        }
        return this.b > 0;
    }

    private static /* synthetic */ void getCommitContentDelegateInputConnection$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2g getText() {
        return this.a.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logDebug(String str) {
    }

    private final void sendSynthesizedKeyEvent(int i2) {
        sendKeyEvent(new KeyEvent(0, i2));
        sendKeyEvent(new KeyEvent(1, i2));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        logDebug("beginBatchEdit()");
        return beginBatchEditInternal();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i2) {
        logDebug("clearMetaKeyStates(" + i2 + ')');
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        logDebug("closeConnection()");
        this.c.clear();
        this.b = 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(@k1b CompletionInfo completionInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append("commitCompletion(");
        sb.append((Object) (completionInfo != null ? completionInfo.getText() : null));
        sb.append(')');
        logDebug(sb.toString());
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(@dza InputContentInfo inputContentInfo, int i2, @k1b Bundle bundle) {
        logDebug("commitContent(" + inputContentInfo + ", " + i2 + ", " + bundle + ')');
        return h00.a.commitContent(this.e, inputContentInfo, i2, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(@k1b CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(@k1b CharSequence charSequence, int i2) {
        logDebug("commitText(\"" + ((Object) charSequence) + "\", " + i2 + ')');
        addEditCommandWithBatch(new b(charSequence, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i2, int i3) {
        logDebug("deleteSurroundingText(" + i2 + ", " + i3 + ')');
        addEditCommandWithBatch(new c(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        logDebug("deleteSurroundingTextInCodePoints(" + i2 + ", " + i3 + ')');
        addEditCommandWithBatch(new d(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        logDebug("endBatchEdit()");
        return endBatchEditInternal();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        logDebug("finishComposingText()");
        addEditCommandWithBatch(f.a);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i2) {
        logDebug("getCursorCapsMode(" + i2 + ')');
        return TextUtils.getCapsMode(getText(), e6g.m1551getMinimpl(getText().m1756getSelectiond9O1mEE()), i2);
    }

    @Override // android.view.inputmethod.InputConnection
    @dza
    public ExtractedText getExtractedText(@k1b ExtractedTextRequest extractedTextRequest, int i2) {
        logDebug("getExtractedText(" + extractedTextRequest + ", " + i2 + ')');
        return xff.toExtractedText(getText());
    }

    @Override // android.view.inputmethod.InputConnection
    @k1b
    public Handler getHandler() {
        logDebug("getHandler()");
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    @k1b
    public CharSequence getSelectedText(int i2) {
        String string = e6g.m1547getCollapsedimpl(getText().m1756getSelectiond9O1mEE()) ? null : g2g.getSelectedText(getText()).toString();
        logDebug("getSelectedText(" + i2 + "): " + ((Object) string));
        return string;
    }

    @Override // android.view.inputmethod.InputConnection
    @dza
    public CharSequence getTextAfterCursor(int i2, int i3) {
        String string = g2g.getTextAfterSelection(getText(), i2).toString();
        logDebug("getTextAfterCursor(" + i2 + ", " + i3 + "): " + string);
        return string;
    }

    @Override // android.view.inputmethod.InputConnection
    @dza
    public CharSequence getTextBeforeCursor(int i2, int i3) {
        String string = g2g.getTextBeforeSelection(getText(), i2).toString();
        logDebug("getTextBeforeCursor(" + i2 + ", " + i3 + "): " + string);
        return string;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i2) {
        logDebug("performContextMenuAction(" + i2 + ')');
        switch (i2) {
            case R.id.selectAll:
                addEditCommandWithBatch(new g());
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
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i2) {
        int iM4358getDefaulteUduSuo;
        logDebug("performEditorAction(" + i2 + ')');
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
                    logDebug("IME sent an unrecognized editor action: " + i2);
                    iM4358getDefaulteUduSuo = sj7.b.m4358getDefaulteUduSuo();
                    break;
            }
        } else {
            iM4358getDefaulteUduSuo = sj7.b.m4358getDefaulteUduSuo();
        }
        this.a.mo2240onImeActionKlQnJC8(iM4358getDefaulteUduSuo);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(@dza HandwritingGesture handwritingGesture, @k1b Executor executor, @k1b IntConsumer intConsumer) {
        logDebug("performHandwritingGesture(" + handwritingGesture + ", " + executor + ", " + intConsumer + ')');
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        x00.a.performHandwritingGesture(this.a, handwritingGesture, executor, intConsumer);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(@k1b String str, @k1b Bundle bundle) {
        logDebug("performPrivateCommand(" + str + ", " + bundle + ')');
        return this.e.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(@dza PreviewableHandwritingGesture previewableHandwritingGesture, @k1b CancellationSignal cancellationSignal) {
        logDebug("previewHandwritingGesture(" + previewableHandwritingGesture + ", " + cancellationSignal + ')');
        if (Build.VERSION.SDK_INT < 34) {
            return false;
        }
        return x00.a.previewHandwritingGesture(this.a, previewableHandwritingGesture, cancellationSignal);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z) {
        logDebug("reportFullscreenMode(" + z + ')');
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i2) {
        logDebug("requestCursorUpdates(" + i2 + ')');
        this.a.requestCursorUpdates(i2);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(@dza KeyEvent keyEvent) {
        logDebug("sendKeyEvent(" + keyEvent + ')');
        this.a.sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i2, int i3) {
        logDebug("setComposingRegion(" + i2 + ", " + i3 + ')');
        addEditCommandWithBatch(new h(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(@k1b CharSequence charSequence, int i2) {
        logDebug("setComposingText(\"" + ((Object) charSequence) + "\", " + i2 + ')');
        addEditCommandWithBatch(new i(charSequence, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i2, int i3) {
        logDebug("setSelection(" + i2 + ", " + i3 + ')');
        addEditCommandWithBatch(new j(i2, i3));
        return true;
    }
}
