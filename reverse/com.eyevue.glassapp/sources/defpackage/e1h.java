package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@u55
public final class e1h {
    public static final int b = 0;

    @dza
    public final s3g a;

    public e1h(@dza s3g s3gVar) {
        this.a = s3gVar;
    }

    public static /* synthetic */ void getCanRedo$annotations() {
    }

    public static /* synthetic */ void getCanUndo$annotations() {
    }

    public final void clearHistory() {
        this.a.getTextUndoManager$foundation_release().clearHistory();
    }

    public final boolean getCanRedo() {
        return this.a.getTextUndoManager$foundation_release().getCanRedo();
    }

    public final boolean getCanUndo() {
        return this.a.getTextUndoManager$foundation_release().getCanUndo();
    }

    public final void redo() {
        this.a.getTextUndoManager$foundation_release().redo(this.a);
    }

    public final void undo() {
        this.a.getTextUndoManager$foundation_release().undo(this.a);
    }
}
