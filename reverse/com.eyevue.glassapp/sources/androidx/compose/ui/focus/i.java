package androidx.compose.ui.focus;

import defpackage.ah8;
import defpackage.dza;
import defpackage.gm6;
import defpackage.o55;

/* JADX INFO: loaded from: classes.dex */
public interface i {

    public static final class a extends ah8 implements gm6<c, l> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ l invoke(c cVar) {
            return m505invoke3ESFkO8(cVar.m492unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final l m505invoke3ESFkO8(int i) {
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
            return m506invoke3ESFkO8(cVar.m492unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final l m506invoke3ESFkO8(int i) {
            return l.b.getDefault();
        }
    }

    @o55
    static /* synthetic */ void getEnter$annotations() {
    }

    @o55
    static /* synthetic */ void getExit$annotations() {
    }

    boolean getCanFocus();

    @dza
    default l getDown() {
        return l.b.getDefault();
    }

    @dza
    default l getEnd() {
        return l.b.getDefault();
    }

    @dza
    @o55
    default gm6<c, l> getEnter() {
        return a.a;
    }

    @dza
    @o55
    default gm6<c, l> getExit() {
        return b.a;
    }

    @dza
    default l getLeft() {
        return l.b.getDefault();
    }

    @dza
    default l getNext() {
        return l.b.getDefault();
    }

    @dza
    default l getPrevious() {
        return l.b.getDefault();
    }

    @dza
    default l getRight() {
        return l.b.getDefault();
    }

    @dza
    default l getStart() {
        return l.b.getDefault();
    }

    @dza
    default l getUp() {
        return l.b.getDefault();
    }

    void setCanFocus(boolean z);

    default void setDown(@dza l lVar) {
    }

    default void setEnd(@dza l lVar) {
    }

    @o55
    default void setEnter(@dza gm6<? super c, l> gm6Var) {
    }

    @o55
    default void setExit(@dza gm6<? super c, l> gm6Var) {
    }

    default void setLeft(@dza l lVar) {
    }

    default void setNext(@dza l lVar) {
    }

    default void setPrevious(@dza l lVar) {
    }

    default void setRight(@dza l lVar) {
    }

    default void setStart(@dza l lVar) {
    }

    default void setUp(@dza l lVar) {
    }
}
