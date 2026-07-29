package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class o33 implements l33 {
    public static final ysa c = new b();
    public final aw3<l33> a;
    public final AtomicReference<l33> b = new AtomicReference<>(null);

    public static final class b implements ysa {
        private b() {
        }

        @Override // defpackage.ysa
        public File getAppFile() {
            return null;
        }

        @Override // defpackage.ysa
        public t33.a getApplicationExitInto() {
            return null;
        }

        @Override // defpackage.ysa
        public File getBinaryImagesFile() {
            return null;
        }

        @Override // defpackage.ysa
        public File getDeviceFile() {
            return null;
        }

        @Override // defpackage.ysa
        public File getMetadataFile() {
            return null;
        }

        @Override // defpackage.ysa
        public File getMinidumpFile() {
            return null;
        }

        @Override // defpackage.ysa
        public File getOsFile() {
            return null;
        }

        @Override // defpackage.ysa
        public File getSessionFile() {
            return null;
        }
    }

    public o33(aw3<l33> aw3Var) {
        this.a = aw3Var;
        aw3Var.whenAvailable(new aw3.a() { // from class: m33
            @Override // aw3.a
            public final void handle(zzc zzcVar) {
                this.a.lambda$new$0(zzcVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(zzc zzcVar) {
        w59.getLogger().d("Crashlytics native component now available.");
        this.b.set((l33) zzcVar.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prepareNativeSession$1(String str, String str2, long j, sgf sgfVar, zzc zzcVar) {
        ((l33) zzcVar.get()).prepareNativeSession(str, str2, j, sgfVar);
    }

    @Override // defpackage.l33
    @kya
    public ysa getSessionFileProvider(@kya String str) {
        l33 l33Var = this.b.get();
        return l33Var == null ? c : l33Var.getSessionFileProvider(str);
    }

    @Override // defpackage.l33
    public boolean hasCrashDataForCurrentSession() {
        l33 l33Var = this.b.get();
        return l33Var != null && l33Var.hasCrashDataForCurrentSession();
    }

    @Override // defpackage.l33
    public boolean hasCrashDataForSession(@kya String str) {
        l33 l33Var = this.b.get();
        return l33Var != null && l33Var.hasCrashDataForSession(str);
    }

    @Override // defpackage.l33
    public void prepareNativeSession(@kya final String str, @kya final String str2, final long j, @kya final sgf sgfVar) {
        w59.getLogger().v("Deferring native open session: " + str);
        this.a.whenAvailable(new aw3.a() { // from class: n33
            @Override // aw3.a
            public final void handle(zzc zzcVar) {
                o33.lambda$prepareNativeSession$1(str, str2, j, sgfVar, zzcVar);
            }
        });
    }
}
