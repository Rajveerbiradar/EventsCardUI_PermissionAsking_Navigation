package com.boltic.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.boltic.myapplication.ui.theme.cardTypography

@Composable
fun MultipleCardArranger(){
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),

        // 2. THE GUTTER (Figma: 20dp space between items)
        horizontalArrangement = Arrangement.spacedBy(20.dp),

        // 3. THE VERTICAL GUTTER (Space between rows)
        verticalArrangement = Arrangement.spacedBy(20.dp),

        // 4. THE MARGIN (Figma: 16dp space on outside edges)
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 24.dp)
    ){
        item{
            UI_Card("Ethical Hacking", "Beginner", R.drawable.glitch_monster, "09:00", "10:30")
        }
        item{
            UI_Card("Outside Camping", "Beginner", R.drawable.tent, "14:00", "15:00")
        }
        item{
            UI_Card("Money Management", "Beginner", R.drawable.dollar_bundle, "18:30", "20:30")
        }
        item{
            UI_Card("Music Design", "Beginner", R.drawable.headphone_icon, "19:00", "20:30")
        }
    }
}

@Composable
fun UI_Card(
    title : String, subTitle : String, icon : Int, startTiming : String, endTiming : String
){
    Surface(
        color = Color.White,
        shape = RoundedCornerShape(24.dp), // The Card's Corner Radius
        modifier = Modifier.aspectRatio(0.85f)
//        shadowElevation = 2.dp // Optional: Adds shadow to help you see it
    ){
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),

        ) {
            Box(modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Color(0xFFF1F1F1)),
                contentAlignment = Alignment.Center
                ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth(0.6f),
                    tint = Color.Unspecified

                )
            }

            Column(
                modifier = Modifier
                    .weight(1f) // Grow to fill the gap
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.SpaceBetween // Pin content to edges
            ){
                Column(
                    modifier = Modifier.padding(6.dp,0.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ){
                    Text("$title", style = cardTypography.current.cardTitle)
                    Text("$subTitle", style = cardTypography.current.cardSubTitle)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(percent = 50))
                        .background(Color(0xFFF1F1F1))
                        .padding(12.dp,6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Text("$startTiming - $endTiming", style = cardTypography.current.cardSubTitle)
                    Text("Next", style = cardTypography.current.cardSubTitle)
                }
            }


        }
    }

}