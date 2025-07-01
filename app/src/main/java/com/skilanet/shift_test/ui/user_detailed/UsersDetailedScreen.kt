package com.skilanet.shift_test.ui.user_detailed

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.skilanet.shift_test.R
import com.skilanet.shift_test.domain.model.UserFull

@Composable
fun UserDetailedScreen(
    modifier: Modifier = Modifier,
    user: UserFull,
    navHostController: NavHostController,
    viewModel: UserDetailedViewModel
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.phoneIntent.collect {
            processPhone(context, it)
        }
    }
    LaunchedEffect(Unit) {
        viewModel.emailIntent.collect {
            processEmail(context, it)
        }
    }
    LaunchedEffect(Unit) {
        viewModel.addressIntent.collect {
            processGeo(context, it)
        }
    }
    Column(
        modifier = modifier.padding(horizontal = 8.dp, vertical = 16.dp)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = null,
            modifier = Modifier
                .padding(start = 8.dp, bottom = 16.dp)
                .clickable(enabled = true) {
                    navHostController.popBackStack()
                })
        Row {
            val density = LocalDensity.current
            val configuration = LocalWindowInfo.current
            val imageWidth = with(density) {
                (configuration.containerSize.width * 0.4f).toDp()
            }
            SubcomposeAsyncImage(
                model = ImageRequest.Builder(LocalContext.current).data(user.pictureLarge)
                    .crossfade(true).diskCacheKey(user.uuid).memoryCacheKey(user.uuid).build(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = modifier
                    .width(imageWidth)
                    .aspectRatio(3 / 4f)
                    .clip(RoundedCornerShape(8.dp)),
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
                })
            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(
                    text = user.displayedName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    lineHeight = 34.sp
                )
                Text(
                    text = stringResource(R.string.detailed_gender, user.gender),
                    fontSize = 18.sp,
                    lineHeight = 24.sp
                )
                Text(text = buildAnnotatedString {
                    append(user.dateOfBirth)
                    append(" ")
                    append(pluralStringResource(R.plurals.detailed_yo, user.age, user.age))
                }, fontSize = 18.sp, lineHeight = 24.sp)
                Text(
                    text = stringResource(R.string.detailed_nationality, user.nationality),
                    fontSize = 18.sp,
                    lineHeight = 24.sp
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.detailed_address),
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            lineHeight = 34.sp
        )
        Text(
            text = stringResource(R.string.detailed_street, user.streetNumber, user.streetName),
            fontSize = 18.sp,
            lineHeight = 24.sp,
            modifier = Modifier.clickable {
                viewModel.onAddressClicked(
                    "${user.streetNumber} ${user.streetName}, ${user.city}, ${user.state}, ${user.country}"
                )
            }
        )
        Text(
            text = stringResource(R.string.detailed_city, user.city),
            fontSize = 18.sp,
            lineHeight = 24.sp,
            modifier = Modifier.clickable {
                viewModel.onAddressClicked(
                    "${user.city}, ${user.state}, ${user.country}"
                )
            }
        )
        Text(
            text = stringResource(R.string.detailed_state, user.state),
            fontSize = 18.sp,
            lineHeight = 24.sp,
            modifier = Modifier.clickable {
                viewModel.onAddressClicked(
                    "${user.state}, ${user.country}"
                )
            }
        )
        Text(
            text = stringResource(R.string.detailed_country, user.country),
            fontSize = 18.sp,
            lineHeight = 24.sp,
            modifier = Modifier.clickable {
                viewModel.onAddressClicked(
                    user.country
                )
            }
        )
        Text(
            text = stringResource(R.string.detailed_postcode, user.postcode),
            fontSize = 18.sp,
            lineHeight = 24.sp
        )
        Text(
            text = stringResource(
                R.string.detailed_timezone, user.timeZoneOffset, user.timezoneDescription
            ), fontSize = 18.sp, lineHeight = 24.sp
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.detailed_contact),
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            lineHeight = 34.sp
        )
        Text(
            text = stringResource(R.string.detailed_email, user.email),
            fontSize = 18.sp,
            lineHeight = 24.sp,
            modifier = Modifier.clickable() {
                viewModel.onEmailClicked(user.email)
            }
        )
        Text(
            text = stringResource(R.string.detailed_phone, user.phone),
            fontSize = 18.sp,
            lineHeight = 24.sp,
            modifier = Modifier.clickable {
                viewModel.onPhoneClicked(user.phone)
            }
        )
    }
}