package com.example.movie_review;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.movie_review.ReviewAdapter;
import com.example.movie_review.ReviewModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editMovieName, editDirectorName, editYear, editReview;
    private RatingBar ratingBar;
    private Button btnSave;
    private RecyclerView reviewSection;

    private ReviewAdapter reviewAdapter;
    private ArrayList<ReviewModel> reviewList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editMovieName = findViewById(R.id.editMovieName);
        editDirectorName = findViewById(R.id.editDirectorName);
        editYear = findViewById(R.id.editYear);
        editReview = findViewById(R.id.editReview);
        ratingBar = findViewById(R.id.ratingBar);
        btnSave = findViewById(R.id.btnSave);
        reviewSection = findViewById(R.id.reviewSection);

        reviewList = new ArrayList<>();
        reviewAdapter = new ReviewAdapter(reviewList);

        reviewSection.setLayoutManager(new LinearLayoutManager(this));
        reviewSection.setAdapter(reviewAdapter);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveReview();
            }
        });
    }

    private void saveReview() {
        String movie = editMovieName.getText().toString().trim();
        String director = editDirectorName.getText().toString().trim();
        String year = editYear.getText().toString().trim();
        String reviewText = editReview.getText().toString().trim();
        float rating = ratingBar.getRating();

        if (movie.isEmpty() || director.isEmpty() || year.isEmpty() || reviewText.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        ReviewModel review = new ReviewModel(movie, director, year, reviewText, rating);
        reviewList.add(0, review); // add new review to top
        reviewAdapter.notifyItemInserted(0);

        editMovieName.setText("");
        editDirectorName.setText("");
        editYear.setText("");
        editReview.setText("");
        ratingBar.setRating(0);
    }
}
