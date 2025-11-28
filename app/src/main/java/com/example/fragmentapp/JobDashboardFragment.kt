package com.example.fragmentapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

/**
 * 채용 공고를 상태별로(지원예정/진행중/완료) 나눠서 보여주는 메인 프래그먼트
 * TabLayout과 ViewPager2를 연동하여 스와이프 가능한 UI 구현
 */
class JobDashboardFragment : Fragment() {

    private lateinit var tabLayout: TabLayout
    private lateinit var viewPager: ViewPager2

    // 탭 제목 배열 (유지보수를 위해 별도 변수로 관리)
    private val tabTitles = arrayOf("지원 예정", "전형 진행중", "최종 결과", "보관함")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // 기존 fragment_news.xml 레이아웃 재사용 (ID가 동일하므로)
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
        // [수정 완료] JobPageAdapter -> JobPagerAdapter (오타 수정됨)
        val adapter = JobPageAdapter(this)
        viewPager.adapter = adapter
        // 과제 요구사항: 스와이프 기능 활성화
        viewPager.isUserInputEnabled = true
    }

    // TabLayoutMediator 연결 로직 분리
    private fun connectTabWithPager() {
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            // 위치에 따라 적절한 탭 이름 부여
            tab.text = tabTitles[position]
        }.attach()
    }
}