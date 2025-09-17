package com.example.mock2.View;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mock2.Model.Item;
import com.example.mock2.R;
import java.util.List;

public class EditSoundPageAdapter extends RecyclerView.Adapter<EditSoundPageAdapter.PageViewHolder> {
    private final List<List<Item>> pages;
    private final EditSoundAdapter.OnItemClickListener onItemClickListener;

    public EditSoundPageAdapter(List<List<Item>> pages, EditSoundAdapter.OnItemClickListener onItemClickListener) {
        this.pages = pages;
        this.onItemClickListener = onItemClickListener;
    }

    @NonNull
    @Override
    public PageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.recycler_view_page, parent, false);
        return new PageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PageViewHolder holder, int position) {
        List<Item> pageItems = pages.get(position);

        EditSoundAdapter adapter = (EditSoundAdapter) holder.itemsRecyclerView.getAdapter();
        if (adapter == null) {
            adapter = new EditSoundAdapter(pageItems, holder.itemView.getContext(), onItemClickListener);
            holder.itemsRecyclerView.setAdapter(adapter);
        } else {
            adapter.updateData(pageItems);
        }
    }

    @Override
    public int getItemCount() {
        return pages.size();
    }

    public static class PageViewHolder extends RecyclerView.ViewHolder {
        RecyclerView itemsRecyclerView;

        public PageViewHolder(View itemView) {
            super(itemView);
            itemsRecyclerView = itemView.findViewById(R.id.recyclerViewPage);
            itemsRecyclerView.setLayoutManager(new GridLayoutManager(itemView.getContext(), 3));
        }
    }

    public void updatePages(List<List<Item>> newPages) {
        DiffCallback diffCallback = new DiffCallback(pages, newPages);
        DiffUtil.DiffResult diffResult = DiffUtil.calculateDiff(diffCallback);
        pages.clear();
        pages.addAll(newPages);
        diffResult.dispatchUpdatesTo(this);
    }

    private static class DiffCallback extends DiffUtil.Callback {
        private final List<List<Item>> oldList;
        private final List<List<Item>> newList;

        public DiffCallback(List<List<Item>> oldList, List<List<Item>> newList) {
            this.oldList = oldList;
            this.newList = newList;
        }

        @Override
        public int getOldListSize() {
            return oldList.size();
        }

        @Override
        public int getNewListSize() {
            return newList.size();
        }

        @Override
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            return oldList.get(oldItemPosition).equals(newList.get(newItemPosition));
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            return true; // Tùy thuộc vào logic so sánh nội dung
        }
    }
}
