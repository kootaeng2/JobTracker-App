package com.example.fragmentapp

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

/**
 * [JobDashboardFragment]의 뷰페이저와 연결되는 어댑터 클래스.
 * 역할: 탭(Tab) 4개를 만들고, 각 탭마다 다른 내용의 JobListFragment를 보여줌.
 */
class JobPageAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    // 1. 탭 개수 (지원예정 / 진행중 / 최종결과 / 보관함 -> 총 4개)
    override fun getItemCount(): Int = 4

    // 2. 각 탭 포지션(0, 1, 2, 3)에 맞는 프래그먼트를 생성해서 반환
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> JobListFragment.newInstance("지원 예정")
            1 -> JobListFragment.newInstance("진행 중")
            2 -> JobListFragment.newInstance("최종 결과")
            else -> JobListFragment.newInstance("보관함")
        }
    }
}