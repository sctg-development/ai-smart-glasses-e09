package defpackage;

import androidx.media3.exoplayer.scheduler.Requirements;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface f6e {
    boolean cancel();

    Requirements getSupportedRequirements(Requirements requirements);

    boolean schedule(Requirements requirements, String str, String str2);
}
