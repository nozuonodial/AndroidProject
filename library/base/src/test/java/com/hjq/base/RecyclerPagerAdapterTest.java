package com.hjq.base;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class RecyclerPagerAdapterTest {

    @Test
    public void rejectsMissingRecyclerAdapter() {
        assertThrows(IllegalArgumentException.class, () -> new RecyclerPagerAdapter(null));
    }

    @Test
    public void createsBindsAndDestroysPages() {
        Context context = RuntimeEnvironment.getApplication();
        RecordingAdapter recyclerAdapter = new RecordingAdapter(context, 2);
        RecyclerPagerAdapter pagerAdapter = new RecyclerPagerAdapter(recyclerAdapter);
        FrameLayout container = new FrameLayout(context);

        Object page = pagerAdapter.instantiateItem(container, 1);

        assertEquals(2, pagerAdapter.getCount());
        assertSame(recyclerAdapter.lastCreatedView, page);
        assertEquals(1, recyclerAdapter.lastBoundPosition);
        assertEquals(1, container.getChildCount());
        assertTrue(pagerAdapter.isViewFromObject((View) page, page));

        pagerAdapter.destroyItem(container, 1, page);

        assertEquals(0, container.getChildCount());
    }

    @Test
    public void forwardsRecyclerAdapterChanges() {
        Context context = RuntimeEnvironment.getApplication();
        RecordingAdapter recyclerAdapter = new RecordingAdapter(context, 1);
        RecyclerPagerAdapter pagerAdapter = new RecyclerPagerAdapter(recyclerAdapter);
        CountingObserver observer = new CountingObserver();
        pagerAdapter.registerDataSetObserver(observer);

        recyclerAdapter.notifyDataSetChanged();
        recyclerAdapter.notifyItemChanged(0);
        recyclerAdapter.notifyItemChanged(0, "payload");
        recyclerAdapter.notifyItemInserted(0);
        recyclerAdapter.notifyItemRemoved(0);
        recyclerAdapter.notifyItemMoved(0, 1);

        assertEquals(6, observer.changeCount);
    }

    private static final class CountingObserver extends DataSetObserver {

        private int changeCount;

        @Override
        public void onChanged() {
            changeCount++;
        }
    }

    private static final class RecordingAdapter extends RecyclerView.Adapter<RecordingViewHolder> {

        private final Context context;
        private final int itemCount;
        private View lastCreatedView;
        private int lastBoundPosition = -1;

        private RecordingAdapter(Context context, int itemCount) {
            this.context = context;
            this.itemCount = itemCount;
        }

        @NonNull
        @Override
        public RecordingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            lastCreatedView = new View(context);
            return new RecordingViewHolder(lastCreatedView);
        }

        @Override
        public void onBindViewHolder(@NonNull RecordingViewHolder holder, int position) {
            lastBoundPosition = position;
        }

        @Override
        public int getItemCount() {
            return itemCount;
        }
    }

    private static final class RecordingViewHolder extends RecyclerView.ViewHolder {

        private RecordingViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
