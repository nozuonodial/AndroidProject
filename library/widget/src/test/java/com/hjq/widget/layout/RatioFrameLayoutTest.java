package com.hjq.widget.layout;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class RatioFrameLayoutTest {

    @Test
    public void fixedWidthDeterminesHeight() {
        RatioFrameLayout layout = newLayout();
        layout.setSizeRatio(16, 9);

        layout.measure(
                View.MeasureSpec.makeMeasureSpec(160, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(200, View.MeasureSpec.AT_MOST));

        assertEquals(160, layout.getMeasuredWidth());
        assertEquals(90, layout.getMeasuredHeight());
        assertEquals(16, layout.getWidthRatio(), 0);
        assertEquals(9, layout.getHeightRatio(), 0);
        assertEquals(16F / 9, layout.getSizeRatio(), 0);
    }

    @Test
    public void fixedBoundsShrinkDimensionThatExceedsRatio() {
        RatioFrameLayout layout = newLayout();
        layout.setSizeRatio(16, 9);

        layout.measure(
                View.MeasureSpec.makeMeasureSpec(200, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(90, View.MeasureSpec.EXACTLY));

        assertEquals(160, layout.getMeasuredWidth());
        assertEquals(90, layout.getMeasuredHeight());
    }

    private RatioFrameLayout newLayout() {
        Context context = RuntimeEnvironment.getApplication();
        RatioFrameLayout layout = new RatioFrameLayout(context);
        layout.setLayoutParams(new ViewGroup.LayoutParams(200, 200));
        return layout;
    }
}
