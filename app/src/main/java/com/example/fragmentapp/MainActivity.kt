package com.example.fragmentapp
/* MainActivity.kt -> 메인 및 네비게이션 컨테이너
사이드 메뉴를 포함해서 전체적인 구조 관리
ToolBar와 Toogle를 연동하여 네비게이션 제어
Back버튼 클릭시 드러워 닫기
 */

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
        toolbar = findViewById(R.id.toolbar)
        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.navigation_view)

        // 툴바설정
        setSupportActionBar(toolbar)

        //드로워 토글 설정
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    replaceFragment(HomeFragment())         // 홈 프래그먼트
                    toolbar.title = "취업 대시보드"
                }
                R.id.nav_jobs -> {
                    replaceFragment(JobDashboardFragment()) // 탭이 있는 공고 관리 프래그먼트
                    toolbar.title = "채용 공고 관리"
                }
                R.id.nav_specs -> {
                    replaceFragment(ProfileFragment())      // 스펙 관리 (기존 프로필 재사용)
                    toolbar.title = "내 스펙 관리"
                }
                R.id.nav_settings -> {
                    replaceFragment(SettingsFragment())     // 설정 프래그먼트
                    toolbar.title = "설정"
                }
            }

            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // Back 버튼 처리
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })

        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
            navigationView.setCheckedItem(R.id.nav_home)
            toolbar.title = "취업 대시보드"
        }
    }

    // Fragment 화면 교체하는 함수
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}