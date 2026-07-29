package defpackage;

import com.google.auto.value.AutoValue;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@us4
@AutoValue
public abstract class t33 {
    public static final Charset a = Charset.forName("UTF-8");

    @AutoValue
    public static abstract class a {

        /* JADX INFO: renamed from: t33$a$a, reason: collision with other inner class name */
        @AutoValue
        public static abstract class AbstractC0664a {

            /* JADX INFO: renamed from: t33$a$a$a, reason: collision with other inner class name */
            @AutoValue.Builder
            public static abstract class AbstractC0665a {
                @kya
                public abstract AbstractC0664a build();

                @kya
                public abstract AbstractC0665a setArch(@kya String str);

                @kya
                public abstract AbstractC0665a setBuildId(@kya String str);

                @kya
                public abstract AbstractC0665a setLibraryName(@kya String str);
            }

            @kya
            public static AbstractC0665a builder() {
                return new ai0.b();
            }

            @kya
            public abstract String getArch();

            @kya
            public abstract String getBuildId();

            @kya
            public abstract String getLibraryName();
        }

        @AutoValue.Builder
        public static abstract class b {
            @kya
            public abstract a build();

            @kya
            public abstract b setBuildIdMappingForArch(@l1b List<AbstractC0664a> list);

            @kya
            public abstract b setImportance(@kya int i);

            @kya
            public abstract b setPid(@kya int i);

            @kya
            public abstract b setProcessName(@kya String str);

            @kya
            public abstract b setPss(@kya long j);

            @kya
            public abstract b setReasonCode(@kya int i);

            @kya
            public abstract b setRss(@kya long j);

            @kya
            public abstract b setTimestamp(@kya long j);

            @kya
            public abstract b setTraceFile(@l1b String str);
        }

        @kya
        public static b builder() {
            return new zh0.b();
        }

        @l1b
        public abstract List<AbstractC0664a> getBuildIdMappingForArch();

        @kya
        public abstract int getImportance();

        @kya
        public abstract int getPid();

        @kya
        public abstract String getProcessName();

        @kya
        public abstract long getPss();

        @kya
        public abstract int getReasonCode();

        @kya
        public abstract long getRss();

        @kya
        public abstract long getTimestamp();

        @l1b
        public abstract String getTraceFile();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
        public static final int q = 5;
        public static final int r = 6;
        public static final int s = 9;
        public static final int t = 0;
        public static final int u = 1;
        public static final int v = 7;
    }

    @AutoValue.Builder
    public static abstract class c {
        @kya
        public abstract t33 build();

        @kya
        public abstract c setAppExitInfo(a aVar);

        @kya
        public abstract c setAppQualitySessionId(@l1b String str);

        @kya
        public abstract c setBuildVersion(@kya String str);

        @kya
        public abstract c setDisplayVersion(@kya String str);

        @kya
        public abstract c setFirebaseAuthenticationToken(@l1b String str);

        @kya
        public abstract c setFirebaseInstallationId(@l1b String str);

        @kya
        public abstract c setGmpAppId(@kya String str);

        @kya
        public abstract c setInstallationUuid(@kya String str);

        @kya
        public abstract c setNdkPayload(e eVar);

        @kya
        public abstract c setPlatform(int i);

        @kya
        public abstract c setSdkVersion(@kya String str);

        @kya
        public abstract c setSession(@kya f fVar);
    }

    @AutoValue
    public static abstract class d {

        @AutoValue.Builder
        public static abstract class a {
            @kya
            public abstract d build();

            @kya
            public abstract a setKey(@kya String str);

            @kya
            public abstract a setValue(@kya String str);
        }

        @kya
        public static a builder() {
            return new bi0.b();
        }

        @kya
        public abstract String getKey();

        @kya
        public abstract String getValue();
    }

    @AutoValue
    public static abstract class e {

        @AutoValue.Builder
        public static abstract class a {
            public abstract e build();

            public abstract a setFiles(List<b> list);

            public abstract a setOrgId(String str);
        }

        @AutoValue
        public static abstract class b {

            @AutoValue.Builder
            public static abstract class a {
                public abstract b build();

                public abstract a setContents(byte[] bArr);

                public abstract a setFilename(String str);
            }

            @kya
            public static a builder() {
                return new di0.b();
            }

            @kya
            public abstract byte[] getContents();

            @kya
            public abstract String getFilename();
        }

        @kya
        public static a builder() {
            return new ci0.b();
        }

