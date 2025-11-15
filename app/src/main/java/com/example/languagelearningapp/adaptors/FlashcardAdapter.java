package com.example.languagelearningapp.adaptors;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.R;
import com.example.languagelearningapp.models.Word;
import java.util.List;

public class FlashcardAdapter extends RecyclerView.Adapter<FlashcardAdapter.VH> {
    public interface OnPlay { void onPlay(String text); }
    private final List<Word> list;
    private final OnPlay play;

    public FlashcardAdapter(List<Word> list, OnPlay play) {
        this.list = list; this.play = play;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_flashcard, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Word w = list.get(position);
        holder.tvWord.setText(w.getWord());
        holder.tvTranslation.setText(w.getTranslation());
        holder.btnPlay.setOnClickListener(v -> { if (play != null) play.onPlay(w.getWord()); });
    }

    @Override public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvWord, tvTranslation;
        ImageButton btnPlay;
        VH(@NonNull View itemView) {
            super(itemView);
            tvWord = itemView.findViewById(R.id.tvWord);
            tvTranslation = itemView.findViewById(R.id.tvTranslation);
            btnPlay = itemView.findViewById(R.id.btnPlay);
        }
    }
}
