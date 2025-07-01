package com.skilanet.shift_test.ui.navigation

import android.net.Uri
import androidx.navigation.NavType
import androidx.savedstate.SavedState
import com.skilanet.shift_test.domain.model.UserFull
import kotlinx.serialization.json.Json

object CustomNavTypes {
    val UserFullNavType = object : NavType<UserFull>(false) {
        override fun put(
            bundle: SavedState,
            key: String,
            value: UserFull
        ) {
            bundle.putString(key, Json.encodeToString(UserFull.serializer(), value))
        }

        override fun serializeAsValue(value: UserFull): String {
            return Uri.encode(Json.encodeToString(UserFull.serializer(), value))
        }

        override fun get(
            bundle: SavedState,
            key: String
        ): UserFull? {
            return Json.decodeFromString<UserFull>(bundle.getString(key) ?: return null)
        }

        override fun parseValue(value: String): UserFull {
            return Json.decodeFromString(Uri.decode(value))
        }
    }
}