        public abstract a a();

        @kya
        public abstract List<b> getFiles();

        @l1b
        public abstract String getOrgId();
    }

    @AutoValue
    public static abstract class f {

        @AutoValue
        public static abstract class a {

            /* JADX INFO: renamed from: t33$f$a$a, reason: collision with other inner class name */
            @AutoValue.Builder
            public static abstract class AbstractC0666a {
                @kya
                public abstract a build();

                @kya
                public abstract AbstractC0666a setDevelopmentPlatform(@l1b String str);

                @kya
                public abstract AbstractC0666a setDevelopmentPlatformVersion(@l1b String str);

                @kya
                public abstract AbstractC0666a setDisplayVersion(@kya String str);

                @kya
                public abstract AbstractC0666a setIdentifier(@kya String str);

                @kya
                public abstract AbstractC0666a setInstallationUuid(@kya String str);

                @kya
                public abstract AbstractC0666a setOrganization(@kya b bVar);

                @kya
                public abstract AbstractC0666a setVersion(@kya String str);
            }

            @AutoValue
            public static abstract class b {

                /* JADX INFO: renamed from: t33$f$a$b$a, reason: collision with other inner class name */
                @AutoValue.Builder
                public static abstract class AbstractC0667a {
                    @kya
                    public abstract b build();

                    @kya
                    public abstract AbstractC0667a setClsId(@kya String str);
                }

                @kya
                public static AbstractC0667a builder() {
                    return new gi0.b();
                }

                @kya
                public abstract AbstractC0667a a();

                @kya
                public abstract String getClsId();
            }

            @kya
            public static AbstractC0666a builder() {
                return new fi0.b();
            }

            @kya
            public abstract AbstractC0666a a();

            @kya
            public a b(@kya String str) {
                b organization = getOrganization();
                return a().setOrganization((organization != null ? organization.a() : b.builder()).setClsId(str).build()).build();
            }

            @l1b
            public abstract String getDevelopmentPlatform();

            @l1b
            public abstract String getDevelopmentPlatformVersion();

            @l1b
            public abstract String getDisplayVersion();

            @kya
            public abstract String getIdentifier();

            @l1b
            public abstract String getInstallationUuid();

            @l1b
            public abstract b getOrganization();

            @kya
            public abstract String getVersion();
        }

        @AutoValue.Builder
        public static abstract class b {
            @kya
            public abstract f build();

            @kya
            public abstract b setApp(@kya a aVar);

            @kya
            public abstract b setAppQualitySessionId(@l1b String str);

            @kya
            public abstract b setCrashed(boolean z);

            @kya
            public abstract b setDevice(@kya c cVar);

            @kya
            public abstract b setEndedAt(@kya Long l);

            @kya
            public abstract b setEvents(@kya List<d> list);

            @kya
            public abstract b setGenerator(@kya String str);

            @kya
            public abstract b setGeneratorType(int i);

            @kya
            public abstract b setIdentifier(@kya String str);

            @kya
            public b setIdentifierFromUtf8Bytes(@kya byte[] bArr) {
                return setIdentifier(new String(bArr, t33.a));
            }

            @kya
            public abstract b setOs(@kya e eVar);

            @kya
            public abstract b setStartedAt(long j);

            @kya
            public abstract b setUser(@kya AbstractC0681f abstractC0681f);
        }

        @AutoValue
        public static abstract class c {

            @AutoValue.Builder
            public static abstract class a {
                @kya
                public abstract c build();

                @kya
                public abstract a setArch(int i);

                @kya
                public abstract a setCores(int i);

                @kya
                public abstract a setDiskSpace(long j);

                @kya
                public abstract a setManufacturer(@kya String str);

                @kya
                public abstract a setModel(@kya String str);

                @kya
                public abstract a setModelClass(@kya String str);

                @kya
                public abstract a setRam(long j);

                @kya
                public abstract a setSimulator(boolean z);

                @kya
                public abstract a setState(int i);
            }

            @kya
            public static a builder() {
                return new hi0.b();
            }

            @kya
            public abstract int getArch();

            public abstract int getCores();

            public abstract long getDiskSpace();

            @kya
            public abstract String getManufacturer();

            @kya
            public abstract String getModel();

            @kya
            public abstract String getModelClass();

            public abstract long getRam();

            public abstract int getState();

            public abstract boolean isSimulator();
        }

        @AutoValue
        public static abstract class d {

            @AutoValue
            public static abstract class a {

