package com.example.fragmentapp
/*ProFileFragment.kt -> 내 스펙 관리
사용자 정보를 표기하는 fragment
실제 나의 정보를 바탕으로 대충 입력한 내용.
 */

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val textView = view.findViewById<TextView>(R.id.text_view)

        // 나의 스펙 정리
        val mySpecs = """
            [내 스펙 관리]
            
            🎓 학력
            - 대진대학교 휴먼로봇융합전공 (주전공)
            - 컴퓨터공학과 (복수전공)
            - 4학년 재학 중 (학점 3.8 / 4.5)
            
            💻 보유 기술
            - Android (Kotlin, Jetpack)
            - AI (RoBERTa 감정분석 모델링)
            - Web (React, Supabase)
            
            🏆 프로젝트
            - 감정분석 AI 챗봇(완성)
            - 3D 스토리 시뮬레이터(완성)
            - 스마트 약 보관함(미완성)
        """.trimIndent()

        textView.text = mySpecs
    }
}