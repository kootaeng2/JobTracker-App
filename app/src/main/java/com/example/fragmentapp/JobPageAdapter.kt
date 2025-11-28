package com.example.fragmentapp
/* JobPageAdapter.kt -> viewpager2와 4개 탭 화면 연결
 */

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
class JobPageAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    // 탭 4개( 지원예정, 진행중, 최종결과, 보관함)
    override fun getItemCount(): Int = 4

    // 순서대로 0,1,2,else를 부여하였다.
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> JobListFragment.newInstance("지원 예정")
            1 -> JobListFragment.newInstance("진행 중")
            2 -> JobListFragment.newInstance("최종 결과")
            else -> JobListFragment.newInstance("보관함")
        }
    }
}