                /* JADX INFO: renamed from: t33$f$d$a$a, reason: collision with other inner class name */
                @AutoValue.Builder
                public static abstract class AbstractC0668a {
                    @kya
                    public abstract a build();

                    @kya
                    public abstract AbstractC0668a setAppProcessDetails(@l1b List<c> list);

                    @kya
                    public abstract AbstractC0668a setBackground(@l1b Boolean bool);

                    @kya
                    public abstract AbstractC0668a setCurrentProcessDetails(@l1b c cVar);

                    @kya
                    public abstract AbstractC0668a setCustomAttributes(@kya List<d> list);

                    @kya
                    public abstract AbstractC0668a setExecution(@kya b bVar);

                    @kya
                    public abstract AbstractC0668a setInternalKeys(@kya List<d> list);

                    @kya
                    public abstract AbstractC0668a setUiOrientation(int i);
                }

                @AutoValue
                public static abstract class b {

                    /* JADX INFO: renamed from: t33$f$d$a$b$a, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0669a {

                        /* JADX INFO: renamed from: t33$f$d$a$b$a$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0670a {
                            @kya
                            public abstract AbstractC0669a build();

                            @kya
                            public abstract AbstractC0670a setBaseAddress(long j);

                            @kya
                            public abstract AbstractC0670a setName(@kya String str);

                            @kya
                            public abstract AbstractC0670a setSize(long j);

                            @kya
                            public abstract AbstractC0670a setUuid(@l1b String str);

                            @kya
                            public AbstractC0670a setUuidFromUtf8Bytes(@kya byte[] bArr) {
                                return setUuid(new String(bArr, t33.a));
                            }
                        }

                        @kya
                        public static AbstractC0670a builder() {
                            return new li0.b();
                        }

                        @kya
                        public abstract long getBaseAddress();

                        @kya
                        public abstract String getName();

                        public abstract long getSize();

                        @l1b
                        @us4.b
                        public abstract String getUuid();

                        @us4.a(name = "uuid")
                        @l1b
                        public byte[] getUuidUtf8Bytes() {
                            String uuid = getUuid();
                            if (uuid != null) {
                                return uuid.getBytes(t33.a);
                            }
                            return null;
                        }
                    }

                    /* JADX INFO: renamed from: t33$f$d$a$b$b, reason: collision with other inner class name */
                    @AutoValue.Builder
                    public static abstract class AbstractC0671b {
                        @kya
                        public abstract b build();

                        @kya
                        public abstract AbstractC0671b setAppExitInfo(@kya a aVar);

                        @kya
                        public abstract AbstractC0671b setBinaries(@kya List<AbstractC0669a> list);

                        @kya
                        public abstract AbstractC0671b setException(@kya c cVar);

                        @kya
                        public abstract AbstractC0671b setSignal(@kya AbstractC0673d abstractC0673d);

                        @kya
                        public abstract AbstractC0671b setThreads(@kya List<e> list);
                    }

                    @AutoValue
                    public static abstract class c {

                        /* JADX INFO: renamed from: t33$f$d$a$b$c$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0672a {
                            @kya
                            public abstract c build();

                            @kya
                            public abstract AbstractC0672a setCausedBy(@kya c cVar);

                            @kya
                            public abstract AbstractC0672a setFrames(@kya List<e.AbstractC0676b> list);

                            @kya
                            public abstract AbstractC0672a setOverflowCount(int i);

                            @kya
                            public abstract AbstractC0672a setReason(@kya String str);

                            @kya
                            public abstract AbstractC0672a setType(@kya String str);
                        }

                        @kya
                        public static AbstractC0672a builder() {
                            return new mi0.b();
                        }

                        @l1b
                        public abstract c getCausedBy();

                        @kya
                        public abstract List<e.AbstractC0676b> getFrames();

                        public abstract int getOverflowCount();

                        @l1b
                        public abstract String getReason();

                        @kya
                        public abstract String getType();
                    }

                    /* JADX INFO: renamed from: t33$f$d$a$b$d, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0673d {

                        /* JADX INFO: renamed from: t33$f$d$a$b$d$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0674a {
                            @kya
                            public abstract AbstractC0673d build();

                            @kya
                            public abstract AbstractC0674a setAddress(long j);

                            @kya
                            public abstract AbstractC0674a setCode(@kya String str);

                            @kya
                            public abstract AbstractC0674a setName(@kya String str);
                        }

                        @kya
                        public static AbstractC0674a builder() {
                            return new ni0.b();
                        }

                        @kya
                        public abstract long getAddress();

                        @kya
                        public abstract String getCode();

                        @kya
                        public abstract String getName();
                    }

                    @AutoValue
                    public static abstract class e {

                        /* JADX INFO: renamed from: t33$f$d$a$b$e$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0675a {
                            @kya
                            public abstract e build();

                            @kya
                            public abstract AbstractC0675a setFrames(@kya List<AbstractC0676b> list);

                            @kya
                            public abstract AbstractC0675a setImportance(int i);

                            @kya
                            public abstract AbstractC0675a setName(@kya String str);
                        }

                        /* JADX INFO: renamed from: t33$f$d$a$b$e$b, reason: collision with other inner class name */
                        @AutoValue
                        public static abstract class AbstractC0676b {

