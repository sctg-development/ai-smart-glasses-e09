package androidx.compose.ui.focus;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gm6;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class j implements i {
    public static final int l = 8;
    public boolean a = true;

    @dza
    public l b;

    @dza
    public l c;

    @dza
    public l d;

    @dza
    public l e;

    @dza
    public l f;

    @dza
    public l g;

    @dza
    public l h;

    @dza
    public l i;

    @dza
    public gm6<? super c, l> j;

    @dza
    public gm6<? super c, l> k;

    public static final class a extends ah8 implements gm6<c, l> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ l invoke(c cVar) {
            return m507invoke3ESFkO8(cVar.m492unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final l m507invoke3ESFkO8(int i) {
            return l.b.getDefault();
        }
    }

    public static final class b extends ah8 implements gm6<c, l> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ l invoke(c cVar) {
            return m508invoke3ESFkO8(cVar.m492unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final l m508invoke3ESFkO8(int i) {
            return l.b.getDefault();
        }
    }

    public j() {
        l.a aVar = l.b;
        this.b = aVar.getDefault();
        this.c = aVar.getDefault();
        this.d = aVar.getDefault();
        this.e = aVar.getDefault();
        this.f = aVar.getDefault();
        this.g = aVar.getDefault();
        this.h = aVar.getDefault();
        this.i = aVar.getDefault();
        this.j = a.a;
        this.k = b.a;
    }

    public static /* synthetic */ void getEnter$annotations() {
    }

    public static /* synthetic */ void getExit$annotations() {
    }

    @Override // androidx.compose.ui.focus.i
    public boolean getCanFocus() {
        return this.a;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public l getDown() {
        return this.e;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public l getEnd() {
        return this.i;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public gm6<c, l> getEnter() {
        return this.j;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public gm6<c, l> getExit() {
        return this.k;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public l getLeft() {
        return this.f;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public l getNext() {
        return this.b;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public l getPrevious() {
        return this.c;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public l getRight() {
        return this.g;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public l getStart() {
        return this.h;
    }

    @Override // androidx.compose.ui.focus.i
    @dza
    public l getUp() {
        return this.d;
    }

    @Override // androidx.compose.ui.focus.i
    public void setCanFocus(boolean z) {
        this.a = z;
    }

    @Override // androidx.compose.ui.focus.i
    public void setDown(@dza l lVar) {
        this.e = lVar;
    }

    @Override // androidx.compose.ui.focus.i
    public void setEnd(@dza l lVar) {
        this.i = lVar;
    }

    @Override // androidx.compose.ui.focus.i
    public void setEnter(@dza gm6<? super c, l> gm6Var) {
        this.j = gm6Var;
    }

    @Override // androidx.compose.ui.focus.i
    public void setExit(@dza gm6<? super c, l> gm6Var) {
        this.k = gm6Var;
    }

    @Override // androidx.compose.ui.focus.i
    public void setLeft(@dza l lVar) {
        this.f = lVar;
    }

    @Override // androidx.compose.ui.focus.i
    public void setNext(@dza l lVar) {
        this.b = lVar;
    }

    @Override // androidx.compose.ui.focus.i
    public void setPrevious(@dza l lVar) {
        this.c = lVar;
    }

    @Override // androidx.compose.ui.focus.i
    public void setRight(@dza l lVar) {
        this.g = lVar;
    }

    @Override // androidx.compose.ui.focus.i
    public void setStart(@dza l lVar) {
        this.h = lVar;
    }

    @Override // androidx.compose.ui.focus.i
    public void setUp(@dza l lVar) {
        this.d = lVar;
    }
}
