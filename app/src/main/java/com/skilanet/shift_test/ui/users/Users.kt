package com.skilanet.shift_test.ui.users

import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.skilanet.shift_test.R
import com.skilanet.shift_test.domain.model.UserFull
import com.skilanet.shift_test.ui.users.model.UsersUiState

@Composable
fun UsersScreen(modifier: Modifier = Modifier, viewModel: UsersViewModel) {
    val uiState by viewModel.uiState.collectAsState(initial = UsersUiState.Loading)
    val isRefreshing by viewModel.isRefreshing.collectAsState()
    val isNeedToShowToast by viewModel.isNeedToShowToast.collectAsState()
    Box(modifier = modifier.fillMaxSize()) {
        when (uiState) {
            is UsersUiState.Success -> {
                Users(
                    users = (uiState as UsersUiState.Success).data,
                    onItemClick = viewModel::onUserClicked,
                    isRefreshing = isRefreshing,
                    onRefresh = viewModel::refresh,
                    isNeedToShowToast = isNeedToShowToast
                )
            }

            is UsersUiState.Loading -> {
                Loading(modifier = Modifier)
            }

            is UsersUiState.EmptyDB -> {
                ShowErrorScreen(
                    modifier = Modifier,
                    onButtonClick = viewModel::retryLoadUsers,
                    R.string.all_users_db_empty
                )
            }

            is UsersUiState.EmptyNetworkResponse -> {
                ShowErrorScreen(
                    modifier = Modifier,
                    onButtonClick = viewModel::retryLoadUsers,
                    R.string.all_users_users_not_found
                )
            }

            is UsersUiState.NetworkError -> {
                ShowErrorScreen(
                    modifier = Modifier,
                    onButtonClick = viewModel::retryLoadUsers,
                    R.string.all_users_network_error,
                    R.drawable.network_error
                )
            }

            is UsersUiState.ServerError -> {
                ShowErrorScreen(
                    modifier = Modifier,
                    onButtonClick = viewModel::retryLoadUsers,
                    R.string.all_users_server_error,
                    R.drawable.server_off
                )
            }
        }
    }
}

@Composable
private fun ShowErrorScreen(
    modifier: Modifier = Modifier, onButtonClick: () -> Unit, @StringRes textRes: Int,
    @DrawableRes drawableRes: Int? = null
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val configuration = LocalWindowInfo.current
            val density = LocalDensity.current
            val width = with(density) {
                (configuration.containerSize.width / 3).toDp()
            }
            if (drawableRes != null) {
                Icon(
                    painter = painterResource(drawableRes),
                    contentDescription = null,
                    modifier
                        .width(width)
                        .aspectRatio(1f)
                )
                Spacer(Modifier.height(16.dp))
            }
            Text(
                text = stringResource(textRes), textAlign = TextAlign.Center,
                fontSize = 24.sp,
                lineHeight = 34.sp
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = onButtonClick,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF006879)
                ),
                modifier = Modifier.widthIn(min = width)
            ) {
                Text(text = stringResource(R.string.all_users_button), color = Color.White)
            }
        }
    }
}

@Composable
private fun Loading(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = Color(0xFFdde1ff))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Users(
    modifier: Modifier = Modifier,
    users: List<UserFull>,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    onItemClick: (UserFull) -> Unit,
    isNeedToShowToast: Boolean
) {
    val context = LocalContext.current
    if (isNeedToShowToast)
        Toast.makeText(context, R.string.all_users_pull_to_refresh, Toast.LENGTH_SHORT)
            .show()
    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        modifier = modifier,
    ) {
        LazyColumn(modifier = Modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            itemsIndexed(items = users, key = { _, user -> user.uuid }) { index, user ->
                UsersListItem(
                    user = user,
                    onItemClick = onItemClick,
                    isNeedToShowSpacer = index != users.lastIndex
                )
            }
        }
    }
}

@Composable
private fun UsersListItem(
    modifier: Modifier = Modifier,
    user: UserFull,
    onItemClick: (UserFull) -> Unit,
    isNeedToShowSpacer: Boolean = false
) {
    Column {
        Row(
            modifier = modifier
                .clickable(enabled = true, onClick = {
                    onItemClick(user)
                })
                .padding(4.dp), verticalAlignment = Alignment.CenterVertically
        ) {
            SubcomposeAsyncImage(
                modifier = Modifier
                    .padding(start = 8.dp)
                    .size(48.dp)
                    .clip(CircleShape),
                model = ImageRequest.Builder(LocalContext.current)
                    .data(user.pictureThumbnail)
                    .crossfade(true)
                    .diskCacheKey(user.uuid)
                    .memoryCacheKey(user.uuid)
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                loading = {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp,
                        color = Color(0xFFdde1ff)
                    )
                },
                error = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            )
            Column(
                modifier = Modifier
                    .padding(start = 8.dp)
                    .weight(1f)
            ) {
                Text(
                    text = user.displayedName,
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = stringResource(
                        R.string.detailed_street,
                        user.streetNumber,
                        user.streetName
                    ),
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = buildAnnotatedString {
                        append(user.phone)
                    },
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier
                    .padding(end = 8.dp)
                    .size(24.dp)
            )
        }
        if (isNeedToShowSpacer) {
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .height(1.dp)
                    .background(color = Color(0xFFbfc8cb))
            )
        }
    }
}

@Preview(showBackground = true, device = Devices.PIXEL_7)
@Composable
private fun UsersListItemPreview() {
    UsersListItem(
        modifier = Modifier,
        user = UserFull(
            gender = "female",
            namePrefix = "Ms",
            firstName = "Sarah",
            lastName = "Johnkgffgfgпрпрпрпрfgffkfson",
            streetNumber = 1234,
            streetName = "Main Stfjfjjfjаоаоаооаоааfjjfreet",
            city = "New York",
            state = "New York",
            country = "United States",
            postcode = "10001",
            latitude = 40.7128,
            longitude = -74.0060,
            timeZoneOffset = "-5:00",
            timezoneDescription = "Eastern Standard Time",
            dateOfBirth = "1990-05-15T10:30:00.000Z",
            age = 34,
            email = "sarah.johnson@example.com",
            phone = "(555) 123-4567",
            pictureLarge = "https://randomuser.me/api/portraits/women/65.jpg",
            pictureThumbnail = "https://randomuser.me/api/portraits/thumb/women/65.jpg",
            uuid = "550e8400-e29b-41d4-a716-446655440000",
            nationality = "US"
        ), onItemClick = {})
}