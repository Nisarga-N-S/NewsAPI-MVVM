package com.example.newsa.View;


import static android.view.View.GONE;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.newsa.Adapter.NewsAdapter;
import com.example.newsa.ItemClickListener;
import com.example.newsa.Model.Article;
import com.example.newsa.R;
import com.example.newsa.ViewModel.NewsViewModel;
import com.example.newsa.databinding.ActivityMainBinding;
import com.example.newsa.databinding.ActivityNewsItemDisplayBinding;

import java.util.ArrayList;
import java.util.List;

public class NewsListActivity extends AppCompatActivity implements ItemClickListener {

    List<Article> newsList;
    NewsAdapter adapter;
    String category;
ActivityMainBinding binding;
    NewsViewModel viewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        viewModel = new ViewModelProvider(this).get(NewsViewModel.class);
        binding.recyclerview.setLayoutManager(new LinearLayoutManager(this));

        newsList = new ArrayList<>();

        adapter = new NewsAdapter(newsList, this, this);
        binding.recyclerview.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayAdapter<CharSequence> dropadapter = ArrayAdapter.createFromResource(this, R.array.category_names, android.R.layout.simple_dropdown_item_1line);

        binding.autoCompleteTextView.setAdapter(dropadapter);

        binding.autoCompleteTextView.setText(dropadapter.getItem(0), false);
        category = dropadapter.getItem(0).toString();
        selection(category);


        binding.autoCompleteTextView.setOnItemClickListener((parent, view, position, id) -> {
            category = parent.getItemAtPosition(position).toString();
            selection(category);
        });
    }

    private void selection(String category){
        viewModel.fetchNews(category).observe(this, articles -> {
            binding.progressBar.setVisibility(GONE);
            newsList.clear();
            newsList.addAll(articles);
            adapter.notifyDataSetChanged();
        });
    }
    @Override
    public void itemClick(Article article) {
        Intent intent=new Intent(NewsListActivity.this, NewsItemDisplay.class);
        intent.putExtra("Information", article);
        intent.putExtra("category_key",category);
        startActivity(intent);
    }
}






