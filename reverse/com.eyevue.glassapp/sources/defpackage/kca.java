package defpackage;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class kca {
    public static final Gson a = new Gson();
    public static final Type b = new a().getType();

    public class a extends TypeToken<List<nkg>> {
    }

    @hug
    public static String fromMessageList(List<nkg> list) {
        if (list == null) {
            return null;
        }
        return a.toJson(list);
    }

    @hug
    public static List<nkg> toMessageList(String json) {
        if (json == null) {
            return null;
        }
        return (List) a.fromJson(json, b);
    }
}
