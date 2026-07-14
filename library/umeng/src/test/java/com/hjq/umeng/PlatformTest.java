package com.hjq.umeng;

import com.umeng.socialize.bean.SHARE_MEDIA;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PlatformTest {

    @Test
    public void platformMetadataMatchesThirdPartyApps() {
        assertEquals(SHARE_MEDIA.WEIXIN, Platform.WECHAT.getThirdParty());
        assertEquals("com.tencent.mm", Platform.WECHAT.getPackageName());
        assertEquals(SHARE_MEDIA.WEIXIN_CIRCLE, Platform.CIRCLE.getThirdParty());
        assertEquals("com.tencent.mm", Platform.CIRCLE.getPackageName());
        assertEquals(SHARE_MEDIA.QQ, Platform.QQ.getThirdParty());
        assertEquals("com.tencent.mobileqq", Platform.QQ.getPackageName());
        assertEquals(SHARE_MEDIA.QZONE, Platform.QZONE.getThirdParty());
        assertEquals("com.tencent.mobileqq", Platform.QZONE.getPackageName());
    }
}
