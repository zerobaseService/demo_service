package com.example.healthcareapp.fragment

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.healthcareapp.MainActivity
import com.example.healthcareapp.R
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth

class MyPageFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_mypage, container, false)

        val sharedPref = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val userEmail = sharedPref.getString("USER_EMAIL", "이메일 정보 없음")

        view.findViewById<TextView>(R.id.signedupemail).text = userEmail

        view.findViewById<TextView>(R.id.btn_logout).setOnClickListener {
            logout()
        }

        return view
    }

    private fun logout() {
        // SharedPreferences 초기화
        requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE).edit().clear().apply()
        requireActivity().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE).edit().clear().apply()

        // Firebase 로그아웃
        FirebaseAuth.getInstance().signOut()

        // Google 로그아웃
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken("76197716489-jur4fdvep8o5e60mm574gbrf7d23c2lf.apps.googleusercontent.com")
            .requestEmail()
            .build()
        GoogleSignIn.getClient(requireActivity(), gso).signOut()

        // 로그인 화면으로 이동 (백스택 전부 제거)
        val intent = Intent(requireActivity(), MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
    }
}