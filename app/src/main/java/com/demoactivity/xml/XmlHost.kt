package com.demoactivity.xml

import android.content.Intent
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.demoactivity.R
import com.demoactivity.databinding.ActivityXmlShowcaseBinding

@Composable
fun XmlHostDemo() {
    val context = LocalContext.current
    Column {
        AndroidView(
            modifier = Modifier
                .fillMaxWidth()
                .height(460.dp),
            factory = { viewContext ->
                val inflated = LayoutInflater.from(viewContext)
                    .inflate(R.layout.activity_xml_showcase, FrameLayout(viewContext), false)
                val binding = ActivityXmlShowcaseBinding.bind(inflated)
                XmlShowcaseActivity.XmlAnimationBinder.bind(binding)
                inflated
            },
        )
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = {
                context.startActivity(Intent(context, XmlShowcaseActivity::class.java))
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("在独立 Activity 中打开 Java 页面")
        }
    }
}
