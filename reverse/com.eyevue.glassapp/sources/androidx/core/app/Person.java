package androidx.core.app;

import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.smd;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Person {
    private static final String ICON_KEY = "icon";
    private static final String IS_BOT_KEY = "isBot";
    private static final String IS_IMPORTANT_KEY = "isImportant";
    private static final String KEY_KEY = "key";
    private static final String NAME_KEY = "name";
    private static final String URI_KEY = "uri";

    @l1b
    IconCompat mIcon;
    boolean mIsBot;
    boolean mIsImportant;

    @l1b
    String mKey;

    @l1b
    CharSequence mName;

    @l1b
    String mUri;

    @smd(22)
    public static class Api22Impl {
        private Api22Impl() {
        }

        @la4
        public static Person fromPersistableBundle(PersistableBundle persistableBundle) {
            return new Builder().setName(persistableBundle.getString("name")).setUri(persistableBundle.getString("uri")).setKey(persistableBundle.getString("key")).setBot(persistableBundle.getBoolean(Person.IS_BOT_KEY)).setImportant(persistableBundle.getBoolean(Person.IS_IMPORTANT_KEY)).build();
        }

        @la4
        public static PersistableBundle toPersistableBundle(Person person) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = person.mName;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", person.mUri);
            persistableBundle.putString("key", person.mKey);
            persistableBundle.putBoolean(Person.IS_BOT_KEY, person.mIsBot);
            persistableBundle.putBoolean(Person.IS_IMPORTANT_KEY, person.mIsImportant);
            return persistableBundle;
        }
    }

    @smd(28)
    public static class Api28Impl {
        private Api28Impl() {
        }

        @la4
        public static Person fromAndroidPerson(android.app.Person person) {
            return new Builder().setName(person.getName()).setIcon(person.getIcon() != null ? IconCompat.createFromIcon(person.getIcon()) : null).setUri(person.getUri()).setKey(person.getKey()).setBot(person.isBot()).setImportant(person.isImportant()).build();
        }

        @la4
        public static android.app.Person toAndroidPerson(Person person) {
            return new android.app.Person.Builder().setName(person.getName()).setIcon(person.getIcon() != null ? person.getIcon().toIcon() : null).setUri(person.getUri()).setKey(person.getKey()).setBot(person.isBot()).setImportant(person.isImportant()).build();
        }
    }

    public static class Builder {

        @l1b
        IconCompat mIcon;
        boolean mIsBot;
        boolean mIsImportant;

        @l1b
        String mKey;

        @l1b
        CharSequence mName;

        @l1b
        String mUri;

        public Builder() {
        }

        @kya
        public Person build() {
            return new Person(this);
        }

        @kya
        public Builder setBot(boolean z) {
            this.mIsBot = z;
            return this;
        }

        @kya
        public Builder setIcon(@l1b IconCompat iconCompat) {
            this.mIcon = iconCompat;
            return this;
        }

        @kya
        public Builder setImportant(boolean z) {
            this.mIsImportant = z;
            return this;
        }

        @kya
        public Builder setKey(@l1b String str) {
            this.mKey = str;
            return this;
        }

        @kya
        public Builder setName(@l1b CharSequence charSequence) {
            this.mName = charSequence;
            return this;
        }

        @kya
        public Builder setUri(@l1b String str) {
            this.mUri = str;
            return this;
        }

        public Builder(Person person) {
            this.mName = person.mName;
            this.mIcon = person.mIcon;
            this.mUri = person.mUri;
            this.mKey = person.mKey;
            this.mIsBot = person.mIsBot;
            this.mIsImportant = person.mIsImportant;
        }
    }

    public Person(Builder builder) {
        this.mName = builder.mName;
        this.mIcon = builder.mIcon;
        this.mUri = builder.mUri;
        this.mKey = builder.mKey;
        this.mIsBot = builder.mIsBot;
        this.mIsImportant = builder.mIsImportant;
    }

    @kya
    @smd(28)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static Person fromAndroidPerson(@kya android.app.Person person) {
        return Api28Impl.fromAndroidPerson(person);
    }

    @kya
    public static Person fromBundle(@kya Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(ICON_KEY);
        return new Builder().setName(bundle.getCharSequence("name")).setIcon(bundle2 != null ? IconCompat.createFromBundle(bundle2) : null).setUri(bundle.getString("uri")).setKey(bundle.getString("key")).setBot(bundle.getBoolean(IS_BOT_KEY)).setImportant(bundle.getBoolean(IS_IMPORTANT_KEY)).build();
    }

    @kya
    @smd(22)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static Person fromPersistableBundle(@kya PersistableBundle persistableBundle) {
        return Api22Impl.fromPersistableBundle(persistableBundle);
    }

    public boolean equals(@l1b Object obj) {
        if (obj == null || !(obj instanceof Person)) {
            return false;
        }
        Person person = (Person) obj;
        String key = getKey();
        String key2 = person.getKey();
        if (key == null && key2 == null) {
            return Objects.equals(Objects.toString(getName()), Objects.toString(person.getName())) && Objects.equals(getUri(), person.getUri()) && Boolean.valueOf(isBot()).equals(Boolean.valueOf(person.isBot())) && Boolean.valueOf(isImportant()).equals(Boolean.valueOf(person.isImportant()));
        }
        return Objects.equals(key, key2);
    }

    @l1b
    public IconCompat getIcon() {
        return this.mIcon;
    }

    @l1b
    public String getKey() {
        return this.mKey;
    }

    @l1b
    public CharSequence getName() {
        return this.mName;
    }

    @l1b
    public String getUri() {
        return this.mUri;
    }

    public int hashCode() {
        String key = getKey();
        return key != null ? key.hashCode() : Objects.hash(getName(), getUri(), Boolean.valueOf(isBot()), Boolean.valueOf(isImportant()));
    }

    public boolean isBot() {
        return this.mIsBot;
    }

    public boolean isImportant() {
        return this.mIsImportant;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public String resolveToLegacyUri() {
        String str = this.mUri;
        if (str != null) {
            return str;
        }
        if (this.mName == null) {
            return "";
        }
        return "name:" + ((Object) this.mName);
    }

    @kya
    @smd(28)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public android.app.Person toAndroidPerson() {
        return Api28Impl.toAndroidPerson(this);
    }

    @kya
    public Builder toBuilder() {
        return new Builder(this);
    }

    @kya
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.mName);
        IconCompat iconCompat = this.mIcon;
        bundle.putBundle(ICON_KEY, iconCompat != null ? iconCompat.toBundle() : null);
        bundle.putString("uri", this.mUri);
        bundle.putString("key", this.mKey);
        bundle.putBoolean(IS_BOT_KEY, this.mIsBot);
        bundle.putBoolean(IS_IMPORTANT_KEY, this.mIsImportant);
        return bundle;
    }

    @kya
    @smd(22)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public PersistableBundle toPersistableBundle() {
        return Api22Impl.toPersistableBundle(this);
    }
}
