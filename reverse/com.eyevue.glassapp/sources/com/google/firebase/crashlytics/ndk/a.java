package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import defpackage.b53;
import defpackage.gme;
import defpackage.kya;
import defpackage.l33;
import defpackage.mi5;
import defpackage.sgf;
import defpackage.w59;
import defpackage.ysa;

/* JADX INFO: loaded from: classes5.dex */
public class a implements l33 {
    public static a e;
    public final b53 a;
    public boolean b;
    public String c;
    public InterfaceC0259a d;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.ndk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0259a {
        void installHandler();
    }

    public a(@kya b53 b53Var, boolean z) {
        this.a = b53Var;
        this.b = z;
    }

    public static a b(@kya Context context, boolean z) {
        a aVar = new a(new b53(context, new JniNativeApi(context), new mi5(context)), z);
        e = aVar;
        return aVar;
    }

    @kya
    public static a getInstance() {
        a aVar = e;
        if (aVar != null) {
            return aVar;
        }
        throw new NullPointerException("FirebaseCrashlyticsNdk component is not present.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareNativeSession$0(String str, String str2, long j, sgf sgfVar) {
        w59.getLogger().d("Initializing native session: " + str);
        if (this.a.initialize(str, str2, j, sgfVar)) {
            return;
        }
        w59.getLogger().w("Failed to initialize Crashlytics NDK for session " + str);
    }

    @Override // defpackage.l33
    @kya
    public ysa getSessionFileProvider(@kya String str) {
        return new gme(this.a.getFilesForSession(str));
    }

    @Override // defpackage.l33
    public boolean hasCrashDataForCurrentSession() {
        String str = this.c;
        return str != null && hasCrashDataForSession(str);
    }

    @Override // defpackage.l33
    public boolean hasCrashDataForSession(@kya String str) {
        return this.a.hasCrashDataForSession(str);
    }

    public synchronized void installSignalHandler() {
        InterfaceC0259a interfaceC0259a = this.d;
        if (interfaceC0259a != null) {
            interfaceC0259a.installHandler();
            return;
        }
        if (this.b) {
            w59.getLogger().w("Native signal handler already installed; skipping re-install.");
        } else {
            w59.getLogger().d("Deferring signal handler installation until the FirebaseCrashlyticsNdk session has been prepared");
            this.b = true;
        }
    }

    @Override // defpackage.l33
    public synchronized void prepareNativeSession(@kya final String str, @kya final String str2, final long j, @kya final sgf sgfVar) {
        this.c = str;
        InterfaceC0259a interfaceC0259a = new InterfaceC0259a() { // from class: nm5
            @Override // com.google.firebase.crashlytics.ndk.a.InterfaceC0259a
            public final void installHandler() {
                this.a.lambda$prepareNativeSession$0(str, str2, j, sgfVar);
            }
        };
        this.d = interfaceC0259a;
        if (this.b) {
            interfaceC0259a.installHandler();
        }
    }
}
