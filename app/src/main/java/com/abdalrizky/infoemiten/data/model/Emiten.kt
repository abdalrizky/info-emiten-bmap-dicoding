package com.abdalrizky.infoemiten.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Emiten(
    val name: String,
    val code: String,
    val logo: Int,
    val sector: String,
    val since: String,
    val description: String
): Parcelable