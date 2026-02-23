package com.example.tubesapp.view

import com.example.tubesapp.R
import android.icu.text.StringSearch
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.navigation.AnimeDetailsDest
import com.example.tubesapp.navigation.MangaDetailsDest
import org.koin.androidx.compose.koinViewModel

@Composable
fun MyListScreen(
    navController: NavController,
    viewModel: MyListViewModel = koinViewModel()
){
    val readList by viewModel.readList.collectAsState()
    val watchList by viewModel.watchList.collectAsState()
    var isManga by remember { mutableStateOf(true) }
    var isAnime by remember { mutableStateOf(false) }
    val animeButtonColor = if (isAnime) Color(0xFFD26E6E) else Color(0xFFFFF7D8)
    val mangaButtonColor = if (isManga) Color(0xFFD26E6E) else Color(0xFFFFF7D8)
    val animeTextColor = if (isAnime) Color(0xFFFFFFFF) else Color(0xFFD26E6E)
    val mangatextColor = if (isManga) Color(0xFFFFFFFF) else Color(0xFFD26E6E)
    var searchQuery by remember { mutableStateOf("") }


    Column(
        modifier = Modifier
            .padding(horizontal = 25.dp)
            .padding(top = 80.dp),
        horizontalAlignment = Alignment.Start
    ){
        Text(
           text = "Choose the category",
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ){
            Box(
                modifier = Modifier
                    .height(33.dp)
                    .width(174.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(color = animeButtonColor)
                    .clickable {
                        isAnime = !isAnime
                        isManga = !isManga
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
                        isManga = !isManga
                        isAnime = !isAnime
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Manga",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = mangatextColor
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
        if (isAnime){
            MyWatchList(list = watchList, search = searchQuery, viewModel = viewModel, navController = navController)
        } else{
            MyReadList(list = readList, search = searchQuery, viewModel = viewModel, navController = navController)
        }
    }
}
@Composable
fun MyReadList(list: List<TopManga>, search: String, viewModel: MyListViewModel,navController: NavController){
    val filteredList = if (search.isEmpty()){
        list
    } else{
        list.filter { it.tittle.contains(search, ignoreCase = true) }
    }
    if(list.isEmpty()){
        Text("There's no read list")
    } else{
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(filteredList) { manga ->
                val isInReadlist by viewModel.checkIsInReadlist(manga.id).collectAsState(initial = false)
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
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .height(37.dp)
                            .width(119.dp)
                            .align(Alignment.CenterHorizontally)
                            .clip(RoundedCornerShape(10.dp))
                            .background(color = Color(0xFFFF5050))
                            .clickable {
                                viewModel.toggleAddReadList(manga, isInReadlist)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.remove_icon),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Remove",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        }
                    }

                }
            }
        }
    }
}
@Composable
fun MyWatchList(list: List<TopAnime>, search: String, viewModel: MyListViewModel, navController: NavController){
    val filteredList = if (search.isEmpty()){
        list
    } else{
        list.filter { it.title.contains(search, ignoreCase = true) }
    }
    if(list.isEmpty()){
        Text("There's no watch list")
    } else{
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(filteredList) { anime ->
                val isInWatchList by viewModel.checkIsInWatchList(anime.id).collectAsState(initial = false)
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
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .height(37.dp)
                            .width(119.dp)
                            .align(Alignment.CenterHorizontally)
                            .clip(RoundedCornerShape(10.dp))
                            .background(color = Color(0xFFFF5050))
                            .clickable {
                                viewModel.toggleAddWatchList(anime, isInWatchList)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.remove_icon),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Remove",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        }
                    }

                }
            }
        }
    }
}