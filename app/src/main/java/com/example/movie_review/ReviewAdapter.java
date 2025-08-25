package com.example.movie_review;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ReviewAdapter extends RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder> {

    private final ArrayList<ReviewModel> reviewList;

    public ReviewAdapter(ArrayList<ReviewModel> reviewList) {
        this.reviewList = reviewList;
    }

    @NonNull
    @Override
    public ReviewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_review, parent, false);
        return new ReviewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReviewViewHolder holder, int position) {
        ReviewModel review = reviewList.get(position);
        holder.textMovieName.setText("🎬 " + review.getMovieName());
        holder.textDirectorName.setText("🎬 Directed by: " + review.getDirectorName());
        holder.textYear.setText("📅 Year: " + review.getYear());
        holder.textReview.setText("📝 Review: " + review.getReviewText());
        holder.ratingBar.setRating(review.getRating());
    }

    @Override
    public int getItemCount() {
        return reviewList.size();
    }

    public static class ReviewViewHolder extends RecyclerView.ViewHolder {

        TextView textMovieName, textDirectorName, textYear, textReview;
        RatingBar ratingBar;

        public ReviewViewHolder(@NonNull View itemView) {
            super(itemView);
            textMovieName = itemView.findViewById(R.id.textMovieName);
            textDirectorName = itemView.findViewById(R.id.textDirectorName);
            textYear = itemView.findViewById(R.id.textYear);
            textReview = itemView.findViewById(R.id.textReview);
            ratingBar = itemView.findViewById(R.id.ratingBarReview);
        }
    }
}
