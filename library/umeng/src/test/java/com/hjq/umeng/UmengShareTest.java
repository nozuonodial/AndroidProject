package com.hjq.umeng;

import com.umeng.socialize.bean.SHARE_MEDIA;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class UmengShareTest {

    @Test
    public void sharePlatformsAreMapped() {
        assertPlatform(SHARE_MEDIA.QQ, Platform.QQ);
        assertPlatform(SHARE_MEDIA.QZONE, Platform.QZONE);
        assertPlatform(SHARE_MEDIA.WEIXIN, Platform.WECHAT);
        assertPlatform(SHARE_MEDIA.WEIXIN_CIRCLE, Platform.CIRCLE);
    }

    @Test
    public void successfulShareReleasesListener() {
        RecordingShareListener listener = new RecordingShareListener();
        UmengShare.ShareListenerWrapper wrapper =
                new UmengShare.ShareListenerWrapper(SHARE_MEDIA.QQ, listener);

        wrapper.onStart(SHARE_MEDIA.QQ);
        wrapper.onResult(SHARE_MEDIA.QQ);
        wrapper.onCancel(SHARE_MEDIA.QQ);

        assertEquals(Platform.QQ, listener.platform);
        assertEquals(1, listener.startCount);
        assertEquals(1, listener.successCount);
        assertEquals(0, listener.cancelCount);
    }

    @Test
    public void terminalShareCallbacksReleaseListener() {
        RecordingShareListener cancelListener = new RecordingShareListener();
        UmengShare.ShareListenerWrapper cancelWrapper =
                new UmengShare.ShareListenerWrapper(SHARE_MEDIA.WEIXIN, cancelListener);
        cancelWrapper.onCancel(SHARE_MEDIA.WEIXIN);
        cancelWrapper.onStart(SHARE_MEDIA.WEIXIN);

        assertEquals(1, cancelListener.cancelCount);
        assertEquals(0, cancelListener.startCount);

        RecordingShareListener errorListener = new RecordingShareListener();
        UmengShare.ShareListenerWrapper errorWrapper =
                new UmengShare.ShareListenerWrapper(SHARE_MEDIA.QZONE, errorListener);
        errorWrapper.onError(SHARE_MEDIA.QZONE, new IllegalStateException("failure"));
        errorWrapper.onResult(SHARE_MEDIA.QZONE);

        assertEquals(1, errorListener.errorCount);
        assertEquals(0, errorListener.successCount);
    }

    @Test
    public void unsupportedSharePlatformIsRejected() {
        assertThrows(IllegalStateException.class,
                () -> new UmengShare.ShareListenerWrapper(SHARE_MEDIA.SINA, null));
    }

    private void assertPlatform(SHARE_MEDIA media, Platform expected) {
        RecordingShareListener listener = new RecordingShareListener();
        UmengShare.ShareListenerWrapper wrapper =
                new UmengShare.ShareListenerWrapper(media, listener);

        wrapper.onStart(media);

        assertEquals(expected, listener.platform);
    }

    private static final class RecordingShareListener implements UmengShare.OnShareListener {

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
        public void onSucceed(Platform platform) {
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
