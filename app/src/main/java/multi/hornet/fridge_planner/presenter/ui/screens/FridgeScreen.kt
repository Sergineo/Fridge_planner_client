package multi.hornet.fridge_planner.presenter.ui.screens

import FridgeScreenViewModel
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import coil.compose.AsyncImage
import com.your.app.R
import multi.hornet.fridge_planner.domain.Product
import multi.hornet.fridge_planner.presenter.ui.animations.animateScroll
import multi.hornet.fridge_planner.presenter.ui.config.LocalResponsiveConfig
import multi.hornet.fridge_planner.presenter.ui.themes.colors.source.ColorSystem
import multi.hornet.fridge_planner.presenter.ui.themes.colors.source.fonts

@Composable
fun FridgeScreen(
    fridgeScreenVM: FridgeScreenViewModel,
    listCategories: List<String>,
    listProducts: List<Product>,
    navigateOnMainScreen: () -> Unit,
    fridgeName: String,
){
    val selectedIndex = fridgeScreenVM.selectedIndex.collectAsState().value
    val colors = ColorSystem.current
    val config = LocalResponsiveConfig.current

    if(listProducts.isEmpty()){
        Log.e("Products", "Продуктов нет!")
    }else{
        Log.e("Products", "Продукты есть!")
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = colors.backgroundReversed)
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(0.88f)
                .background(
                    color = colors.contentColor,
                    shape = RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp)
                )
        ) {
            ConstraintLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(config.screenHeight.times(0.2f))
                    .background(
                        color = colors.buttonColor,
                        shape = RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp)
                    )
            ){
                val row  = createRef()
                val text = createRef()
                val imageButton = createRef()
                val button = createRef()
                Row(
                    modifier = Modifier
                        .height(config.screenHeight.times(0.12f))
                        .width(config.screenWidth.times(0.37f))
                        .constrainAs(ref = row){
                            top.linkTo(parent.top)
                        }
                        .statusBarsPadding()
                        .padding(start = config.screenWidth.times(0.04f)),
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    IconButton(
                        modifier = Modifier
                        .fillMaxHeight()
                        .background(color = colors.contentColor, shape = RoundedCornerShape(30.dp))
                        .width(config.screenWidth.times(0.12f)),
                        onClick = {navigateOnMainScreen()},
                        content = {
                            Image(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        start = config.screenWidth.times(0.025f),
                                        end = config.screenWidth.times(0.025f),
                                        top = config.screenHeight.times(0.025f),
                                        bottom = config.screenHeight.times(0.025f),
                                    ),
                                painter = painterResource(R.drawable.vector),
                                contentDescription = null
                            )
                        }
                    )
                    IconButton(
                        modifier = Modifier
                            .fillMaxHeight()
                            .aspectRatio(1f)
                            .background(color = colors.contentColor, shape = CircleShape),
                        onClick = {},
                        content = {
                            Image(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        start = config.screenWidth.times(0.015f),
                                        end = config.screenWidth.times(0.015f),
                                        top = config.screenHeight.times(0.015f),
                                        bottom = config.screenHeight.times(0.015f),
                                    ),
                                painter = painterResource(R.drawable.fridge),
                                contentDescription = null
                            )
                        }
                    )
                }
                Row(
                    modifier = Modifier
                        .constrainAs(ref = text){
                            start.linkTo(parent.start)
                            bottom.linkTo(parent.bottom)
                        }
                        .width(config.screenWidth.times(0.45f))
                        .padding(
                            start = config.screenWidth.times(0.04f),
                            bottom = config.screenHeight.times(0.03f)
                        )
                        .animateScroll(
                            startActivityPause = 4L,
                            startPause = 1L,
                            endPause = 10L,
                            pixelsPerSecond = 50
                        )
                ) {
                    Text(
                        text = fridgeName,
                        fontFamily = fonts,
                        fontWeight = FontWeight.Medium,
                        fontSize = config.fontSizeScale.times(24f),
                        color = colors.textColor,
                        maxLines = 1
                    )
                }
