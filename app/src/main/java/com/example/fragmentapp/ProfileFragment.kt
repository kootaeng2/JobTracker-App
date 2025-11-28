package com.example.fragmentapp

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
        // 기존 fragment_profile.xml 재사용
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 텍스트뷰를 찾아 스펙 정보 표시
        val textView = view.findViewById<TextView>(R.id.text_view)

        // 4학년 전공자 컨셉에 맞게 내용 수정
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
            - 감정분석 AI 챗봇
            - 3D 스토리 시뮬레이터
            - 스마트 약 보관함
        """.trimIndent()

        textView.text = mySpecs
    }
}