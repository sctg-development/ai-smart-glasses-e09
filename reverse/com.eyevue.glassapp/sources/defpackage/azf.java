package defpackage;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryFlag;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public abstract class azf {
    public static final azf a = pickSecureCreator();

    public static final class b extends azf {
        public static final int b = 10000;

        private b() {
            super();
        }

        @Override // defpackage.azf
        public File a() {
            File file = new File(eef.JAVA_IO_TMPDIR.value());
            String str = System.currentTimeMillis() + "-";
            for (int i = 0; i < 10000; i++) {
                File file2 = new File(file, str + i);
                if (file2.mkdir()) {
                    return file2;
                }
            }
            throw new IllegalStateException("Failed to create directory within 10000 attempts (tried " + str + "0 to " + str + "9999)");
        }

        @Override // defpackage.azf
        public File b(String prefix) throws IOException {
            return File.createTempFile(prefix, null, null);
        }
    }

    @af7
    public static final class c extends azf {
        public static final b b;
        public static final b c;

        public class a implements FileAttribute<qk7<AclEntry>> {
            public final /* synthetic */ qk7 a;

            public a(final qk7 val$acl) {
                this.a = val$acl;
            }

            @Override // java.nio.file.attribute.FileAttribute
            public String name() {
                return "acl:acl";
            }

            @Override // java.nio.file.attribute.FileAttribute
            public qk7<AclEntry> value() {
                return this.a;
            }
        }

        @af7
        public interface b {
            FileAttribute<?> get() throws IOException;
        }

        static {
            Set<String> setSupportedFileAttributeViews = FileSystems.getDefault().supportedFileAttributeViews();
            if (setSupportedFileAttributeViews.contains("posix")) {
                b = new b() { // from class: bzf
                    @Override // azf.c.b
                    public final FileAttribute get() {
                        return azf.c.lambda$static$0();
                    }
                };
                c = new b() { // from class: czf
                    @Override // azf.c.b
                    public final FileAttribute get() {
                        return azf.c.lambda$static$1();
                    }
                };
            } else if (setSupportedFileAttributeViews.contains("acl")) {
                b bVarUserPermissions = userPermissions();
                c = bVarUserPermissions;
                b = bVarUserPermissions;
            } else {
                b bVar = new b() { // from class: dzf
                    @Override // azf.c.b
                    public final FileAttribute get() {
                        return azf.c.lambda$static$2();
                    }
                };
                c = bVar;
                b = bVar;
            }
        }

        private c() {
            super();
        }

        private static String getUsername() {
            String strValue = eef.USER_NAME.value();
            Objects.requireNonNull(strValue);
            try {
                Class<?> cls = Class.forName("java.lang.ProcessHandle");
                Class<?> cls2 = Class.forName("java.lang.ProcessHandle$Info");
                Class<?> cls3 = Class.forName("java.util.Optional");
                Method method = cls.getMethod("current", null);
                Method method2 = cls.getMethod(ruc.j, null);
                Object objInvoke = cls3.getMethod("orElse", Object.class).invoke(cls2.getMethod("user", null).invoke(method2.invoke(method.invoke(null, null), null), null), strValue);
                Objects.requireNonNull(objInvoke);
                return (String) objInvoke;
            } catch (ClassNotFoundException unused) {
                return strValue;
            } catch (IllegalAccessException | NoSuchMethodException unused2) {
                return strValue;
            } catch (InvocationTargetException e) {
                w9g.throwIfUnchecked(e.getCause());
                return strValue;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$static$0() throws IOException {
            return PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$static$1() throws IOException {
            return PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$static$2() throws IOException {
            throw new IOException("unrecognized FileSystem type " + FileSystems.getDefault());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$userPermissions$3(FileAttribute fileAttribute) throws IOException {
            return fileAttribute;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$userPermissions$4(IOException iOException) throws IOException {
            throw new IOException("Could not find user", iOException);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b userPermissions() {
            try {
                final a aVar = new a(qk7.of(AclEntry.newBuilder().setType(AclEntryType.ALLOW).setPrincipal(FileSystems.getDefault().getUserPrincipalLookupService().lookupPrincipalByName(getUsername())).setPermissions(EnumSet.allOf(AclEntryPermission.class)).setFlags(AclEntryFlag.DIRECTORY_INHERIT, AclEntryFlag.FILE_INHERIT).build()));
                return new b() { // from class: ezf
                    @Override // azf.c.b
                    public final FileAttribute get() {
                        return azf.c.lambda$userPermissions$3(aVar);
                    }
                };
            } catch (IOException e) {
                return new b() { // from class: fzf
                    @Override // azf.c.b
                    public final FileAttribute get() {
                        return azf.c.lambda$userPermissions$4(e);
                    }
                };
            }
        }

        @Override // defpackage.azf
        public File a() {
            try {
                return Files.createTempDirectory(Paths.get(eef.JAVA_IO_TMPDIR.value(), new String[0]), null, c.get()).toFile();
            } catch (IOException e) {
                throw new IllegalStateException("Failed to create directory", e);
            }
        }

        @Override // defpackage.azf
        public File b(String prefix) throws IOException {
            return Files.createTempFile(Paths.get(eef.JAVA_IO_TMPDIR.value(), new String[0]), prefix, null, b.get()).toFile();
        }
    }

    public static final class d extends azf {
        public static final String b = "Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().";

        private d() {
            super();
        }

        @Override // defpackage.azf
        public File a() {
            throw new IllegalStateException(b);
        }

        @Override // defpackage.azf
        public File b(String prefix) throws IOException {
            throw new IOException(b);
        }
    }

    @af7
    @nkh
    public static void c() throws IOException {
        c.userPermissions().get();
    }

    private static azf pickSecureCreator() {
        try {
            try {
                return new c();
            } catch (ClassNotFoundException unused) {
                return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue() < ((Integer) Class.forName("android.os.Build$VERSION_CODES").getField("JELLY_BEAN").get(null)).intValue() ? new d() : new b();
            }
        } catch (ClassNotFoundException unused2) {
            return new d();
        } catch (IllegalAccessException unused3) {
            return new d();
        } catch (NoSuchFieldException unused4) {
            return new d();
        }
    }

    public abstract File a();

    public abstract File b(String prefix) throws IOException;

    private azf() {
    }
}
