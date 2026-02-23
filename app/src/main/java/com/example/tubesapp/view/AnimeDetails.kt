package com.example.tubesapp.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.tubesapp.R
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeDetails(
    navController: NavController,
    viewModel: AnimeDetailsViewModel = koinViewModel(),
    modifier: Modifier = Modifier,
    animeId: Int
){
    LaunchedEffect(animeId) {
        viewModel.fetchAnimeDetails(animeId)
    }

    val anime by viewModel.anime.collectAsState()
    val isInWatchList by viewModel.checkIsInWatchList(animeId).collectAsState(initial = false)
    val scaffoldState = rememberBottomSheetScaffoldState()
    val currentButtonColor = if (isInWatchList) Color(0xFFD26E6E) else Color(0xFFDBC9C3)
    val currentButtonIcon = if (isInWatchList) R.drawable.remove_icon else R.drawable.add_icon
    val currentTextButton = if (isInWatchList) "Remove from watch list" else "Add in watch list"
    if(anime == null){
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(8.dp))
                Text("Memuat data atau ID tidak ditemukan...") // Beri info ke user
            }
        }
    } else{
        Box(modifier = Modifier.fillMaxSize()){
            BottomSheetScaffold(
                scaffoldState = scaffoldState,
                sheetPeekHeight = 400.dp,
                sheetContainerColor = androidx.compose.ui.graphics.Color(0xFFE8E1C6),
                sheetContent = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 33.dp)
                            .padding(bottom = 80.dp)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Column(
                            modifier = Modifier .fillMaxSize(),
                            horizontalAlignment = Alignment.Start
                        ){
                            Text(
                                text = anime!!.title,
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 36.sp
                            )
                            Spacer(modifier = Modifier.height(18.dp))
                            Row(
                                horizontalArrangement = Arrangement.Start,
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                Icon(
                                    painter = painterResource(R.drawable.icontv),
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "${anime!!.episodes} Episodes",
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    painter = painterResource(R.drawable.dot),
                                    contentDescription = null,
                                    modifier = Modifier.size(7.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    painter = painterResource(R.drawable.iconstatus),
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(18.dp))
                            Row(
                                horizontalArrangement = Arrangement.Start,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.star),
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "${anime!!.score}",
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    painter = painterResource(R.drawable.dot),
                                    contentDescription = null,
                                    modifier = Modifier.size(7.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "#${anime!!.rank}",
                                    fontSize = 14.sp
                                )
                            }
                            Spacer(modifier = Modifier.height(25.dp))
                            Text(
                                text = "Synopsis",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier= Modifier.height(15.dp))
                            Text(
                                text = anime!!.synopsis ?: "No synopsis available",
                                fontSize = 14.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(30.dp))


                        Box(
                            modifier = Modifier
                                .height(50.dp)
                                .width(260.dp)
                                .align(Alignment.CenterHorizontally)
                                .clip(RoundedCornerShape(18.dp))
                                .background(color = currentButtonColor)
                                .clickable {
                                    viewModel.toggleAddWatchList(anime!!, isInWatchList)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    painter = painterResource(currentButtonIcon),
                                    contentDescription = null,
                                    modifier = Modifier.size(24.dp),
                                    tint = Color.Unspecified
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = currentTextButton,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }


                }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                ){
                    AsyncImage(
                        model = anime!!.imageUrl,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()

                    )

                }

            }
            IconButton(
                onClick = {navController.popBackStack()},
                modifier = Modifier
                    .padding(top = 48.dp, start = 16.dp)
                    .align(Alignment.TopStart)
                    .zIndex(10f)
            ) {
                Icon(
                    painter = painterResource(R.drawable.backicon),
                    contentDescription = "back",
                    modifier = Modifier.size(45.dp),
                    tint = androidx.compose.ui.graphics.Color.Unspecified
                )
            }
        }

    }
}