                            /* JADX INFO: renamed from: t33$f$d$a$b$e$b$a, reason: collision with other inner class name */
                            @AutoValue.Builder
                            public static abstract class AbstractC0677a {
                                @kya
                                public abstract AbstractC0676b build();

                                @kya
                                public abstract AbstractC0677a setFile(@kya String str);

                                @kya
                                public abstract AbstractC0677a setImportance(int i);

                                @kya
                                public abstract AbstractC0677a setOffset(long j);

                                @kya
                                public abstract AbstractC0677a setPc(long j);

                                @kya
                                public abstract AbstractC0677a setSymbol(@kya String str);
                            }

                            @kya
                            public static AbstractC0677a builder() {
                                return new pi0.b();
                            }

                            @l1b
                            public abstract String getFile();

                            public abstract int getImportance();

                            public abstract long getOffset();

                            public abstract long getPc();

                            @kya
                            public abstract String getSymbol();
                        }

                        @kya
                        public static AbstractC0675a builder() {
                            return new oi0.b();
                        }

                        @kya
                        public abstract List<AbstractC0676b> getFrames();

                        public abstract int getImportance();

                        @kya
                        public abstract String getName();
                    }

                    @kya
                    public static AbstractC0671b builder() {
                        return new ki0.b();
                    }

                    @l1b
                    public abstract a getAppExitInfo();

                    @kya
                    public abstract List<AbstractC0669a> getBinaries();

                    @l1b
                    public abstract c getException();

                    @kya
                    public abstract AbstractC0673d getSignal();

                    @l1b
                    public abstract List<e> getThreads();
                }

                @AutoValue
                public static abstract class c {

                    /* JADX INFO: renamed from: t33$f$d$a$c$a, reason: collision with other inner class name */
                    @AutoValue.Builder
                    public static abstract class AbstractC0678a {
                        @kya
                        public abstract c build();

                        @kya
                        public abstract AbstractC0678a setDefaultProcess(boolean z);

                        @kya
                        public abstract AbstractC0678a setImportance(int i);

                        @kya
                        public abstract AbstractC0678a setPid(int i);

                        @kya
                        public abstract AbstractC0678a setProcessName(@kya String str);
                    }

                    @kya
                    public static AbstractC0678a builder() {
                        return new qi0.b();
                    }

                    public abstract int getImportance();

                    public abstract int getPid();

                    @kya
                    public abstract String getProcessName();

                    public abstract boolean isDefaultProcess();
                }

                @kya
                public static AbstractC0668a builder() {
                    return new ji0.b();
                }

                @l1b
                public abstract List<c> getAppProcessDetails();

                @l1b
                public abstract Boolean getBackground();

                @l1b
                public abstract c getCurrentProcessDetails();

                @l1b
                public abstract List<d> getCustomAttributes();

                @kya
                public abstract b getExecution();

                @l1b
                public abstract List<d> getInternalKeys();

                public abstract int getUiOrientation();

                @kya
                public abstract AbstractC0668a toBuilder();
            }

            @AutoValue.Builder
            public static abstract class b {
                @kya
                public abstract d build();

                @kya
                public abstract b setApp(@kya a aVar);

                @kya
                public abstract b setDevice(@kya c cVar);

                @kya
                public abstract b setLog(@kya AbstractC0679d abstractC0679d);

                @kya
                public abstract b setRollouts(@kya AbstractC0680f abstractC0680f);

                @kya
                public abstract b setTimestamp(long j);

                @kya
                public abstract b setType(@kya String str);
            }

            @AutoValue
            public static abstract class c {

                @AutoValue.Builder
                public static abstract class a {
                    @kya
                    public abstract c build();

