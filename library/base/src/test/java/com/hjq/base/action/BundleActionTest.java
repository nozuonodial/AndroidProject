package com.hjq.base.action;

import android.os.Bundle;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class BundleActionTest {

    @Test
    public void gettersReturnStoredValues() {
        Bundle parcelable = new Bundle();
        ArrayList<String> strings = new ArrayList<>(Arrays.asList("a", "b"));
        ArrayList<Integer> integers = new ArrayList<>(Arrays.asList(1, 2));
        Bundle bundle = new Bundle();
        bundle.putInt("int", 1);
        bundle.putLong("long", 2L);
        bundle.putFloat("float", 3.5f);
        bundle.putDouble("double", 4.5);
        bundle.putBoolean("boolean", true);
        bundle.putString("string", "value");
        bundle.putParcelable("parcelable", parcelable);
        bundle.putSerializable("serializable", "serializable");
        bundle.putStringArrayList("strings", strings);
        bundle.putIntegerArrayList("integers", integers);

        BundleAction action = () -> bundle;

        assertEquals(1, action.getInt("int"));
        assertEquals(2L, action.getLong("long"));
        assertEquals(3.5f, action.getFloat("float"), 0);
        assertEquals(4.5, action.getDouble("double"), 0);
        assertTrue(action.getBoolean("boolean"));
        assertEquals("value", action.getString("string"));
        assertSame(parcelable, action.getParcelable("parcelable"));
        assertEquals("serializable", action.<String>getSerializable("serializable"));
        assertSame(strings, action.getStringArrayList("strings"));
        assertSame(integers, action.getIntegerArrayList("integers"));
    }

    @Test
    public void gettersReturnDefaultsWhenBundleIsMissing() {
        BundleAction action = () -> null;

        assertEquals(0, action.getInt("missing"));
        assertEquals(7, action.getInt("missing", 7));
        assertEquals(0L, action.getLong("missing"));
        assertEquals(8L, action.getLong("missing", 8));
        assertEquals(0, action.getFloat("missing"), 0);
        assertEquals(9, action.getFloat("missing", 9), 0);
        assertEquals(0, action.getDouble("missing"), 0);
        assertEquals(10, action.getDouble("missing", 10), 0);
        assertFalse(action.getBoolean("missing"));
        assertTrue(action.getBoolean("missing", true));
        assertNull(action.getString("missing"));
        assertNull(action.getParcelable("missing"));
        assertNull(action.getSerializable("missing"));
        assertNull(action.getStringArrayList("missing"));
        assertNull(action.getIntegerArrayList("missing"));
    }
}
