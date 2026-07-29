package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextUndoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUndoOperation.kt\nandroidx/compose/foundation/text/input/internal/undo/TextUndoOperationKt\n+ 2 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,176:1\n288#2,15:177\n288#2,15:192\n*S KotlinDebug\n*F\n+ 1 TextUndoOperation.kt\nandroidx/compose/foundation/text/input/internal/undo/TextUndoOperationKt\n*L\n115#1:177,15\n125#1:192,15\n*E\n"})
public final class c7g {
    public static final void redo(@dza s3g s3gVar, @dza b7g b7gVar) {
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
        mainBuffer$foundation_release.replace(b7gVar.getIndex(), b7gVar.getIndex() + b7gVar.getPreText().length(), b7gVar.getPostText());
        mainBuffer$foundation_release.setSelection(e6g.m1553getStartimpl(b7gVar.m874getPostSelectiond9O1mEE()), e6g.m1548getEndimpl(b7gVar.m874getPostSelectiond9O1mEE()));
        s3gVar.updateValueAndNotifyListeners(s3gVar.getValue$foundation_release(), new f2g(s3gVar.getMainBuffer$foundation_release().toString(), s3gVar.getMainBuffer$foundation_release().m3108getSelectiond9O1mEE(), s3gVar.getMainBuffer$foundation_release().m3107getCompositionMzsxiRA(), null, 8, null), true);
    }

    public static final void undo(@dza s3g s3gVar, @dza b7g b7gVar) {
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
        mainBuffer$foundation_release.replace(b7gVar.getIndex(), b7gVar.getIndex() + b7gVar.getPostText().length(), b7gVar.getPreText());
        mainBuffer$foundation_release.setSelection(e6g.m1553getStartimpl(b7gVar.m875getPreSelectiond9O1mEE()), e6g.m1548getEndimpl(b7gVar.m875getPreSelectiond9O1mEE()));
        s3gVar.updateValueAndNotifyListeners(s3gVar.getValue$foundation_release(), new f2g(s3gVar.getMainBuffer$foundation_release().toString(), s3gVar.getMainBuffer$foundation_release().m3108getSelectiond9O1mEE(), s3gVar.getMainBuffer$foundation_release().m3107getCompositionMzsxiRA(), null, 8, null), true);
    }
}
