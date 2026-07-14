package com.hjq.widget.view;

import android.content.Context;
import android.text.InputFilter;
import android.text.InputType;
import android.text.SpannableString;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class RegexEditTextTest {

    @Test
    public void regexAcceptsValidInputAndRejectsInvalidInput() {
        RegexEditText editText = newEditText();
        editText.setInputRegex(RegexEditText.REGEX_NUMBER);

        assertEquals(RegexEditText.REGEX_NUMBER, editText.getInputRegex());
        assertEquals("2", editText.filter("2", 0, 1, new SpannableString("1"), 1, 1));
        assertEquals("", editText.filter("a", 0, 1, new SpannableString("1"), 1, 1));
    }

    @Test
    public void regexPreventsDeletionThatWouldMakeContentInvalid() {
        RegexEditText editText = newEditText();
        editText.setInputRegex(RegexEditText.REGEX_MOBILE);

        assertEquals("1", editText.filter("", 0, 0, new SpannableString("12"), 0, 1));
        assertEquals("", editText.filter("", 0, 0, new SpannableString("1"), 0, 1));
    }

    @Test
    public void inputTypesAndFiltersCanBeManaged() {
        RegexEditText editText = newEditText();
        int numberType = InputType.TYPE_CLASS_NUMBER;
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(3);

        editText.addInputType(numberType);
        assertTrue(editText.hasInputType(numberType));

        editText.removeInputType(numberType);
        assertFalse(editText.hasInputType(numberType));

        editText.addFilters(null);
        editText.addFilters(lengthFilter);
        assertEquals(1, editText.getFilters().length);

        editText.clearFilters();
        assertEquals(0, editText.getFilters().length);
        assertNull(editText.getInputRegex());
        assertEquals("value", editText.filter(
                "value", 0, 5, new SpannableString(""), 0, 0));
    }

    private RegexEditText newEditText() {
        Context context = RuntimeEnvironment.getApplication();
        return new RegexEditText(context);
    }
}
