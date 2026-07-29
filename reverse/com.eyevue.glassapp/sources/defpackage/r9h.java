package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class r9h implements q9h {

    @dza
    public static final r9h a = new r9h();

    private r9h() {
    }

    @Override // defpackage.q9h
    @dza
    public UUID next() {
        UUID uuidRandomUUID = UUID.randomUUID();
        t08.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        return uuidRandomUUID;
    }
}