//                    Image(
//                        painter = painterResource(R.drawable.fridge),
//                        contentDescription = null,
//                        modifier = Modifier
//                            .fillMaxSize()
//                            .padding(
//                                start = config.screenWidth.times(0.07f),
//                                end = config.screenWidth.times(0.07f),
//                                top = config.screenHeight.times(0.07f),
//                                bottom = config.screenHeight.times(0.07f)
//                            )
//                    )
                Button(
                    onClick = {},
                    modifier = Modifier
                        .constrainAs(ref = button){
                            end.linkTo(parent.end)
                            bottom.linkTo(parent.bottom)
                        }
                        .height(config.screenHeight.times(0.1f))
                        .width(config.screenWidth.times(0.53f))
                        .padding(bottom = 14.dp, end = 14.dp)
                        .background(brush = colors.buttonGradientColor, shape = CircleShape),
                    colors = ButtonColors(
                        containerColor = Color.Unspecified,
                        contentColor = Color.Unspecified,
                        disabledContainerColor = Color.Unspecified,
                        disabledContentColor = Color.Unspecified
                    ),
                    contentPadding = PaddingValues(
                        start = config.screenWidth.times(0.05f),
                        top = config.screenHeight.times(0.02f),
                        end = config.screenWidth.times(0.025f),
                        bottom = config.screenHeight.times(0.025f)
                    ),
                    content = {
                        Text(
                            modifier = Modifier
                                .weight(0.7f),
                            text = "открыть",
                            fontSize = config.fontSizeScale.times(24f),
                            fontFamily = fonts,
                            fontWeight = FontWeight.Medium,
                            color = colors.contentColor
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .aspectRatio(1f)
                                .offset(0.dp, 2.dp)
                                .weight(0.3f)
                                .background(
                                    color = colors.contentColor,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ){
                            Text(
                                text = "3",
                                fontSize = config.fontSizeScale.times(20f),
                                fontFamily = fonts,
                                fontWeight = FontWeight.Medium,
                                color = colors.textColor
                            )
                        }
                    },
                    shape = CircleShape,
                )
                IconButton(
                    modifier = Modifier
                        .constrainAs(imageButton){
                            top.linkTo(parent.top)
                            end.linkTo(parent.end)
                        }
                        .fillMaxHeight(0.4f)
                        .aspectRatio(1f)
                        .statusBarsPadding()
                        .offset(
                            config.screenWidth.times(-0.05f),
                            config.screenHeight.times(0.01f),

                        ),
//                        .padding(
//                            top = config.screenHeight.times(0.02f),
//                            end = config.screenWidth.times(0.1f)
//                        ),
                    shape = RectangleShape,
                    onClick = {},
                    content = {
                        Icon(
                            modifier = Modifier
                                .fillMaxSize(),
                            painter = painterResource(R.drawable.settings),
                            contentDescription = null,
                            tint = colors.textColor
                        )
                    }
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.165f)
                    .padding(start = 12.dp, end = 20.dp, top = 16.dp, bottom = 14.dp)
                    .clip(CircleShape)
                    .horizontalScroll(rememberScrollState())
            ){
                listCategories.forEachIndexed { index, category ->
                    val isSelected = index == selectedIndex
                    val textColor = if(isSelected) colors.contentColor else colors.textColor
                    val background: Modifier = remember(isSelected){
                        if(isSelected) {
                            Modifier.background(brush = colors.buttonGradientColor, shape = CircleShape)
                        }else{
                            Modifier.background(color = colors.buttonColor, shape = CircleShape)
                        }
                    }
                    Button(
                        modifier = Modifier
                            .wrapContentWidth()
                            .fillMaxHeight()
                            .padding(
                                start = config.screenWidth.times(0.02f),
                                top = config.screenHeight.times(0.01f),
                                end = config.screenWidth.times(0.02f),
                                bottom = config.screenHeight.times(0.01f),
                            )
                            .then(background),
                        onClick = { fridgeScreenVM.setSelectedIndex(index) },
                        shape = CircleShape,
                        border = null,
                        colors = ButtonColors(
                            containerColor = Color.Transparent,
                            contentColor = Color.Transparent,
                            disabledContainerColor = Color.Unspecified,
                            disabledContentColor = Color.Unspecified
                        ),
                        content = {
                            Text(
                                modifier = Modifier.align(Alignment.CenterVertically),
                                minLines = 1,
                                maxLines = 1,
                                text = category,
                                textAlign = TextAlign.Center,
                                fontWeight = FontWeight.Medium,
                                fontSize = config.fontSizeScale.times(20f),
                                fontFamily = fonts,
                                color = textColor
                            )
                        }
                    )
                }
            }
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.05f)
                    .padding(start = 20.dp, end = 12.dp),
                text = "Каталог продуктов",
                textAlign = TextAlign.Left,
                fontFamily = fonts,
                fontWeight = FontWeight.Medium,
                fontSize = config.fontSizeScale.times(18f)
            )
            LazyVerticalGrid(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.8f)
                    .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
                    .padding(start = 14.dp, end = 14.dp),
                columns = GridCells.Fixed(2)
            ) {
                items(listProducts.size){index ->
                    val product = listProducts[index]
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(config.screenHeight.times(0.285f))
                            .padding(start = 6.dp, end = 6.dp, top = 6.dp, bottom = 6.dp)
                            .background(color = colors.buttonColor, shape = RoundedCornerShape(30.dp))
                    ){
//                        Image(
//                            modifier = Modifier
//                                .weight(0.6f)
//                                .fillMaxWidth(),
//                            painter = painterResource(R.drawable.test_apple),
//                            contentDescription = null
//                        )
                        AsyncImage(
                            model = product.productImageLink,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxSize()
                .weight(0.12f)
                .navigationBarsPadding(),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(start = 22.dp, end = 14.dp, top = 14.dp, bottom = 10.dp)
                    .weight(1f)
                    .height(config.screenWidth.times(0.3f))
                    .background(color = colors.buttonColor, shape = CircleShape)
            ) {

            }
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(start = 22.dp, end = 14.dp, top = 14.dp, bottom = 10.dp)
                    .weight(1f)
                    .height(config.screenWidth.times(0.3f))
                    .background(color = colors.buttonColor, shape = CircleShape)
            ) {

            }
        }
    }
}