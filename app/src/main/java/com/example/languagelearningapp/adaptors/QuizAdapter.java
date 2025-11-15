package com.example.languagelearningapp.adaptors;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.R;
import java.util.List;

public class QuizAdapter extends RecyclerView.Adapter<QuizAdapter.VH> {
    public interface OptionSelectListener { void onOptionSelected(String option); }
    private List<String> options;
    private OptionSelectListener listener;
    private int selected = -1;

    public QuizAdapter(List<String> options, OptionSelectListener l) {
        this.options = options; this.listener = l;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quiz_option, parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        String s = options.get(position);
        holder.tvOption.setText(s);
        holder.itemView.setBackgroundResource(selected == position ? android.R.color.darker_gray : android.R.color.transparent);
        holder.itemView.setOnClickListener(v -> {
            int old = selected;
            selected = position;
            notifyItemChanged(old);
            notifyItemChanged(selected);
            if (listener != null) listener.onOptionSelected(s);
        });
    }

    @Override public int getItemCount() { return options.size(); }
    public void setOptions(List<String> opts){ this.options = opts; selected = -1; notifyDataSetChanged(); }
    static class VH extends RecyclerView.ViewHolder {
        TextView tvOption;
        VH(@NonNull View v) { super(v); tvOption = v.findViewById(R.id.tvOption); }
    }
}
