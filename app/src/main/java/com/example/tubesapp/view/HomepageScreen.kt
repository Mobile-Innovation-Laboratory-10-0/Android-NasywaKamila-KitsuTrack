package com.example.tubesapp.view

import android.R.attr.top
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.tubesapp.R
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.navigation.AnimeDetailsDest
import com.example.tubesapp.navigation.MangaDetailsDest
import com.example.tubesapp.navigation.SearchDest
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomepageScreen(
    navController: NavController,
    viewModel: HomepageViewModel = koinViewModel(),
    modifier: Modifier = Modifier
) {
    val mangaList by viewModel.mangaList.collectAsState()
    val animeList by viewModel.animeList.collectAsState()
    val userName by viewModel.userName.collectAsState()
    LaunchedEffect(Unit) { //biar selalu terbaru datanya
        viewModel.fetchUserData()
    }


    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(345.dp)
                .clip(RoundedCornerShape(bottomStart = 53.dp, bottomEnd = 53.dp))
                .background(color = Color(0xFFFFF8C5))
        ) {
            Image(
                painter = painterResource(R.drawable.masc_search),
                contentDescription = null,
                modifier = Modifier
                    .size(190.dp)
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 20.dp)
            )
        }
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(top = 250.dp)
                .padding(horizontal = 20.dp)
        ) {

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFF7D8), shape = RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Top Manga", color = Color(0xFFF3B7B7), fontWeight = FontWeight.Bold)
                        Text(
                            "See All",
                            color = Color(0xFF8DAE9A),
                            fontSize = 12.sp,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier.clickable {
                                navController.navigate(SearchDest(isAnime = false, isManga = true))
                            }
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    if (mangaList.isEmpty()) {
                        Text("Loading Data...", modifier = Modifier.padding(vertical = 20.dp))
                    } else {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(count = if (mangaList.size > 6) 6 else mangaList.size) { index ->
                                MangaCard(manga = mangaList[index], navController = navController)
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFF7D8), shape = RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Top Anime", color = Color(0xFFF3B7B7), fontWeight = FontWeight.Bold)
                        Text(
                            "See All",
                            color = Color(0xFF8DAE9A),
                            fontSize = 12.sp,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier.clickable { navController.navigate(SearchDest()) }
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    if (animeList.isEmpty()) {
                        Text("Loading Data...", modifier = Modifier.padding(vertical = 20.dp))
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            animeList.take(6).forEach { anime ->
                                AnimeCard(anime = anime, navController = navController)
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 70.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(buildAnnotatedString {
                    append("Hello, ")
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append(userName)
                    }
                    append("!")
                }, fontSize = 24.sp)

                Icon(
                    painter = painterResource(R.drawable.search),
                    contentDescription = null,
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { navController.navigate(SearchDest()) }
                )
            }
            Text(
                text = "What's on your radar\ntoday?",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 24.sp
            )
        }
    }
}

@Composable
fun MangaCard(manga: TopManga, navController: NavController) {
    Column(
        modifier = Modifier
            .width(71.dp)
            .clickable { navController.navigate(MangaDetailsDest(mangaId = manga.id)) }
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
            fontSize = 10.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 12.sp
        )
    }
}

@Composable
fun AnimeCard(anime: TopAnime, navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navController.navigate(AnimeDetailsDest(animeId = anime.id)) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = anime.imageUrl,
            contentDescription = null,
            modifier = Modifier
                .size(width = 62.dp, height = 77.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.LightGray),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = anime.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(R.drawable.star),
                    contentDescription = null,
                    modifier = Modifier.size(14.dp),
                    tint = Color(0xFFFFD700)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "${anime.score}", fontSize = 12.sp)
            }
        }
    }
}