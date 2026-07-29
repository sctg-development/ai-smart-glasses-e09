package defpackage;

import android.net.ConnectivityManager;
import java.io.File;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class qf4 {
    public static final String c = "DownloadStrategy";
    public static final long d = 1048576;
    public static final long e = 5242880;
    public static final long f = 52428800;
    public static final long g = 104857600;
    public static final Pattern h = Pattern.compile(".*\\\\|/([^\\\\|/|?]*)\\??");
    public Boolean a = null;
    public ConnectivityManager b = null;

    public static class b {

        @kya
        public ge4.a a;

        @kya
        public kb1 b;
        public int c;

        public b(@kya ge4.a aVar, int i, @kya kb1 kb1Var) {
            this.a = aVar;
            this.b = kb1Var;
            this.c = i;
        }

        public void inspect() throws IOException {
            l41 block = this.b.getBlock(this.c);
            int responseCode = this.a.getResponseCode();
            spd preconditionFailedCause = ajb.with().downloadStrategy().getPreconditionFailedCause(responseCode, block.getCurrentOffset() != 0, this.b, this.a.getResponseHeaderField(u8h.g));
            if (preconditionFailedCause != null) {
                throw new tpd(preconditionFailedCause);
            }
            if (ajb.with().downloadStrategy().isServerCanceled(responseCode, block.getCurrentOffset() != 0)) {
                throw new fke(responseCode, block.getCurrentOffset());
            }
        }
    }

    public String a(@l1b String str, @kya rf4 rf4Var) throws IOException {
        if (!u8h.isEmpty(str)) {
            return str;
        }
        String url = rf4Var.getUrl();
        Matcher matcher = h.matcher(url);
        String strMd5 = null;
        while (matcher.find()) {
            strMd5 = matcher.group(1);
        }
        if (u8h.isEmpty(strMd5)) {
            strMd5 = u8h.md5(url);
        }
        if (strMd5 != null) {
            return strMd5;
        }
        throw new IOException("Can't find valid filename.");
    }

    public int determineBlockCount(@kya rf4 rf4Var, long j) {
        if (rf4Var.getSetConnectionCount() != null) {
            return rf4Var.getSetConnectionCount().intValue();
        }
        if (j < 1048576) {
            return 1;
        }
        if (j < 5242880) {
            return 2;
        }
        if (j < f) {
            return 3;
        }
        return j < 104857600 ? 4 : 5;
    }

    @l1b
    public spd getPreconditionFailedCause(int i, boolean z, @kya kb1 kb1Var, @l1b String str) {
        String etag = kb1Var.getEtag();
        if (i == 412) {
            return spd.RESPONSE_PRECONDITION_FAILED;
        }
        if (!u8h.isEmpty(etag) && !u8h.isEmpty(str) && !str.equals(etag)) {
            return spd.RESPONSE_ETAG_CHANGED;
        }
        if (i == 201 && z) {
            return spd.RESPONSE_CREATED_RANGE_NOT_FROM_0;
        }
        if (i == 205 && z) {
            return spd.RESPONSE_RESET_RANGE_NOT_FROM_0;
        }
        return null;
    }

    public boolean inspectAnotherSameInfo(@kya rf4 rf4Var, @kya kb1 kb1Var, long j) {
        pb1 pb1VarBreakpointStore;
        kb1 kb1VarFindAnotherInfoFromCompare;
        if (!rf4Var.isFilenameFromResponse() || (kb1VarFindAnotherInfoFromCompare = (pb1VarBreakpointStore = ajb.with().breakpointStore()).findAnotherInfoFromCompare(rf4Var, kb1Var)) == null) {
            return false;
        }
        pb1VarBreakpointStore.remove(kb1VarFindAnotherInfoFromCompare.getId());
        if (kb1VarFindAnotherInfoFromCompare.getTotalOffset() <= ajb.with().downloadStrategy().reuseIdledSameInfoThresholdBytes()) {
            return false;
        }
        if ((kb1VarFindAnotherInfoFromCompare.getEtag() != null && !kb1VarFindAnotherInfoFromCompare.getEtag().equals(kb1Var.getEtag())) || kb1VarFindAnotherInfoFromCompare.getTotalLength() != j || kb1VarFindAnotherInfoFromCompare.getFile() == null || !kb1VarFindAnotherInfoFromCompare.getFile().exists()) {
            return false;
        }
        kb1Var.reuseBlocks(kb1VarFindAnotherInfoFromCompare);
        u8h.d(c, "Reuse another same info: " + kb1Var);
        return true;
    }

    public void inspectFilenameFromResume(@kya String str, @kya rf4 rf4Var) {
        if (u8h.isEmpty(rf4Var.getFilename())) {
            rf4Var.getFilenameHolder().a(str);
        }
    }

    public void inspectNetworkAvailable() throws UnknownHostException {
        if (this.a == null) {
            this.a = Boolean.valueOf(u8h.checkPermission(no3.b));
        }
        if (this.a.booleanValue()) {
            if (this.b == null) {
                this.b = (ConnectivityManager) ajb.with().context().getSystemService("connectivity");
            }
            if (!u8h.isNetworkAvailable(this.b)) {
                throw new UnknownHostException("network is not available!");
            }
        }
    }

    public void inspectNetworkOnWifi(@kya rf4 rf4Var) throws IOException {
        if (this.a == null) {
            this.a = Boolean.valueOf(u8h.checkPermission(no3.b));
        }
        if (rf4Var.isWifiRequired()) {
            if (!this.a.booleanValue()) {
                throw new IOException("required for access network state but don't have the permission of Manifest.permission.ACCESS_NETWORK_STATE, please declare this permission first on your AndroidManifest, so we can handle the case of downloading required wifi state.");
            }
            if (this.b == null) {
                this.b = (ConnectivityManager) ajb.with().context().getSystemService("connectivity");
            }
            if (u8h.isNetworkNotOnWifiType(this.b)) {
                throw new ava();
            }
        }
    }

    public boolean isServerCanceled(int i, boolean z) {
        if (i == 206 || i == 200) {
            return i == 200 && z;
        }
        return true;
    }

    public boolean isUseMultiBlock(boolean z) {
        if (ajb.with().outputStreamFactory().supportSeek()) {
            return z;
        }
        return false;
    }

    public b resumeAvailableResponseCheck(ge4.a aVar, int i, kb1 kb1Var) {
        return new b(aVar, i, kb1Var);
    }

    public long reuseIdledSameInfoThresholdBytes() {
        return 10240L;
    }

    public void validFilenameFromResponse(@l1b String str, @kya rf4 rf4Var, @kya kb1 kb1Var) throws IOException {
        if (u8h.isEmpty(rf4Var.getFilename())) {
            String strA = a(str, rf4Var);
            if (u8h.isEmpty(rf4Var.getFilename())) {
                synchronized (rf4Var) {
                    try {
                        if (u8h.isEmpty(rf4Var.getFilename())) {
                            rf4Var.getFilenameHolder().a(strA);
                            kb1Var.getFilenameHolder().a(strA);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public boolean validFilenameFromStore(@kya rf4 rf4Var) {
        String responseFilename = ajb.with().breakpointStore().getResponseFilename(rf4Var.getUrl());
        if (responseFilename == null) {
            return false;
        }
        rf4Var.getFilenameHolder().a(responseFilename);
        return true;
    }

    public void validInfoOnCompleted(@kya rf4 rf4Var, @kya pf4 pf4Var) {
        long length;
        kb1 afterCompleted = pf4Var.getAfterCompleted(rf4Var.getId());
        if (afterCompleted == null) {
            afterCompleted = new kb1(rf4Var.getId(), rf4Var.getUrl(), rf4Var.getParentFile(), rf4Var.getFilename());
            if (u8h.isUriContentScheme(rf4Var.getUri())) {
                length = u8h.getSizeFromContentUri(rf4Var.getUri());
            } else {
                File file = rf4Var.getFile();
                if (file == null) {
                    u8h.w(c, "file is not ready on valid info for task on complete state " + rf4Var);
                    length = 0;
                } else {
                    length = file.length();
                }
            }
            long j = length;
            afterCompleted.addBlock(new l41(0L, j, j));
        }
        rf4.c.setBreakpointInfo(rf4Var, afterCompleted);
    }

    public static class a {
        public volatile String a;
        public final boolean b = false;

        public a() {
        }

        public void a(@kya String str) {
            this.a = str;
        }

        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            if (this.a == null) {
                return ((a) obj).a == null;
            }
            return this.a.equals(((a) obj).a);
        }

        @l1b
        public String get() {
            return this.a;
        }

        public int hashCode() {
            if (this.a == null) {
                return 0;
            }
            return this.a.hashCode();
        }

        public boolean isFilenameProvidedByConstruct() {
            return this.b;
        }

        public a(@kya String str) {
            this.a = str;
        }
    }
}
