package com.yeditepe.acm31sec2project.week6.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Placeholder resources for images, replace with actual resources or Coil/Glide for network images
// In a real app, you would use a resource ID like R.drawable.music_festival_image
// Since I can't access your R.drawable, I'll use a placeholder structure.
data class Event(
    val title: String,
    val location: String,
    val dateTime: String,
    val imagePlaceholder: Int // Placeholder for image resource ID or URL
)

// Dummy data to match the UI image
val upcomingEvents = listOf(
    Event(
        title = "Summer Music Festival",
        location = "Central Park, New York",
        dateTime = "Fri, Jul 12 · 7:00 PM",
        imagePlaceholder = 0 // Represents the music festival image
    ),
    Event(
        title = "Art Exhibition Opening",
        location = "Gallery District, Chicago",
        dateTime = "Sat, Jul 13 · 8:00 PM",
        imagePlaceholder = 1 // Represents the art exhibition image
    ),
    Event(
        title = "Food Truck Rally",
        location = "Downtown Square, Los Angeles",
        dateTime = "Sun, Jul 14 · 2:00 PM",
        imagePlaceholder = 2 // Represents the food truck image
    )
)

/**
 * Main Composable function that represents the entire screen.
 */
@Composable
fun EventListScreen() {
    // A dark color theme inspired by the image
    val primaryDark = Color(0xFF1E1E1E) // Dark background
    val secondaryDark = Color(0xFF282828) // Slightly lighter for cards/surfaces
    val onSurface = Color.White // Text color

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = primaryDark,
            surface = secondaryDark,
            onSurface = onSurface,
            primary = Color(0xFF8AB4F8) // A light blue accent for icons/buttons
        )
    ) {
        Scaffold(
            topBar = { EventSearchBar(secondaryDark, onSurface) },
            bottomBar = { EventBottomBar() },
            containerColor = primaryDark // Set Scaffold background color
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                item {
                    Text(
                        text = "Upcoming Events",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = onSurface,
                        modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp)
                    )
                }
                items(upcomingEvents) { event ->
                    EventCard(event = event)
                }
            }
        }
    }
}

/**
 * Recreates the search bar at the top of the screen.
 */
@Composable
fun EventSearchBar(backgroundColor: Color, contentColor: Color) {
    Surface(color = backgroundColor) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .background(Color(0xFF333333), shape = MaterialTheme.shapes.extraSmall)
                .height(48.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = "Search",
                tint = contentColor.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Search events",
                color = contentColor.copy(alpha = 0.6f),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

/**
 * Composable for a single event item card.
 */
@Composable
fun EventCard(event: Event) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background) // Transparent/Matching background
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Placeholder for the image. In a real app, this would load an actual image.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp) // Adjust height as needed
                    .background(Color.Gray) // Fallback color
            ) {
                // To visually represent the image from the UI
                // NOTE: This uses an actual image placeholder, you'd replace 'painterResource'
                // with the correct image loading function (e.g., Coil) and image resource/URL.
                // For this example, I will use a simple Box to show where the image goes.
                // Replace the following with a real Image composable:
                // Image(
                //     painter = painterResource(id = event.imagePlaceholder),
                //     contentDescription = event.title,
                //     contentScale = ContentScale.Crop,
                //     modifier = Modifier.fillMaxSize()
                // )
                // Using a text overlay to represent the content without actual image resources
                Text(
                    text = "",
                    color = Color.White,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .background(Color.Black.copy(alpha = 0.5f))
                        .padding(4.dp)
                )
            }

            // Event details
            Column(modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)) {
                Text(
                    text = event.title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = event.location,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
                Text(
                    text = event.dateTime,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
            }
        }
    }
}

/**
 * Recreates the bottom navigation bar.
 */
@Composable
fun EventBottomBar() {
    val bottomItems = listOf(
        BottomNavItem("Home", Icons.Filled.Home, true),
        BottomNavItem("Discover", Icons.Filled.Search, false),
        BottomNavItem("My Events", Icons.Filled.CalendarMonth, false),
        BottomNavItem("Profile", Icons.Filled.Person, false)
    )

    // Using a simple Row as the image's bottom bar doesn't look exactly like M3 NavigationBar
    Surface(
        color = Color(0xFF282828), // Matches the dark background of the bar in the image
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            bottomItems.forEach { item ->
                BottomBarItem(item.title, item.icon, item.isSelected)
            }
        }
    }
}

/**
 * Composable for an individual item in the bottom navigation bar.
 */
@Composable
fun BottomBarItem(title: String, icon: ImageVector, isSelected: Boolean) {
    val color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(horizontal = 8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = color,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            color = color
        )
    }
}

data class BottomNavItem(val title: String, val icon: ImageVector, val isSelected: Boolean)

@Preview(showBackground = true)
@Composable
fun EventListScreenPreview() {
    EventListScreen()
}