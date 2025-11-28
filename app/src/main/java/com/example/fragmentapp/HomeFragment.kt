package com.example.fragmentapp
/* HomeFragment.kt -> 홈 화면
앱실행시 가장 먼저 보이는 화면으로 사용자에게 화면멘트를 보여주고,
드로워 위치를 알려주는 기초 화면이다.
*/
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.text_view).text =
            "환영합니다!\n\n좌측 메뉴에서 다른 화면으로 이동할 수 있습니다."
    }
}