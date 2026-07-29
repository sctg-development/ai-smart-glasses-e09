package defpackage;

import android.view.DragEvent;

/* JADX INFO: loaded from: classes.dex */
public final class fad {

    public static final class a extends ah8 implements gm6<hg4, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza hg4 hg4Var) {
            return Boolean.TRUE;
        }
    }

    public static final class b implements qg4 {
        public final /* synthetic */ cad a;
        public final /* synthetic */ gm6<hg4, u1h> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(cad cadVar, gm6<? super hg4, u1h> gm6Var) {
            this.a = cadVar;
            this.b = gm6Var;
        }

        @Override // defpackage.qg4
        public boolean onDrop(@dza hg4 hg4Var) {
            this.b.invoke(hg4Var);
            bng transferableContent = fad.toTransferableContent(hg4Var);
            return !t08.areEqual(transferableContent, this.a.getReceiveContentListener().onReceive(transferableContent));
        }

        @Override // defpackage.qg4
        public void onEnded(@dza hg4 hg4Var) {
            this.a.getReceiveContentListener().onDragEnd();
        }

        @Override // defpackage.qg4
        public void onEntered(@dza hg4 hg4Var) {
            this.a.getReceiveContentListener().onDragEnter();
        }

        @Override // defpackage.qg4
        public void onExited(@dza hg4 hg4Var) {
            this.a.getReceiveContentListener().onDragExit();
        }

        @Override // defpackage.qg4
        public void onStarted(@dza hg4 hg4Var) {
            this.a.getReceiveContentListener().onDragStart();
        }
    }

    @dza
    public static final jg4 ReceiveContentDragAndDropNode(@dza cad cadVar, @dza gm6<? super hg4, u1h> gm6Var) {
        return lg4.DragAndDropModifierNode(a.a, new b(cadVar, gm6Var));
    }

    @dza
    public static final bng toTransferableContent(@dza hg4 hg4Var) {
        DragEvent androidDragEvent = tg4.toAndroidDragEvent(hg4Var);
        return new bng(fq.toClipEntry(androidDragEvent.getClipData()), fq.toClipMetadata(androidDragEvent.getClipDescription()), bng.a.b.m920getDragAndDropkB6V9T0(), null, 8, null);
    }
}
