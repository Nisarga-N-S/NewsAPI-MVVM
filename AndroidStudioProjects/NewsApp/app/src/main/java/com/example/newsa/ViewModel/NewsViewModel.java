package com.example.newsa.ViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.newsa.Model.Article;
import com.example.newsa.Repository.NewsRepository;

import java.util.List;

public class NewsViewModel extends ViewModel {

    NewsRepository repository;

    public NewsViewModel() {
        repository=new NewsRepository();
    }
    public LiveData<List<Article>> fetchNews(String category){
        return repository.fetchNews(category);
    }
}

