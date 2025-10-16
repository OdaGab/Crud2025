package com.odair.crud

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddEditContactActivity : AppCompatActivity() {

    private lateinit var editNameView: EditText
    private lateinit var editPhoneView: EditText

    public override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_contact)
        editNameView = findViewById(R.id.edit_name)
        editPhoneView = findViewById(R.id.edit_phone)

        val id = intent.getIntExtra(EXTRA_ID, -1)
        if (id != -1) {
            editNameView.setText(intent.getStringExtra(EXTRA_NAME))
            editPhoneView.setText(intent.getStringExtra(EXTRA_PHONE))
        }

        val button = findViewById<Button>(R.id.button_save)
        button.setOnClickListener {
            val replyIntent = Intent()
            if (TextUtils.isEmpty(editNameView.text) || TextUtils.isEmpty(editPhoneView.text)) {
                setResult(Activity.RESULT_CANCELED, replyIntent)
            } else {
                val name = editNameView.text.toString()
                val phone = editPhoneView.text.toString()
                replyIntent.putExtra(EXTRA_ID, id)
                replyIntent.putExtra(EXTRA_NAME, name)
                replyIntent.putExtra(EXTRA_PHONE, phone)
                setResult(Activity.RESULT_OK, replyIntent)
            }
            finish()
        }
    }

    companion object {
        const val EXTRA_ID = "com.odair.crud.ID"
        const val EXTRA_NAME = "com.odair.crud.NAME"
        const val EXTRA_PHONE = "com.odair.crud.PHONE"
    }
}