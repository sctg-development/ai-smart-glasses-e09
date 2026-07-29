package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class gme implements ysa {
    public final fme a;

    public gme(fme fmeVar) {
        this.a = fmeVar;
    }

    @Override // defpackage.ysa
    public File getAppFile() {
        return this.a.e;
    }

    @Override // defpackage.ysa
    public t33.a getApplicationExitInto() {
        fme.c cVar = this.a.a;
        if (cVar != null) {
            return cVar.b;
        }
        return null;
    }

    @Override // defpackage.ysa
    public File getBinaryImagesFile() {
        return this.a.b;
    }

    @Override // defpackage.ysa
    public File getDeviceFile() {
        return this.a.f;
    }

    @Override // defpackage.ysa
    public File getMetadataFile() {
        return this.a.c;
    }

    @Override // defpackage.ysa
    public File getMinidumpFile() {
        return this.a.a.a;
    }

    @Override // defpackage.ysa
    public File getOsFile() {
        return this.a.g;
    }

    @Override // defpackage.ysa
    public File getSessionFile() {
        return this.a.d;
    }
}
