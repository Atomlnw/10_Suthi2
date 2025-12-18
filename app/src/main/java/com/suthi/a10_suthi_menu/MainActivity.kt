package com.suthi.a10_suthi_menu

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        replaceFragment(EmptyFragment())

        val bottomMenu = findViewById<BottomNavigationView>(R.id.bottomMenu)

        bottomMenu.setOnItemSelectedListener {
            when (it.itemId) {

                R.id.menu_add -> {
                    Toast.makeText(this, "เพิ่มสินค้า", Toast.LENGTH_SHORT).show()
                    replaceFragment(AddFragment())
                    true
                }

                R.id.menu_product -> {
                    replaceFragment(ProductFragment())
                    true
                }

                R.id.menu_exit -> {
                    finish()
                    true
                }

                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
