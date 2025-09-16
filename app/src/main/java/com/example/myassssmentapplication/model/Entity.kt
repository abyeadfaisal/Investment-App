package com.example.myassssmentapplication.model

import android.os.Parcel
import android.os.Parcelable

data class Entity(
    val assetType: String,
    val ticker: String,
    val currentPrice: Double,
    val dividendYield: String,
    val description: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readDouble(),
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(assetType)
        parcel.writeString(ticker)
        parcel.writeDouble(currentPrice)
        parcel.writeString(dividendYield)
        parcel.writeString(description)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Entity> {
        override fun createFromParcel(parcel: Parcel): Entity {
            return Entity(parcel)
        }

        override fun newArray(size: Int): Array<Entity?> {
            return arrayOfNulls(size)
        }
    }
}






