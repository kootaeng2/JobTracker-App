package com.example.fragmentapp
/* JobDashBoradFragment.kt -> 채용 공고 관리 화면
지원 예정, 진행 중, 최종 결과, 보관함 4개의 탭으로 구성이 된 화면이다.

*/

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
class JobDashboardFragment : Fragment() {
    private lateinit var tabLayout: TabLayout
    private lateinit var viewPager: ViewPager2
    private val tabTitles = arrayOf("지원 예정", "전형 진행중", "최종 결과", "보관함")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_news, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. 뷰 초기화
        tabLayout = view.findViewById(R.id.tab_layout)
        viewPager = view.findViewById(R.id.view_pager)

        // 2. 뷰페이저 설정
        setupJobViewPager()

        // 3. 탭 레이아웃과 뷰페이저 연결
        connectTabWithPager()
    }

    // ViewPager2 어댑터 연결 로직 분리
    private fun setupJobViewPager() {
        val adapter = JobPageAdapter(this)
        viewPager.adapter = adapter
        viewPager.isUserInputEnabled = true
    }

    // TabLayoutMediator 연결 로직 분리
    private fun connectTabWithPager() {
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            // 위치에 따라 적절한 탭 이름 부여
            tab.text = tabTitles[position]
        }.attach()  // 탭 레이아웃과 뷰페이저 연결
    }
}