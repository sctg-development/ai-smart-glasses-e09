package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class ksd {

    @dza
    public static final ksd a = new ksd();

    @dza
    public static final String b = "ROOM";

    @dza
    public static final String c = "room_master_table";

    @dza
    public static final String d = "_CursorConverter";

    private ksd() {
    }

    @lb8
    @dza
    public static final <T extends lsd> lsd.a<T> databaseBuilder(@dza Context context, @dza Class<T> cls, @k1b String str) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cls, "klass");
        if (str == null || zlf.isBlank(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new lsd.a<>(context, cls, str);
    }

    @lb8
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final <T, C> T getGeneratedImplementation(@dza Class<C> cls, @dza String str) {
        String str2;
        t08.checkNotNullParameter(cls, "klass");
        t08.checkNotNullParameter(str, "suffix");
        Package r1 = cls.getPackage();
        t08.checkNotNull(r1);
        String name = r1.getName();
        String canonicalName = cls.getCanonicalName();
        t08.checkNotNull(canonicalName);
        t08.checkNotNullExpressionValue(name, "fullPackage");
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            t08.checkNotNullExpressionValue(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String str3 = ulf.replace$default(canonicalName, jo7.c, '_', false, 4, (Object) null) + str;
        try {
            if (name.length() == 0) {
                str2 = str3;
            } else {
                str2 = name + jo7.c + str3;
            }
            Class<?> cls2 = Class.forName(str2, true, cls.getClassLoader());
            t08.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            return (T) cls2.newInstance();
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + str3 + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + cls + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls + ".canonicalName");
        }
    }

    @lb8
    @dza
    public static final <T extends lsd> lsd.a<T> inMemoryDatabaseBuilder(@dza Context context, @dza Class<T> cls) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cls, "klass");
        return new lsd.a<>(context, cls, null);
    }
}
