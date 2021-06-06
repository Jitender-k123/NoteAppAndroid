package com.example.notesapp
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize
@Parcelize

data class NoteModel(var title: String) : Parcelable {
    lateinit var description: String
}
