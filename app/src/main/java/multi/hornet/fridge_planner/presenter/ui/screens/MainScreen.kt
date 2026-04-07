package multi.hornet.fridge_planner.presenter.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import multi.hornet.fridge_planner.presenter.ui.themes.colors.source.ColorSystem
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.your.app.R
import multi.hornet.fridge_planner.domain.Fridge
import multi.hornet.fridge_planner.presenter.ui.animations.animateScroll
import multi.hornet.fridge_planner.presenter.ui.config.LocalResponsiveConfig
import multi.hornet.fridge_planner.presenter.ui.themes.colors.source.fonts

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun MainScreen(
    navigateToFridge: (fridgeName: String) -> Unit,
    fridges: List<Fridge>
){
    val colors = ColorSystem.current
    val config = LocalResponsiveConfig.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = colors.background)
            .statusBarsPadding()
    ){
        Row(
            modifier = Modifier
                .fillMaxSize()
                .weight(0.1f)
                .padding(
                    start = config.screenWidth.times(0.1f),
                    end = config.screenWidth.times(0.1f)
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = stringResource(R.string.app_name),
                fontFamily = fonts,
                textAlign = TextAlign.Left,
                letterSpacing = 0.25.sp,
                fontSize = config.fontSizeScale.times(37f),
                fontWeight = FontWeight.Normal,
                color = colors.contentColor
            )
            IconButton(
                modifier = Modifier
                    .fillMaxHeight(0.55f)
                    .aspectRatio(1f),
                shape = RectangleShape,
                onClick = {},
                content = {
                    Icon(
                        modifier = Modifier
                            .fillMaxSize(),
                        painter = painterResource(R.drawable.settings),
                        contentDescription = null,
                        tint = colors.contentColor
                    )
                }
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
                .weight(1f)
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp)
                )
                .navigationBarsPadding()
        ){
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.15f),
            ) {
                Text(
                    modifier = Modifier
                        .weight(0.7f)
                        .align(Alignment.CenterVertically)
                        .padding(start = config.screenWidth.times(0.08f)),
                    text = "Все холодильники",
                    fontSize = config.fontSizeScale.times(22f),
                    fontFamily = fonts,
                    textAlign = TextAlign.Left,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textColor,
                )
                IconButton(modifier = Modifier
                    .fillMaxSize()
                    .weight(0.3f)
                    .align(Alignment.CenterVertically)
                    .padding(
                        start = config.screenWidth.times(0.095f),
                        end = config.screenWidth.times(0.075f),
                        top = config.screenHeight.times(0.02f),
                        bottom = config.screenHeight.times(0.015f)
                    )
                    .border(width = 1.dp, color = colors.buttonColor, shape = CircleShape),
                    colors = IconButtonColors(
                        containerColor = Color.Unspecified,
                        contentColor = Color.Unspecified,
                        disabledContainerColor = Color.Unspecified,
                        disabledContentColor = Color.Unspecified
                    ),
                    onClick = {}
                ){
                    Icon(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(
                                start = config.screenWidth.times(0.015f),
                                end = config.screenWidth.times(0.015f),
                                top = config.screenHeight.times(0.015f),
                                bottom = config.screenHeight.times(0.015f),
                            ),
                        painter = painterResource(R.drawable.search),
                        contentDescription = null,
                        tint = colors.textColor
                    )
                }
            }
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                userScrollEnabled = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(start = 12.dp, end = 12.dp, top = 0.dp, bottom = 12.dp)
                    .clip(RoundedCornerShape(30.dp)),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                items(fridges) { fridge ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(config.screenHeight.times(0.3f))
                            .padding(6.dp),
                        colors = CardColors(
                            contentColor = Color.Black,
                            containerColor = colors.buttonColor,
                            disabledContentColor = colors.buttonColor,
                            disabledContainerColor = colors.buttonColor
                        ),
                        content = {
                            Image(
                                painter = painterResource(R.drawable.fridge),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(0.9f)
                                    .padding(14.dp)
                                    .offset(
                                        0.dp,
                                        config.screenHeight.times(-0.02f)
                                    ),
                                contentScale = ContentScale.Fit,
                                contentDescription = null
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
//                                    .offset(config.screenWidth.times(0.1f), 0.dp)
                                    .weight(0.1f)
                                    .offset(
                                        0.dp,
                                        config.screenHeight.times(-0.04f)
                                    )
                                    .padding(start = 12.dp, end = 12.dp)
                                    .animateScroll(
                                        startActivityPause = 4L,
                                        startPause = 1L,
                                        endPause = 10L,
                                        pixelsPerSecond = 50
                                    ),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    text = fridge.name,
                                    fontSize = config.fontSizeScale.times(14f),
                                    textAlign = TextAlign.Left,
                                    fontFamily = fonts,
                                    fontWeight = FontWeight.SemiBold,
                                    color = colors.textColor,
                                    maxLines = 1
                                )
                            }
                        },
                        shape = RoundedCornerShape(30.dp),
                        onClick = { navigateToFridge(fridge.name) }
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.08f)
                    .padding(start = 20.dp, end = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                IconButton(
                    modifier = Modifier
                        .fillMaxHeight()
                        .aspectRatio(1f)
                        .background(color = colors.buttonColor, shape = CircleShape),
                    onClick = {},
                    content = {
                        Icon(
                            modifier = Modifier.rotate(45f).aspectRatio(1f),
                            painter = painterResource(R.drawable.cross_symbol),
                            contentDescription = null,
                            tint = colors.textColor
                        )
                    }
                )
                IconButton(
                    modifier = Modifier
                        .fillMaxHeight()
                        .aspectRatio(1f)
                        .background(brush = colors.buttonGradientColor, shape = CircleShape),
                    onClick = {},
                    content = {
                        Icon(
                            modifier = Modifier.aspectRatio(1f),
                            painter = painterResource(R.drawable.cross_symbol),
                            contentDescription = null,
                            tint = colors.buttonColor
                        )
                    }
                )
            }
        }
    }
}
