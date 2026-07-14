package com.hjq.demo;

import com.hjq.demo.http.api.CopyApi;
import com.hjq.demo.http.api.GetCodeApi;
import com.hjq.demo.http.api.LoginApi;
import com.hjq.demo.http.api.LogoutApi;
import com.hjq.demo.http.api.PasswordApi;
import com.hjq.demo.http.api.PhoneApi;
import com.hjq.demo.http.api.RegisterApi;
import com.hjq.demo.http.api.UpdateImageApi;
import com.hjq.demo.http.api.UserInfoApi;
import com.hjq.demo.http.api.VerifyCodeApi;
import com.hjq.demo.http.model.HttpData;
import com.hjq.demo.http.model.HttpListData;
import com.hjq.demo.http.model.RequestServer;
import com.hjq.demo.manager.CacheDataManager;
import com.hjq.demo.other.AppConfig;
import com.hjq.http.model.BodyType;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.junit.Test;

import java.io.File;
import java.lang.reflect.Type;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

public class AppLogicTest {

    @Test
    public void apiObjectsExposeExpectedPathsAndFluentSetters() {
        GetCodeApi getCodeApi = new GetCodeApi();
        assertEquals("code/get", getCodeApi.getApi());
        assertSame(getCodeApi, getCodeApi.setPhone("13800138000"));

        LoginApi loginApi = new LoginApi();
        assertEquals("user/login", loginApi.getApi());
        assertSame(loginApi, loginApi.setPhone("13800138000"));
        assertSame(loginApi, loginApi.setPassword("password"));

        PasswordApi passwordApi = new PasswordApi();
        assertEquals("user/password", passwordApi.getApi());
        assertSame(passwordApi, passwordApi.setPhone("13800138000"));
        assertSame(passwordApi, passwordApi.setCode("123456"));
        assertSame(passwordApi, passwordApi.setPassword("password"));

        PhoneApi phoneApi = new PhoneApi();
        assertEquals("user/phone", phoneApi.getApi());
        assertSame(phoneApi, phoneApi.setPreCode("654321"));
        assertSame(phoneApi, phoneApi.setPhone("13800138000"));
        assertSame(phoneApi, phoneApi.setCode("123456"));

        RegisterApi registerApi = new RegisterApi();
        assertEquals("user/register", registerApi.getApi());
        assertSame(registerApi, registerApi.setPhone("13800138000"));
        assertSame(registerApi, registerApi.setCode("123456"));
        assertSame(registerApi, registerApi.setPassword("password"));

        UpdateImageApi updateImageApi = new UpdateImageApi();
        assertEquals("update/image", updateImageApi.getApi());
        assertSame(updateImageApi, updateImageApi.setImage(new File("avatar.png")));

        VerifyCodeApi verifyCodeApi = new VerifyCodeApi();
        assertEquals("code/checkout", verifyCodeApi.getApi());
        assertSame(verifyCodeApi, verifyCodeApi.setPhone("13800138000"));
        assertSame(verifyCodeApi, verifyCodeApi.setCode("123456"));

        assertEquals("user/logout", new LogoutApi().getApi());
        assertEquals("user/info", new UserInfoApi().getApi());
        assertEquals("", new CopyApi().getApi());
    }

    @Test
    public void cacheSizesUseExpectedUnitsAndRounding() {
        assertEquals("0K", CacheDataManager.getFormatSize(1023));
        assertEquals("1.00K", CacheDataManager.getFormatSize(1024));
        assertEquals("1.50K", CacheDataManager.getFormatSize(1536));
        assertEquals("1.00M", CacheDataManager.getFormatSize(1024 * 1024));
        assertEquals("1.00GB", CacheDataManager.getFormatSize(1024D * 1024 * 1024));
        assertEquals("1.00TB", CacheDataManager.getFormatSize(1024D * 1024 * 1024 * 1024));
    }

    @Test
    public void httpModelsInterpretResponseStateAndPagination() {
        Gson gson = new Gson();
        Type dataType = new TypeToken<HttpData<String>>() {}.getType();
        HttpData<String> success = gson.fromJson(
                "{\"code\":200,\"msg\":\"ok\",\"data\":\"value\"}", dataType);
        HttpData<String> tokenFailure = gson.fromJson(
                "{\"code\":1001,\"msg\":\"expired\"}", dataType);

        assertEquals(200, success.getCode());
        assertEquals("ok", success.getMessage());
        assertEquals("value", success.getData());
        assertTrue(success.isRequestSucceed());
        assertFalse(success.isTokenFailure());
        assertFalse(tokenFailure.isRequestSucceed());
        assertTrue(tokenFailure.isTokenFailure());

        Type listType = new TypeToken<HttpListData<String>>() {}.getType();
        HttpListData<String> lastPage = gson.fromJson(
                "{\"data\":{\"pageIndex\":3,\"pageSize\":10,\"totalNumber\":25,"
                        + "\"items\":[\"a\",\"b\"]}}",
                listType);
        HttpListData<String> earlierPage = gson.fromJson(
                "{\"data\":{\"pageIndex\":2,\"pageSize\":10,\"totalNumber\":25}}",
                listType);

        assertEquals(3, lastPage.getData().getPageIndex());
        assertEquals(10, lastPage.getData().getPageSize());
        assertEquals(25, lastPage.getData().getTotalNumber());
        assertEquals(2, lastPage.getData().getItems().size());
        assertTrue(lastPage.getData().isLastPage());
        assertFalse(earlierPage.getData().isLastPage());
    }

    @Test
    public void applicationAndServerConfigurationExposeBuildValues() {
        RequestServer server = new RequestServer();

        assertEquals(AppConfig.getHostUrl(), server.getHost());
        assertEquals("api/", server.getPath());
        assertEquals(BodyType.FORM, server.getType());
        assertEquals(BuildConfig.DEBUG, AppConfig.isDebug());
        assertEquals(BuildConfig.BUILD_TYPE, AppConfig.getBuildType());
        assertEquals(BuildConfig.LOG_ENABLE, AppConfig.isLogEnable());
        assertEquals(BuildConfig.APPLICATION_ID, AppConfig.getPackageName());
        assertEquals(BuildConfig.VERSION_NAME, AppConfig.getVersionName());
        assertEquals(BuildConfig.VERSION_CODE, AppConfig.getVersionCode());
        assertEquals(BuildConfig.BUGLY_ID, AppConfig.getBuglyId());
        assertEquals(BuildConfig.HOST_URL, AppConfig.getHostUrl());
    }
}
