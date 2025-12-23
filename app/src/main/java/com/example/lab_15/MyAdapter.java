package com.example.lab_15;
import com.bumptech.glide.Glide;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {
    private List<ExamItem> examList;

    // Constructor
    public MyAdapter(List<ExamItem> examList) {
        this.examList = examList;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.exam_card, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ExamItem examItem = examList.get(position);

        holder.examName.setText(examItem.getName());
        holder.examDate.setText(examItem.getDate());
        holder.examMessage.setText(examItem.getMessage());

        // Safe Glide loading for image1
        if (examItem.getImage1() != null && !examItem.getImage1().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(examItem.getImage1())
                    .into(holder.examPic);
        } else {
            holder.examPic.setImageResource(R.drawable.placeholder); // optional placeholder
        }

        // Safe Glide loading for image2
        if (examItem.getImage2() != null && !examItem.getImage2().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(examItem.getImage2())
                    .into(holder.examPic2);
        } else {
            holder.examPic2.setImageResource(R.drawable.placeholder); // optional placeholder
        }
    }



    @Override
    public int getItemCount() {
        return examList.size();
    }

    // ViewHolder class
    static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView examName, examDate, examMessage;
        ImageView examPic, examPic2;

        public MyViewHolder(@NonNull View itemView) {

            super(itemView);

            examName = itemView.findViewById(R.id.examName);
            examDate = itemView.findViewById(R.id.examDate);
            examMessage = itemView.findViewById(R.id.examMessage);
            examPic = itemView.findViewById(R.id.examPic);
            examPic2 = itemView.findViewById(R.id.examPic2);
        }
    }
}
