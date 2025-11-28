package com.example.fragmentapp
/* JobListFragment -> 채용 공고 리스트 관리 및 DB구현
RecyclerView를 통해서 채용공고 목록을 표시
공고 추가, 수정, 삭제 기능을 제공한다.
수정은 짧게 터치, 삭제는 길게 터치식으로 구현하였다.
 */
import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
class JobListFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var jobAdapter: JobAdapter
    private val jobItems = ArrayList<JobData>()
    private var currentStatus: String = "전체"
    companion object {
        private const val ARG_STATUS = "arg_status"

        fun newInstance(status: String): JobListFragment {
            val fragment = JobListFragment()
            val args = Bundle().apply {
                putString(ARG_STATUS, status)
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        currentStatus = arguments?.getString(ARG_STATUS) ?: "기타"
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_job_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupRecyclerView()

        fabAdd.setOnClickListener {
            showAddJobDialog()
        }

        if (jobItems.isEmpty()) {
            loadDummyData()
        }
    }

    private fun initViews(view: View) {
        recyclerView = view.findViewById(R.id.recycler_view)
        fabAdd = view.findViewById(R.id.fab_add)
    }

    // 수정, 삭제 함구 코드 
    private fun setupRecyclerView() {
        jobAdapter = JobAdapter(
            items = jobItems,
            // 짧게 선택해 수정 버튼을 눌렀을때
            onItemClick = { position ->
                showEditDialog(position)
            },
            // 길게 선택해 삭제 버튼을 눌렀을때
            onItemLongClick = { position ->
                showDeleteDialog(position)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = jobAdapter
    }

    // 채용 공고를 추가하는 함수 코드
    private fun showAddJobDialog() {
        val context = requireContext()
        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 40, 50, 10)
        }
        val etCompany = EditText(context).apply { hint = "회사명 (예: 네이버)" }
        val etPosition = EditText(context).apply { hint = "직무 (예: 안드로이드)" }

        layout.addView(etCompany)
        layout.addView(etPosition)

        AlertDialog.Builder(context)
            .setTitle("[$currentStatus] 새 공고 추가")
            .setView(layout)
            .setPositiveButton("추가") { _, _ ->
                val company = etCompany.text.toString()
                val pos = etPosition.text.toString()

                if (company.isNotBlank()) {
                    jobItems.add(0, JobData(company, pos, "D-Day", currentStatus))
                    jobAdapter.notifyItemInserted(0)
                    recyclerView.scrollToPosition(0)
                    Toast.makeText(context, "추가되었습니다.", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("취소", null)
            .show()
    }

    // 채용공고 수정하는 함수코드 
    private fun showEditDialog(position: Int) {
        val context = requireContext()
        val item = jobItems[position]

        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 40, 50, 10)
        }

        val etCompany = EditText(context).apply { setText(item.company) }
        val etPosition = EditText(context).apply { setText(item.position) }

        layout.addView(etCompany)
        layout.addView(etPosition)

        AlertDialog.Builder(context)
            .setTitle("공고 수정")
            .setView(layout)
            .setPositiveButton("수정 완료") { _, _ ->
                item.company = etCompany.text.toString()
                item.position = etPosition.text.toString()

                jobAdapter.notifyItemChanged(position)
                Toast.makeText(context, "수정되었습니다.", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("취소", null)
            .show()
    }

    // 채용공고 삭제하는 함수코드 
    private fun showDeleteDialog(position: Int) {
        AlertDialog.Builder(requireContext())
            .setTitle("삭제 확인")
            .setMessage("정말 삭제하시겠습니까?")
            .setPositiveButton("삭제") { _, _ ->
                jobItems.removeAt(position)
                jobAdapter.notifyItemRemoved(position)
                Toast.makeText(context, "삭제되었습니다.", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("취소", null)
            .show()
    }

    private fun loadDummyData() {
        when (currentStatus) {
            "지원 예정" -> {
                jobItems.add(JobData("네이버", "백엔드 개발", "D-5", currentStatus))
                jobItems.add(JobData("카카오", "서버 개발", "D-7", currentStatus))
                jobItems.add(JobData("라인", "글로벌 인턴", "D-10", currentStatus))
            }
            "진행 중" -> {
                jobItems.add(JobData("삼성전자", "SW 직군", "면접 대기", currentStatus))
                jobItems.add(JobData("LG CNS", "DX 엔지니어", "코테 합격", currentStatus))
            }
            "최종 결과" -> {
                jobItems.add(JobData("당근마켓", "안드로이드", "합격", currentStatus))
            }
            else -> {
                jobItems.add(JobData("샘플 기업", "직무 예시", "D-Day", currentStatus))
            }
        }
        jobAdapter.notifyDataSetChanged()
    }
}

class JobAdapter(
    private val items: List<JobData>,
    private val onItemClick: (Int) -> Unit,
    private val onItemLongClick: (Int) -> Unit
) : RecyclerView.Adapter<JobAdapter.JobViewHolder>() {

    class JobViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCompany: TextView = view.findViewById(R.id.tv_company)
        val tvPosition: TextView = view.findViewById(R.id.tv_position)
        val tvDday: TextView = view.findViewById(R.id.tv_dday)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JobViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_job, parent, false)
        return JobViewHolder(view)
    }

    override fun onBindViewHolder(holder: JobViewHolder, position: Int) {
        val item = items[position]
        holder.tvCompany.text = item.company
        holder.tvPosition.text = item.position
        holder.tvDday.text = item.dDay

        holder.itemView.setOnClickListener {
            onItemClick(position)
        }

        holder.itemView.setOnLongClickListener {
            onItemLongClick(position)
            true
        }
    }

    override fun getItemCount() = items.size
}