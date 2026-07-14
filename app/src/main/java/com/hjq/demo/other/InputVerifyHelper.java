package com.hjq.demo.other;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import com.hjq.demo.R;
import com.hjq.toast.ToastUtils;

/**
 *    author : Android 轮子哥
 *    github : https://github.com/getActivity/AndroidProject
 *    time   : 2018/10/18
 *    desc   : 输入框校验工具类，统一手机号、验证码、密码等常见输入的校验及错误抖动提示
 */
public final class InputVerifyHelper {

    /** 手机号的长度 */
    public static final int PHONE_NUMBER_LENGTH = 11;

    /**
     * 播放输入错误的抖动动画
     *
     * @param views         需要抖动的一个或多个 View
     */
    public static void shake(View... views) {
        for (View view : views) {
            if (view == null) {
                continue;
            }
            view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), R.anim.shake_anim));
        }
    }

    /**
     * 校验手机号是否合法，不合法时抖动并 Toast 提示
     *
     * @return              返回手机号是否合法
     */
    public static boolean checkPhoneNumber(TextView phoneView) {
        if (phoneView.getText().toString().length() != PHONE_NUMBER_LENGTH) {
            shake(phoneView);
            ToastUtils.show(R.string.common_phone_input_error);
            return false;
        }
        return true;
    }

    /**
     * 校验短信验证码是否合法，不合法时抖动并 Toast 提示
     *
     * @return              返回验证码是否合法
     */
    public static boolean checkVerifyCode(TextView codeView) {
        if (codeView.getText().toString().length() != codeView.getResources().getInteger(R.integer.sms_code_length)) {
            shake(codeView);
            ToastUtils.show(R.string.common_code_error_hint);
            return false;
        }
        return true;
    }

    /**
     * 校验两次输入的密码是否一致，不一致时抖动并 Toast 提示
     *
     * @return              返回两次密码是否一致
     */
    public static boolean checkPasswordConsistent(TextView firstPasswordView, TextView secondPasswordView) {
        if (!firstPasswordView.getText().toString().equals(secondPasswordView.getText().toString())) {
            shake(firstPasswordView, secondPasswordView);
            ToastUtils.show(R.string.common_password_input_unlike);
            return false;
        }
        return true;
    }
}
