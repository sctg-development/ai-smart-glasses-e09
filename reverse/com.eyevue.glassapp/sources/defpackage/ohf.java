package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class ohf {

    public enum a {
        PENDING,
        RUNNING,
        COMPLETED,
        IDLE,
        UNKNOWN
    }

    @kya
    public static rf4 a(@kya String str, @kya String str2, @l1b String str3) {
        return new rf4.a(str, str2, str3).build();
    }

    @l1b
    public static kb1 getCurrentInfo(@kya String str, @kya String str2, @l1b String str3) {
        return getCurrentInfo(a(str, str2, str3));
    }

    public static a getStatus(@kya rf4 rf4Var) {
        a aVarIsCompletedOrUnknown = isCompletedOrUnknown(rf4Var);
        a aVar = a.COMPLETED;
        if (aVarIsCompletedOrUnknown == aVar) {
            return aVar;
        }
        ke4 ke4VarDownloadDispatcher = ajb.with().downloadDispatcher();
        if (ke4VarDownloadDispatcher.isPending(rf4Var)) {
            return a.PENDING;
        }
        return ke4VarDownloadDispatcher.isRunning(rf4Var) ? a.RUNNING : aVarIsCompletedOrUnknown;
    }

    public static boolean isCompleted(@kya rf4 rf4Var) {
        return isCompletedOrUnknown(rf4Var) == a.COMPLETED;
    }

    public static a isCompletedOrUnknown(@kya rf4 rf4Var) {
        pb1 pb1VarBreakpointStore = ajb.with().breakpointStore();
        kb1 kb1Var = pb1VarBreakpointStore.get(rf4Var.getId());
        String filename = rf4Var.getFilename();
        File parentFile = rf4Var.getParentFile();
        File file = rf4Var.getFile();
        if (kb1Var != null) {
            if (!kb1Var.isChunked() && kb1Var.getTotalLength() <= 0) {
                return a.UNKNOWN;
            }
            if (file != null && file.equals(kb1Var.getFile()) && file.exists() && kb1Var.getTotalOffset() == kb1Var.getTotalLength()) {
                return a.COMPLETED;
            }
            if (filename == null && kb1Var.getFile() != null && kb1Var.getFile().exists()) {
                return a.IDLE;
            }
            if (file != null && file.equals(kb1Var.getFile()) && file.exists()) {
                return a.IDLE;
            }
        } else {
            if (pb1VarBreakpointStore.isOnlyMemoryCache() || pb1VarBreakpointStore.isFileDirty(rf4Var.getId())) {
                return a.UNKNOWN;
            }
            if (file != null && file.exists()) {
                return a.COMPLETED;
            }
            String responseFilename = pb1VarBreakpointStore.getResponseFilename(rf4Var.getUrl());
            if (responseFilename != null && new File(parentFile, responseFilename).exists()) {
                return a.COMPLETED;
            }
        }
        return a.UNKNOWN;
    }

    public static boolean isSameTaskPendingOrRunning(@kya rf4 rf4Var) {
        return ajb.with().downloadDispatcher().findSameTask(rf4Var) != null;
    }

    @l1b
    public static kb1 getCurrentInfo(@kya rf4 rf4Var) {
        pb1 pb1VarBreakpointStore = ajb.with().breakpointStore();
        kb1 kb1Var = pb1VarBreakpointStore.get(pb1VarBreakpointStore.findOrCreateId(rf4Var));
        if (kb1Var == null) {
            return null;
        }
        return kb1Var.copy();
    }

    public static boolean isCompleted(@kya String str, @kya String str2, @l1b String str3) {
        return isCompleted(a(str, str2, str3));
    }

    public static a getStatus(@kya String str, @kya String str2, @l1b String str3) {
        return getStatus(a(str, str2, str3));
    }
}
