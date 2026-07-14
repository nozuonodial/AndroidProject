package com.hjq.umeng;

import com.umeng.socialize.bean.SHARE_MEDIA;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public class UmengLoginTest {

    @Test
    public void loginDataMapsProfileFields() {
        Map<String, String> values = new HashMap<>();
        values.put("uid", "user-id");
        values.put("name", "name");
        values.put("gender", "男");
        values.put("iconurl", "avatar");
        values.put("accessToken", "token");

        UmengLogin.LoginData data = new UmengLogin.LoginData(values);

        assertEquals("user-id", data.getId());
        assertEquals("name", data.getName());
        assertEquals("男", data.getSex());
        assertEquals("avatar", data.getAvatar());
        assertEquals("token", data.getToken());
        assertTrue(data.isMan());

        values.put("gender", "女");
        assertFalse(new UmengLogin.LoginData(values).isMan());
    }

    @Test
    public void successfulLoginMapsPlatformAndReleasesListener() {
        RecordingLoginListener listener = new RecordingLoginListener();
        UmengLogin.LoginListenerWrapper wrapper =
                new UmengLogin.LoginListenerWrapper(SHARE_MEDIA.QQ, listener);

        wrapper.onStart(SHARE_MEDIA.QQ);
        wrapper.onComplete(SHARE_MEDIA.QQ, 0, new HashMap<>());
        wrapper.onCancel(SHARE_MEDIA.QQ, 0);

        assertEquals(Platform.QQ, listener.platform);
        assertEquals(1, listener.startCount);
        assertEquals(1, listener.successCount);
        assertEquals(0, listener.cancelCount);
    }

    @Test
    public void terminalCallbacksMapWechatAndReleaseListener() {
        RecordingLoginListener cancelListener = new RecordingLoginListener();
        UmengLogin.LoginListenerWrapper cancelWrapper =
                new UmengLogin.LoginListenerWrapper(SHARE_MEDIA.WEIXIN, cancelListener);
        cancelWrapper.onCancel(SHARE_MEDIA.WEIXIN, 0);
        cancelWrapper.onStart(SHARE_MEDIA.WEIXIN);

        assertEquals(Platform.WECHAT, cancelListener.platform);
        assertEquals(1, cancelListener.cancelCount);
        assertEquals(0, cancelListener.startCount);

        RecordingLoginListener errorListener = new RecordingLoginListener();
        UmengLogin.LoginListenerWrapper errorWrapper =
                new UmengLogin.LoginListenerWrapper(SHARE_MEDIA.QQ, errorListener);
        errorWrapper.onError(SHARE_MEDIA.QQ, 0, new IllegalStateException("failure"));
        errorWrapper.onComplete(SHARE_MEDIA.QQ, 0, new HashMap<>());

        assertEquals(1, errorListener.errorCount);
        assertEquals(0, errorListener.successCount);
    }

    @Test
    public void unsupportedLoginPlatformIsRejected() {
        assertThrows(IllegalStateException.class,
                () -> new UmengLogin.LoginListenerWrapper(SHARE_MEDIA.SINA, null));
    }

    private static final class RecordingLoginListener implements UmengLogin.OnLoginListener {

        private Platform platform;
        private int startCount;
        private int successCount;
        private int errorCount;
        private int cancelCount;

        @Override
        public void onStart(Platform platform) {
            this.platform = platform;
            startCount++;
        }

        @Override
        public void onSucceed(Platform platform, UmengLogin.LoginData data) {
            this.platform = platform;
            successCount++;
        }

        @Override
        public void onError(Platform platform, Throwable t) {
            this.platform = platform;
            errorCount++;
        }

        @Override
        public void onCancel(Platform platform) {
            this.platform = platform;
            cancelCount++;
        }
    }
}
