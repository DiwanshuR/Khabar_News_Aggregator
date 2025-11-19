package com.loc.newsapp.domain.usecases.news

import androidx.paging.PagingData
import androidx.paging.PagingSource
import com.loc.newsapp.domain.model.Article
import com.loc.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow


//this is just interface inplemenation is in data layer
class GetNews (
    private val newsRepository: NewsRepository
) {

    operator fun invoke(sources: List<String>): Flow<PagingData<Article>> {
        return  newsRepository.getNews(sources = sources)
    }
}

//By marking a function with the operator keyword and naming it invoke, you allow instances of the class to be called as if they were functions themselves.
//Purpose: This is a common convention for use cases. It makes the use case feel like a single, callable action.