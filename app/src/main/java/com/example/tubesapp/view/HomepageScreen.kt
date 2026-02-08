package com.example.tubesapp.view

import android.R.attr.onClick
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.tubesapp.R
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.navigation.MangaDetailsDest

import org.koin.androidx.compose.koinViewModel

@Composable
fun HomepageScreen(
    navController: NavController,
    viewModel: HomepageViewModel = koinViewModel(),
    modifier: Modifier = Modifier
) {
    val mangaList by viewModel.mangaList.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    val animeList by viewModel.animeList.collectAsState()


    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .padding(top = 59.dp)

    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(127.dp)
                    .background(Color(0xFFFFF7D8), shape = RoundedCornerShape(16.dp))
                    .padding(vertical = 20.dp, horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart,

                ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Hello Nasywa")
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Get your favorite anime and manga info now!")
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Image(
                        painter = painterResource(R.drawable.ilustration1),
                        contentDescription = null,
                    )


                }


            }
        }
        item {
            Spacer(modifier = Modifier.height(10.dp))
        }

        item {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp)
                        .shadow(elevation = 4.dp, shape = RoundedCornerShape(12.dp))
                        .background(Color(0xFFF4F5F7), shape = RoundedCornerShape(12.dp))
                        .height(50.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    TextField(
                        value = searchQuery,
                        onValueChange = { newText -> searchQuery = newText },
                        placeholder = {
                            Text(
                                text = "Cari Anime...",
                                fontSize = 14.sp,
                                color = Color(0xFF98A0AA)
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search icon",
                                tint = Color(0xFF98A0AA)
                            )
                        },
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }

        item{
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp)
                    .background(Color(0xFFFFF7D8), shape = RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = "Top Manga",
                        color = Color(0xFFF3B7B7)
                    )
                    Text(
                        "See ALL",
                        color = Color(0xFFD3E8DD),
                        fontSize = 12.sp,
                        textDecoration = TextDecoration.Underline
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(135.dp)
                ){
                    if(mangaList.isEmpty()){
                        Text(
                            "Loading Data...",
                            modifier = Modifier
                                .align(Alignment.Center)
                        )
                    } else{
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(count = 6) { index ->
                                val manga = mangaList[index]
                                MangaCard(manga = manga, navController = navController)
                            }
                        }
                    }
                }



            }

        }

        item {
            Spacer(modifier = Modifier.height(10.dp))
        }

        item{
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(415.dp)
                    .padding(top = 20.dp)
                    .background(Color(0xFFFFF7D8), shape = RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = "Top Anime",
                        color = Color(0xFFF3B7B7)
                    )
                    Text(
                        "See ALL",
                        color = Color(0xFFD3E8DD),
                        fontSize = 12.sp,
                        textDecoration = TextDecoration.Underline
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(333.dp)
                ){
                    if(animeList.isEmpty()){
                        Text(
                            "Loading Data...",
                            modifier = Modifier
                                .align(Alignment.Center)
                        )
                    } else{
                        LazyColumn() {
                            items(count = 6) { index ->
                                val anime = animeList[index]
                                AnimeCard(anime = anime, navController = navController)
                            }
                        }
                    }
                }


            }
        }
    }

}
@Composable
fun MangaCard(manga: TopManga, navController : NavController){
    Column(
        modifier = Modifier
            .width(71.dp)
            .clickable{navController.navigate(MangaDetailsDest(mangaId = manga.id))}
    ) {
        AsyncImage(
            model = manga.images,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(95.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.LightGray),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = manga.tittle,
            fontSize = 12.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 14.sp
        )
    }
}

@Composable
fun AnimeCard(anime: TopAnime, navController : NavController){
    Row(
        modifier = Modifier
            .fillMaxWidth() ,
        verticalAlignment = Alignment.CenterVertically

    ) {
        AsyncImage(
            model = anime.imageUrl,
            contentDescription = null,
            modifier = Modifier
                .width(62.dp)
                .height(77.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.LightGray),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 5.dp)
        ) {
            Text(
                text = anime.title,
                fontSize = 12.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 14.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(188.dp)
            ){
                Icon(
                    painter = painterResource(R.drawable.star),
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${anime.score}",
                    fontSize = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 14.sp
                )
            }
            Spacer(modifier = Modifier.height(50.dp))
        }
    }

}