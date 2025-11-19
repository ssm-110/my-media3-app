package com.ssm110.mymedia3app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ssm110.mymedia3app.ui.theme.MyMedia3AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyMedia3AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    // 1. 상태 관리: 현재 선택된 탭이 무엇인지 기억하는 변수
    // remember: Composable이 리컴포지션(다시 그려질 때)돼도 값을 유지시켜 줌
    // mutableStateOf: 값이 바뀌면 이 값을 사용하는 UI를 자동으로 다시 그리게 함
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("카테고리 1", "카테고리 2", "카테고리 3", "카테고리 4", "카테고리 5")

    // 2. 전체 레이아웃: 수직으로 컴포넌트 쌓기
    Column(modifier = modifier.fillMaxSize()) {
        // 상단 이미지

        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background), // 예시 이미지
            contentDescription = "Header Image",
            modifier = Modifier
                .width(50.dp)
                .height(50.dp), // 이미지 높이 지정
            contentScale = ContentScale.Crop // 이미지가 뷰를 꽉 채우도록
        )

        // 탭 레이아웃
        TabRow(selectedTabIndex = selectedTabIndex) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index }, // 탭 클릭 시 상태 변경
                    text = { Text(text = title) }
                )
            }
        }

        // 탭에 따라 내용이 바뀌는 리스트
        // selectedTabIndex가 바뀔 때마다 이 부분은 자동으로 다시 그려집니다.
        when (selectedTabIndex) {
            0 -> ItemList(items = (1..20).map { "카테고리 1의 아이템 $it" })
            1 -> ItemList(items = (1..10).map { "카테고리 2의 아이템 $it" })
            2 -> ItemList(items = (1..30).map { "카테고리 3의 아이템 $it" })
            3 -> ItemList(items = (1..15).map { "카테고리 4의 아이템 $it" })
            4 -> ItemList(items = emptyList()) // 비어있는 리스트 예시
        }
    }
}

// RecyclerView 역할을 하는 Composable
@Composable
fun ItemList(items: List<String>) {
    if (items.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("표시할 아이템이 없습니다.")
        }
        return
    }

    // RecyclerView -> LazyColumn
    LazyColumn {
        items(items) { item ->
            Text(
                text = item,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
            HorizontalDivider() // 구분선 (material3의 Divider 이름이 변경됨)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyMedia3AppTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            MainScreen(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}