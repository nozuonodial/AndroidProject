package com.hjq.widget.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class SimpleWidgetBehaviorTest {

    @Test
    public void pressAlphaTextViewChangesAlphaWhilePressed() {
        PressAlphaTextView view = new PressAlphaTextView(context());

        view.setPressed(true);
        assertEquals(0.5f, view.getAlpha(), 0);

        view.setPressed(false);
        assertEquals(1f, view.getAlpha(), 0);
    }

    @Test
    public void scaleImageViewChangesScaleWhilePressed() {
        ScaleImageView view = new ScaleImageView(context());
        view.setScaleSize(1.5f);

        view.setPressed(true);
        assertEquals(1.5f, view.getScaleX(), 0);
        assertEquals(1.5f, view.getScaleY(), 0);

        view.setPressed(false);
        assertEquals(1f, view.getScaleX(), 0);
        assertEquals(1f, view.getScaleY(), 0);
    }

    @Test
    public void smartTextViewTracksWhetherItHasContent() {
        SmartTextView view = new SmartTextView(context());

        assertEquals(View.GONE, view.getVisibility());

        view.setText("content");
        assertEquals(View.VISIBLE, view.getVisibility());

        view.setText("");
        assertEquals(View.GONE, view.getVisibility());

        view.setCompoundDrawables(new ColorDrawable(), null, null, null);
        assertEquals(View.VISIBLE, view.getVisibility());
    }

    private Context context() {
        return RuntimeEnvironment.getApplication();
    }
}
