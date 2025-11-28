package com.example.fragmentapp

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toolbar: MaterialToolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. 뷰 초기화
        toolbar = findViewById(R.id.toolbar)
        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.navigation_view)

        // 2. 툴바 설정 (햄버거 메뉴가 나타날 위치)
        setSupportActionBar(toolbar)

        // 3. 드로워 토글 설정 (햄버거 아이콘 생성 및 열기/닫기 연동) [과제요건: 햄버거 메뉴]
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // 4. 메뉴 아이템 클릭 리스너 [과제요건: 메뉴 클릭 시 Fragment 전환]
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    replaceFragment(HomeFragment()) // 홈 프래그먼트
                    toolbar.title = "취업 대시보드"
                }
                R.id.nav_jobs -> {
                    replaceFragment(JobDashboardFragment()) // 탭이 있는 공고 관리 프래그먼트
                    toolbar.title = "채용 공고 관리"
                }
                R.id.nav_specs -> {
                    replaceFragment(ProfileFragment()) // 스펙 관리 (기존 프로필 재사용)
                    toolbar.title = "내 스펙 관리"
                }
                R.id.nav_settings -> {
                    replaceFragment(SettingsFragment()) // 설정 프래그먼트
                    toolbar.title = "설정"
                }
            }
            // 메뉴 클릭 후 드로워 닫기
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // 5. 뒤로가기 버튼 처리 [과제요건: 뒤로가기로 드로워 닫기]
        // (최신 안드로이드 방식인 OnBackPressedCallback 사용)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    // 드로워가 닫혀있으면 기본 뒤로가기 (앱 종료 등)
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })

        // 6. 앱 실행 시 초기 화면 설정
        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
            navigationView.setCheckedItem(R.id.nav_home)
            toolbar.title = "취업 대시보드"
        }
    }

    // Fragment 교체 함수
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}