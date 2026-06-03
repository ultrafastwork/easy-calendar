package one.verysecure.easycalendar.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.LocalSize
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.layout.wrapContentSize
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import one.verysecure.easycalendar.util.DateTimeUtil
import java.time.LocalDateTime

class CalendarWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme {
                CalendarWidgetContent()
            }
        }
    }

    @Composable
    private fun CalendarWidgetContent() {
        val size = LocalSize.current
        val dateTime = LocalDateTime.now()
        val dayName = DateTimeUtil.getDayName(dateTime)
        val dayNumber = DateTimeUtil.getDayNumber(dateTime)
        val monthName = DateTimeUtil.getMonthName(dateTime)
        val year = DateTimeUtil.getYear(dateTime)
        val time = DateTimeUtil.getTime(dateTime)

        val isSmall = size.width < 200.dp
        val isWide = size.width >= 300.dp

        Box(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(GlanceTheme.colors.widgetBackground)
                .cornerRadius(24.dp)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            contentAlignment = Alignment.TopStart
        ) {
            if (isSmall) {
                SmallLayout(
                    dayName = dayName,
                    dayNumber = dayNumber,
                    monthName = monthName,
                    year = year
                )
            } else {
                DefaultLayout(
                    dayName = dayName,
                    dayNumber = dayNumber,
                    monthName = monthName,
                    year = year,
                    time = time,
                    isWide = isWide
                )
            }
        }
    }

    @Composable
    private fun SmallLayout(
        dayName: String,
        dayNumber: String,
        monthName: String,
        year: String
    ) {
        Column(
            modifier = GlanceModifier.fillMaxSize(),
            horizontalAlignment = Alignment.Horizontal.Start,
            verticalAlignment = Alignment.Vertical.CenterVertically
        ) {
            Text(
                text = dayName.take(3).uppercase(),
                style = TextStyle(
                    color = GlanceTheme.colors.primary,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(modifier = GlanceModifier.height(4.dp))
            Row(verticalAlignment = Alignment.Vertical.CenterVertically) {
                Box(
                    modifier = GlanceModifier
                        .size(52.dp)
                        .background(GlanceTheme.colors.primary)
                        .cornerRadius(14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = dayNumber,
                        style = TextStyle(
                            color = GlanceTheme.colors.onPrimary,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
                Spacer(modifier = GlanceModifier.width(10.dp))
                Column(horizontalAlignment = Alignment.Horizontal.Start) {
                    Text(
                        text = monthName.uppercase(),
                        style = TextStyle(
                            color = GlanceTheme.colors.onSurface,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        text = year,
                        style = TextStyle(
                            color = GlanceTheme.colors.onSurfaceVariant,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal
                        )
                    )
                }
            }
        }
    }

    @Composable
    private fun DefaultLayout(
        dayName: String,
        dayNumber: String,
        monthName: String,
        year: String,
        time: String,
        isWide: Boolean
    ) {
        val numberSize = if (isWide) 80.dp else 68.dp
        val numberFontSize = if (isWide) 48.sp else 40.sp
        val numberCorner = if (isWide) 20.dp else 18.dp

        Column(
            modifier = GlanceModifier.fillMaxSize(),
            horizontalAlignment = Alignment.Horizontal.Start,
            verticalAlignment = Alignment.Vertical.Top
        ) {
            Text(
                text = dayName.uppercase(),
                style = TextStyle(
                    color = GlanceTheme.colors.primary,
                    fontSize = if (isWide) 11.sp else 10.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = GlanceModifier.height(10.dp))

            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.Vertical.CenterVertically
            ) {
                Box(
                    modifier = GlanceModifier
                        .size(numberSize)
                        .background(GlanceTheme.colors.primary)
                        .cornerRadius(numberCorner),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = dayNumber,
                        style = TextStyle(
                            color = GlanceTheme.colors.onPrimary,
                            fontSize = numberFontSize,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                Spacer(modifier = GlanceModifier.width(14.dp))

                Column(
                    modifier = GlanceModifier.defaultWeight(),
                    horizontalAlignment = Alignment.Horizontal.Start,
                    verticalAlignment = Alignment.Vertical.CenterVertically
                ) {
                    Text(
                        text = monthName.uppercase(),
                        style = TextStyle(
                            color = GlanceTheme.colors.onSurface,
                            fontSize = if (isWide) 20.sp else 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Box(
                        modifier = GlanceModifier
                            .width(32.dp)
                            .height(2.dp)
                            .background(GlanceTheme.colors.primary)
                            .cornerRadius(1.dp)
                    ) {}
                    Spacer(modifier = GlanceModifier.height(4.dp))
                    Text(
                        text = year,
                        style = TextStyle(
                            color = GlanceTheme.colors.onSurfaceVariant,
                            fontSize = if (isWide) 15.sp else 13.sp,
                            fontWeight = FontWeight.Normal
                        )
                    )
                }

                if (isWide) {
                    Column(
                        modifier = GlanceModifier.wrapContentSize(),
                        horizontalAlignment = Alignment.Horizontal.End,
                        verticalAlignment = Alignment.Vertical.CenterVertically
                    ) {
                        Text(
                            text = time,
                            style = TextStyle(
                                color = GlanceTheme.colors.onSurface,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = "NOW",
                            style = TextStyle(
                                color = GlanceTheme.colors.primary,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = GlanceModifier.defaultWeight())

            Row(
                modifier = GlanceModifier
                    .fillMaxWidth()
                    .background(GlanceTheme.colors.secondaryContainer)
                    .cornerRadius(12.dp)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.Vertical.CenterVertically
            ) {
                Box(
                    modifier = GlanceModifier
                        .size(6.dp)
                        .background(GlanceTheme.colors.primary)
                        .cornerRadius(3.dp)
                ) {}
                Spacer(modifier = GlanceModifier.width(8.dp))
                Text(
                    text = time,
                    style = TextStyle(
                        color = GlanceTheme.colors.onSecondaryContainer,
                        fontSize = if (isWide) 14.sp else 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                )
                Spacer(modifier = GlanceModifier.defaultWeight())
                Text(
                    text = "${dayName.take(3)}, $monthName $year",
                    style = TextStyle(
                        color = GlanceTheme.colors.onSecondaryContainer,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Normal
                    )
                )
            }
        }
    }
}
