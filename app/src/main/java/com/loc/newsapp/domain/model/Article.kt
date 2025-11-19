package com.loc.newsapp.domain.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize


//we parcelize because article was to be sent to another string (we can easily send primitive types but not this
//parceliz article and every non primitive type included in article (Source)
@Parcelize
@Entity
data class Article(
    val author: String?,
    val content: String,
    val description: String,
    val publishedAt: String,
    val source: Source, //in Dao we can only pass primitive types and Source is an object so type conversion is required
    val title: String,
    @PrimaryKey val url: String,
    val urlToImage: String?
) : Parcelable