                    @kya
                    public abstract a setBatteryLevel(Double d);

                    @kya
                    public abstract a setBatteryVelocity(int i);

                    @kya
                    public abstract a setDiskUsed(long j);

                    @kya
                    public abstract a setOrientation(int i);

                    @kya
                    public abstract a setProximityOn(boolean z);

                    @kya
                    public abstract a setRamUsed(long j);
                }

                @kya
                public static a builder() {
                    return new ri0.b();
                }

                @l1b
                public abstract Double getBatteryLevel();

                public abstract int getBatteryVelocity();

                public abstract long getDiskUsed();

                public abstract int getOrientation();

                public abstract long getRamUsed();

                public abstract boolean isProximityOn();
            }

            /* JADX INFO: renamed from: t33$f$d$d, reason: collision with other inner class name */
            @AutoValue
            public static abstract class AbstractC0679d {

                /* JADX INFO: renamed from: t33$f$d$d$a */
                @AutoValue.Builder
                public static abstract class a {
                    @kya
                    public abstract AbstractC0679d build();

                    @kya
                    public abstract a setContent(@kya String str);
                }

                @kya
                public static a builder() {
                    return new si0.b();
                }

                @kya
                public abstract String getContent();
            }

            @AutoValue
            public static abstract class e {

                @AutoValue.Builder
                public static abstract class a {
                    @kya
                    public abstract e build();

                    @kya
                    public abstract a setParameterKey(@kya String str);

                    @kya
                    public abstract a setParameterValue(@kya String str);

                    @kya
                    public abstract a setRolloutVariant(@kya b bVar);

                    @kya
                    public abstract a setTemplateVersion(@kya long j);
                }

                @AutoValue
                public static abstract class b {

                    @AutoValue.Builder
                    public static abstract class a {
                        @kya
                        public abstract b build();

                        @kya
                        public abstract a setRolloutId(@kya String str);

                        @kya
                        public abstract a setVariantId(@kya String str);
                    }

                    public static a builder() {
                        return new ui0.b();
                    }

                    @kya
                    public abstract String getRolloutId();

                    @kya
                    public abstract String getVariantId();
                }

                @kya
                public static a builder() {
                    return new ti0.b();
                }

                @kya
                public abstract String getParameterKey();

                @kya
                public abstract String getParameterValue();

                @kya
                public abstract b getRolloutVariant();

                @kya
                public abstract long getTemplateVersion();
            }

            /* JADX INFO: renamed from: t33$f$d$f, reason: collision with other inner class name */
            @AutoValue
            public static abstract class AbstractC0680f {

                /* JADX INFO: renamed from: t33$f$d$f$a */
                @AutoValue.Builder
                public static abstract class a {
                    @kya
                    public abstract AbstractC0680f build();

                    @kya
                    public abstract a setRolloutAssignments(@kya List<e> list);
                }

                @kya
                public static a builder() {
                    return new vi0.b();
                }

                @kya
                @us4.a(name = "assignments")
                public abstract List<e> getRolloutAssignments();
            }

            @kya
            public static b builder() {
                return new ii0.b();
            }

            @kya
            public abstract a getApp();

            @kya
            public abstract c getDevice();

            @l1b
            public abstract AbstractC0679d getLog();

            @l1b
            public abstract AbstractC0680f getRollouts();

            public abstract long getTimestamp();

            @kya
            public abstract String getType();

            @kya
            public abstract b toBuilder();
        }

        @AutoValue
        public static abstract class e {

            @AutoValue.Builder
            public static abstract class a {
                @kya
                public abstract e build();

                @kya
                public abstract a setBuildVersion(@kya String str);

                @kya
                public abstract a setJailbroken(boolean z);

                @kya
                public abstract a setPlatform(int i);

                @kya
                public abstract a setVersion(@kya String str);
            }

            @kya
            public static a builder() {
                return new wi0.b();
            }

            @kya
            public abstract String getBuildVersion();

            public abstract int getPlatform();

            @kya
            public abstract String getVersion();

            public abstract boolean isJailbroken();
        }

        /* JADX INFO: renamed from: t33$f$f, reason: collision with other inner class name */
        @AutoValue
        public static abstract class AbstractC0681f {

            /* JADX INFO: renamed from: t33$f$f$a */
            @AutoValue.Builder
            public static abstract class a {
                @kya
                public abstract AbstractC0681f build();

                @kya
                public abstract a setIdentifier(@kya String str);
            }

