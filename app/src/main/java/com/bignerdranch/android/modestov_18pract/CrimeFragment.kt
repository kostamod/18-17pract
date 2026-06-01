package com.bignerdranch.android.modestov_18pract

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar

class CrimeFragment : Fragment() {

    private lateinit var crimeTitle: EditText
    private lateinit var crimeSolved: CheckBox
    private lateinit var fab: FloatingActionButton

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_crime, container, false)

        crimeTitle = view.findViewById(R.id.crime_title)
        crimeSolved = view.findViewById(R.id.crime_solved)
        fab = view.findViewById(R.id.crime_solved)

        crimeSolved.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val text = crimeTitle.text.toString().trim()

                if (text.isEmpty()) {
                    // Если пусто — показываем Snackbar с предупреждением
                    Snackbar.make(view, R.string.crime_title_hint, Snackbar.LENGTH_LONG).show()
                    crimeSolved.isChecked = false
                } else {
                    // Если заполнено — Snackbar с кнопкой действия
                    Snackbar.make(view, R.string.status_ok, Snackbar.LENGTH_SHORT)
                        .setAction(R.string.ok_btn) {
                            // действие при нажатии на ОК в снэкбаре
                        }.show()
                }
            }
        }

        fab.setOnClickListener {

            Snackbar.make(view, "Отправка отчета...", Snackbar.LENGTH_SHORT).show()
        }

        return view
    }
}