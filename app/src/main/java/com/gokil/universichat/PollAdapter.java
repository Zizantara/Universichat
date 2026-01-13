package com.gokil.universichat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PollAdapter extends RecyclerView.Adapter<PollAdapter.ViewHolder> {

    private List<PollModel> pollList;

    public PollAdapter(List<PollModel> pollList) {
        this.pollList = pollList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_poll, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PollModel poll = pollList.get(position);
        holder.txtQuestion.setText(poll.getQuestion());

        // Cek status: Sudah vote atau belum?
        if (poll.isVoted()) {
            holder.layoutOptions.setVisibility(View.GONE);
            holder.layoutResults.setVisibility(View.VISIBLE);
        } else {
            holder.layoutOptions.setVisibility(View.VISIBLE);
            holder.layoutResults.setVisibility(View.GONE);
        }

        // Listener untuk tombol vote
        View.OnClickListener voteListener = v -> {
            poll.setVoted(true); // Set status jadi sudah vote
            notifyItemChanged(position); // Refresh tampilan item ini
        };

        holder.btnOption1.setOnClickListener(voteListener);
        holder.btnOption2.setOnClickListener(voteListener);
        holder.btnOption3.setOnClickListener(voteListener);
    }

    @Override
    public int getItemCount() { return pollList.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtQuestion;
        LinearLayout layoutOptions, layoutResults;
        Button btnOption1, btnOption2, btnOption3;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtQuestion = itemView.findViewById(R.id.txtQuestion);
            layoutOptions = itemView.findViewById(R.id.layoutOptions);
            layoutResults = itemView.findViewById(R.id.layoutResults);
            btnOption1 = itemView.findViewById(R.id.btnOption1);
            btnOption2 = itemView.findViewById(R.id.btnOption2);
            btnOption3 = itemView.findViewById(R.id.btnOption3);
        }
    }
}