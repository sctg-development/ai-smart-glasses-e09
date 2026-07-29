package defpackage;

import android.content.ClipDescription;
import android.view.DragEvent;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p2g {

    @p9f({"SMAP\nTextFieldDragAndDropNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDragAndDropNode.android.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDragAndDropNode_androidKt$textFieldDragAndDropNode$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1747#2,3:84\n*S KotlinDebug\n*F\n+ 1 TextFieldDragAndDropNode.android.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDragAndDropNode_androidKt$textFieldDragAndDropNode$1\n*L\n49#1:84,3\n*E\n"})
    public static final class a extends ah8 implements gm6<hg4, Boolean> {
        public final /* synthetic */ dm6<Set<v9a>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(dm6<? extends Set<v9a>> dm6Var) {
            super(1);
            this.a = dm6Var;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza hg4 hg4Var) {
            ClipDescription clipDescription = tg4.toAndroidDragEvent(hg4Var).getClipDescription();
            Set<v9a> setInvoke = this.a.invoke();
            boolean z = false;
            if (!(setInvoke instanceof Collection) || !setInvoke.isEmpty()) {
                for (v9a v9aVar : setInvoke) {
                    if (t08.areEqual(v9aVar, v9a.b.getAll()) || clipDescription.hasMimeType(v9aVar.getRepresentation())) {
                        z = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    public static final class b implements qg4 {
        public final /* synthetic */ gm6<hg4, u1h> C;
        public final /* synthetic */ gm6<hg4, u1h> a;
        public final /* synthetic */ wm6<j22, l22, Boolean> b;
        public final /* synthetic */ gm6<hg4, u1h> c;
        public final /* synthetic */ gm6<hg4, u1h> d;
        public final /* synthetic */ gm6<kib, u1h> e;
        public final /* synthetic */ gm6<hg4, u1h> f;
        public final /* synthetic */ gm6<hg4, u1h> m;

        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super hg4, u1h> gm6Var, wm6<? super j22, ? super l22, Boolean> wm6Var, gm6<? super hg4, u1h> gm6Var2, gm6<? super hg4, u1h> gm6Var3, gm6<? super kib, u1h> gm6Var4, gm6<? super hg4, u1h> gm6Var5, gm6<? super hg4, u1h> gm6Var6, gm6<? super hg4, u1h> gm6Var7) {
            this.a = gm6Var;
            this.b = wm6Var;
            this.c = gm6Var2;
            this.d = gm6Var3;
            this.e = gm6Var4;
            this.f = gm6Var5;
            this.m = gm6Var6;
            this.C = gm6Var7;
        }

        @Override // defpackage.qg4
        public void onChanged(@dza hg4 hg4Var) {
            gm6<hg4, u1h> gm6Var = this.m;
            if (gm6Var != null) {
                gm6Var.invoke(hg4Var);
                u1h u1hVar = u1h.a;
            }
        }

        @Override // defpackage.qg4
        public boolean onDrop(@dza hg4 hg4Var) {
            this.a.invoke(hg4Var);
            return this.b.invoke(fq.toClipEntry(tg4.toAndroidDragEvent(hg4Var).getClipData()), fq.toClipMetadata(tg4.toAndroidDragEvent(hg4Var).getClipDescription())).booleanValue();
        }

        @Override // defpackage.qg4
        public void onEnded(@dza hg4 hg4Var) {
            gm6<hg4, u1h> gm6Var = this.C;
            if (gm6Var != null) {
                gm6Var.invoke(hg4Var);
                u1h u1hVar = u1h.a;
            }
        }

        @Override // defpackage.qg4
        public void onEntered(@dza hg4 hg4Var) {
            gm6<hg4, u1h> gm6Var = this.d;
            if (gm6Var != null) {
                gm6Var.invoke(hg4Var);
                u1h u1hVar = u1h.a;
            }
        }

        @Override // defpackage.qg4
        public void onExited(@dza hg4 hg4Var) {
            gm6<hg4, u1h> gm6Var = this.f;
            if (gm6Var != null) {
                gm6Var.invoke(hg4Var);
                u1h u1hVar = u1h.a;
            }
        }

        @Override // defpackage.qg4
        public void onMoved(@dza hg4 hg4Var) {
            DragEvent androidDragEvent = tg4.toAndroidDragEvent(hg4Var);
            gm6<kib, u1h> gm6Var = this.e;
            if (gm6Var != null) {
                gm6Var.invoke(kib.m2888boximpl(oib.Offset(androidDragEvent.getX(), androidDragEvent.getY())));
                u1h u1hVar = u1h.a;
            }
        }

        @Override // defpackage.qg4
        public void onStarted(@dza hg4 hg4Var) {
            gm6<hg4, u1h> gm6Var = this.c;
            if (gm6Var != null) {
                gm6Var.invoke(hg4Var);
                u1h u1hVar = u1h.a;
            }
        }
    }

    @dza
    public static final jg4 textFieldDragAndDropNode(@dza dm6<? extends Set<v9a>> dm6Var, @dza wm6<? super j22, ? super l22, Boolean> wm6Var, @dza gm6<? super hg4, u1h> gm6Var, @k1b gm6<? super hg4, u1h> gm6Var2, @k1b gm6<? super hg4, u1h> gm6Var3, @k1b gm6<? super kib, u1h> gm6Var4, @k1b gm6<? super hg4, u1h> gm6Var5, @k1b gm6<? super hg4, u1h> gm6Var6, @k1b gm6<? super hg4, u1h> gm6Var7) {
        return lg4.DragAndDropModifierNode(new a(dm6Var), new b(gm6Var, wm6Var, gm6Var2, gm6Var3, gm6Var4, gm6Var6, gm6Var5, gm6Var7));
    }
}
