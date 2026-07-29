package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface do8 {

    public static final class a {
        @Deprecated
        public static int getAfterContentPadding(@dza do8 do8Var) {
            return do8.super.getAfterContentPadding();
        }

        @Deprecated
        public static int getBeforeContentPadding(@dza do8 do8Var) {
            return do8.super.getBeforeContentPadding();
        }

        @Deprecated
        public static int getMainAxisItemSpacing(@dza do8 do8Var) {
            return do8.super.getMainAxisItemSpacing();
        }

        @dza
        @Deprecated
        public static xqb getOrientation(@dza do8 do8Var) {
            return do8.super.getOrientation();
        }

        @Deprecated
        public static boolean getReverseLayout(@dza do8 do8Var) {
            return do8.super.getReverseLayout();
        }

        @Deprecated
        /* JADX INFO: renamed from: getViewportSize-YbymL2g, reason: not valid java name */
        public static long m1461getViewportSizeYbymL2g(@dza do8 do8Var) {
            return do8.super.mo1460getViewportSizeYbymL2g();
        }
    }

    default int getAfterContentPadding() {
        return 0;
    }

    default int getBeforeContentPadding() {
        return 0;
    }

    default int getMainAxisItemSpacing() {
        return 0;
    }

    @dza
    default xqb getOrientation() {
        return xqb.Vertical;
    }

    default boolean getReverseLayout() {
        return false;
    }

    int getTotalItemsCount();

    int getViewportEndOffset();

    /* JADX INFO: renamed from: getViewportSize-YbymL2g, reason: not valid java name */
    default long mo1460getViewportSizeYbymL2g() {
        return xu7.b.m5253getZeroYbymL2g();
    }

    int getViewportStartOffset();

    @dza
    List<yn8> getVisibleItemsInfo();
}
