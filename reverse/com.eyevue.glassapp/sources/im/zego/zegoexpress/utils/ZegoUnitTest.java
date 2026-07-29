package im.zego.zegoexpress.utils;

/* JADX INFO: loaded from: classes6.dex */
public final class ZegoUnitTest {

    public static final class ZegoUnitTestCaseID {
        public static int TEST_CASE_ID_DEVICE_ON_CAPTURE_SOUNDLEVEL_CASE1;
        public static int TEST_CASE_ID_DEVICE_ON_ERROR_CASE1;
        public static int TEST_CASE_ID_DEVICE_ON_SOUNDLEVEL_CASE1;
        public static int TEST_CASE_ID_IM_RECV_ROOM_MESSAGE_CASE1;
        public static int TEST_CASE_ID_IM_SEND_ROOM_MESSAGE_CASE1;
        public static int TEST_CASE_ID_INITSDK_GET_VERSION_CASE1;
        public static int TEST_CASE_ID_INITSDK_SET_DEBUG_VERBOSE_CASE1;
        public static int TEST_CASE_ID_PLAYER_MEDIA_EVENT_CASE1;
        public static int TEST_CASE_ID_PLAYER_QUALITY_UPDATE_CASE1;
        public static int TEST_CASE_ID_PLAYER_RECV_AUDIO_FIRST_FRAME_CASE1;
        public static int TEST_CASE_ID_PLAYER_RECV_VIDEO_FIRST_FRAME_CASE1;
        public static int TEST_CASE_ID_PLAYER_RENDER_VIDEO_FIRST_FRAME_CASE1;
        public static int TEST_CASE_ID_PLAYER_STATE_UPDATE_CASE1;
        public static int TEST_CASE_ID_PLAYER_VIDEO_SIZE_CHANGED_CASE1;
        public static int TEST_CASE_ID_PUBLISHER_MEDIA_EVENT_CASE1;
        public static int TEST_CASE_ID_PUBLISHER_QUALITY_UPDATE_CASE1;
        public static int TEST_CASE_ID_PUBLISHER_RECV_AUDIO_FIRST_FRAME_CASE1;
        public static int TEST_CASE_ID_PUBLISHER_RECV_VIDEO_FIRST_FRAME_CASE1;
        public static int TEST_CASE_ID_PUBLISHER_STATE_UPDATE_CASE1;
        public static int TEST_CASE_ID_PUBLISHER_VIDEO_CONFIG_CASE1;
        public static int TEST_CASE_ID_PUBLISHER_VIDEO_SIZE_CHANGED_CASE1;
        public static int TEST_CASE_ID_ROOM_GET_STREAM_CASE1;
        public static int TEST_CASE_ID_ROOM_LOGIN_ROOM_FAIL;
        public static int TEST_CASE_ID_ROOM_LOGIN_ROOM_OK;
        public static int TEST_CASE_ID_ROOM_STATE_UPDATE_CASE1;
        public static int TEST_CASE_ID_ROOM_STREAM_UPDATE_OK;
        public static int TEST_CASE_ID_ROOM_USER_UPDATE_CASE1;

        static {
            int i = ZegoUnitTestGroup.TEST_CASE_GROUP_INITSDK;
            TEST_CASE_ID_INITSDK_GET_VERSION_CASE1 = (i << 24) + 3;
            TEST_CASE_ID_INITSDK_SET_DEBUG_VERBOSE_CASE1 = (i << 24) + 4;
            int i2 = ZegoUnitTestGroup.TEST_CASE_GROUP_ROOM;
            TEST_CASE_ID_ROOM_STREAM_UPDATE_OK = (i2 << 24) + 1;
            TEST_CASE_ID_ROOM_LOGIN_ROOM_OK = (i2 << 24) + 2;
            TEST_CASE_ID_ROOM_LOGIN_ROOM_FAIL = (i2 << 24) + 3;
            TEST_CASE_ID_ROOM_STATE_UPDATE_CASE1 = (i2 << 24) + 4;
            TEST_CASE_ID_ROOM_USER_UPDATE_CASE1 = (i2 << 24) + 5;
            TEST_CASE_ID_ROOM_GET_STREAM_CASE1 = (i2 << 24) + 6;
            int i3 = ZegoUnitTestGroup.TEST_CASE_GROUP_PUBLISHER;
            TEST_CASE_ID_PUBLISHER_VIDEO_CONFIG_CASE1 = (i3 << 24) + 1;
            TEST_CASE_ID_PUBLISHER_STATE_UPDATE_CASE1 = (i3 << 24) + 2;
            TEST_CASE_ID_PUBLISHER_QUALITY_UPDATE_CASE1 = (i3 << 24) + 3;
            TEST_CASE_ID_PUBLISHER_MEDIA_EVENT_CASE1 = (i3 << 24) + 4;
            TEST_CASE_ID_PUBLISHER_RECV_AUDIO_FIRST_FRAME_CASE1 = (i3 << 24) + 5;
            TEST_CASE_ID_PUBLISHER_RECV_VIDEO_FIRST_FRAME_CASE1 = (i3 << 24) + 6;
            TEST_CASE_ID_PUBLISHER_VIDEO_SIZE_CHANGED_CASE1 = (i3 << 24) + 7;
            int i4 = ZegoUnitTestGroup.TEST_CASE_GROUP_PLAYER;
            TEST_CASE_ID_PLAYER_STATE_UPDATE_CASE1 = (i4 << 24) + 2;
            TEST_CASE_ID_PLAYER_QUALITY_UPDATE_CASE1 = (i4 << 24) + 3;
            TEST_CASE_ID_PLAYER_MEDIA_EVENT_CASE1 = (i4 << 24) + 4;
            TEST_CASE_ID_PLAYER_RECV_AUDIO_FIRST_FRAME_CASE1 = (i4 << 24) + 5;
            TEST_CASE_ID_PLAYER_RECV_VIDEO_FIRST_FRAME_CASE1 = (i4 << 24) + 6;
            TEST_CASE_ID_PLAYER_RENDER_VIDEO_FIRST_FRAME_CASE1 = (i4 << 24) + 7;
            TEST_CASE_ID_PLAYER_VIDEO_SIZE_CHANGED_CASE1 = (i4 << 24) + 8;
            int i5 = ZegoUnitTestGroup.TEST_CASE_GROUP_IM;
            TEST_CASE_ID_IM_SEND_ROOM_MESSAGE_CASE1 = (i5 << 24) + 1;
            TEST_CASE_ID_IM_RECV_ROOM_MESSAGE_CASE1 = (i5 << 24) + 2;
            int i6 = ZegoUnitTestGroup.TEST_CASE_GROUP_DEVICE;
            TEST_CASE_ID_DEVICE_ON_ERROR_CASE1 = (i6 << 24) + 1;
            TEST_CASE_ID_DEVICE_ON_SOUNDLEVEL_CASE1 = (i6 << 24) + 2;
            TEST_CASE_ID_DEVICE_ON_CAPTURE_SOUNDLEVEL_CASE1 = (i6 << 24) + 3;
        }
    }

    public static final class ZegoUnitTestGroup {
        public static int TEST_CASE_GROUP_DEVICE = 5;
        public static int TEST_CASE_GROUP_IM = 4;
        public static int TEST_CASE_GROUP_INITSDK = 0;
        public static int TEST_CASE_GROUP_PLAYER = 3;
        public static int TEST_CASE_GROUP_PUBLISHER = 2;
        public static int TEST_CASE_GROUP_ROOM = 1;
    }

    public static int setTestCase(ZegoTestCase testcase) {
        return 0;
    }

    public static int triggerCallback() {
        return 0;
    }
}
