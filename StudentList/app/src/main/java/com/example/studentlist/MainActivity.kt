package com.example.studentlist

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rcvStudent: RecyclerView
    private val listStudent = ArrayList<Student>()
    private lateinit var adapter: StudentAdapter

    // Đăng ký launcher cho AddStudentActivity
    private val addStudentLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            data?.let {
                val id = it.getStringExtra("id") ?: return@let
                val name = it.getStringExtra("name") ?: ""
                val phone = it.getStringExtra("phone") ?: ""
                val address = it.getStringExtra("address") ?: ""

                val newStudent = Student(id, name, phone, address)
                listStudent.add(newStudent)
                adapter.notifyItemInserted(listStudent.size - 1)
            }
        }
    }

    // Đăng ký launcher cho DetailStudentActivity
    private val detailStudentLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            data?.let {
                val position = it.getIntExtra("position", -1)
                if (position != -1 && position < listStudent.size) {
                    val id = it.getStringExtra("id") ?: return@let
                    val name = it.getStringExtra("name") ?: ""
                    val phone = it.getStringExtra("phone") ?: ""
                    val address = it.getStringExtra("address") ?: ""

                    val student = listStudent[position]
                    student.id = id
                    student.name = name
                    student.phone = phone
                    student.address = address

                    adapter.notifyItemChanged(position)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rcvStudent = findViewById(R.id.rcvStudent)

        initList()
        setupRecyclerView()
    }

    private fun initList() {
        // Thêm một số sinh viên mẫu (phone và address để trống)
        listStudent.add(Student("20200001", "Nguyễn Văn A", "", ""))
        listStudent.add(Student("20200002", "Trần Thị B", "", ""))
        listStudent.add(Student("20200003", "Lê Văn C", "", ""))
        listStudent.add(Student("20200004", "Phạm Thị D", "", ""))
        listStudent.add(Student("20200005", "Hoàng Văn E", "", ""))
    }

    private fun setupRecyclerView() {
        adapter = StudentAdapter(listStudent, object : StudentAdapter.OnItemClickListener {
            override fun onItemClick(position: Int) {
                // Mở DetailStudentActivity
                val student = listStudent[position]
                val intent = Intent(this@MainActivity, DetailStudentActivity::class.java).apply {
                    putExtra("position", position)
                    putExtra("id", student.id)
                    putExtra("name", student.name)
                    putExtra("phone", student.phone)
                    putExtra("address", student.address)
                }
                detailStudentLauncher.launch(intent)
            }

            override fun onDeleteClick(position: Int) {
                listStudent.removeAt(position)
                adapter.notifyItemRemoved(position)
                Toast.makeText(this@MainActivity, "Đã xóa sinh viên", Toast.LENGTH_SHORT).show()
            }
        })

        rcvStudent.layoutManager = LinearLayoutManager(this)
        rcvStudent.adapter = adapter
    }

    // Tạo menu option
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    // Xử lý chọn menu
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_add -> {
                val intent = Intent(this, AddStudentActivity::class.java)
                addStudentLauncher.launch(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
