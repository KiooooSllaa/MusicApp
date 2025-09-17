package com.example.mock2.View;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mock2.Model.RelaxSoundModel;
import com.example.mock2.R;
import java.util.List;

public class RelaxSoundViewModel extends RecyclerView.Adapter<RelaxSoundViewModel.ViewHolder> {

    private Context context;
    private List<RelaxSoundModel> soundList;
    private OnItemClickListener listener;

    public RelaxSoundViewModel(Context context, List<RelaxSoundModel> soundList, OnItemClickListener listener) {
        this.context = context;
        this.soundList = soundList;
        this.listener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(RelaxSoundModel soundModel);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.viewholder_relaxsounditem, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RelaxSoundModel soundModel = soundList.get(position);
        holder.bind(soundModel);
    }

    @Override
    public int getItemCount() {
        return soundList.size();
    }

    public void updateSoundList(List<RelaxSoundModel> newSoundList) {
        this.soundList = newSoundList;
        notifyDataSetChanged();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private ImageView imageView;
        private TextView textView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
            textView = itemView.findViewById(R.id.textView);
        }

        public void bind(RelaxSoundModel soundModel) {
            // Lấy ID resource từ tên icon
            int iconResourceId = context.getResources().getIdentifier(
                    soundModel.getIcon(),
                    "drawable",
                    context.getPackageName()
            );

            // Đặt hình ảnh
            imageView.setImageResource(iconResourceId);

            // Đặt tên
            textView.setText(soundModel.getName());

            // Xử lý sự kiện click
            itemView.setOnClickListener(v -> listener.onItemClick(soundModel));
        }
    }
}