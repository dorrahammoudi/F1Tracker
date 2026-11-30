package com.f1tracker.app;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.f1tracker.app.data.api.ApiClient;
import com.f1tracker.app.data.model.Race;
import com.f1tracker.app.ui.RaceAdapter;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RaceAdapter adapter;
    private ProgressBar progress;
    private TextView textError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        progress = findViewById(R.id.progress);
        textError = findViewById(R.id.textError);

        RecyclerView recycler = findViewById(R.id.recyclerRaces);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RaceAdapter();
        recycler.setAdapter(adapter);

        textError.setOnClickListener(v -> loadRaces());

        loadRaces();
    }

    private void loadRaces() {
        progress.setVisibility(View.VISIBLE);
        textError.setVisibility(View.GONE);

        ApiClient.get().getRaces().enqueue(new Callback<List<Race>>() {
            @Override
            public void onResponse(Call<List<Race>> call, Response<List<Race>> response) {
                progress.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setItems(response.body());
                } else {
                    showError("Server error " + response.code() + ". Tap to retry.");
                }
            }

            @Override
            public void onFailure(Call<List<Race>> call, Throwable t) {
                android.util.Log.e("F1API", "Request failed: " + t, t);
                progress.setVisibility(View.GONE);
                showError("Erreur : " + t.getClass().getSimpleName() + " - " + t.getMessage());
            }
        });
    }

    private void showError(String message) {
        textError.setText(message);
        textError.setVisibility(View.VISIBLE);
    }
}