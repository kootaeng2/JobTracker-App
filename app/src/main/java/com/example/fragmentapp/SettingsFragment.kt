package com.example.fragmentapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class SettingsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // 기존 fragment_settings.xml 재사용
        return inflater.inflate(R.layout.fragment_settings, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val textView = view.findViewById<TextView>(R.id.text_view)

        val settingsInfo = """
            [설정]
            
            🔔 알림 설정
            - 공고 마감 알림 (ON)
            - 합격 발표 알림 (ON)
            
            📱 앱 정보
            - 버전: 1.0.0
            - 개발자: 홍길동
            
            ⚠️ 데이터 초기화
            - 저장된 모든 데이터를 삭제합니다.
        """.trimIndent()

        textView.text = settingsInfo
    }
}