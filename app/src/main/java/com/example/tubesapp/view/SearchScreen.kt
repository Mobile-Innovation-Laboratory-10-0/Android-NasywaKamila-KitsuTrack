package com.example.tubesapp.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.tubesapp.R
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.navigation.AnimeDetailsDest
import com.example.tubesapp.navigation.MangaDetailsDest
import org.koin.androidx.compose.koinViewModel

@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: SeachScreenViewModel = koinViewModel(),
    isAnime: Boolean = true,
    isManga : Boolean = false
){
    val animeList by viewModel.animeList.collectAsState()
    val mangaList by viewModel.mangaList.collectAsState()

    var isAnimeActive by remember { mutableStateOf(isAnime) }
    var isMangaActive by remember { mutableStateOf(isManga) }
    var searchQuery by remember { mutableStateOf("") }

    val animeButtonColor = if (isAnimeActive) Color(0xFFD26E6E) else Color(0xFFFFF7D8)
    val mangaButtonColor = if (isMangaActive) Color(0xFFD26E6E) else Color(0xFFFFF7D8)
    val animeTextColor = if (isAnimeActive) Color(0xFFFFFFFF) else Color(0xFFD26E6E)
    val mangaTextColor = if (isMangaActive) Color(0xFFFFFFFF) else Color(0xFFD26E6E)

    Column(
        modifier = Modifier
            .padding(horizontal = 25.dp)
            .padding(top = 80.dp),
        horizontalAlignment = Alignment.Start
    ){
        IconButton(
            onClick = {navController.popBackStack()},
            modifier = Modifier
                .zIndex(10f)
        ) {
            Icon(
                painter = painterResource(R.drawable.backicon),
                contentDescription = "back",
                modifier = Modifier.size(45.dp),
                tint = androidx.compose.ui.graphics.Color.Unspecified
            )
        }
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "Choose the category",
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .height(33.dp)
                    .width(174.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(color = animeButtonColor)
                    .clickable {
                        isAnimeActive = !isAnimeActive
                        isMangaActive = !isMangaActive
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Anime",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = animeTextColor
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .height(33.dp)
                    .width(174.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(color = mangaButtonColor)
                    .clickable {
                        isAnimeActive = !isAnimeActive
                        isMangaActive = !isMangaActive
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Manga",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = mangaTextColor
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp)
                    .shadow(elevation = 4.dp, shape = RoundedCornerShape(12.dp))
                    .background(Color(0xFFB8C5D1), shape = RoundedCornerShape(12.dp))
                    .height(50.dp)
                    .border(
                        width = 2.dp,
                        color = Color.White,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.CenterStart
            ) {
                TextField(
                    value = searchQuery,
                    onValueChange = { newText -> searchQuery = newText },
                    placeholder = {
                        Text(
                            text = "Search Here...",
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
        }
        Spacer(modifier = Modifier.height(12.dp))
        if (isAnimeActive){
            AnimeList(list = animeList, search = searchQuery, viewModel = viewModel, navController = navController)
        } else{
            MangaList(list = mangaList, search = searchQuery, viewModel = viewModel, navController = navController)
        }
    }
}

@Composable
fun AnimeList(
    list: List<TopAnime>,
    search: String,
    viewModel: SeachScreenViewModel = koinViewModel(),
    navController: NavController
){
    val filteredList = if (search.isEmpty()){
        list
    } else{
        list.filter { it.title.contains(search, ignoreCase = true) }
    }
    if(list.isEmpty()) {
        Text("There's no top anime")
    } else{
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ){
            items(filteredList){ anime->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate(AnimeDetailsDest(animeId = anime.id))
                        },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier.height(175.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .background(Color(0xFFE8E1C5))
                                .width(143.dp)
                                .height(105.dp),
                            contentAlignment = Alignment.TopStart
                        ) {
                            Text(
                                text = "#${anime.rank}",
                                modifier = Modifier.padding(start = 11.dp, top = 9.dp)
                            )
                        }

                        Box(modifier = Modifier.padding(top = 32.dp)) {
                            AsyncImage(
                                model = anime.imageUrl,
                                contentDescription = "manga pict",
                                modifier = Modifier
                                    .size(143.dp)
                                    .shadow(
                                        elevation = 8.dp,
                                        shape = CircleShape,
                                        clip = false
                                    )
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .width(143.dp),
                        contentAlignment = Alignment.Center){
                        Text(
                            text = anime.title,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Center
                        )
                    }
                }

            }
        }
    }
}

@Composable
fun MangaList(
    list: List<TopManga>,
    search: String,
    viewModel: SeachScreenViewModel,
    navController: NavController
){
    val filteredList = if (search.isEmpty()){
        list
    } else{
        list.filter { it.tittle.contains(search, ignoreCase = true) }
    }
    if(list.isEmpty()) {
        Text("There's no top anime")
    } else{
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ){
            items(filteredList){ manga->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate(MangaDetailsDest(mangaId = manga.id))
                        },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier.height(175.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .background(Color(0xFFE8E1C5))
                                .width(143.dp)
                                .height(105.dp),
                            contentAlignment = Alignment.TopStart
                        ) {
                            Text(
                                text = "#${manga.rank}",
                                modifier = Modifier.padding(start = 11.dp, top = 9.dp)
                            )
                        }

                        Box(modifier = Modifier.padding(top = 32.dp)) {
                            AsyncImage(
                                model = manga.images,
                                contentDescription = "manga pict",
                                modifier = Modifier
                                    .size(143.dp)
                                    .shadow(
                                        elevation = 8.dp,
                                        shape = CircleShape,
                                        clip = false
                                    )
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .width(143.dp),
                        contentAlignment = Alignment.Center){
                        Text(
                            text = manga.tittle,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Center
                        )
                    }
                }

            }
        }
    }
}