            @kya
            public static a builder() {
                return new xi0.b();
            }

            @kya
            public abstract String getIdentifier();
        }

        @kya
        public static b builder() {
            return new ei0.b().setCrashed(false);
        }

        @kya
        public f a(@l1b String str) {
            return toBuilder().setAppQualitySessionId(str).build();
        }

        @kya
        public f b(@kya List<d> list) {
            return toBuilder().setEvents(list).build();
        }

        @kya
        public f c(@kya String str) {
            return toBuilder().setApp(getApp().b(str)).build();
        }

        @kya
        public f d(long j, boolean z, @l1b String str) {
            b builder = toBuilder();
            builder.setEndedAt(Long.valueOf(j));
            builder.setCrashed(z);
            if (str != null) {
                builder.setUser(AbstractC0681f.builder().setIdentifier(str).build());
            }
            return builder.build();
        }

        @kya
        public abstract a getApp();

        @l1b
        public abstract String getAppQualitySessionId();

        @l1b
        public abstract c getDevice();

        @l1b
        public abstract Long getEndedAt();

        @l1b
        public abstract List<d> getEvents();

        @kya
        public abstract String getGenerator();

        public abstract int getGeneratorType();

        @kya
        @us4.b
        public abstract String getIdentifier();

        @kya
        @us4.a(name = "identifier")
        public byte[] getIdentifierUtf8Bytes() {
            return getIdentifier().getBytes(t33.a);
        }

        @l1b
        public abstract e getOs();

        public abstract long getStartedAt();

        @l1b
        public abstract AbstractC0681f getUser();

        public abstract boolean isCrashed();

        @kya
        public abstract b toBuilder();
    }

    public enum g {
        INCOMPLETE,
        JAVA,
        NATIVE
    }

    @kya
    public static c builder() {
        return new xh0.b();
    }

    @kya
    public abstract c b();

    @l1b
    public abstract a getAppExitInfo();

    @l1b
    public abstract String getAppQualitySessionId();

    @kya
    public abstract String getBuildVersion();

    @kya
    public abstract String getDisplayVersion();

    @l1b
    public abstract String getFirebaseAuthenticationToken();

    @l1b
    public abstract String getFirebaseInstallationId();

    @kya
    public abstract String getGmpAppId();

    @kya
    public abstract String getInstallationUuid();

    @l1b
    public abstract e getNdkPayload();

    public abstract int getPlatform();

    @kya
    public abstract String getSdkVersion();

    @l1b
    public abstract f getSession();

    @us4.b
    public g getType() {
        if (getSession() != null) {
            return g.JAVA;
        }
        return getNdkPayload() != null ? g.NATIVE : g.INCOMPLETE;
    }

    @kya
    public t33 withAppQualitySessionId(@l1b String str) {
        c appQualitySessionId = b().setAppQualitySessionId(str);
        if (getSession() != null) {
            appQualitySessionId.setSession(getSession().a(str));
        }
        return appQualitySessionId.build();
    }

    @kya
    public t33 withApplicationExitInfo(a aVar) {
        return aVar == null ? this : b().setAppExitInfo(aVar).build();
    }

    @kya
    public t33 withEvents(@kya List<f.d> list) {
        if (getSession() != null) {
            return b().setSession(getSession().b(list)).build();
        }
        throw new IllegalStateException("Reports without sessions cannot have events added to them.");
    }

    @kya
    public t33 withFirebaseAuthenticationToken(@l1b String str) {
        return b().setFirebaseAuthenticationToken(str).build();
    }

    @kya
    public t33 withFirebaseInstallationId(@l1b String str) {
        return b().setFirebaseInstallationId(str).build();
    }

    @kya
    public t33 withNdkPayload(@kya e eVar) {
        return b().setSession(null).setNdkPayload(eVar).build();
    }

    @kya
    public t33 withOrganizationId(@kya String str) {
        c cVarB = b();
        e ndkPayload = getNdkPayload();
        if (ndkPayload != null) {
            cVarB.setNdkPayload(ndkPayload.a().setOrgId(str).build());
        }
        f session = getSession();
        if (session != null) {
            cVarB.setSession(session.c(str));
        }
        return cVarB.build();
    }

    @kya
    public t33 withSessionEndFields(long j, boolean z, @l1b String str) {
        c cVarB = b();
        if (getSession() != null) {
            cVarB.setSession(getSession().d(j, z, str));
        }
        return cVarB.build();
    }
}
