package com.example.fragmentapp

// 채용 공고 클래스 data
data class JobData(
    var company: String,    // 회사명
    var position: String,   // 직무
    var status: String,     // 상태(지원 예정, 서류 제출, 면접 대기)
    var dDay: String        // 마감일
)