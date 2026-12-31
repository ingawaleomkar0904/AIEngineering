package com.ai.aichatapplication.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.NavigateNext
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ai.aichatapplication.ui.theme.ChatCardBorder
import com.ai.aichatapplication.ui.theme.ChatPurpleLight
import com.ai.aichatapplication.ui.theme.ChatTextPrimary
import com.ai.aichatapplication.ui.theme.ChatTextSecondary

/**
 * Main hero content component for Support screen matching Screenshot 1.
 *
 * @param onContactLiveChatClick Callback executed when user clicks "Contact Live Chat".
 * @param modifier Modifier for root container.
 */
@Composable
fun SupportContentBlock(
    onContactLiveChatClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        // Main Title
        Text(
            text = "How can we\nhelp you?",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = ChatTextPrimary,
            textAlign = TextAlign.Center,
            lineHeight = 34.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Subtitle Description
        Text(
            text = "We are available 24/7 to help clarify any confusion you have on our product and ensure that you have a seamless experience throughout the process",
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = ChatTextSecondary,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Email Icon Box
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(ChatPurpleLight),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Email,
                contentDescription = "Email Support",
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Send us an email;",
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = ChatTextSecondary
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Info@customerchatbot.io",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = ChatTextPrimary
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Contact Live Chat Button Card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .clickable(onClick = onContactLiveChatClick),
            shape = RoundedCornerShape(28.dp),
            color = Color.White,
            border = BorderStroke(1.dp, ChatCardBorder),
            shadowElevation = 0.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Email,
                    contentDescription = null,
                    tint = ChatTextPrimary,
                    modifier = Modifier.size(20.dp)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = "Contact Live Chat",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = ChatTextPrimary,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.NavigateNext,
                    contentDescription = "Navigate to Live Chat",
                    tint = ChatTextPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}
