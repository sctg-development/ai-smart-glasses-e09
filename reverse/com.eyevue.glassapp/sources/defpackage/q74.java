package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q74 {
    public static final q74 a = new a();
    public static final q74 b = new b();
    public static final q74 c = new c();
    public static final q74 d = new d();
    public static final q74 e = new e();

    public class a extends q74 {
        @Override // defpackage.q74
        public boolean decodeCachedData() {
            return true;
        }

        @Override // defpackage.q74
        public boolean decodeCachedResource() {
            return true;
        }

        @Override // defpackage.q74
        public boolean isDataCacheable(ig3 ig3Var) {
            return ig3Var == ig3.REMOTE;
        }

        @Override // defpackage.q74
        public boolean isResourceCacheable(boolean z, ig3 ig3Var, ys4 ys4Var) {
            return (ig3Var == ig3.RESOURCE_DISK_CACHE || ig3Var == ig3.MEMORY_CACHE) ? false : true;
        }
    }

    public class b extends q74 {
        @Override // defpackage.q74
        public boolean decodeCachedData() {
            return false;
        }

        @Override // defpackage.q74
        public boolean decodeCachedResource() {
            return false;
        }

        @Override // defpackage.q74
        public boolean isDataCacheable(ig3 ig3Var) {
            return false;
        }

        @Override // defpackage.q74
        public boolean isResourceCacheable(boolean z, ig3 ig3Var, ys4 ys4Var) {
            return false;
        }
    }

    public class c extends q74 {
        @Override // defpackage.q74
        public boolean decodeCachedData() {
            return true;
        }

        @Override // defpackage.q74
        public boolean decodeCachedResource() {
            return false;
        }

        @Override // defpackage.q74
        public boolean isDataCacheable(ig3 ig3Var) {
            return (ig3Var == ig3.DATA_DISK_CACHE || ig3Var == ig3.MEMORY_CACHE) ? false : true;
        }

        @Override // defpackage.q74
        public boolean isResourceCacheable(boolean z, ig3 ig3Var, ys4 ys4Var) {
            return false;
        }
    }

    public class d extends q74 {
        @Override // defpackage.q74
        public boolean decodeCachedData() {
            return false;
        }

        @Override // defpackage.q74
        public boolean decodeCachedResource() {
            return true;
        }

        @Override // defpackage.q74
        public boolean isDataCacheable(ig3 ig3Var) {
            return false;
        }

        @Override // defpackage.q74
        public boolean isResourceCacheable(boolean z, ig3 ig3Var, ys4 ys4Var) {
            return (ig3Var == ig3.RESOURCE_DISK_CACHE || ig3Var == ig3.MEMORY_CACHE) ? false : true;
        }
    }

    public class e extends q74 {
        @Override // defpackage.q74
        public boolean decodeCachedData() {
            return true;
        }

        @Override // defpackage.q74
        public boolean decodeCachedResource() {
            return true;
        }

        @Override // defpackage.q74
        public boolean isDataCacheable(ig3 ig3Var) {
            return ig3Var == ig3.REMOTE;
        }

        @Override // defpackage.q74
        public boolean isResourceCacheable(boolean z, ig3 ig3Var, ys4 ys4Var) {
            return ((z && ig3Var == ig3.DATA_DISK_CACHE) || ig3Var == ig3.LOCAL) && ys4Var == ys4.TRANSFORMED;
        }
    }

    public abstract boolean decodeCachedData();

    public abstract boolean decodeCachedResource();

    public abstract boolean isDataCacheable(ig3 ig3Var);

    public abstract boolean isResourceCacheable(boolean z, ig3 ig3Var, ys4 ys4Var);
}
