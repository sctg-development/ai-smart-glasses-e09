package androidx.compose.ui.platform;

import android.view.DragEvent;
import android.view.View;
import defpackage.ah8;
import defpackage.an6;
import defpackage.c70;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.hg4;
import defpackage.ig4;
import defpackage.jg4;
import defpackage.k1b;
import defpackage.kg4;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.qg4;
import defpackage.sg4;
import defpackage.u1h;
import defpackage.v3f;
import defpackage.wh4;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/DragAndDropModifierOnDragListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2769:1\n1855#2,2:2770\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/DragAndDropModifierOnDragListener\n*L\n2703#1:2770,2\n*E\n"})
public final class DragAndDropModifierOnDragListener implements View.OnDragListener, ig4 {

    @dza
    public final an6<sg4, v3f, gm6<? super wh4, u1h>, Boolean> a;

    @dza
    public final kg4 b = new kg4(a.a);

    @dza
    public final c70<jg4> c = new c70<>(0, 1, null);

    @dza
    public final androidx.compose.ui.e d = new gha<kg4>() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        @Override // defpackage.gha
        public boolean equals(@k1b Object obj) {
            return obj == this;
        }

        @Override // defpackage.gha
        public int hashCode() {
            return this.c.b.hashCode();
        }

        @Override // defpackage.gha
        public void inspectableProperties(@dza ms7 ms7Var) {
            ms7Var.setName("RootDragAndDropNode");
        }

        @Override // defpackage.gha
        @dza
        public kg4 create() {
            return this.c.b;
        }

        @Override // defpackage.gha
        public void update(@dza kg4 kg4Var) {
        }
    };

    public static final class a extends ah8 implements gm6<hg4, qg4> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final qg4 invoke(@dza hg4 hg4Var) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DragAndDropModifierOnDragListener(@dza an6<? super sg4, ? super v3f, ? super gm6<? super wh4, u1h>, Boolean> an6Var) {
        this.a = an6Var;
    }

    @Override // defpackage.ig4
    /* JADX INFO: renamed from: drag-12SF9DM, reason: not valid java name */
    public boolean mo725drag12SF9DM(@dza sg4 sg4Var, long j, @dza gm6<? super wh4, u1h> gm6Var) {
        return this.a.invoke(sg4Var, v3f.m4806boximpl(j), gm6Var).booleanValue();
    }

    @Override // defpackage.ig4
    @dza
    public androidx.compose.ui.e getModifier() {
        return this.d;
    }

    @Override // defpackage.ig4
    public boolean isInterestedNode(@dza jg4 jg4Var) {
        return this.c.contains(jg4Var);
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(@dza View view, @dza DragEvent dragEvent) {
        hg4 hg4Var = new hg4(dragEvent);
        switch (dragEvent.getAction()) {
            case 1:
                boolean zAcceptDragAndDropTransfer = this.b.acceptDragAndDropTransfer(hg4Var);
                Iterator<jg4> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onStarted(hg4Var);
                }
                return zAcceptDragAndDropTransfer;
            case 2:
                this.b.onMoved(hg4Var);
                return false;
            case 3:
                return this.b.onDrop(hg4Var);
            case 4:
                this.b.onEnded(hg4Var);
                return false;
            case 5:
                this.b.onEntered(hg4Var);
                return false;
            case 6:
                this.b.onExited(hg4Var);
                return false;
            default:
                return false;
        }
    }

    @Override // defpackage.ig4
    public void registerNodeInterest(@dza jg4 jg4Var) {
        this.c.add(jg4Var);
    }
}
