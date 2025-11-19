package com.loc.newsapp.presentation.details

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.loc.newsapp.R
import com.loc.newsapp.domain.model.Article
import com.loc.newsapp.domain.model.Source
import com.loc.newsapp.presentation.Dimensions.ArticleImageHeight
import com.loc.newsapp.presentation.details.components.DetailsTopBar
import com.loc.newsapp.presentation.Dimensions.MediumPadding1
import com.loc.newsapp.ui.theme.NewsAppTheme

@Composable
fun DetailsScreen(
    article: Article,
    event: (DetailsEvent) -> Unit,
    navigateUp: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().statusBarsPadding()
    ) {
        DetailsTopBar(
            onBrowsingClick = {
                // Create an "Intent" - a request to the Android OS
                Intent(Intent.ACTION_VIEW).also {
                    // Set the data for the intent: the article's web URL
                    it.data = Uri.parse(article.url)

                    // SAFETY CHECK: Is there an app that can handle this request?
                    if(it.resolveActivity(context.packageManager) != null) {
                        // If yes, launch it!
                        context.startActivity(it)
                    }
                }
            },
            onShareClick = {
                Intent(Intent.ACTION_SEND).also {
                    it.putExtra(Intent.EXTRA_TEXT, article.url)
                    it.type = "text/plain"
                    if (it.resolveActivity(context.packageManager) != null) {
                        // If yes, launch it!
                        context.startActivity(it)
                    }
                }
            },
            onBookmarkClick = {event(DetailsEvent.UpsertDeleteArticle(article))},
            onBackClick = navigateUp
        )

        LazyColumn (
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(
                start = MediumPadding1,
                end = MediumPadding1,
                top = MediumPadding1
            )
        ){
            item {
                AsyncImage(
                    model = ImageRequest.Builder(context = context).data(article.urlToImage).build(),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(ArticleImageHeight).clip(MaterialTheme.shapes.medium),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(MediumPadding1))

                Text(
                    text = article.title,
                    style = MaterialTheme.typography.displaySmall,
                    color = colorResource(
                        id = R.color.text_title
                    )
                )

                Text(
                    text = article.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorResource(
                        id = R.color.body
                    )
                )

            }
        }

    }
}



@Preview(showBackground = true)
@Composable
fun DetailsScreenPreview() {
    NewsAppTheme {
        DetailsScreen(
            article = Article(
                author = "Diwanshu",
                title = "India beat England by 5 wickets",
                description = "Simula is considered the first object-oriented programming language. The programming paradigm where everything is represented as an object is known as a pure object-oriented programming language.\n" +
                        "\n" +
                        "Smalltalk is considered the first truly object-oriented programming language",
                content = "Simula is considered the first object-oriented programming language. The programming paradigm where everything is represented as an object is known as a pure object-oriented programming language.\n" +
                        "\n" +
                        "Smalltalk is considered the first truly object-oriented programming languag",
                publishedAt = "2023-04-13T22:24:33Z",
                source = Source(
                    id = "", name = "bbc"
                ),
                url = "https://www.google.com/search?q=cricket+score+icc&ie=UTF-8#sie=m;/g/11w839ps5s;5;/m/021q23;cms;fp;1;;;",
                urlToImage = "https://www.google.com/search?q=cricket+score+icc&ie=UTF-8#sie=m;/g/11w839ps5s;5;/m/021q23;cms;fp;1;;;"

            ),
            event = {}
        ) {

        }
    }
}