package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
@p3f
public final class kme {

    @dza
    public final kbg a;

    @dza
    public final q9h b;

    @ip7
    public kme(@dza kbg kbgVar, @dza q9h q9hVar) {
        t08.checkNotNullParameter(kbgVar, "timeProvider");
        t08.checkNotNullParameter(q9hVar, "uuidGenerator");
        this.a = kbgVar;
        this.b = q9hVar;
    }

    private final String generateSessionId() {
        String string = this.b.next().toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = ulf.replace$default(string, "-", "", false, 4, (Object) null).toLowerCase(Locale.ROOT);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @dza
    public final cme generateNewSession(@k1b cme cmeVar) {
        String firstSessionId;
        String strGenerateSessionId = generateSessionId();
        return new cme(strGenerateSessionId, (cmeVar == null || (firstSessionId = cmeVar.getFirstSessionId()) == null) ? strGenerateSessionId : firstSessionId, cmeVar != null ? cmeVar.getSessionIndex() + 1 : 0, this.a.currentTime().getUs());
    }
}
