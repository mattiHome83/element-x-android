/*
 * Copyright (c) 2026 Element Creations Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.features.enterprise.impl

import androidx.compose.ui.graphics.Color
import io.element.android.compound.colors.SemanticColorsLightDark
import io.element.android.compound.tokens.generated.compoundColorsDark
import io.element.android.compound.tokens.generated.compoundColorsLight
import io.element.android.libraries.matrix.api.accountprovider.AccountProvider

/**
 * Configuration of this custom build: the only homeserver the app can connect to, and the brand colours.
 */
object CustomBuildConfig {
    /**
     * The homeserver the app connects to. The user cannot choose another one.
     * The login is done using the OAuth server (MAS) advertised by this homeserver.
     */
    val accountProvider = AccountProvider.Managed(
        serverName = "matrix.messenger.bycs.de",
        baseUrl = "https://matrix.messenger.bycs.de",
        canUseServerName = false,
    )

    object Colors {
        val bavarianBlue = Color(0xFF264D7F)
        val midnightBlue = Color(0xFF00091E)
        val darkBlue = Color(0xFF1C1D2F)
        val grassGreen = Color(0xFF49887A)
        val orange = Color(0xFFEF7430)
        val sunYellow = Color(0xFFE1BB3C)
    }

    /**
     * Brand colour, used for instance for the notifications.
     */
    val brandColor = Colors.bavarianBlue

    val semanticColors = SemanticColorsLightDark(
        light = compoundColorsLight.copy(
            bgActionPrimaryRest = Colors.bavarianBlue,
            bgActionPrimaryHovered = Color(0xFF1F4069),
            bgActionPrimaryPressed = Colors.darkBlue,
            bgAccentRest = Colors.grassGreen,
            bgAccentHovered = Color(0xFF3F7A6D),
            bgAccentPressed = Color(0xFF356A5E),
            textActionAccent = Color(0xFF3F7A6D),
            iconAccentPrimary = Color(0xFF3F7A6D),
        ),
        dark = compoundColorsDark.copy(
            bgActionPrimaryRest = Color(0xFF8DB0DE),
            bgActionPrimaryHovered = Color(0xFFA5C1E6),
            bgActionPrimaryPressed = Color(0xFF739BD0),
            bgAccentRest = Colors.grassGreen,
            bgAccentHovered = Color(0xFF5A9A8C),
            bgAccentPressed = Color(0xFF6AA99B),
            textActionAccent = Color(0xFF7FBFB1),
            iconAccentPrimary = Color(0xFF7FBFB1),
        ),
    )
}
